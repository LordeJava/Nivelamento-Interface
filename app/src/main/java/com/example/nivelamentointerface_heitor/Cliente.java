package com.example.nivelamentointerface_heitor;

import android.util.Log;

public class Cliente implements iCRUD {
    @Override
    public void incluir() {
        Log.i(Api.TAG, "incluir: Cliente");

    }

    @Override
    public void alternar() {
        Log.i(Api.TAG, "alternar: Cliente");

    }

    @Override
    public void deletar() {
        Log.i(Api.TAG, "deletar: Cliente");

    }

    @Override
    public void listar() {
        Log.i(Api.TAG, "listar: Cliente");

    }

    public String nome;
    public String email;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
