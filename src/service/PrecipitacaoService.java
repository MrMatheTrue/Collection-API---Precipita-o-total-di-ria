package service;

import model.Precipitacao;

import java.util.*;

public class PrecipitacaoService {

    private final List<Precipitacao> dados;

    public PrecipitacaoService(List<Precipitacao> dados) {
        this.dados = dados;
    }

    // soma por mes
    public Map<Integer, Double> totalPorMes(int ano) {
        Map<Integer, Double> mapa = new TreeMap<>();
        for (Precipitacao p : dados)
            if (p.getAno() == ano)
                mapa.merge(p.getMes(), p.getValor(), Double::sum);
        return mapa;
    }

    // dia com maior valor
    public Precipitacao diaMaiorPrecipitacao(int ano) {
        return dados.stream()
                .filter(p -> p.getAno() == ano)
                .max(Comparator.comparingDouble(Precipitacao::getValor))
                .orElse(null);
    }

    // dia com menor valor
    public Precipitacao diaMenorPrecipitacao(int ano) {
        return dados.stream()
                .filter(p -> p.getAno() == ano)
                .min(Comparator.comparingDouble(Precipitacao::getValor))
                .orElse(null);
    }

    // mes com maior total
    public Map.Entry<Integer, Double> mesMaiorPrecipitacao(int ano) {
        return totalPorMes(ano).entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);
    }

    // mes com menor total
    public Map.Entry<Integer, Double> mesMenorPrecipitacao(int ano) {
        return totalPorMes(ano).entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .orElse(null);
    }

    // media diaria do ano
    public double mediaPrecipitacaoAnual(int ano) {
        List<Precipitacao> f = filtrarAno(ano);
        if (f.isEmpty()) return 0;
        return f.stream().mapToDouble(Precipitacao::getValor).sum() / f.size();
    }

    // media diaria por mes — mes=0 retorna todos
    public Map<Integer, Double> mediaPorMes(int ano, int mes) {
        Map<Integer, Double>  totais    = new TreeMap<>();
        Map<Integer, Integer> contagens = new TreeMap<>();

        for (Precipitacao p : dados) {
            if (p.getAno() == ano && (mes == 0 || p.getMes() == mes)) {
                totais.merge(p.getMes(), p.getValor(), Double::sum);
                contagens.merge(p.getMes(), 1, Integer::sum);
            }
        }

        Map<Integer, Double> medias = new TreeMap<>();
        for (int m : totais.keySet())
            medias.put(m, totais.get(m) / contagens.get(m));
        return medias;
    }

    // top N dias de maior precipitacao
    public List<Precipitacao> topDiasMaiorPrecipitacao(int ano, int quantidade) {
        List<Precipitacao> lista = new ArrayList<>(filtrarAno(ano));
        lista.sort(Comparator.comparingDouble(Precipitacao::getValor).reversed());
        return lista.size() > quantidade ? lista.subList(0, quantidade) : lista;
    }

    private List<Precipitacao> filtrarAno(int ano) {
        List<Precipitacao> f = new ArrayList<>();
        for (Precipitacao p : dados)
            if (p.getAno() == ano) f.add(p);
        return f;
    }
}
