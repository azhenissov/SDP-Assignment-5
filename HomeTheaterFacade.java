// Facade Class
public class HomeTheaterFacade {
    private final Lights lights;
    private final Blinds blinds;
    private final Television tv;
    private final SoundSystem soundSystem;

    public HomeTheaterFacade(Lights lights, Blinds blinds, Television tv, SoundSystem soundSystem) {
        this.lights = lights;
        this.blinds = blinds;
        this.tv = tv;
        this.soundSystem = soundSystem;
    }

    public void StartMovieMode() {
        System.out.println("\n--- Starting Movie Mode ---");
        lights.dim(20);
        blinds.lower();
        tv.on();
        tv.setInput("HDMI");
        soundSystem.on();
        soundSystem.setVolume(15);
        System.out.println("Movie mode is ready! 🍿");
    }

    public void endMovieMode() {
        System.out.println("\n--- Ending Movie Mode ---");
        lights.on();
        blinds.raise();
        tv.off();
        soundSystem.off();
        System.out.println("Returned to normal mode.");
    }
}
