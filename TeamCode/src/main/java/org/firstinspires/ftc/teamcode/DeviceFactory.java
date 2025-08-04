package org.firstinspires.ftc.teamcode;

/// <P>
/// Classe substitutiva do objeto hardwaremap,
/// próxima do padrão builder.
/// </P>
///
/// Utilização:
///
/// <Code>
/// Classe variavel = new DeviceFactory<\Classe>().setName(nome).build();
/// </Code>
///
/// ou
///
/// <Code>
/// Classe variavel = new DeviceFactory<\Classe>(nome).build();
/// </Code>
public class DeviceFactory<T> {
    //Nome do dispositivo na driverstation
    private String name;
    //Sobrecargas de construtor
    //1: nome padrão
    public DeviceFactory(){
        this.name = "";
    }
    //2: nome pre-definido
    public DeviceFactory(String name){
        this.name = name;
    }
    //processo intermediário (em caso de utilizar 1)
    public DeviceFactory<T> setName(String name){
        this.name = name;
        return this;
    }
    //construção do objeto (verifique o tipo da variável dentro dos diamantes)
    @SuppressWarnings("unchecked")
    public T build(){
        return (T)HardwareMapManager.getInstance().getHardwareMap().get(name);
    }
}