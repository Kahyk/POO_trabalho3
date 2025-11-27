import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Leilao {
    private int idLei;
    private String dataInicioLei;
    private String horaInicioLei;
    private String dataFimLei;
    private String horaFimLei;
    private Boolean statusLei;

    public Leilao(int idLei, String dataInicioLei, String horaInicioLei, String dataFimLei, String horaFimLei,
            Boolean statusLei) {
        this.idLei = idLei;
        this.dataInicioLei = dataInicioLei;
        this.horaInicioLei = horaInicioLei;
        this.dataFimLei = dataFimLei;
        this.horaFimLei = horaFimLei;
        this.statusLei = statusLei;
    }

    public void setIdLei(int idLei) {
        this.idLei = idLei;
    }

    public void setDataInicioLei(String dataInicioLei) {
        this.dataInicioLei = dataInicioLei;
    }

    public void setHoraInicioLei(String horaInicioLei) {
        this.horaInicioLei = horaInicioLei;
    }

    public void setDataFimLei(String dataFimLei) {
        this.dataFimLei = dataFimLei;
    }

    public void setHoraFimLei(String horaFimLei) {
        this.horaFimLei = horaFimLei;
    }

    public void setStatusLei(Boolean statusLei) {
        this.statusLei = statusLei;
    }

    public int getIdLei() {
        return this.idLei;
    }

    public String getDataInicioLei() {
        return this.dataInicioLei;
    }

    public String getHoraInicioLei() {
        return this.horaInicioLei;
    }

    public String getDataFimLei() {
        return this.dataFimLei;
    }

    public String getHoraFimLei() {
        return this.horaFimLei;
    }

    public Boolean getStatusLei() {
        return this.statusLei;
    }

    public boolean registrarLeilao() throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("leilao.txt", true));

       
        if (idLei > 0) {

            
            if (dataInicioLei == null)
                dataInicioLei = "";
            if (horaInicioLei == null)
                horaInicioLei = "";
            if (dataFimLei == null)
                dataFimLei = "";
            if (horaFimLei == null)
                horaFimLei = "";

            
            this.statusLei = false;

            bw.write(idLei + ";" + dataInicioLei + ";" + horaInicioLei + ";" +
                    dataFimLei + ";" + horaFimLei + ";" + statusLei);
            bw.newLine();
            bw.close();

            System.out.println("Leilão registrado (status: Registrado).");
            return true;
        } else {
            bw.close();
            System.out.println("ERRO ao registrar leilão (id inválido)!");
            return false;
        }
    }

    public Leilao consultarLeilao() throws IOException {

        BufferedReader br = new BufferedReader(new FileReader("leilao.txt"));
        String linha;

        while ((linha = br.readLine()) != null) {
            String[] dados = linha.split(";");

            int id = Integer.parseInt(dados[0]);
            String dataInicio = dados[1];
            String horaInicio = dados[2];
            String dataFim = dados[3];
            String horaFim = dados[4];
            Boolean status = Boolean.parseBoolean(dados[5]);

            if (id == this.idLei) {
                br.close();
                return new Leilao(id, dataInicio, horaInicio, dataFim, horaFim, status);
            }
        }

        br.close();
        System.out.println("Nenhum leilão encontrado!");
        return null;
    }

    public boolean iniciarLeilao() {

        if (Boolean.TRUE.equals(this.statusLei)) {
            System.out.println("Leilão já está agendado!");
            return false;
        }

        if (dataInicioLei == null || dataInicioLei.isEmpty() ||
                horaInicioLei == null || horaInicioLei.isEmpty()) {
            System.out.println("Defina dataInicioLeilao e horaInicioLeilao antes de iniciar!");
            return false;
        }

        this.statusLei = true;
        System.out.println("Leilão agendado!");
        return true;
    }

    public boolean finalizarLeilao() {

        if (!Boolean.TRUE.equals(this.statusLei)) {
            System.out.println("Leilão ainda não foi agendado/iniciado.");
            return false;
        }

        if (dataFimLei == null || dataFimLei.isEmpty() ||
                horaFimLei == null || horaFimLei.isEmpty()) {
            System.out.println("Defina dataFimLeilao e horaFimLeilao antes de finalizar.");
            return false;
        }

        this.statusLei = false;
        System.out.println("Leilão finalizado!");
        return true;
    }

    public ArrayList<Leilao> listarLeiloes() throws IOException {

        ArrayList<Leilao> lista = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader("leilao.txt"));
        String linha;

        while ((linha = br.readLine()) != null) {

            String[] dados = linha.split(";");

            int id = Integer.parseInt(dados[0]);
            String dataInicio = dados[1];
            String horaInicio = dados[2];
            String dataFim = dados[3];
            String horaFim = dados[4];
            Boolean status = Boolean.parseBoolean(dados[5]);

            Leilao l = new Leilao(id, dataInicio, horaInicio, dataFim, horaFim, status);
            lista.add(l);
        }

        br.close();
        return lista;
    }

    public void mostrar() {

    String statusTexto;

    // REGRA DO ENUNCIADO:
    // "Registrado" – só foi inserido, sem início registrado ainda
    if ((dataInicioLei == null || dataInicioLei.isEmpty()) &&
        (dataFimLei == null || dataFimLei.isEmpty())) {
        statusTexto = "Registrado";
    }
    // "Agendado" – tem data/hora de início, mas ainda não tem fim
    else if (dataInicioLei != null && !dataInicioLei.isEmpty() &&
             (dataFimLei == null || dataFimLei.isEmpty())) {
        statusTexto = "Agendado";
    }
    // "Finalizado" – já tem data/hora de fim
    else {
        statusTexto = "Finalizado";
    }

    System.out.println("ID Leilão: " + this.idLei);
    System.out.println("Data Início Leilão: " + this.dataInicioLei);
    System.out.println("Hora Início Leilão: " + this.horaInicioLei);
    System.out.println("Data Fim Leilão: " + this.dataFimLei);
    System.out.println("Hora Fim Leilão: " + this.horaFimLei);
    System.out.println("Status Leilão: " + statusTexto);
}


}
