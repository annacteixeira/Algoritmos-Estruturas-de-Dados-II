import java.time.LocalDate;

public class ProdutoPerecivel extends Produto {

    private LocalDate validade;

    private static final double DESCONTO = 0.25;
    private static final Integer PRAZO_DESCONTO = 7;

    public ProdutoPerecivel(String descricao, double precoCusto, double margemLucro, LocalDate validade) {

        super(descricao, precoCusto, margemLucro);

        if (validade == null) {
            throw new IllegalArgumentException("data de validade não pode estar vazia");
        }

        if (validade.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("data de validade não pode ser menor que a data de hoje");
        }

        this.validade = validade;
    }

    public ProdutoPerecivel(String descricao, double precoCusto) {
        super(descricao, precoCusto);
    }

    @Override
    public double valorDeVenda() {

        // checa se produto esta vencido
        if (validade.isBefore(LocalDate.now())) {
            throw new IllegalStateException("Produto vencido.");
        }

        double valor = super.valorDeVenda();

        // data limite para o desconto
        LocalDate limite = LocalDate.now().plusDays(PRAZO_DESCONTO);

        // se faltar 7 dias ou menos para vencer
        if (validade.isBefore(limite) || validade.isEqual(limite)) {
            valor = valor * (1 - DESCONTO);
        }

        return valor;
    }

    @Override
    public String toString() {
        return String.format("%s: R$ %,.2f", descricao, valorDeVenda());
    }
}
