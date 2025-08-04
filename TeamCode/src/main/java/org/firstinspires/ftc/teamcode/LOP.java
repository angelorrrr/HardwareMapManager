package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

///
/// Teste da estrutura criacional com o padrao linear
///
@Disabled
@TeleOp(name = "OpMode")
public class LOP extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        HardwareMapManager.getInstance().setHardwareMap(this);
        ArmSubsystem armSubsystem = new ArmSubsystem("servo");
        armSubsystem.setArm(0.5);
        waitForStart();
    }
}