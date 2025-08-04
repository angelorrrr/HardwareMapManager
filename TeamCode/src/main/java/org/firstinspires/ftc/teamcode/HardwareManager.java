package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
///
///Teste da estrutura criacional com o padrão de opmode
///

@Disabled
@TeleOp(name = "teste")
public class HardwareManager extends OpMode{
    ArmSubsystem armSubsystem;
    @Override
    public void init() {
        HardwareMapManager.getInstance().setHardwareMap(this);
        armSubsystem = new ArmSubsystem("servo");
        armSubsystem.setArm(0.5);
    }

    @Override
    public void loop() {
        if(gamepad1.a){
            armSubsystem.setArm(0.0);
        }else
        if(gamepad1.b){
            armSubsystem.setArm(1.0);
        }
    }
}
