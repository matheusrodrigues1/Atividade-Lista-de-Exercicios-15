public class DepartamentoNaoEncontradoException extends IllegalArgumentException  {
    
    public DepartamentoNaoEncontradoException() {
    }

    public DepartamentoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}