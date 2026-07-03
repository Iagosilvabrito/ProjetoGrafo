package br.com.unipe;
import java.util.List;

public class LinkedInApp {
        public static void main(String[] args) {

            Grafo rede = new Grafo(false, true);

            rede.adicionaVertices("Ana", "Bruno", "Carlos", "Daniela", "Eduardo", "Fernanda");
            rede.adicionaVertices("Gabriel", "Hugo");
            rede.adicionaVertices("Igor", "Juliana");

            rede.addAresta("Ana",     "Bruno",    1);
            rede.addAresta("Ana",     "Carlos",   2);
            rede.addAresta("Ana",     "Daniela",  8);
            rede.addAresta("Bruno",   "Eduardo",  1);
            rede.addAresta("Carlos",  "Eduardo",  1);
            rede.addAresta("Daniela", "Fernanda", 5);
            rede.addAresta("Eduardo", "Fernanda", 1);
            rede.addAresta("Gabriel", "Hugo",     1);
            rede.addAresta("Igor",    "Juliana",  1);

            LinkedInAnalyzer analyzer = new LinkedInAnalyzer(rede);

            System.out.println("========================================");
            System.out.println("MISSÃO 2 — Sugestões de conexão para Ana");
            System.out.println("========================================");
            List<LinkedInAnalyzer.Sugestao> sugestoes = analyzer.sugerirConexoes("Ana");
            if (sugestoes.isEmpty()) {
                System.out.println("Nenhuma sugestão encontrada.");
            } else {
                for (LinkedInAnalyzer.Sugestao s : sugestoes) {
                    System.out.println("  -> " + s);
                }
            }

            System.out.println("\n========================================");
            System.out.println("MISSÃO 3 — Grau de Separação");
            System.out.println("========================================");
            imprimeSeparacao(analyzer, "Ana",     "Fernanda");
            imprimeSeparacao(analyzer, "Ana",     "Eduardo");
            imprimeSeparacao(analyzer, "Ana",     "Bruno");
            imprimeSeparacao(analyzer, "Ana",     "Gabriel");
            imprimeSeparacao(analyzer, "Gabriel", "Hugo");

            System.out.println("\n========================================");
            System.out.println("MISSÃO 4 — Rota de Maior Afinidade");
            System.out.println("========================================");
            imprimeRota(analyzer, "Ana", "Fernanda");
            imprimeRota(analyzer, "Ana", "Carlos");
            imprimeRota(analyzer, "Ana", "Gabriel");

            System.out.println("\n========================================");
            System.out.println("MISSÃO 5 — Grupos Isolados na Rede");
            System.out.println("========================================");
            List<List<String>> grupos = analyzer.mapearGruposIsolados();
            int numero = 1;
            for (List<String> grupo : grupos) {
                System.out.println("  Grupo " + numero++ + ": " + grupo);
            }
        }

        private static void imprimeSeparacao(LinkedInAnalyzer analyzer, String origem, String destino) {
            int passos = analyzer.grauDeSeparacao(origem, destino);
            if (passos == -1) {
                System.out.println("  " + origem + " <-> " + destino + ": SEM CONEXÃO (isolados)");
            } else {
                System.out.println("  " + origem + " <-> " + destino + ": " + passos + " passo(s)");
            }
        }

        private static void imprimeRota(LinkedInAnalyzer analyzer, String origem, String destino) {
            Grafo.ResultadoDijkstra resultado = analyzer.rotaDeMaiorAfinidade(origem, destino);
            if (resultado.custo == -1) {
                System.out.println("  " + origem + " -> " + destino + ": INALCANÇÁVEL");
            } else {
                System.out.println("  " + origem + " -> " + destino
                        + " | Rota: " + String.join(" -> ", resultado.caminho)
                        + " | Custo total: " + resultado.custo);
            }
        }
    }