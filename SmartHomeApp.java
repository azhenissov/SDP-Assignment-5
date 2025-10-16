public class SmartHomeApp {
    public static void main(String[] args) {
        Lights lights = new Lights();
        Blinds blinds = new Blinds();
        Television tv = new Television();
        SoundSystem soundSystem = new SoundSystem();

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(lights, blinds, tv, soundSystem);

        homeTheater.StartMovieMode();
        System.out.println("--------------");
        System.out.println("2 Hours Later");
        homeTheater.endMovieMode();
    }
}
