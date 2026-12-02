public class Decor {    
    private final String Spritepath;
    private int q = 0;
    private int r = 0;
    private int s = 0;
    private Hex Hexassocie;
    
    public Decor(String p_Spritepath, World p_world) {
        this.Spritepath = p_Spritepath;
        do {
            // Sans le + 1 pour éviter IndexOutOfBoundsException 
            int random = (int) (Math.random() * p_world.getListHex().size());
            this.Hexassocie = p_world.getListHex().get(random);
        } while (Hexassocie.getR() <= -8 || Hexassocie.getR() >= 8 || p_world.hasDecorAt(Hexassocie));
        // On synchronise q, r, s avec l'hexagone choisi
        this.q = Hexassocie.getQ();
        this.r = Hexassocie.getR();
        this.s = Hexassocie.getS();
        p_world.AddDecor(this);
    }
    public int getQ() {
        return q;
    }
    public int getR() {
        return r;
    }
    public int getS() {
        return s;
    }
    public Hex getHexassocie() {
        return Hexassocie;
    }
    public String getSpritepath() {
        return Spritepath;
    }
}
