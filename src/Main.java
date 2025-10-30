public class Main {
    public static void main(String[] args) {
        Monstro monstro1 = new Monstro(100, 20);
        Monstro monstro2 = new Monstro(120, 15);

        System.out.println("=== INÍCIO DA BATALHA ===");
        System.out.println("Monstro 1 -> Vida: " + monstro1.getVida() + ", Ataque: " + monstro1.getAtaque());
        System.out.println("Monstro 2 -> Vida: " + monstro2.getVida() + ", Ataque: " + monstro2.getAtaque());
        System.out.println("==========================\n");

        System.out.println("--- Turno 1 ---");
        System.out.println("Monstro 1 ataca!");
        monstro2.atacarMonstro(monstro1.getAtaque()); // M1 ataca M2
        System.out.println("Monstro 2 ataca!");
        monstro1.atacarMonstro(monstro2.getAtaque()); // M2 ataca M1


        System.out.println("\n--- Turno 2 ---");
        System.out.println("Monstro 1 ataca!");
        monstro2.atacarMonstro(monstro1.getAtaque());
        System.out.println("Monstro 2 ataca!");
        monstro1.atacarMonstro(monstro2.getAtaque());


        System.out.println("\n=== RESULTADO FINAL ===");
        monstro1.derrotaOponente();
        monstro2.derrotaOponente();

        monstro1.empateOponente(monstro2.getVida());
        monstro2.empateOponente(monstro1.getVida());

        System.out.println("\nMonstro 1 -> Vida final: " + monstro1.getVida());
        System.out.println("Monstro 2 -> Vida final: " + monstro2.getVida());
        System.out.println("==========================");
    }
}

