import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;

public class Ticket {
    private int idTicket;
    private String placa;
    private Date dataEntrada;
    private Time horaEntrada;
    private Date dataSaida;
    private Time horaSaida;
    private Boolean statusTicket; // true = carro dentro, false = carro saiu

    public Ticket(int id) {
        this.idTicket = id;
        this.statusTicket = false;
        this.dataEntrada = null;
        this.horaEntrada = null;
        this.dataSaida = null;
        this.horaSaida = null;
        this.placa = "";
    }

    // Getters e Setters (Resumido para caber)
    public void setPlaca(String placa) { this.placa = placa; }
    public Boolean getStatusTicket() { return statusTicket; }

    // Iniciar (Igual iniciarLeilao)
    public Boolean entrarCarro(Date data, Time hora) {
        if (data == null || hora == null) return false;
        this.dataEntrada = data;
        this.horaEntrada = hora;
        this.statusTicket = true; // Aberto
        return true;
    }

    // Finalizar (Igual finalizarLeilao)
    public Boolean sairCarro(Date data, Time hora) {
        if (data == null || hora == null) return false;
        this.dataSaida = data;
        this.horaSaida = hora;
        this.statusTicket = false; // Fechado
        return true;
    }

    // Registrar (Igual registrarLeilao)
    public Boolean registrarTicket() throws Exception {
        String dIni = String.valueOf(this.dataEntrada);
        String hIni = String.valueOf(this.horaEntrada);
        String dFim = String.valueOf(this.dataSaida);
        String hFim = String.valueOf(this.horaSaida);

        try (FileWriter fw = new FileWriter("tickets.txt", true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            String linha = this.idTicket + "," + this.placa + "," +
                           dIni + "," + hIni + "," +
                           dFim + "," + hFim + "," +
                           this.statusTicket;

            bw.write(linha);
            bw.newLine();
            return true;
        }
    }

    // Atualizar (Igual atualizarLeilaoNoArquivo - Copiei a lógica de reescrever tudo)
    public void atualizarTicketNoArquivo() throws Exception {
        ArrayList<String> todasLinhas = new ArrayList<>();
        
        try (FileReader fr = new FileReader("tickets.txt");
             BufferedReader br = new BufferedReader(fr)) {
            String linhaLeitura;
            while ((linhaLeitura = br.readLine()) != null) {
                todasLinhas.add(linhaLeitura);
            }
        }

        try (FileWriter fw = new FileWriter("tickets.txt", false); // False apaga tudo
             BufferedWriter bw = new BufferedWriter(fw)) {

            for (String linha : todasLinhas) {
                String[] dados = linha.split(",");
                if (dados.length > 0) {
                    int idLido = Integer.parseInt(dados[0]);

                    if (idLido == this.idTicket) {
                        // Monta a nova linha com dados atualizados do objeto
                        String dIni = String.valueOf(this.dataEntrada);
                        String hIni = String.valueOf(this.horaEntrada);
                        String dFim = String.valueOf(this.dataSaida);
                        String hFim = String.valueOf(this.horaSaida);

                        String novaLinha = this.idTicket + "," + this.placa + "," +
                                           dIni + "," + hIni + "," +
                                           dFim + "," + hFim + "," +
                                           this.statusTicket;
                        bw.write(novaLinha);
                    } else {
                        // Mantém a linha velha
                        bw.write(linha);
                    }
                    bw.newLine();
                }
            }
        }
    }

    // Consultar (Necessário para achar o ticket antes de atualizar)
    public Ticket consultarTicket() throws Exception {
        try (FileReader fr = new FileReader("tickets.txt");
             BufferedReader br = new BufferedReader(fr)) {
            
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(",");
                if (dados.length < 7) continue;

                int idLido = Integer.parseInt(dados[0]);

                if (idLido == this.idTicket) {
                    Ticket t = new Ticket(idLido);
                    t.placa = dados[1];
                    t.dataEntrada = dados[2].equals("null") ? null : Date.valueOf(dados[2]);
                    t.horaEntrada = dados[3].equals("null") ? null : Time.valueOf(dados[3]);
                    t.dataSaida   = dados[4].equals("null") ? null : Date.valueOf(dados[4]);
                    t.horaSaida   = dados[5].equals("null") ? null : Time.valueOf(dados[5]);
                    t.statusTicket = Boolean.parseBoolean(dados[6]);
                    return t;
                }
            }
        }
        return null;
    }
}