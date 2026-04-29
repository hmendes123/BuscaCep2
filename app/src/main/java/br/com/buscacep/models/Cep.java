package br.com.buscacep.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Cep {

    private String cep;
    @SerializedName("cep")
    @Expose
    private String logradouro;
    @SerializedName("logradouro")
    @Expose
    private String complemento;
    @SerializedName("complemento")
    @Expose
    private String bairro;
    @SerializedName("bairro")
    @Expose
    private String localidade;
    @SerializedName("localidade")
    @Expose
    private String uf;
    @SerializedName("uf")
    @Expose

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getLocalidade() {
        return localidade;
    }

    public void setLocalidade(String localidade) {
        this.localidade = localidade;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    @Override
    public String toString() {
        return "Cep{" +
                "cep=" + getCep() +
                ", logradouro=" + getLogradouro() +
                ", complemento=" + getComplemento() +
                ", bairro=" + getBairro() +
                ", localidade=" + getLocalidade() +
                ", uf=" + getUf() +
                '}';
    }
}