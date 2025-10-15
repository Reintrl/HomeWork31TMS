package facade;

public class Amplifier {
    public void on() { System.out.println("Amp: ON"); }
    public void setVolume(int v) { System.out.println("Amp: volume " + v); }
    public void off() { System.out.println("Amp: OFF"); }
}
