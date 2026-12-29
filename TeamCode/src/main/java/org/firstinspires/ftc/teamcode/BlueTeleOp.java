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
        robot.aimTurret();
        robot.trackBlue();
        //if (!firstDone) {
            robot.runShooter();
            //firstDone = true;
        //}
        forward = gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        if (gamepad1.left_trigger >= Constants.TRIGGER_THRESHOLD) {
            robot.drive(forward * Constants.SLOW_MODE, strafe * Constants.SLOW_MODE, rotate * Constants.SLOW_MODE);
        } else {
            robot.drive(forward * Constants.REG_MODE, strafe * Constants.REG_MODE, rotate * Constants.REG_MODE);
        }

        if (gamepad1.right_trigger >= Constants.TRIGGER_THRESHOLD /*&& !shootStat*/) {
            robot.openServoGate();
            //robot.intake();
            //shootStat = true;
        } else {
            robot.closeServoGate();
        }

        /*
        if (Constants.SHOOT_TICKS/3 == shootTickCounter || 2*Constants.SHOOT_TICKS/3 == shootTickCounter) {
            robot.multiplyVel(0.1);
        }
        if(shootTickCounter == Constants.SHOOT_TICKS) {
            robot.closeServoGate();
            shootStat = false;
            robot.stopIntakeMotors();
            robot.resetShooter();
        }
        if (shootStat) {
            shootTickCounter++;
        }
         */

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