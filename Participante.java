import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Participante {
    private int idPart;
    private String nomePart;
    private String loginPart;
    private String senhaPart;
    private String emailPart;
    private String endPart;
    private String telPart;

    public Participante(int idPart, String nomePart, String loginPart, String senhaPart, String emailPart,
            String endPart, String telPart) {
        this.idPart = idPart;
        this.nomePart = nomePart;
        this.loginPart = loginPart;
        this.senhaPart = senhaPart;
        this.emailPart = emailPart;
        this.endPart = endPart;
        this.telPart = telPart;
    }

    public void setIdPart(int idPart) {
        this.idPart = idPart;
    }

    public void setNomePart(String nomePart) {
        this.nomePart = nomePart;
    }

    public void setLoginPart(String loginPart) {
        this.loginPart = loginPart;
    }

    public void setSenhaPart(String senhaPart) {
        this.senhaPart = senhaPart;
    }

    public void setEmailPart(String emailPart) {
        this.emailPart = emailPart;
    }

    public void setEndPart(String endPart) {
        this.endPart = endPart;
    }

    public void setTelPart(String telPart) {
        this.telPart = telPart;
    }

    public int getIdPart() {
        return this.idPart;
    }

    public String getNomePart() {
        return this.nomePart;
    }

    public String getLoginPart() {
        return this.loginPart;
    }

    public String getSenhaPart() {
        return this.senhaPart;
    }

    public String getEmailPart() {
        return this.emailPart;
    }

    public String getEndPart() {
        return this.endPart;
    }

    public String getTelPart() {
        return this.telPart;
    }

    public boolean registrarPart() throws IOException {
    FileWriter fw = new FileWriter("participante.txt", true);
    BufferedWriter bw = new BufferedWriter(fw);

    if (nomePart != null && loginPart != null && senhaPart != null &&
            emailPart != null && endPart != null && telPart != null) {

        bw.write(idPart + ";" + nomePart + ";" + loginPart + ";" + senhaPart + ";" +
                emailPart + ";" + endPart + ";" + telPart);
        bw.newLine();
        bw.close();
        System.out.println("Participante registrado com sucesso!");
        return true;
    } else {
        bw.close();
        System.out.println("ERRO ao registrar participante! Dados incompletos.");
        return false;
    }
}


    public Participante loginParticipante() throws IOException {

        FileReader fr = new FileReader("participante.txt");
        BufferedReader br = new BufferedReader(fr);

        String linha;

        while ((linha = br.readLine()) != null) {

            String[] dados = linha.split(";");

            int id = Integer.parseInt(dados[0]);
            String nome = dados[1];
            String login = dados[2];
            String senha = dados[3];
            String email = dados[4];
            String endereco = dados[5];
            String telefone = dados[6];

            if (login.equals(this.loginPart) && senha.equals(this.senhaPart)) {

                br.close();

                return new Participante(
                        id, nome, login, senha, email, endereco, telefone);
            }
        }

        br.close();
        return null;
    }

    public ArrayList<Participante> listarParticipantes() throws IOException {

        ArrayList<Participante> lista = new ArrayList<>();

        FileReader fr = new FileReader("participante.txt");
        BufferedReader br = new BufferedReader(fr);

        String linha;

        while ((linha = br.readLine()) != null) {

            String[] dados = linha.split(";");

            int id = Integer.parseInt(dados[0]);
            String nome = dados[1];
            String login = dados[2];
            String senha = dados[3];
            String email = dados[4];
            String endereco = dados[5];
            String telefone = dados[6];

            Participante p = new Participante(
                    id, nome, login, senha, email, endereco, telefone);

            lista.add(p);
        }

        br.close();

        return lista;
    }

    public void mostrar() {
        System.out.println("ID Participante: " + this.idPart);
        System.out.println("Nome Participante: " + this.nomePart);
        System.out.println("Login Participante: " + this.loginPart);
        System.out.println("Senha Participante: " + this.senhaPart);
        System.out.println("Email Participante: " + this.emailPart);
        System.out.println("Endereço Participante: " + this.endPart);
        System.out.println("Telefone Participante: " + this.telPart);
    }

}
