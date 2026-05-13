class Alimentacao extends Loja {
    private Data dataAlvara;

    public Alimentacao(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataFundacao, int qtdMaxProdutos, Data dataAlvara) {
        super(nome, quantidadeFuncionarios, salarioBaseFuncionario, endereco, dataFundacao, qtdMaxProdutos);
        this.dataAlvara = dataAlvara;
    }

    public Data getDataAlvara() { return dataAlvara; }
    public void setDataAlvara(Data dataAlvara) { this.dataAlvara = dataAlvara; }

    @Override
    public String toString() {
        return super.toString() + ", dataAlvara=" + dataAlvara;
    }
}