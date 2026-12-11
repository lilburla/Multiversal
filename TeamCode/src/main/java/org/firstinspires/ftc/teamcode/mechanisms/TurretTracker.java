package org.firstinspires.ftc.teamcode.mechanisms;
/*
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class TurretTracker {

    private final Limelight3A limelight;
    private final IMU imu;
    private final DcMotor turretMotor;

    // Set these to your Red and Blue pipeline numbers from the Limelight web UI
    private static final int RED_PIPELINE = 0;
    private static final int BLUE_PIPELINE = 1;

    // Tune these two numbers on your robot
    private static final double kP = 0.025;
    private static final double DEADBAND = 1.0; // degrees

    private int currentPipeline = -1;

    public TurretTracker(HardwareMap hardwareMap) {
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        imu = hardwareMap.get(IMU.class, "imu");
        turretMotor = hardwareMap.get(DcMotor.class, "turretMotor");

        RevHubOrientationOnRobot orientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD
        );
        imu.initialize(new IMU.Parameters(orientation));

        turretMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        turretMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        limelight.start();
    }

    // Call this in your loop with "red" or "blue"
    public void track(String side) {
        int wantedPipeline = side.equalsIgnoreCase("red") ? RED_PIPELINE : BLUE_PIPELINE;

        // Switch pipeline if needed
        if (currentPipeline != wantedPipeline) {
            limelight.pipelineSwitch(wantedPipeline);
            currentPipeline = wantedPipeline;
            turretMotor.setPower(0);
            return;
        }

        // Update IMU orientation for Limelight
        double yaw = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
        limelight.updateRobotOrientation(yaw);

        LLResult result = limelight.getLatestResult();

        // If nothing is visible yet, stop moving and wait until a target comes into sight
        if (result == null || !result.isValid() || result.getPipelineIndex() != wantedPipeline) {
            turretMotor.setPower(0);
            return;
        }

        double tx = result.getTx();

        // If already centered, hold position
        if (Math.abs(tx) <= DEADBAND) {
            turretMotor.setPower(0);
            return;
        }

        // Turn turret toward target
        double power = tx * kP;
        power = Math.max(-0.5, Math.min(0.5, power));
        turretMotor.setPower(power);
    }
}
*/
