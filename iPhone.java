public class iPhone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {

    // Implementação de ReprodutorMusical
    @Override
    public void tocar() {
        System.out.println(" Tocando música no iPhone...");
    }

    @Override
    public void pausar() {
        System.out.println(" Música pausada.");
    }

    @Override
    public void selecionarMusica(String musica) {
        System.out.println("️ Música selecionada: " + musica);
    }

    // Implementação de AparelhoTelefonico
    @Override
    public void ligar(String numero) {
        System.out.println(" Ligando para " + numero + "...");
    }

    @Override
    public void atender() {
        System.out.println(" Atendendo chamada...");
    }

    @Override
    public void iniciarCorreioVoz() {
        System.out.println(" Correio de voz iniciado.");
    }

    // Implementação de NavegadorInternet
    @Override
    public void exibirPagina(String url) {
        System.out.println(" Exibindo página: " + url);
    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("➕ Nova aba adicionada.");
    }

    @Override
    public void atualizarPagina() {
        System.out.println(" Página atualizada.");
    }

    // Metodo main para teste
    public static void main(String[] args) {
        iPhone meuIphone = new iPhone();

        // Testando reprodutor musical
        meuIphone.selecionarMusica("Imagine - John Lennon");
        meuIphone.tocar();
        meuIphone.pausar();

        // Testando telefone
        meuIphone.ligar("11987654321");
        meuIphone.atender();
        meuIphone.iniciarCorreioVoz();

        // Testando navegador
        meuIphone.exibirPagina("https://www.apple.com");
        meuIphone.adicionarNovaAba();
        meuIphone.atualizarPagina();
    }
}
