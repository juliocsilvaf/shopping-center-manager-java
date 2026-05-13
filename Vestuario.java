class Vestuario extends Loja {
    private boolean produtosImportados;

    public Vestuario(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataFundacao, int qtdMaxProdutos, boolean produtosImportados) {
        super(nome, quantidadeFuncionarios, salarioBaseFuncionario, endereco, dataFundacao, qtdMaxProdutos);
        this.produtosImportados = produtosImportados;
    }

    public boolean isProdutosImportados() { return produtosImportados; }
    public void setProdutosImportados(boolean produtosImportados) { this.produtosImportados = produtosImportados; }

    @Override
    public String toString() {
        return super.toString() + ", produtosImportados=" + (produtosImportados ? "Sim" : "Não");
    }
}