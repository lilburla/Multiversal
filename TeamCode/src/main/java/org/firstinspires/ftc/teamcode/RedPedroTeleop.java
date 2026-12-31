package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.ConfiguredRobot;
import org.firstinspires.ftc.teamcode.mechanisms.Constants;

@TeleOp
public class RedPedroTeleop extends OpMode {
    private static final boolean IS_RED = true;
    // Change to the real corner you reset in: x, y, heading
    private static final Pose CORNER = new Pose(10.5, 10.5, Math.toRadians(90));

    private final ConfiguredRobot robot = new ConfiguredRobot();
    private Follower follower;
    private double driverForward = 0; // the direction "stick up" drives

    @Override
    public void init() {
        robot.initPedro(hardwareMap, IS_RED);
        // Full name because there are two Constants files
        follower = org.firstinspires.ftc.teamcode.pedro.Constants.create(hardwareMap);
        robot.closeServoGate();
        telemetry.addLine("Init Complete");
    }

    @Override
    public void start() {
        follower.setPose(OpModeStorage.autonomousEndPose);
        follower.update();
        driverForward = follower.pose().heading();
    }

    @Override
    public void loop() {
        // Dpad left: the way the robot faces now becomes "forward"
        if (gamepad1.dpadLeftWasPressed()) {
            driverForward = follower.pose().heading();
        }

        // Dpad right: robot is in the corner, so fix its position
        if (gamepad1.dpadRightWasPressed()) {
            driverForward += CORNER.heading() - follower.pose().heading();
            follower.setPose(CORNER);
        }

        // Driving
        double speed = gamepad1.left_trigger >= Constants.TRIGGER_THRESHOLD
                ? Constants.SLOW_MODE : Constants.REG_MODE;
        follower.manual(ManualDrive.fieldCentric(
                -gamepad1.left_stick_y * speed,
                gamepad1.left_stick_x * speed,
                gamepad1.right_stick_x * speed,
                follower.pose().heading() - driverForward
        ));
        follower.update();

        // Turret and shooter
        Pose pose = follower.pose();
        robot.aimTurretPedro(pose);
        robot.runShooter();

        // ===== NORMAL SHOOTING (on) =====
        boolean feeding = false;
        if (gamepad1.right_trigger >= Constants.TRIGGER_THRESHOLD) {
            robot.openServoGate();
        } else {
            robot.closeServoGate();
        }
        // ===== END NORMAL SHOOTING =====

        // ===== RAMP UP SHOOTING (off) =====
        /*
        boolean feeding = robot.updateFeed(gamepad1.right_trigger >= Constants.TRIGGER_THRESHOLD);
        if (gamepad2.leftBumperWasPressed()) Constants.FLYWHEEL_VELOCITY -= 25;
        if (gamepad2.rightBumperWasPressed()) Constants.FLYWHEEL_VELOCITY += 25;
        telemetry.addData("Flywheel target", Constants.FLYWHEEL_VELOCITY);
        telemetry.addData("Left / right", "%.0f / %.0f", robot.leftFlywheel(), robot.rightFlywheel());
        telemetry.addData("Feeding", feeding);
        */
        // ===== END RAMP UP SHOOTING =====

        // Intake (works for both)
        if (gamepad1.b) {
            robot.outtake();
        } else if (gamepad1.a || feeding) {
            robot.intake();
        } else {
            robot.stopIntakeMotors();
        }

        telemetry.addData("X", pose.x());
        telemetry.addData("Y", pose.y());
        telemetry.addData("Heading", Math.toDegrees(pose.heading()));
    }
}