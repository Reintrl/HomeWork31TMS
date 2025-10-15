package facade;

public class HomeTheaterFacade {
    private final Amplifier amp;
    private final DvdPlayer dvd;
    private final Projector projector;
    private final TheaterLights lights;

    public HomeTheaterFacade(Amplifier amp, DvdPlayer dvd, Projector projector, TheaterLights lights) {
        this.amp = amp; this.dvd = dvd; this.projector = projector; this.lights = lights;
    }

    public void watchMovie(String movie) {
        System.out.println("== Facade: watchMovie ==");
        lights.dim(20);
        amp.on(); amp.setVolume(7);
        projector.on(); projector.wideScreenMode();
        dvd.on(); dvd.play(movie);
    }

    public void endMovie() {
        System.out.println("== Facade: endMovie ==");
        dvd.stop(); dvd.off();
        projector.off();
        amp.off();
        lights.dim(100);
    }
}
