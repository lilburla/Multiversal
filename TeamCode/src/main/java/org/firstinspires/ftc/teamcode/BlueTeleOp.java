package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.ConfiguredRobot;
import org.firstinspires.ftc.teamcode.mechanisms.Constants;
//import org.firstinspires.ftc.teamcode.mechanisms.TurretTracker;

@TeleOp
public class BlueTeleOp extends OpMode {
    ConfiguredRobot robot = new ConfiguredRobot();
    double forward, strafe, rotate;
    boolean flowerServoDown = false;
    private int velocityToAddToFlywheel = 100;
    //private boolean firstDone = false;
    //private boolean shootStat = false;
    //private int shootTickCounter = 0;

    @Override
    public void init() {
        robot.init(hardwareMap, false);
        telemetry.addLine("Init Complete");
        robot.closeServoGate();

    }

    @Override
    public void loop() {
        //if (!firstDone) {
        robot.runShooter();
        //firstDone = true;
        //}
        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        if (gamepad1.left_trigger >= Constants.TRIGGER_THRESHOLD) {
            robot.drive(forward * Constants.SLOW_MODE, strafe * Constants.SLOW_MODE, rotate * Constants.SLOW_MODE);
        } else {
            robot.drive(forward * Constants.REG_MODE, strafe * Constants.REG_MODE, rotate * Constants.REG_MODE);
        }

        //boolean feeding = robot.updateFeed(gamepad1.right_trigger >= Constants.TRIGGER_THRESHOLD);


        if (gamepad1.right_trigger >= Constants.TRIGGER_THRESHOLD) {
            robot.onlyOpenServoGate();
            //robot.intake();
            // shootStat = true;
        } else {
            robot.closeServoGate();
        }

        if (gamepad1.b) {
            robot.outtake();
        } else if (gamepad1.a /*|| feeding*/) {
            robot.intake();
        } else {
            robot.stopIntakeMotors();
        }

        if (gamepad1.dpad_left) {
            robot.resetHeading();
        }

        //Testing
        if (gamepad2.leftBumperWasPressed()) Constants.FLYWHEEL_VELOCITY -= 25;
        if (gamepad2.rightBumperWasPressed()) Constants.FLYWHEEL_VELOCITY += 25;
        telemetry.addData("Flywheel target", Constants.FLYWHEEL_VELOCITY);
        telemetry.addData("Left / right", "%.0f / %.0f", robot.leftFlywheel(), robot.rightFlywheel());
        //telemetry.addData("Feeding", feeding);

        /*
        if(gamepad1.leftBumperWasPressed()){
            if(flowerServoDown){
                robot.flowerIntakeMoveUp();
            }else{
                robot.flowerIntakeMoveDown();
            }
            flowerServoDown = !flowerServoDown;
        }

        */
    }
}