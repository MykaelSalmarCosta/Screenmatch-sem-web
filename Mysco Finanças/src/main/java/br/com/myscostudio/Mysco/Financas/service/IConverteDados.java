package br.com.myscostudio.Mysco.Financas.service;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);
}
