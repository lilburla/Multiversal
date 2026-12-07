package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.mechanisms.Constants;

public class IntakeTest extends LinearOpMode {
    private DcMotor intake;

    @Override
    public void runOpMode() throws InterruptedException {
        intake = hardwareMap.get(DcMotor.class, "intake_motor");
        intake.setPower(-1 * Constants.INTAKE_POWER);
    }
}
