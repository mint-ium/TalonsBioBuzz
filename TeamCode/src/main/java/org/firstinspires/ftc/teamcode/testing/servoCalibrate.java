package org.firstinspires.ftc.teamcode.testing;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp

public class servoCalibrate extends OpMode {

    Servo curve;

    double currentPos = 0;

    @Override
    public void init(){
        curve = hardwareMap.get(Servo.class,"curve");
        curve.setPosition(0);

    }

    @Override
    public void loop(){
        double servooo = curve.getPosition();
        telemetry.addData("CurrentPos",currentPos);
        telemetry.addData("getPos",servooo);
        curve.setPosition(currentPos);

         if(gamepad1.aWasPressed()){
             currentPos+=.1;
         }else if(gamepad1.bWasPressed()){
             currentPos+= .01;
         }else if(gamepad1.yWasPressed()) {
             currentPos -= .1;
         }else if(gamepad1.xWasPressed()) {
             currentPos -= .01;
         }

    }
}
