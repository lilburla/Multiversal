package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Intake {
    //Ryan changes: removed shooting servo from this class
    private DcMotor intake;


    public void init(HardwareMap hwMap) {
        intake = hwMap.get(DcMotor.class, "intake_motor");
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void outtake() {
        intake.setPower(-Constants.INTAKE_POWER);
    }
    public void slowOuttake(){
        intake.setPower(-Constants.SLOW_INTAKE_POWER);
    }
    public void slowIntake(){
        intake.setPower(Constants.SLOW_INTAKE_POWER);
    }

    public void intake() {
        intake.setPower(Constants.INTAKE_POWER);
    }

    public void stopIntakePower() {
        intake.setPower(0);
    }
}
