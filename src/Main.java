import model.Precipitacao;
import repository.PrecipitacaoRepository;
import service.PrecipitacaoService;

import java.time.Month;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        String caminho = "data/precipitacao.csv";
        int ANO = 2025;

        PrecipitacaoRepository repo    = new PrecipitacaoRepository(caminho);
        List<Precipitacao>     dados   = repo.carregar(ANO);
        PrecipitacaoService    service = new PrecipitacaoService(dados);

        System.out.println("RELATORIO PRECIPITACAO" + ANO);

        System.out.println("\nTotal por mes:");
        Map<Integer, Double> totalMes = service.totalPorMes(ANO);
        for (Map.Entry<Integer, Double> e : totalMes.entrySet())
            System.out.printf("   %-12s : %7.1f mm%n", nomeMes(e.getKey()), e.getValue());

        System.out.println("\nDia de maior precipitacao:");
        System.out.println("   " + service.diaMaiorPrecipitacao(ANO));

        System.out.println("\nDia de menor precipitacao:");
        System.out.println("   " + service.diaMenorPrecipitacao(ANO));

        System.out.println("\nMes de maior precipitacao:");
        Map.Entry<Integer, Double> mesMaior = service.mesMaiorPrecipitacao(ANO);
        System.out.printf("   %s : %.1f mm%n", nomeMes(mesMaior.getKey()), mesMaior.getValue());

        System.out.println("\nMes de menor precipitacao:");
        Map.Entry<Integer, Double> mesMenor = service.mesMenorPrecipitacao(ANO);
        System.out.printf("   %s : %.1f mm%n", nomeMes(mesMenor.getKey()), mesMenor.getValue());

        System.out.println("\nMedia diaria no ano:");
        System.out.printf("   %.2f mm/dia%n", service.mediaPrecipitacaoAnual(ANO));

        System.out.println("\nMedia diaria por mes:");
        Map<Integer, Double> medias = service.mediaPorMes(ANO, 0);
        for (Map.Entry<Integer, Double> e : medias.entrySet())
            System.out.printf("   %-12s : %6.2f mm/dia%n", nomeMes(e.getKey()), e.getValue());

        System.out.println("\nTop 10 dias de maior precipitacao:");
        List<Precipitacao> top = service.topDiasMaiorPrecipitacao(ANO, 10);
        for (int i = 0; i < top.size(); i++)
            System.out.printf("   %2do %s%n", i + 1, top.get(i));
    }

    private static String nomeMes(int mes) {
        return Month.of(mes).getDisplayName(TextStyle.FULL, new Locale("pt", "BR"));
    }
}
