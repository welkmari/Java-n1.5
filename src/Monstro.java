public class Monstro {
    private int vida;
    private int ataque;
    private int derrotas;
    private int empates;
    private int cura;
    private int nivel;

    public Monstro(int vida, int ataque) {
        this.vida = vida;      // Usa os valores passados
        this.ataque = ataque;
        this.derrotas = 0;
        this.empates = 0;
        this.nivel = 1;
        this.cura = 0;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getCura() {
        return cura;
    }

    public void setCura(int cura) {
        this.cura = cura;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public int getEmpates() {
        return empates;
    }

    public void atacarMonstro(int golpe) {
        System.out.println("Você ataca o monstro!");
        setVida(getVida() - golpe);

        if (vida < 0) vida = 0; // evita valores negativos

        System.out.println("A vida do monstro agora é: " + getVida());
    }

    public void derrotaOponente() {
        if (getVida() <= 0) {
            System.out.println("Vitória! O oponente foi derrotado!");
            derrotas++;
        } else {
            System.out.println("O monstro ainda está de pé!");
        }
    }

    public void empateOponente(int vidaOponente) {
        if (this.vida == vidaOponente) {
            System.out.println("Empate!");
            empates++;
        } else {
            System.out.println("Sem empate desta vez!");
        }
    }
}
