
import java.util.ArrayList;
import java.util.List;

class TV {
    void on() {
        System.out.println("Телевизор қосылды.");
    }
    void off() {
        System.out.println("Телевизор өшірілді.");
    }
    void setChannel(int channel) {
        System.out.println("Канал ауыстырылды: " + channel);
    }
}

class AudioSystem {
    void on() {
        System.out.println("Аудиожүйе қосылды.");
    }
    void off() {
        System.out.println("Аудиожүйе өшірілді.");
    }
    void setVolume(int level) {
        System.out.println("Дыбыс деңгейі: " + level);
    }
}

class DVDPlayer {
    void on() {
        System.out.println("DVD-плеер қосылды.");
    }
    void off() {
        System.out.println("DVD-плеер өшірілді.");
    }
    void play() {
        System.out.println("Фильм ойнатылуда...");
    }
    void stop() {
        System.out.println("Фильм тоқтатылды.");
    }
}

class GameConsole {
    void on() {
        System.out.println("Ойын консолі қосылды.");
    }
    void startGame(String game) {
        System.out.println("Ойын басталды: " + game);
    }
    void off() {
        System.out.println("Ойын консолі өшірілді.");
    }
}

class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audio;
    private DVDPlayer dvd;
    private GameConsole console;

    public HomeTheaterFacade(TV tv, AudioSystem audio, DVDPlayer dvd, GameConsole console) {
        this.tv = tv;
        this.audio = audio;
        this.dvd = dvd;
        this.console = console;
    }

    void watchMovie() {
        System.out.println("\n Фильм көру режимі:");
        tv.on();
        audio.on();
        audio.setVolume(7);
        dvd.on();
        dvd.play();
    }

    void stopMovie() {
        System.out.println("\n Фильм тоқтатылды:");
        dvd.stop();
        dvd.off();
        audio.off();
        tv.off();
    }

    void playGame(String gameName) {
        System.out.println("\n Ойын ойнау режимі:");
        tv.on();
        audio.on();
        audio.setVolume(8);
        console.on();
        console.startGame(gameName);
    }

    void listenMusic() {
        System.out.println("\n Музыка тыңдау режимі:");
        tv.on();
        audio.on();
        audio.setVolume(5);
        System.out.println("Аудио режимі 'Music Input' орнатылды.");
    }

    void turnOffAll() {
        System.out.println("\n Барлық құрылғылар өшірілді:");
        tv.off();
        audio.off();
        dvd.off();
        console.off();
    }
}

abstract class FileSystemComponent {
    String name;
    public FileSystemComponent(String name) {
        this.name = name;
    }
    public abstract void display(String indent);
    public abstract int getSize();
}

class FileComponent extends FileSystemComponent {
    private int size;
    public FileComponent(String name, int size) {
        super(name);
        this.size = size;
    }
    @Override
    public void display(String indent) {
        System.out.println(indent + "- Файл: " + name + " (" + size + " KB)");
    }
    @Override
    public int getSize() {
        return size;
    }
}

class Directory extends FileSystemComponent {
    private List<FileSystemComponent> children = new ArrayList<>();

    public Directory(String name) {
        super(name);
    }

    public void add(FileSystemComponent component) {
        if (!children.contains(component)) {
            children.add(component);
        }
    }

    public void remove(FileSystemComponent component) {
        children.remove(component);
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + " Қалта: " + name);
        for (FileSystemComponent c : children) {
            c.display(indent + "   ");
        }
    }

    @Override
    public int getSize() {
        int total = 0;
        for (FileSystemComponent c : children) {
            total += c.getSize();
        }
        return total;
    }
}


 class CombinedPatternsApp {
    public static void main(String[] args) {

        TV tv = new TV();
        AudioSystem audio = new AudioSystem();
        DVDPlayer dvd = new DVDPlayer();
        GameConsole console = new GameConsole();

        HomeTheaterFacade home = new HomeTheaterFacade(tv, audio, dvd, console);

        home.watchMovie();
        home.stopMovie();
        home.playGame("FIFA 25");
        home.listenMusic();
        home.turnOffAll();

        System.out.println("\n===============================");
        System.out.println(" ФАЙЛ ЖҮЙЕСІ (Composite Pattern)");
        System.out.println("===============================");

        Directory root = new Directory("Root");
        Directory docs = new Directory("Documents");
        Directory games = new Directory("Games");

        FileComponent file1 = new FileComponent("resume.docx", 120);
        FileComponent file2 = new FileComponent("report.pdf", 340);
        FileComponent game1 = new FileComponent("FIFA25.exe", 2048);
        FileComponent game2 = new FileComponent("Minecraft.exe", 1024);

        docs.add(file1);
        docs.add(file2);
        games.add(game1);
        games.add(game2);

        root.add(docs);
        root.add(games);

        root.display("");
        System.out.println("\nЖалпы өлшемі: " + root.getSize() + " KB");
    }
}
