package obj3;

public class Figures {
    public static void main(String[] args){
        RectangleColore r = new RectangleColore(12.3,43.2, 1.2, 3.4, 4);
        r.affiche();

        Cercle c = new Cercle (2.3, 4.5, 12.2);
        c.affiche();
        System.out.println(c.estInterieur(2,3));
    }
}

class Rectangle extends Figure{
    private double largeur;
    private double longueur;
    public Rectangle(double largeur, double longueur, double x, double y) {
        super(x, y);
        this.largeur = largeur;
        this.longueur = longueur;
    }
    public double surface() {
        return largeur * longueur;
    }
    public double getLongueur() {
        return longueur;
    }
    public double getLargeur() {
        return largeur;
    }
    public void setLargeur(double l) {
        largeur = l;
    }
    public void setLongueur(double l) {
        longueur = l;
    }

    public void affiche(){
        super.affiche();
        System.out.println("Larg: " + largeur);
        System.out.println("Longueur: " + longueur);
    }
}

class Cercle extends Figure{
    // abscisse du centre
    private double x;
    // ordonnée du centre
    private double y;
    private double rayon;
    public Cercle(double x, double y, double r) {
        super(x, y);
        rayon = r;
    }
    public void affiche() {
        //System.out.println("centre = (" + x + ", " + y + ")");
        super.affiche();
        System.out.println("Rayon: " + rayon);
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public void setCentre(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double surface() {
        return Math.PI * rayon * rayon;
    }
    public boolean estInterieur(double x, double y) {
        return (((x - super.getX()) * (x - super.getX()) + (y - super.getY()) * (y - super.getY()))
                <= rayon * rayon);
    }
    public double getRayon() {
        return rayon;
    }
    public void setRayon(double r) {
        if (r < 0.0) r = 0.0;
        rayon = r;
    }
}

class RectangleColore extends Rectangle{
    private int couleur;
    public RectangleColore(double largeur, double longueur, double x, double y, int couleur) {
        super(largeur, longueur, x, y);
        this.couleur = couleur;
    }

    public void affiche(){
        super.affiche();
        System.out.println("couleur: " + couleur);
    }
}

class Figure{
    private double x, y;

    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }

    public Figure(double x, double y){
        this.x = x;
        this.y = y;
    }

    public void affiche(){
        System.out.println("Centre (x: " + x + " y: " + y + ")");
    }
}


