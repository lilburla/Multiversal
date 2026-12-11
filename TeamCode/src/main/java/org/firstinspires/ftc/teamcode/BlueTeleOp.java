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

    @Override
    public void init() {
        robot.init(hardwareMap);
        telemetry.addLine("Init Complete");
        robot.closeServoGate();

    }

    @Override
    public void loop() {
        robot.trackBlue();
        robot.runShooter();
        forward = gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        if (gamepad1.left_trigger >= Constants.TRIGGER_THRESHOLD) {
            robot.drive(forward * Constants.SLOW_MODE, strafe * Constants.SLOW_MODE, rotate * Constants.SLOW_MODE);
        } else {
            robot.drive(forward * Constants.REG_MODE, strafe * Constants.REG_MODE, rotate * Constants.REG_MODE);
        }

        if (gamepad1.right_trigger >= Constants.TRIGGER_THRESHOLD) {
            robot.openServoGate();
        } else {
            robot.closeServoGate();
        }

        if (gamepad1.b) {
            robot.outtake();
        } else if (gamepad1.a){
            robot.intake();
        }else{
            robot.stopIntakeMotors();
        }

        if (gamepad1.dpad_left) {
            robot.resetHeading();
        }

        //Testing
        if (gamepad2.leftBumperWasPressed()){
            Constants.FLYWHEEL_VELOCITY = 155;
        }else if(gamepad2.rightBumperWasPressed()){
            Constants.FLYWHEEL_VELOCITY = 205;
        }
        telemetry.addData("Flywheel Velocity: ", Constants.FLYWHEEL_VELOCITY);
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