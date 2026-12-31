package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

public class TurretTrackerV2 {

    //SetToRobotConstant
    // --- TURRET HARDWARE & GEARING ---
    // Replace 537.7 with your specific motor's encoder ticks per output shaft revolution
    // (e.g., goBILDA 312 RPM = 537.7, 435 RPM = 384.5, 1150 RPM = 145.1, REV HD Hex 20:1 = 560)
    public static final double MOTOR_TICKS_PER_REV = 537.7;
    public static final double EXTERNAL_GEAR_RATIO = 95.0 / 27.0; // Driven (95T) / Driving (27T)
    public static final double TICKS_PER_TURRET_DEGREE = (MOTOR_TICKS_PER_REV * EXTERNAL_GEAR_RATIO) / 360.0;
    public static final double TURRET_MAX_POWER = 0.6;

    private GoBildaPinpointDriver pinpoint;
    private double targetX;
    private final double targetY = 70.75;
    // Turret mounting offset from the center of your robot (in inches)
    // +X toward front of robot, +Y toward left side of robot
    //SetToRobotConstant
    public static final double TURRET_OFFSET_X = 0.0;
    public static final double TURRET_OFFSET_Y = 0.0;

    private DcMotor turretMotor;


    public void init(HardwareMap hwMap, boolean isRedAlliance) {
        pinpoint = hwMap.get(GoBildaPinpointDriver.class, "pinpoint");
        turretMotor = hwMap.get(DcMotor.class, "turretMotor");

        //CHANGE TO PROPER X AND Y OFFSETS OF PINPOINT
        //SetToRobotConstant
        pinpoint.setOffsets(0, 0, DistanceUnit.MM); //change later
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);

        //SetToRobotConstant
        pinpoint.setEncoderDirections(
                GoBildaPinpointDriver.EncoderDirection.FORWARD, //change later
                GoBildaPinpointDriver.EncoderDirection.FORWARD //change later
        );
        pinpoint.resetPosAndIMU();
        //(x,y) set starting field pose

        //SetToRobotConstant
        pinpoint.setPosition(new Pose2D(DistanceUnit.INCH, 12.0, 36.0, AngleUnit.DEGREES, 0.0));

        targetX = isRedAlliance? Constants.RED_HIVE_X: Constants.BLUE_HIVE_X;
    }

    public void aimTurret(){
        pinpoint.update();
        Pose2D pose = pinpoint.getPosition();

        double robotX = pose.getX(DistanceUnit.INCH);
        double robotY = pose.getY(DistanceUnit.INCH);
        double heading = pose.getHeading(AngleUnit.RADIANS);


        //Get turrets horizontal position on the field (X,Y), Y IS NOT HEIGHT, Z IS HEIGHT
        double turretX = robotX + (TURRET_OFFSET_X * Math.cos(heading)) - (TURRET_OFFSET_Y * Math.sin(heading));
        double turretY = robotY + (TURRET_OFFSET_X * Math.sin(heading)) + (TURRET_OFFSET_Y * Math.cos(heading));

        //Calculate horizontal field angle from turret to hive hinge of either red or blue hive (radians)
        double fieldAngle = Math.atan2(targetY - turretY, targetX - turretX);

        //Subtract robot heading to get robot-relative turret angle [-180°, +180°]
        double turretAngleRad = AngleUnit.normalizeRadians(fieldAngle - heading);
        double turretAngleDeg = Math.toDegrees(turretAngleRad);


        //Find shortest angular error from the turret's current continuous angle
        double currentTurretDeg = turretMotor.getCurrentPosition() / TICKS_PER_TURRET_DEGREE;
        double currentNormalizedDeg = AngleUnit.normalizeDegrees(currentTurretDeg);
        double shortestErrorDeg = AngleUnit.normalizeDegrees(turretAngleDeg - currentNormalizedDeg);

        //Find the position the motor has to be in based on the current turret degree and the error degree, and set target ticks to the direction the motor has to point to
        double continuousTargetDeg = currentTurretDeg + shortestErrorDeg;
        int targetTicks = (int) Math.round(continuousTargetDeg * TICKS_PER_TURRET_DEGREE);

        turretMotor.setTargetPosition(targetTicks);
        turretMotor.setPower(TURRET_MAX_POWER);
    }


}
