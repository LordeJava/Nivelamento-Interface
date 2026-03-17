package com.example.nivelamentointerface_heitor;

import android.util.Log;

public class Produto implements iCRUD{

    @Override
    public void incluir() {
        Log.i(Api.TAG, "incluir: Produto");

    }

    @Override
    public void alternar() {
        Log.i(Api.TAG, "alternar: Produto");

    }

    @Override
    public void deletar() {
        Log.i(Api.TAG, "deletar: Produto");

    }

    @Override
    public void listar() {
        Log.i(Api.TAG, "listar: Produto");

    }


    private String fornecedor;

    public String getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    private String nome;
}
