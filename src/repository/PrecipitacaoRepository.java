package repository;

import model.Precipitacao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// carrega os dados do CSV
public class PrecipitacaoRepository {

    private final String caminhoArquivo;

    public PrecipitacaoRepository(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }

    // ano=0 carrega tudo, qualquer outro valor filtra pelo ano
    public List<Precipitacao> carregar(int ano) {
        List<Precipitacao> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            boolean cabecalho = true;

            while ((linha = br.readLine()) != null) {
                if (cabecalho) { cabecalho = false; continue; }

                String[]  partes = linha.split(";");
                if (partes.length < 4) continue;

                int       id    = Integer.parseInt(partes[0].trim());
                double    valor = Double.parseDouble(partes[1].trim());
                LocalDate data  = LocalDate.parse(partes[2].trim());
                int       posto = Integer.parseInt(partes[3].trim());

                if (ano == 0 || data.getYear() == ano)
                    lista.add(new Precipitacao(id, valor, data, posto));
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo: " + e.getMessage());
        }

        return lista;
    }
}
