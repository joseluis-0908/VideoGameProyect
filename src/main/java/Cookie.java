import java.sql.SQLOutput;

public class Cookie {
    //Definir las propiedades
    private String shape;
    private String flavor;
    private int weight;
    private String company;

    //Añadimos el constructor
    public Cookie(String shape,String flavor,int weight){
        this.shape = shape;
        this.flavor = flavor;
        this.weight = weight;
        this.company = "Mashall-Cookies";
    }
    // Metodo para ver todos los detalles
    public void showDetails(){
        System.out.println("shape = " + shape);
        System.out.println("flavor = " + flavor);
        System.out.println("weight = " + weight);
        System.out.println("company = " + company);
    }

    public String getShape() {
        return shape;
    }

    public void setShape(String shape) {
        this.shape = shape;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int newWeight) {
        if (newWeight <2){
            System.out.println("El valor aproximado debe ser minimo 2 ");
        }else{
            this.weight = newWeight;
        }
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void changeFlavor(String newFlavor){
        this.flavor = newFlavor;

    }
}
