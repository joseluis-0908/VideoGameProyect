public enum GameLevel {
    EASY(1,"Principiante",300),
    MEDIUM(2,"Intermedio",200),
    HARD(3,"Pro",100);

    private final int levelNumber;
    private final String levelName;
    private final int health;

    GameLevel(int levelNumber, String levelName, int health){
        this.levelNumber = levelNumber;
        this.levelName = levelName;
        this.health = health;
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public String getLevelName() {
        return levelName;
    }

    public int getHealth() {
        return health;
    }
    public String getFullDescription(){
        return "El nivel seleccionado es: " + levelName + "\n" +
                "vida inicial: " + health + "\n" +
                "Nivel inicial: " + levelNumber;
    }
}
