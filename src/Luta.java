public class Luta {
    private Monstro monstro1;
    private Monstro monstro2;
    private boolean emAndamento;

    public Luta(Monstro monstro1, Monstro monstro2) {
        this.monstro1 = monstro1;
        this.monstro2 = monstro2;
        this.emAndamento = false;
    }

    public Monstro getMonstro1() {
        return monstro1;
    }

    public void setMonstro1(Monstro monstro1) {
        this.monstro1 = monstro1;
    }

    public boolean isEmAndamento() {
        return emAndamento;
    }

    public void setEmAndamento(boolean emAndamento) {
        this.emAndamento = emAndamento;
    }

    public Monstro getMonstro2() {
        return monstro2;
    }

    public void setMonstro2(Monstro monstro2) {
        this.monstro2 = monstro2;
    }

    public void iniciarLuta() {
        if (monstro1 == monstro2) {
            System.out.println("Um monstro não pode lutar contra si mesmo!");
            return;
        }

        System.out.println("===== INÍCIO DA LUTA =====");
        System.out.println("Monstro 1 -> Vida: " + monstro1.getVida() + " | Ataque: " + monstro1.getAtaque());
        System.out.println("Monstro 2 -> Vida: " + monstro2.getVida() + " | Ataque: " + monstro2.getAtaque());
        System.out.println("==========================");

        emAndamento = true;

        while (emAndamento) {

            System.out.println("\nMonstro 1 ataca!");
            monstro2.atacarMonstro(monstro1.getAtaque());

            if (monstro2.getVida() <= 0) {
                System.out.println("Monstro 1 venceu!");
                monstro1.derrotaOponente();
                emAndamento = false;
                break;
            }

            System.out.println("\nMonstro 2 ataca!");
            monstro1.atacarMonstro(monstro2.getAtaque());


            if (monstro1.getVida() <= 0) {
                System.out.println("Monstro 2 venceu!");
                monstro2.derrotaOponente();
                emAndamento = false;
                break;
            }


            if (monstro1.getVida() == monstro2.getVida()) {
                System.out.println("Empate técnico! Ambos estão igualmente feridos.");
                monstro1.empateOponente(monstro2.getVida());
                monstro2.empateOponente(monstro1.getVida());
                emAndamento = false;
            }
        }

        System.out.println("\n===== FIM DA LUTA =====");
        System.out.println("Status final:");
        System.out.println("Monstro 1 -> Vida: " + monstro1.getVida());
        System.out.println("Monstro 2 -> Vida: " + monstro2.getVida());
    }
}
