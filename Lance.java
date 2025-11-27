import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Lance {
    private int idLan;
    private ItemLeilao itemLeilao;
    private double valorLan;
    private String dataLan;
    private String horaLan;
    private Participante participante;

    public Lance(int idLan, ItemLeilao itemLeilao, double valorLan, String dataLan, String horaLan,
            Participante participante) {
        this.idLan = idLan;
        this.itemLeilao = itemLeilao;
        this.valorLan = valorLan;
        this.dataLan = dataLan;
        this.horaLan = horaLan;
        this.participante = participante;
    }

    public void setIdLan(int idLan) {
        this.idLan = idLan;
    }

    public void setItemLeilao(ItemLeilao itemLeilao) {
        this.itemLeilao = itemLeilao;
    }

    public void setValorLan(double valorLan) {
        this.valorLan = valorLan;
    }

    public void setDataLan(String dataLan) {
        this.dataLan = dataLan;
    }

    public void setHoraLan(String horaLan) {
        this.horaLan = horaLan;
    }

    public void setParticipante(Participante participante) {
        this.participante = participante;
    }

    public int getIdLan() {
        return this.idLan;
    }

    public ItemLeilao getItemLeilao() {
        return this.itemLeilao;
    }

    public double getValorLan() {
        return this.valorLan;
    }

    public String getDataLan() {
        return this.dataLan;
    }

    public String getHoraLan() {
        return this.horaLan;
    }

    public Participante getParticipante() {
        return this.participante;
    }

    public boolean registrarLance() throws IOException {

        if (itemLeilao == null || participante == null) {
            System.out.println("ERRO: Item ou Participante nulo!");
            return false;
        }

        BufferedWriter bw = new BufferedWriter(new FileWriter("lance.txt", true));

        bw.write(idLan + ";" +
                itemLeilao.getIdItem() + ";" +
                participante.getIdPart() + ";" +
                valorLan + ";" +
                dataLan + ";" +
                horaLan);
        bw.newLine();
        bw.close();

        System.out.println("Lance registrado com sucesso!");
        return true;
    }

    public ArrayList<Lance> listarLances() throws IOException {

        ArrayList<Lance> lista = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader("lance.txt"));
        String linha;

        while ((linha = br.readLine()) != null) {

            String[] dados = linha.split(";");

            int idLance = Integer.parseInt(dados[0]);
          
            double valor = Double.parseDouble(dados[3]);
            String data = dados[4];
            String hora = dados[5];

            Lance l = new Lance(idLance, null, valor, data, hora, null);

            lista.add(l);
        }

        br.close();
        return lista;
    }

    public void mostrar() {
        System.out.println("ID Lance: " + this.idLan);
        System.out.println("Valor Lance: " + this.valorLan);
        System.out.println("Data Lance: " + this.dataLan);
        System.out.println("Hora Lance: " + this.horaLan);
        if (this.itemLeilao != null) {
            System.out.println("ID Item: " + this.itemLeilao.getIdItem());
        } else {
            System.out.println("Item: (não carregado)");
        }

        if (this.participante != null) {
            System.out.println("ID Participante: " + this.participante.getIdPart());
        } else {
            System.out.println("Participante: (não carregado)");
        }
    }
}
