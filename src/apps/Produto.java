package apps;

public class Produto {
    public String Nome;
    public double Valor;
    public int Quantidade;

    public double totalValorEmEstoque() {
        return Valor * Quantidade;
    }

    public void adicionarProduto(int Quantidade) {
        this.Quantidade += Quantidade;
    }

    public void  removerDoEstoque(int Quantidade) {
        this.Quantidade -= Quantidade;
    }

    public String toString() {
        return Nome
                + ", R$ "
                + String.format("%.2f", Valor)
                + ", "
                + Quantidade
                + " unidades, Total: R$ "
                + String.format("%.2f", totalValorEmEstoque());
    }
}
