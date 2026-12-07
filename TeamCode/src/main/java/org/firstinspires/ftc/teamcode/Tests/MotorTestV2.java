package org.firstinspires.ftc.teamcode.Tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp
public class MotorTestV2 extends OpMode {
    private DcMotorEx fly1, fly2;
    private int flyPower = 155;
    private int increment = 100;

    @Override
    public void init() {
        fly1 = hardwareMap.get(DcMotorEx.class, "flywheel_left");
        fly2 = hardwareMap.get(DcMotorEx.class, "flywheel_right");
        fly1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        fly1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        fly2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        fly2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }



    public void loop(){
        fly1.setVelocity(flyPower);
        fly2.setVelocity(-1 * flyPower);

        telemetry.addData("Motor Power:", flyPower);
        telemetry.addData("Increment by: ", increment);
        telemetry.addData("a to increase, b to decrease, left bumper to change increment to 100, 10, or 1", "");

        if(gamepad1.aWasPressed()){
            flyPower += increment;
        }
        if(gamepad1.bWasPressed()){
            flyPower -= increment;
        }
        if(gamepad1.leftBumperWasPressed()){
            if(increment == 1){
                increment = 100;
            }else{
                increment /= 10;
            }
        }
    }

}
