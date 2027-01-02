package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.ConfiguredRobot;
import org.firstinspires.ftc.teamcode.mechanisms.Constants;

@TeleOp
public class RedTeleOpWithLimelightTurretTracking extends OpMode {
    ConfiguredRobot robot = new ConfiguredRobot();
    double forward, strafe, rotate;
    private int velocityToAddToFlywheel = 100;
    //private boolean firstDone = false;
    //private boolean shootStat = false;
    //private int shootTickCounter = 0;

    @Override
    public void init() {
        robot.init(hardwareMap, true);
        telemetry.addLine("Init Complete");
        robot.closeServoGate();

    }
    @Override
    public void start(){
        robot.startLimeLight();
    }

    @Override
    public void loop() {
        if(gamepad2.aWasPressed()){
            robot.toggleTurretTrackerManualMode();
        }
        if(gamepad2.bWasPressed()){
            robot.flippedTippedStatus();
        }
        if(robot.isTurretTrackerInManualMode()){
            if(gamepad2.left_stick_x != 0){
                robot.turretTrackerManualMode(gamepad2.left_stick_x);
            }else if (gamepad2.right_stick_x != 0){
                robot.turretTrackerManualMode(gamepad2.right_stick_x * 0.2);

            }else{
                robot.turretTrackerManualMode(0);
            }
        }else{
            robot.updateTurretTrackerWithLimeLight();
        }
        telemetry.addLine("gamepad2 a to toggle turret tracker manual mode, gamepad2 b to flip the hive tipped status (in case an error occurs)");
        telemetry.addLine("gamepad2 left stick x in manual mode moves turret tracker in fast mode, while gamepad2 right stick x in manual mode moves turret tracker in slow mode.");
        telemetry.addData("Tipped status (false = the side that is up at beginning of game is the current side that is tipped up, true = the hive that is usually up at beginning of game is tipped down: ", robot.getTippedStatus());
        telemetry.addData("Manual mode?", robot.isTurretTrackerInManualMode());


        //if (!firstDone) {
        //robot.runShooter();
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

        if (gamepad1.right_trigger >= Constants.TRIGGER_THRESHOLD /*&& !shootStat*/) {
            robot.speedUpFlywheelsAndOpenServoGate();
            robot.slowIntake();

            //robot.intake();
            // shootStat = true;
        } else {
            robot.closeServoGate();
            robot.runFlywheelSlowSpeed();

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
        }else if (!(gamepad1.right_trigger >= Constants.TRIGGER_THRESHOLD)){
            robot.stopIntakeMotors();
        }

        if (gamepad1.dpad_left) {
            robot.resetHeading();
        }

        //Testing
        /*
        if (gamepad2.leftBumperWasPressed()){
            Constants.FLYWHEEL_VELOCITY = 155;
        }else if(gamepad2.rightBumperWasPressed()){
            Constants.FLYWHEEL_VELOCITY = 205;
        }
        telemetry.addData("Flywheel Velocity: ", Constants.FLYWHEEL_VELOCITY);

         */
    }
}

