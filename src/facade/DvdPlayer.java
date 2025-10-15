package facade;

public class DvdPlayer {
    public void on() { System.out.println("DVD: ON"); }
    public void play(String movie) { System.out.println("DVD: playing '" + movie + "'"); }
    public void stop() { System.out.println("DVD: stop"); }
    public void off() { System.out.println("DVD: OFF"); }
}
