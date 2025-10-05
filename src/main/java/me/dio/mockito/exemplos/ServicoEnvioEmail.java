package me.dio.mockito.exemplos;

public class ServicoEnvioEmail {

    private PlataformaDeEnvio plataformaDeEnvio;

    void enviaEmail(String enderecoEmail, String mensagem, boolean formatoHtml){

        Email email;

        if(formatoHtml){
            email = new Email(enderecoEmail, mensagem, Formato.HTML);
        } else {
            email = new Email(enderecoEmail, mensagem, Formato.TEXTO);
        }

        plataformaDeEnvio.enviaEmail(email);
    }
}
