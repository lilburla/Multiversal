package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

public class FlyShooter {
    //Ryan edits: moved shooting servo gate from intake class to this class because it made more sense
    private DcMotorEx fly1, fly2;

    private Servo gate;
    private double target = 0;
    private boolean feeding = false;
    private final ElapsedTime steadyTimer = new ElapsedTime();

    private double elapsedTicks;
    private final int MAX_TICKS = 400;

    double targetVelocity;
    double tolerance = 50;
    boolean targetVelocityReached = false;
    
    public void setPos(double angle) {
        gate.setPosition(angle);
    }



    public void init(HardwareMap hwMap) {
        gate = hwMap.get(Servo.class, "shooting_servo");
        setPos(Constants.GATE_CLOSED);
        fly1 = hwMap.get(DcMotorEx.class, "flywheel_left");
        fly2 = hwMap.get(DcMotorEx.class, "flywheel_right");
        PIDFCoefficients leftFlywheelPidCoefficients = new PIDFCoefficients(Constants.LEFT_FLYWHEEL_P, 0, 0, Constants.LEFT_FLYWHEEL_F);
        PIDFCoefficients rightFlywheelPidCoefficients = new PIDFCoefficients(Constants.RIGHT_FLYWHEEL_P, 0, 0, Constants.RIGHT_FLYWHEEL_F);

        fly1.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, leftFlywheelPidCoefficients);
        fly2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, rightFlywheelPidCoefficients);
    }
    public void runSlowSpeed() { setTarget(Constants.SLOW_FLYWHEEL_VELOCITY); }

    public void setTarget(double ticksPerSecond) {
        target = ticksPerSecond;
        fly1.setVelocity(target);
        fly2.setVelocity(-target);
    }

    public double leftVelocity() { return fly1.getVelocity(); }
    public double rightVelocity() { return -fly2.getVelocity(); }

    public boolean updateFeed(boolean wantsToShoot) {
        double left = leftVelocity();
        double right = rightVelocity();
        double worstError = Math.max(Math.abs(left - target), Math.abs(right - target));
        if (worstError > Constants.READY_TOLERANCE) steadyTimer.reset();

        if (!wantsToShoot || target <= 0) {
            feeding = false;
        } else if (feeding) {
            // speed dropped, so a ball just left: stop and recover
            if (Math.min(left, right) < target - Constants.BALL_DROP) feeding = false;
        } else if (steadyTimer.seconds() >= Constants.STEADY_SECONDS) {
            feeding = true;
        }

        if (feeding) open(); else close();
        return feeding;
    }
    //speeds up flywheel then opens only when flywheels are a certain velocity
    public void open() {
        if(!targetVelocityReached){
            targetVelocity = Constants.FLYWHEEL_VELOCITY;
        }else{
            targetVelocity = Constants.FLYWHEEL_VELOCITY + elapsedTicks/2.0;
        }
        setTarget(targetVelocity);
        if((fly1.getVelocity() >= (targetVelocity-tolerance)) || targetVelocityReached){
            targetVelocityReached = true;
            setPos(Constants.GATE_OPEN);
            if(elapsedTicks < MAX_TICKS){
                elapsedTicks += 1; //change this to slow down or speed up how fast flywheels ramp up
            }

        }

    }
    public void open(boolean onlyOpen){
        setPos(Constants.GATE_OPEN);
    }
    public void close() {
        setPos(Constants.GATE_CLOSED);
        elapsedTicks = 0;
        targetVelocityReached = false;

    }
    public double getFlywheelVelocity(){
        return (fly1.getVelocity() + fly2.getVelocity()) / 2;
    }
    public double getFlyOneVelocity(){
        return fly1.getVelocity();
    }
}
