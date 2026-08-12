import java.time.LocalDate;

public class ProdutoPerecivel extends Produto {

    private LocalDate validade;

    private static final double DESCONTO = 0.25;
    private static final Integer PRAZO_DESCONTO = 7;
    private LocalDate qtdDiasAteVencimento = LocalDate.now().plusDays(7);

    public ProdutoPerecivel(String descricao, double precoCusto, double margemLucro, LocalDate validade) {
        super(descricao, precoCusto, margemLucro);
        this.validade = validade;
        
    }

    public ProdutoPerecivel(String descricao, double precoCusto) {
        super(descricao, precoCusto);
    }

    @Override
    public double valorDeVenda() {

        if(validade == null) {
            throw new IllegalArgumentException("data de validade não pode estar vazia");
        }

        if(validade.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("alimento vencido");
        }
        
        if(qtdDiasAteVencimento <= 7) {
            return precoCusto * (1 - DESCONTO);
        } else {
            return precoCusto * (1 + margemLucro);
        }
        
    }
    
}
