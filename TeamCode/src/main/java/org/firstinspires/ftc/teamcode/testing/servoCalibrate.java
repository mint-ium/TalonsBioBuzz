package org.firstinspires.ftc.teamcode.testing;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp

public class servoCalibrate extends OpMode {

    Servo servo;

    double currentPos = 0;

    @Override
    public void init(){
        servo = hardwareMap.get(Servo.class,"servo");
        servo.setPosition(0);

    }

    @Override
    public void loop(){
        telemetry.addData("CurrentPos",currentPos);

         servo.setPosition(currentPos);
        if(gamepad1.rightBumperWasPressed()){
            currentPos +=.2;
        }else if(gamepad1.leftBumperWasPressed()){
            currentPos -=.2;
        }else if(gamepad1.dpad_down){
            currentPos=0;
        } else if (gamepad1.dpadUpWasPressed()) {
            currentPos+=.001;
        }

    }
}
