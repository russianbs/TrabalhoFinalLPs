import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CriadorTransacao {
    public static List<Transacao> criarTransacao(){
        List<Transacao> listaTransacoes = new ArrayList<>();
        Random random = new Random(6767);

        for(int i = 0; i < 1000; i++){
            double valor =  1 + (10000) * random.nextDouble();

            String cpf;
            if(i % 25 == 0){
                cpf = "000" + (10000000 + random.nextInt(90000000));
            } else {
                cpf = String.valueOf(100000000 + random.nextInt(900000000));
            }
            listaTransacoes.add(new Transacao(valor, cpf));
        }
        return listaTransacoes;
    }
}
