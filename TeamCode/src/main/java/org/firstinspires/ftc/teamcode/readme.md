## Acerca do Projeto

Este projeto visa fornecer um substituto efetivo para a forma convencional de
criar objetos na FTC.

Normalmente, segue-se esta estrutura:


```java
    import com.qualcomm.robotcore.hardware.DcMotor;

        Classe hardware = hardwareMap.get(Classe.class, "nomeNaDriver");
        //exemplo: criando um motor
        DcMotor motor = hardwareMap.get(DcMotor.class, "nomeDoMotorNaDriver");
```
Isso tem alguns problemas.
O mais visível é a distância da forma convencional de criação de objetos
em Java.
Normalmente, utilizamos o padrão de construtores para todos os objetos
de classes concretas.
Entretanto, as classes de hardware costumam ser abstratas, e exigem 
implementações inerentes a esse objeto do hardwareMap. Ele é uma
espécie de dicionário de implementações.
A posteriori, somos redundantes na definição do tipo do hardware.
esse problema ainda precisa ser resolvido nessa estrutura criacional.

Como solução, nos aproximamos da estrutura de builder:

```java
    import org.firstinspires.ftc.teamcode.DeviceFactory;
import org.firstinspires.ftc.teamcode.HardwareManager;
import org.firstinspires.ftc.teamcode.HardwareMapManager;

Classe hardware = new DeviceFactory<Classe>()
        .setName("nome")
        .build();
//exemplo: criando um motor
DcMotor motor = new DeviceFactory<DcMotor>()
        .setName("nome")
        .build();
```

Essa estrutura é idêntica ao padrão builder de criação.

Para utilizarmos isso, precisamos inicializar uma variável dentro 
da classe HardwareMapManager, que é a responsável pela inicialização
das variáveis nessa fábrica de dispositivos.

A utilização dessa classe é exemplificada abaixo, e segue o padrão
singleton, uma vez que não precisamos sombrear várias instâncias 
de hardwareMap:

```java
    //precisamos inicializar o hardwaremap o mais cedo possível:
    @Override
    public void runOpMode() throws InterruptedException {
        HardwareMapManager.getInstance().setHardwareMap(this);
        
    }
```

A região em que você utilizará isso depende da estrutura de classe.
Se você estiver usando OpMode, coloque na primeira linha do método init().
O importante é que essa estrutura esteja na primeira linha efetiva do seu código.
