package base.enums;

/**
 * Created by Profesor on 10/01/2020.
 */
public enum TallasCamiseta {
    AUTOREDITOR("Autor-Editor"),
    EDITORIAL("Editorial"),
    ORGANISMOOFICIAL("Organismo Oficial"),
    UNIVERSIDAD("Universidad");

    private String valor;

    TallasCamiseta(String valor) {

        this.valor = valor;
    }

    public String getValor() {

        return valor;
    }

}