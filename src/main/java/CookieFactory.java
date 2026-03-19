public class CookieFactory {
    public static void main(String[] args) {
        Cookie chocoreto = new Cookie("Round ","Chocolate ", 20);
        Cookie buttery = new Cookie("Spiral","Butter",100);
        System.out.println("Primera Cookie, shape: " + chocoreto.getShape());
        chocoreto.showDetails();
        buttery.setWeight(200);
        System.out.println("Weight de la cookie butterry: " + buttery.getWeight());
    }
}