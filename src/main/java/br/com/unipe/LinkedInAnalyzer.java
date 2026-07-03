package br.com.unipe;

import java.util.*;

public class LinkedInAnalyzer {

    private final Grafo grafo;


    public static class Sugestao {
        public final String nome;
        public final int amigosEmComum;

        public Sugestao(String nome, int amigosEmComum) {
            this.nome = nome;
            this.amigosEmComum = amigosEmComum;
        }

        @Override
        public String toString() {
            return nome + " (" + amigosEmComum + " amigo(s) em comum)";
        }
    }

    public LinkedInAnalyzer(Grafo grafo) {
        this.grafo = grafo;
    }

    public List<Sugestao> sugerirConexoes(String nomeUsuario) {
        Vertice usuario = grafo.encontraVertice(nomeUsuario).orElseThrow(
                () -> new IllegalArgumentException("Usuário " + nomeUsuario + " não encontrado."));

        Set<Vertice> contatosDiretos = new HashSet<>(usuario.getAdjacencias());
        Map<Vertice, Integer> amigoEmComum = new HashMap<>();

        for (Vertice amigo : contatosDiretos) {
            for (Vertice candidato : amigo.getAdjacencias()) {
                if (candidato.equals(usuario) || contatosDiretos.contains(candidato)) {
                    continue;
                }
                amigoEmComum.put(candidato, amigoEmComum.getOrDefault(candidato, 0) + 1);
            }
        }

        List<Sugestao> sugestoes = new ArrayList<>();
        for (Map.Entry<Vertice, Integer> entrada : amigoEmComum.entrySet()) {
            sugestoes.add(new Sugestao(entrada.getKey().getNome(), entrada.getValue()));
        }

        sugestoes.sort((a, b) -> b.amigosEmComum - a.amigosEmComum);

        return sugestoes;
    }

    public int grauDeSeparacao(String nomeOrigem, String nomeDestino) {
        if (nomeOrigem.equalsIgnoreCase(nomeDestino)) return 0;

        Vertice origem = grafo.encontraVertice(nomeOrigem).orElseThrow(
                () -> new IllegalArgumentException("Vértice " + nomeOrigem + " não encontrado."));
        Vertice destino = grafo.encontraVertice(nomeDestino).orElseThrow(
                () -> new IllegalArgumentException("Vértice " + nomeDestino + " não encontrado."));

        Queue<Vertice> fila = new LinkedList<>();
        Map<Vertice, Integer> distancia = new HashMap<>();

        fila.add(origem);
        distancia.put(origem, 0);

        while (!fila.isEmpty()) {
            Vertice atual = fila.poll();

            for (Vertice vizinho : atual.getAdjacencias()) {
                if (distancia.containsKey(vizinho)) continue;

                int novaDistancia = distancia.get(atual) + 1;
                distancia.put(vizinho, novaDistancia);

                if (vizinho.equals(destino)) return novaDistancia;

                fila.add(vizinho);
            }
        }

        return -1;
    }

    public Grafo.ResultadoDijkstra rotaDeMaiorAfinidade(String nomeOrigem, String nomeDestino) {
        return grafo.dijkstra(nomeOrigem, nomeDestino);
    }

    public List<List<String>> mapearGruposIsolados() {
        List<List<String>> grupos = new ArrayList<>();
        Set<Vertice> visitados = new HashSet<>();

        for (Vertice vertice : grafo.getVertices()) {
            if (visitados.contains(vertice)) continue;

            List<String> grupo = new ArrayList<>();
            Queue<Vertice> fila = new LinkedList<>();

            fila.add(vertice);
            visitados.add(vertice);

            while (!fila.isEmpty()) {
                Vertice atual = fila.poll();
                grupo.add(atual.getNome());

                for (Vertice vizinho : atual.getAdjacencias()) {
                    if (!visitados.contains(vizinho)) {
                        visitados.add(vizinho);
                        fila.add(vizinho);
                    }
                }
            }

            grupos.add(grupo);
        }

        return grupos;
    }
}
