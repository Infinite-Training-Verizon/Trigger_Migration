package Interfaces;

public class implemtingInterface implements Interfacesa {
    public String gettingAnimalInfo() {
        System.out.println("Animal Info");
        return "Animal Info";
    }

    public void animalInfo() {
        System.out.println("Animal Info");
    }

    public static void main(String[] args) {
        implemtingInterface obj = new implemtingInterface();
        obj.animalInfo();
        obj.gettingAnimalInfo();
    }
}
