//Reto VideoGame
public class VideoGame {
    private String title;
    private String genre;
    private int hoursPlayed;
    private  boolean isCompleted;

    //constructor
    public VideoGame(String title,String genre){
        this.title = title;
        this.genre = genre;
        this.hoursPlayed = 0;
        boolean isCompleted = false;
    }
    // actualizará el número total de horas jugadas
    public void logHours(int hours){
        this.hoursPlayed += hours;
        System.out.println("Has jugado " +  hours + "horas a" + title + "y el número total de horas es: " + hoursPlayed);
    }
    //cambia el isCompleted de false a true
    public void markAsCompleted(){
        this.isCompleted = true;
        System.out.println("Felicidades has completado el juego");
    }
    // Se imprimen los datos del juego
    public void displayGameInfo(){
        System.out.println("------Game info------");
        System.out.println("Titulo: " + title);
        System.out.println("Genero: " + genre);
        System.out.println("Genero: " + hoursPlayed);
        if (isCompleted){
            System.out.println("Juego Completado ");
        }else{
            System.out.println("Juego no completado ");
        }
    }
    //clase principal para testear VideoGame
    public static void main(String[] args) {
        VideoGame game1 = new VideoGame("Super Mario", "Plataformas");
        VideoGame game2 = new VideoGame("The Witcher 3", "RPG");
        VideoGame game3 = new VideoGame("FIFA", "Deportes");

        game1.logHours(5);
        game2.logHours(10);
        game3.logHours(3);

        game2.markAsCompleted();

        game1.displayGameInfo();
        game2.displayGameInfo();
        game3.displayGameInfo();
    }
}
