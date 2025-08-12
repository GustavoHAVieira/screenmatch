package excecao;

import javax.management.RuntimeMBeanException;

public class ErroDeConversaoDeAnoException extends RuntimeException {
    private String mensagem;

    public ErroDeConversaoDeAnoException(String s) {
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
