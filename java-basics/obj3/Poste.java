package obj3;

// PROGRAMME PRINCIPAL (A NE PAS MODIFIER)
class Poste {
    public static void  main(String args[]) {
        //Cr'eation d'une boite-aux-lettres
        // 30  est la capacit'e maximale de la
        // boite aux lettres
        // (pas necessaire si vous dêcidez d'utiliser
        // un ArrayList).
        Boite boite = new Boite(30);

        //Creation de divers courriers/colis..
        Lettre lettre1 = new Lettre(200, true, "Chemin des Acacias 28, 1009 Pully", "A3");
        Lettre lettre2 = new Lettre(800, false, "", "A4"); // invalide

        Publicite pub1 = new Publicite(1500, true, "Les Moilles  13A, 1913 Saillon");
        Publicite pub2 = new Publicite(3000, false, ""); // invalide

        Colis colis1 = new Colis(5000, true, "Grand rue 18, 1950 Sion", 30);
        Colis colis2 = new Colis(3000, true, "Chemin des fleurs 48, 2800 Delemont", 70); //Colis invalide !

        boite.ajouterCourrier(lettre1);
        boite.ajouterCourrier(lettre2);
        boite.ajouterCourrier(pub1);
        boite.ajouterCourrier(pub2);
        boite.ajouterCourrier(colis1);
        boite.ajouterCourrier(colis2);


        System.out.println("Le montant total d'affranchissement est de " +
                boite.affranchir());
        boite.afficher();

        System.out.println("La boite contient " + boite.courriersInvalides()
                + " courriers invalides");
    }
}

class Boite{
    private int capacity;
    private Contenu[] list;
    private int counter, invalides;

    public Boite(int capacity){
        this.capacity = capacity;
        this.list = new Contenu[capacity];
    }

    public void ajouterCourrier(Contenu cont){
        if(counter >= capacity) return;
        list[counter] = cont;
        counter ++;
    }

    public int courriersInvalides(){
      return invalides;
    }

    public void afficher(){
        for(int i = 0; i < counter; i++){
            System.out.println(list[i].getClass().getSimpleName());
            if(!list[i].getValid()) System.out.println("   (INVALIDE)");
            list[i].print();
        }
    }

    public double affranchir(){
        for(int i = 0; i < counter; i++){
            if(list[i].getAdresse().isEmpty()) {
                list[i].setValid(false);
                invalides++;
                continue;
            }

            if(list[i] instanceof Colis && ((Colis) list[i]).getVolume() >= 50) {
                list[i].setValid(false);
                invalides++;
                continue;
            }

            if(list[i] instanceof Lettre) {
                double base = (((Lettre) list[i]).getFormat().equals("A4"))?
                                2.50 : 3.50;
                list[i].setPrix(base + list[i].getPoids()/1000.0);
            }else if(list[i] instanceof Publicite) {
                list[i].setPrix(5.0*list[i].getPoids()/1000.0);
            }else if(list[i] instanceof Colis) {
                list[i].setPrix(0.25*((Colis) list[i]).getVolume()
                        + list[i].getPoids()/1000.0);
            }

            if(list[i].getMode()) list[i].setPrix(list[i].getPrix()*2.0);
        }

        double total = 0.0;
        for(int i = 0; i < counter; i++){
            if(list[i].getValid()) total += list[i].getPrix();
        }

        return total;
    }
}

class Contenu{
    private int poids;
    private boolean mode;
    private String adresse;
    private boolean valid = true;
    private double prix = 0.0;

    public Contenu(int poids, boolean mode, String adresse){
        this.poids = poids;
        this.mode = mode;
        this.adresse = adresse;
    }

    public void print(){
        System.out.println("        Poids: " + this.poids);
        System.out.println("        Express: " + ((this.mode)? "YES":"NO"));
        System.out.println("        Destination: " + this.adresse);
        System.out.println("        Prix: " + this.prix);
    }

    public String getAdresse(){
        return adresse;
    }

    public boolean getMode(){
        return mode;
    }

    public int getPoids(){
        return poids;
    }

    public double getPrix(){
        return prix;
    }

    public void setPrix(double val){
        prix = val;
    }

    public boolean getValid(){
        return valid;
    }

    public void setValid(boolean val){
        valid = val;
    }
}

class Publicite extends Contenu{
    public Publicite(int poids, boolean mode, String adresse){
        super(poids, mode, adresse);
    }
}

class Lettre extends Contenu{
    private String format;

    public Lettre(int poids, boolean mode, String adresse, String format){
        super(poids, mode, adresse);
        this.format = format;
    }

    public void print(){
        super.print();
        System.out.println("        Format: " + this.format);
    }

    public String getFormat(){
        return format;
    }
}

class Colis extends Contenu{
    private int volume;

    public Colis(int poids, boolean mode, String adresse, int volume){
        super(poids, mode, adresse);
        this.volume = volume;
    }

    public void print(){
        super.print();
        System.out.println("        Volume: " + this.volume);
    }

    public int getVolume(){
        return volume;
    }
}
