package dados;

public class Produto {
    private int idProduto;
    private String nome;
    private String tipo;
    private double preco;
    private int quantity;
    private String marca;

    public Produto() {
        this.idProduto = -1;
    }

    public Produto(String nome, String tipo, double preco, int quantity, String marca) {
        this.idProduto = -1;
        this.nome = nome;
        this.tipo = tipo;
        this.preco = preco;
        this.quantity = quantity;
        this.marca = marca;
    }

    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantity;
    }

    public void setQuantidade(int quantity) {
        this.quantity = quantity;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    private int idCategoria;

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    @Override
    public String toString() {
        return this.nome;
    }
}