package facade;

public class Main {
    public static void main(String[] args) {
        var facade = new HomeTheaterFacade(new Amplifier(), new DvdPlayer(), new Projector(), new TheaterLights());
        facade.watchMovie("The Matrix");
        facade.endMovie();
    }
}
