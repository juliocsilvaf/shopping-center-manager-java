public class Produto {
    private String nome;
    private double preco;
    private Data dataValidade;

    public Produto(String nome, double preco, Data dataValidade) {
        this.nome = nome;
        this.preco = preco;
        this.dataValidade = dataValidade;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }
    public Data getDataValidade() { return dataValidade; }
    public void setDataValidade(Data dataValidade) { this.dataValidade = dataValidade; }

    public boolean estaVencido(Data dataRef) {
        if (this.dataValidade.getAno() < dataRef.getAno()) return true;
        if (this.dataValidade.getAno() > dataRef.getAno()) return false;
        if (this.dataValidade.getMes() < dataRef.getMes()) return true;
        if (this.dataValidade.getMes() > dataRef.getMes()) return false;
        return this.dataValidade.getDia() < dataRef.getDia();
    }

    @Override
    public String toString() {
        return "Produto[nome='" + nome + "', preco=" + preco + ", dataValidade=" + dataValidade + "]";
    }
}