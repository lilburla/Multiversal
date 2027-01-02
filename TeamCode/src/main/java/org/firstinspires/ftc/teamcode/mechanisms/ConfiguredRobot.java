package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;

import java.util.function.BooleanSupplier;

public class ConfiguredRobot {
    MechanumDrive drive = new MechanumDrive();
    Intake intake = new Intake();
    FlyShooter shooter = new FlyShooter();

    TurretTrackerWithLimelight turretTracker = new TurretTrackerWithLimelight();


    // TurretTracker tracker;

//    FlowerServos flowerServos;
    public void runShooter(){
        shooter.setTarget(Constants.FLYWHEEL_VELOCITY);
    }

    public void init(HardwareMap hwMap, boolean isRedAlliance) {
        drive.init(hwMap);
        shooter.init(hwMap);
        intake.init(hwMap);
        turretTracker.init(hwMap, isRedAlliance);
        //flowerServos.init(hwMap);
        //tracker = new TurretTracker(hwMap);
    }
    public void startLimeLight(){
        turretTracker.startLimelight();
    }
    public boolean isTurretTrackerInManualMode(){
        return turretTracker.isManualMode();
    }
    public boolean getTippedStatus(){
        return turretTracker.isTipped();
    }
    public void updateTurretTrackerWithLimeLight(){
        turretTracker.updateLimelight();
    }
    public void toggleTurretTrackerManualMode(){
        turretTracker.toggleManualMode();
    }
    public void flippedTippedStatus(){
        turretTracker.undoTipError();
    }
    public void turretTrackerManualMode(double power){
        turretTracker.manualMode(power);
    }



    public void drive(double forward, double strafe, double rotate) {
        drive.driveFieldOriented(forward, strafe, rotate);
    }

    public void driveAuton(double forward, double strafe, double rotate) {
        drive.drive(forward, strafe, rotate);
    }

    public void turnToAngle(double targetAngleDegrees, double power, BooleanSupplier opModeActive) {
        drive.turnToAngle(targetAngleDegrees, power, opModeActive);
    }

    public void resetHeading() {
        drive.resetHeading();
    }
    public boolean updateFeed(boolean wantsToShoot) { return shooter.updateFeed(wantsToShoot); }
    public double leftFlywheel() { return shooter.leftVelocity(); }
    public double rightFlywheel() { return shooter.rightVelocity(); }
    public void outtake() {
        intake.outtake();
    }
    public void slowOuttake(){
        intake.slowOuttake();
    }

    public void intake() {
        intake.intake();
    }

    public void slowIntake(){
        intake.slowIntake();
    }
    public double getFlyOneVelocity(){
        return shooter.getFlyOneVelocity();
    }
    public void stopIntakeMotors(){
        intake.stopIntakePower();
    }

    public void speedUpFlywheelsAndOpenServoGate() {
        shooter.open();
    }
    public void onlyOpenServoGate(){
        shooter.open(true);
    }
    public void runFlywheelSlowSpeed(){
        shooter.runSlowSpeed();
    }

    public void closeServoGate() {
        shooter.close();
    }

    public void trackRed() {
        //tracker.track("red");
    }

    public void trackBlue() {
        //tracker.track("blue");
    }




    public void flowerIntakeMoveDown(){
        //flowerServos.flowerIntakeMoveDown();
    }

    public void flowerIntakeMoveUp(){
        //flowerServos.flowerIntakeMoveUp();
    }
}
