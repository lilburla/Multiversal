package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

import java.util.*;

public class TurretTrackerWithLimelight {
    private Limelight3A limelight;
    private IMU imu;
    private DcMotor turretMotor;
    private boolean isRedAlliance;
    private int[] redHiveAprilTagsAudienceSide = {34,35,36,37}; //STARTS TIPPED UP
    private int[] redHiveAprilTagsOppositeAudience = {30,31,32,33};


    private boolean tipped = false;

    private int[] blueHiveAprilTagsAudienceSide = {38,39,40,41};
    private int[] blueHiveAprilTagsOppositeAudience = {42,43,44,45}; //STARTS TIPPED UP

    private static final double TX_DEADBAND = 1.0;

    private static final double MIN_TURRET_POWER = 0.06;
    private static final double MAX_TURRET_POWER = 0.6;



    public static final double MOTOR_TPR = 384.5;
    public static final double GEAR_RATIO = 95.0 / 27.0; // Driven (95T) / Driving (27T) took this from the old proj

    public static final double TICKS_PER_TURRET_DEGREE = (MOTOR_TPR * GEAR_RATIO) / 360.0;

    public static final int MAX_TICKS = (int) (360.0 * TICKS_PER_TURRET_DEGREE);

    //tune
    private static final double KP_TURRET = 0.025; //turning speed per degree of error
    //gemini
    private static final double TIP_TY_THRESHOLD = -5.0; // Tune: ty value below which cell is tilted down
    private double lastValidTy = Double.NaN;
    private static final double SUDDEN_TY_DROP = 8.0;    // Degrees of sudden downward shift
    //end of gemini

    private static final double SWEEP_POWER = 0.25;
    private static final int SWEEP_LIMIT_TICKS = (int) (180.0 * TICKS_PER_TURRET_DEGREE);
    private int sweepDirection = 1; //1=right, -1=left

    private boolean manualMode = false;


    //softlimit 360 360


    public void init(HardwareMap hwMap, boolean isRedAlliance){
        limelight = hwMap.get(Limelight3A.class, "limelight");
        imu = hwMap.get(IMU.class, "imu");
        turretMotor = hwMap.get(DcMotor.class, "turretMotor");
        this.isRedAlliance = isRedAlliance;

        RevHubOrientationOnRobot revHubOrientationOnRobot = new RevHubOrientationOnRobot(RevHubOrientationOnRobot.LogoFacingDirection.LEFT, RevHubOrientationOnRobot.UsbFacingDirection.UP);
        imu.initialize(new IMU.Parameters(revHubOrientationOnRobot));

        turretMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turretMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        turretMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);



    }
    public void startLimelight(){
        limelight.start(); //Not sure if u need another method but doing this just in case
    }
    public void updateLimelight(){
        if(manualMode){
            return;
        }
        YawPitchRollAngles heading = imu.getRobotYawPitchRollAngles();
        limelight.updateRobotOrientation(heading.getYaw(AngleUnit.DEGREES)); //tells limelight our current heading
        LLResult llResult = limelight.getLatestResult(); //pulls data from limelight
        int[] currentTargetAprilTagIDs;
        int[] oppositeTargetSameColorHiveAprilTagIDs;
        if(isRedAlliance){
            if(!tipped){
                currentTargetAprilTagIDs = redHiveAprilTagsAudienceSide;
                oppositeTargetSameColorHiveAprilTagIDs = redHiveAprilTagsOppositeAudience;
            }else{
                currentTargetAprilTagIDs = redHiveAprilTagsOppositeAudience;
                oppositeTargetSameColorHiveAprilTagIDs = redHiveAprilTagsAudienceSide;
            }
        }else{ //is blue alliance
            if(!tipped){
                currentTargetAprilTagIDs = blueHiveAprilTagsOppositeAudience;
                oppositeTargetSameColorHiveAprilTagIDs = blueHiveAprilTagsAudienceSide;
            }else{
                currentTargetAprilTagIDs = blueHiveAprilTagsAudienceSide;
                oppositeTargetSameColorHiveAprilTagIDs = blueHiveAprilTagsOppositeAudience;
            }
        }
        int validHiveTags = 0;
        int oppositeHiveTags = 0;
        double sumOfValidHiveTagsTX = 0;
        double sumOfValidHiveTagsTY = 0;
        if (llResult != null && llResult.isValid()){
            List<LLResultTypes.FiducialResult> tags = llResult.getFiducialResults();
            for(LLResultTypes.FiducialResult tag: tags){
                int tagID = tag.getFiducialId(); //IMPORTANT <- OH MY GOD WOIDHMOAIWHDIOAWU
                double tagTX = tag.getTargetXDegrees();
                double tagTY = tag.getTargetYDegrees();
                if(arrayContains(currentTargetAprilTagIDs, tagID)){
                    validHiveTags++;
                    sumOfValidHiveTagsTX += tagTX;
                    sumOfValidHiveTagsTY += tagTY;
                }else if(arrayContains(oppositeTargetSameColorHiveAprilTagIDs, tagID)){
                    oppositeHiveTags++;
                }
            }
        }
        if(validHiveTags >0){
            sumOfValidHiveTagsTY /= validHiveTags;
            sumOfValidHiveTagsTX /= validHiveTags;
//USED GEMINIS HELP

            // 1. Check if ty suddenly dropped (indicating the cell just tipped down)
            if (!Double.isNaN(lastValidTy) && (lastValidTy - sumOfValidHiveTagsTY) > SUDDEN_TY_DROP && sumOfValidHiveTagsTY < TIP_TY_THRESHOLD) {
                tipped = !tipped;       // Flip target cell
                lastValidTy = Double.NaN; // Reset history for the new cell
                turretMotor.setPower(0);
                return;
            }
            //If no tip happened, record current TY and aim turret
            lastValidTy = sumOfValidHiveTagsTY;
            aimTurretAtTX(sumOfValidHiveTagsTX);

        } else if (oppositeHiveTags > 0) {
            // Backup tip detection: active tags disappeared, and the other cell's tags are now visible
            tipped = !tipped;
            lastValidTy = Double.NaN;
            turretMotor.setPower(0);
        } else {
            //END OF GEMINIS HELP
            //sweep logic

            if(turretMotor.getCurrentPosition() >= SWEEP_LIMIT_TICKS){
                sweepDirection = -1;
            }else if (turretMotor.getCurrentPosition() <= -SWEEP_LIMIT_TICKS){
                sweepDirection = 1;
            }
            turretMotor.setPower(SWEEP_POWER*sweepDirection);
        }

    }
    public void aimTurretAtTX(double averageTX /* averageTX gets pixels from crosshair NOT coordinates!*/){
        if(Math.abs(averageTX) <= TX_DEADBAND){
            turretMotor.setPower(0);
            return;
        }
        double power = averageTX * KP_TURRET;
        if (Math.abs(power) < MIN_TURRET_POWER) {
            power = Math.copySign(MIN_TURRET_POWER, power); //didnt know copy sign was a thing lol
        }
        power = Range.clip(power, -MAX_TURRET_POWER, MAX_TURRET_POWER); //didnt know this was a thing either but ts convenient af, clips the power so it doesnt go above 0.6

        //enforces the 360 degrees soft limit
        int currentTicks = turretMotor.getCurrentPosition(); //gets encoder ticks
        if ((currentTicks>=MAX_TICKS && power > 0) || (currentTicks <= -MAX_TICKS && power < 0)) {
            power = 0;
        }
        turretMotor.setPower(power);

    }
    public boolean isTipped(){
        return tipped;
    }
    public boolean isManualMode(){
        return manualMode;
    }
    public void undoTipError(){ //run if tip error somehow occurs
        tipped = !tipped;
        lastValidTy = Double.NaN;
    }

    public void toggleManualMode(){
        manualMode = !manualMode;
    }

    public void manualMode(double power){
        power = Range.clip(power, -MAX_TURRET_POWER, MAX_TURRET_POWER);
        int currentTicks = turretMotor.getCurrentPosition();
        if ((currentTicks >= MAX_TICKS && power > 0) || (currentTicks <= -MAX_TICKS && power < 0)) {
            power = 0;
        }
        turretMotor.setPower(power);
    }
    //java is stupid so i wrote this
    //c++ better - Sankalp
    public boolean arrayContains(int[] array, int value){
        for(int num: array){
            if(num == value) return true;
        }
        return false;
    }



}
