class Computador {
    private String processador;
    private String memoriaRam;
    private String armazenamento;
    private String placaDeVideo;
    private String sistemaOperacional;

    public Computador(String processador, String memoriaRam, String armazenamento, String placaDeVideo, String sistemaOperacional) {
        this.processador = processador;
        this.memoriaRam = memoriaRam;
        this.armazenamento = armazenamento;
        this.placaDeVideo = placaDeVideo;
        this.sistemaOperacional = sistemaOperacional;
    }

    public void exibir() {
        System.out.println("Processador: " + processador);
        System.out.println("RAM: " + memoriaRam);
        System.out.println("Armazenamento: " + armazenamento);
        System.out.println("Placa de vídeo: " + (placaDeVideo == null ? "N/A" : placaDeVideo));
        System.out.println("Sistema operacional: " + (sistemaOperacional == null ? "N/A" : sistemaOperacional));
    }
}

class ComputadorBuilder {
    private String processador;
    private String memoriaRam;
    private String armazenamento;
    private String placaDeVideo;
    private String sistemaOperacional;

    public ComputadorBuilder setProcessador(String processador) {
        this.processador = processador;
        return this;
    }

    public ComputadorBuilder setMemoriaRam(String memoriaRam) {
        this.memoriaRam = memoriaRam;
        return this;
    }

    public ComputadorBuilder setArmazenamento(String armazenamento) {
        this.armazenamento = armazenamento;
        return this;
    }

    public ComputadorBuilder setPlacaDeVideo(String placaDeVideo) {
        this.placaDeVideo = placaDeVideo;
        return this;
    }

    public ComputadorBuilder setSistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
        return this;
    }

    public Computador build() {
        return new Computador(processador, memoriaRam, armazenamento, placaDeVideo, sistemaOperacional);
    }
}

public class BuilderMain {
    public static void main(String[] args) {
        Computador computadorBasico = new ComputadorBuilder()
                .setProcessador("Intel Core i5")
                .setMemoriaRam("8GB")
                .setArmazenamento("256GB SSD")
                .build();

        Computador computadorGamer = new ComputadorBuilder()
                .setProcessador("Intel Core i9")
                .setMemoriaRam("32GB")
                .setArmazenamento("1TB SSD")
                .setPlacaDeVideo("NVIDIA RTX 4070")
                .build();

        System.out.println("=== Computador Básico ===");
        computadorBasico.exibir();

        System.out.println();

        System.out.println("=== Computador Gamer ===");
        computadorGamer.exibir();
    }
}
