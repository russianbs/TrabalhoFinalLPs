import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

public class Main{
    public static void main(String[] args) {
        System.out.println("Gerando lista de transações...");
        List<Transacao> transacoes = CriadorTransacao.criarTransacao();
        System.out.println("Lista gerada!");

        System.out.println("Verificando transações sem paralelismo...");
        long inicioProcessoSemParalelismo= System.currentTimeMillis();
        List<Transacao> transacoesSuspeitasNaoParalelo = transacoes.stream().filter(ValidadorFraude::ehSuspeita).collect(Collectors.toList());
        long tempoTotalSemParalelismo = System.currentTimeMillis() - inicioProcessoSemParalelismo;
        System.out.println("Tempo total: " + tempoTotalSemParalelismo);

        System.out.println("verificando transacoes com paralelismo...");
        long inicioProcessoParalelo = System.currentTimeMillis();
        List<Transacao> transacoesSuspeitasParalelo = transacoes.parallelStream().filter(ValidadorFraude::ehSuspeita).collect(Collectors.toList());
        long tempoTotalParalelo = System.currentTimeMillis() - inicioProcessoParalelo;
        System.out.println("Tempo total: " + tempoTotalParalelo);
    }
}
