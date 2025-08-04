package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Servo;
///
/// Subsistema para fins didáticos
public class ArmSubsystem {
    private final Servo servo;
    public ArmSubsystem(String name){
        servo = new DeviceFactory<Servo>()
                .setName(name)
                .build();
      /*servo = new DeviceFactory<Servo>(name)
                .build();*/
    }
    public void setArm(double value){
        this.servo.setPosition(value);
    }
}


