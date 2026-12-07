package org.firstinspires.ftc.teamcode.Tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.mechanisms.Constants;

@TeleOp
public class MotorAndIntakeTest extends OpMode {
    private DcMotorEx intake;
    private DcMotorEx fly1, fly2;

    private int flyPower = 755;

    private int intakePower = 755;


    private int flyIncrement = 100;

    private int intakeIncrement = 100;
    @Override
    public void init() {
        intake = hardwareMap.get(DcMotorEx.class, "intake_motor");

        fly1 = hardwareMap.get(DcMotorEx.class, "flywheel_left");
        fly2 = hardwareMap.get(DcMotorEx.class, "flywheel_right");
        fly1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        fly1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        fly2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        fly2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    @Override
    public void loop() {
        intake.setVelocity(intakePower);

        fly1.setVelocity(flyPower);
        fly2.setVelocity(-1 * flyPower);

        telemetry.addData("Flywheel Power:", flyPower);
        telemetry.addData("Flywheel Increment by: ", flyIncrement);
        telemetry.addData("a to increase, b to decrease, left bumper to change increment to 100, 10, or 1", "");
        telemetry.addLine();
        telemetry.addData("Intake Power:", intakePower);
        telemetry.addData("Intake Increment by: ", intakeIncrement);
        telemetry.addData("dpadRight to increase, dpadLeft to decrease, right bumper to change increment to 100, 10, or 1", "");

        if(gamepad1.aWasPressed()){
            flyPower += flyIncrement;
        }
        if(gamepad1.bWasPressed()){
            flyPower -= flyIncrement;
        }
        if(gamepad1.dpadRightWasPressed()){
            intakePower += intakeIncrement;
        }
        if(gamepad1.dpadLeftWasPressed()){
            intakePower -= intakeIncrement;
        }
        if(gamepad1.leftBumperWasPressed()){
            if(flyIncrement == 1){
                flyIncrement = 100;
            }else{
                flyIncrement /= 10;
            }
        }

        if(gamepad1.rightBumperWasPressed()){
            if(intakeIncrement == 1){
                intakeIncrement = 100;
            }else{
                intakeIncrement /= 10;
            }
        }
    }
}
