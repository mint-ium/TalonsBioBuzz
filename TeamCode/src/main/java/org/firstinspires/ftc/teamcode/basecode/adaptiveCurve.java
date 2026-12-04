package org.firstinspires.ftc.teamcode.basecode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class adaptiveCurve {

    Servo curve;
    public void init(HardwareMap hardwareMap){
        curve = hardwareMap.get(Servo.class,"curve");
        curve.setPosition(0.0); //SHOULD AUTO START IN NECTAR POSITION
    }
    public void changeMode(boolean mode){
        if(mode == true){
            curve.setPosition(0.4); //NEED TO DEFINE POLLEN
        }else{
            curve.setPosition(0.6); //NEED TO DEFINE NECTAR
        }
    }
}
