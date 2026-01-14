public class PushButton {
    private Radio radio;
    private int idButton;
    public PushButton(Radio radio, int idButton) {
        this.radio = radio;
        this.idButton = idButton;
    }
    public Radio GetRadio() {
        return this.radio;
    }
    public int GetIdButton() {
        return this.idButton;
    }
    public void SetIdButton(int idButton) {
        this.idButton = idButton;
    }
    
    @Override
    public String toString() {
        if (radio != null) {
            return "Botón numero: " + this.idButton + " Radio: " + this.radio.toString();
        } else {
            return "Botón numero: " + this.idButton + " Radio: vacío";
        }
    }
}