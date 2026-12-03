package org.firstinspires.ftc.teamcode.basecode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class mecanumDrive {
    DcMotorEx frontL, frontR, backL, backR;

    public void init(HardwareMap hardwareMap){
        frontL = hardwareMap.get(DcMotorEx.class,"frontL");
        frontL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        frontR = hardwareMap.get(DcMotorEx.class,"frontR");
        frontR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        backL = hardwareMap.get(DcMotorEx.class,"backL");
        backL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        backR = hardwareMap.get(DcMotorEx.class,"backR");
        backR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        frontL.setDirection(DcMotor.Direction.REVERSE);
        backL.setDirection(DcMotor.Direction.REVERSE);
    }

    public void drive(double forward, double strafe, double rotate){
        //double denominator = Math.max(Math.abs(forward) + Math.abs(strafe) + Math.abs(rotate), 1);
        double denominator = 1;

        double fl = ((forward + strafe + rotate) / denominator);
        double fr = ((forward - strafe - rotate) / denominator);
        double bl = ((forward - strafe + rotate) / denominator);
        double br = ((forward + strafe - rotate) / denominator);

        frontL.setPower(fl);
        frontR.setPower(fr);
        backL.setPower(bl);
        backR.setPower(br);
    }
}
