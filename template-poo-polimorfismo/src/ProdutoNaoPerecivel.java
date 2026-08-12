public class ProdutoNaoPerecivel extends Produto {
    

    public double valorVenda;

    public ProdutoNaoPerecivel(String descricao, double precoCusto, double margemLucro) {
        super(descricao, precoCusto, margemLucro);   
    }

    @Override
    public String toString() {
        return String.format("%s: R$ %,.2f", descricao, valorDeVenda());
    }

}
