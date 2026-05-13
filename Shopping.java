public class Shopping {
    private String nome;
    private Endereco endereco;
    private Loja[] lojas;

    public Shopping(String nome, Endereco endereco, int capacidadeLojas) {
        this.nome = nome;
        this.endereco = endereco;
        this.lojas = new Loja[capacidadeLojas];
    }

    public Shopping() {}

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }
    public Loja[] getLojas() { return lojas; }

    public boolean insereLoja(Loja loja) {
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] == null) {
                lojas[i] = loja;
                return true;
            }
        }
        return false;
    }

    public boolean removeLoja(String nomeLoja) {
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] != null && lojas[i].getNome().equalsIgnoreCase(nomeLoja)) {
                lojas[i] = null;
                return true;
            }
        }
        return false;
    }

    public int quantidadeLojasPorTipo(String tipo) {
        int contador = 0;
        for (Loja loja : lojas) {
            if (loja == null) continue;
            switch (tipo.toLowerCase()) {
                case "cosmetico" -> { if (loja instanceof Cosmetico) contador++; }
                case "vestuario" -> { if (loja instanceof Vestuario) contador++; }
                case "bijuteria" -> { if (loja instanceof Bijuteria) contador++; }
                case "alimentacao" -> { if (loja instanceof Alimentacao) contador++; }
                case "informatica" -> { if (loja instanceof Informatica) contador++; }
                default -> { return -1; }
            }
        }
        return contador;
    }

    public Loja lojaSeguroMaisCaro() {
        Loja maisCara = null;
        double maiorSeguro = -1;
        for (Loja loja : lojas) {
            if (loja instanceof Informatica info) {
                if (info.getSeguroEletronicos() > maiorSeguro) {
                    maiorSeguro = info.getSeguroEletronicos();
                    maisCara = info;
                }
            }
        }
        return maisCara;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Shopping ").append(nome)
          .append("\nEndereço: ").append(endereco)
          .append("\nCapacidade de lojas: ").append(lojas.length);
        return sb.toString();
    }
}
