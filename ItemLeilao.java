import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ItemLeilao {
    private int idItem;
    private Leilao leilao;
    private String descricaoItem;
    private double lanceMinimoItem;
    private boolean itemArrematado;
    private Lance lanceArrematante;

    public ItemLeilao(int idItem, Leilao leilao, String descricaoItem, double lanceMinimoItem, boolean itemArrematado,
            Lance lanceArrematante) {
        this.idItem = idItem;
        this.leilao = leilao;
        this.descricaoItem = descricaoItem;
        this.lanceMinimoItem = lanceMinimoItem;
        this.itemArrematado = itemArrematado;
        this.lanceArrematante = lanceArrematante;
    }

    public void setIdItem(int idItem) {
        this.idItem = idItem;
    }

    public void setLeilao(Leilao leilao) {
        this.leilao = leilao;
    }

    public void setDescricaoItem(String descricaoItem) {
        this.descricaoItem = descricaoItem;
    }

    public void setLanceMinimoItem(double lanceMinimoItem) {
        this.lanceMinimoItem = lanceMinimoItem;
    }

    public void setItemArrematado(boolean itemArrematado) {
        this.itemArrematado = itemArrematado;
    }

    public void setLanceArrematante(Lance lanceArrematante) {
        this.lanceArrematante = lanceArrematante;
    }

    public int getIdItem() {
        return this.idItem;
    }

    public Leilao getLeilao() {
        return this.leilao;
    }

    public String getDescricaoItem() {
        return this.descricaoItem;
    }

    public double getLanceMinimoItem() {
        return this.lanceMinimoItem;
    }

    public boolean getItemArrematado() {
        return this.itemArrematado;
    }

    public Lance getLanceArrematante() {
        return this.lanceArrematante;
    }

    public boolean registrarItem() throws IOException {

        BufferedWriter bw = new BufferedWriter(new FileWriter("item.txt", true));

        if (descricaoItem != null) {

            bw.write(idItem + ";" + descricaoItem + ";" + lanceMinimoItem + ";" + itemArrematado);
            bw.newLine();
            bw.close();

            System.out.println("Item registrado com sucesso!");
            return true;
        } else {
            bw.close();
            System.out.println("ERRO ao registrar item! Descrição vazia.");
            return false;
        }
    }

    public ItemLeilao consultarItem() throws IOException {

        BufferedReader br = new BufferedReader(new FileReader("item.txt"));
        String linha;

        while ((linha = br.readLine()) != null) {

            String[] dados = linha.split(";");

            int id = Integer.parseInt(dados[0]);
            String descricao = dados[1];
            double lanceMin = Double.parseDouble(dados[2]);
            boolean arrematado = Boolean.parseBoolean(dados[3]);

            if (id == this.idItem) {
                br.close();

                return new ItemLeilao(id, null, descricao, lanceMin, arrematado, null);
            }
        }

        br.close();
        return null;
    }

    public ArrayList<ItemLeilao> listarItens() throws IOException {

        ArrayList<ItemLeilao> lista = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader("item.txt"));
        String linha;

        while ((linha = br.readLine()) != null) {

            String[] dados = linha.split(";");

            int id = Integer.parseInt(dados[0]);
            String descricao = dados[1];
            double lanceMin = Double.parseDouble(dados[2]);
            boolean arrematado = Boolean.parseBoolean(dados[3]);

            ItemLeilao item = new ItemLeilao(id, null, descricao, lanceMin, arrematado, null);
            lista.add(item);
        }

        br.close();
        return lista;
    }

    public void arrematarItem(Lance lance) {
        this.itemArrematado = true;
        this.lanceArrematante = lance;
        System.out.println("Item " + idItem + " arrematado pelo lance " + lance.getIdLan());
    }

    public void mostrar() {
        System.out.println("ID Item: " + this.idItem);
        System.out.println("Descrição Item: " + this.descricaoItem);
        System.out.println("Lance Mínimo Item: " + this.lanceMinimoItem);
        System.out.println("Item Arrematado: " + this.itemArrematado);
        if (this.lanceArrematante != null) {
            System.out.println("Lance Arrematante ID: " + this.lanceArrematante.getIdLan());
        } else {
            System.out.println("Lance Arrematante: Nenhum");
        }
    }
}
