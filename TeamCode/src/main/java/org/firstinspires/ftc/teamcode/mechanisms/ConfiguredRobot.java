package org.firstinspires.ftc.teamcode.mechanisms;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

import java.util.function.BooleanSupplier;

public class ConfiguredRobot {
    MechanumDrive drive = new MechanumDrive();
    Intake intake = new Intake();
    FlyShooter shooter = new FlyShooter();

    TurretTrackerV2 turretTrackerWithPinpoint = new TurretTrackerV2();

    TurretTrackerPedro pedroTurret = new TurretTrackerPedro();

   // TurretTracker tracker;

//    FlowerServos flowerServos;

    public void init(HardwareMap hwMap, boolean isRedAlliance) {
        drive.init(hwMap);
        shooter.init(hwMap);
        intake.init(hwMap);
        turretTrackerWithPinpoint.init(hwMap, isRedAlliance);
        //flowerServos.init(hwMap);
        //tracker = new TurretTracker(hwMap);
    }
    public void drive(double forward, double strafe, double rotate) {
        drive.driveFieldOriented(forward, strafe, rotate);
    }
    public void aimTurret(){
        turretTrackerWithPinpoint.aimTurret();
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
    public void runShooter() {
        shooter.run();
    }
    public boolean updateFeed(boolean wantsToShoot) { return shooter.updateFeed(wantsToShoot); }
    public double leftFlywheel() { return shooter.leftVelocity(); }
    public double rightFlywheel() { return shooter.rightVelocity(); }
    public void outtake() {
        intake.outtake();
    }

    public void intake() {
        intake.intake();
    }
    public void stopIntakeMotors(){
        intake.stopIntakePower();
    }

    public void openServoGate() {
        shooter.open();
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

    public void initPedro(HardwareMap hwMap, boolean isRedAlliance) {
        shooter.init(hwMap);
        intake.init(hwMap);
        pedroTurret.init(hwMap, isRedAlliance);
    }

    public void aimTurretPedro(Pose pose) {
        pedroTurret.aim(pose);
    }

    public void flowerIntakeMoveDown(){
        //flowerServos.flowerIntakeMoveDown();
    }

    public void flowerIntakeMoveUp(){
        //flowerServos.flowerIntakeMoveUp();
    }
}
