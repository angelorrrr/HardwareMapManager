package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

///
/// Singleton responsável pelo sobreamento da instância
/// do hardwaremap repassada pelas outras classes
/// dentro da classe ativa.
///
///
/// Utilização:
/// <Code>
/// HardWareMapManager.getInstance().setHardwareMap(this)
/// </Code>
/// Esse código deve ser utilizado na primeira linha efetiva
/// do seu código, uma vez que essa instância do hardwareMap
/// será necessária para a inicialização de todos os objetos.
///
/// Caso esteja usando LinearOpMode (Exemplo em {@link HardwareManager}):
///
/// <Code>
///     public void init() {
///         HardwareMapManager.getInstance().setHardwareMap(this);
/// }
/// </Code>
///
/// Caso esteja usando OpMode (Exemplo em {@link LOP}):
///
/// <Code>
///     public void runOpMode() throws InterruptedException {
///         HardwareMapManager.getInstance().setHardwareMap(this);
///     }
/// </Code>
///
public class HardwareMapManager {
    //padrão singleton (precisa ser, para não existirem múltiplos
    //wrappers de hardwaremap)
    private static HardwareMapManager instance;

    public static synchronized HardwareMapManager getInstance(){
        if (instance == null) {
            instance = new HardwareMapManager();
        }
        return instance;
    }
    private HardwareMap hardwareMap;
    //procedimento responsável pelo sombreamento
    //do hardwaremap desta classse
    public void setHardwareMap(OpMode linearOpMode){
        hardwareMap = linearOpMode.hardwareMap;
    }
    @SuppressWarnings("unused")
    public void setHardwareMap(HardwareMap hardwareMap){
        this.hardwareMap = hardwareMap;
    }
    //procedimento responsável por retornar o valor do hardwaremap
    public HardwareMap getHardwareMap(){
        return hardwareMap;
    }
}
