public class Base {
    private String base;
    private float preu;
    private String mida;


    public Base(String base, float preu ){
        this.base = base;
        this.preu = preu;
    }
    public  void setMida(String mida){
        this.mida = mida;
        if (mida.equals("gran")){
            preu = preu + 1;
        }
        if (mida.equals("gran1")){
            this.mida = "gran";
        }
    }

    public String getBase() {
        return base;
    }

    public float getPreu() {
        return preu;
    }

    public String getMida() {
        return mida;
    }
}
