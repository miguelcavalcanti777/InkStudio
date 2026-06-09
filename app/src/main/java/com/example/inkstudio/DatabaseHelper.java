package com.example.inkstudio;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME =
            "inkstudio.db";

    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(
                context,
                DATABASE_NAME,
                null,
                DATABASE_VERSION
        );
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE usuario (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "nome TEXT," +
                        "cpf TEXT UNIQUE," +
                        "telefone TEXT," +
                        "email TEXT UNIQUE," +
                        "senha TEXT)"
        );

        db.execSQL(
                "CREATE TABLE agendamento (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "data TEXT," +
                        "horario TEXT UNIQUE," +
                        "estilo TEXT," +
                        "descricao TEXT)"
        );

    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL(
                "DROP TABLE IF EXISTS usuario"
        );

        db.execSQL(
                "DROP TABLE IF EXISTS agendamento"
        );

        onCreate(db);

    }

    public boolean validarLogin(String email,
                                String senha){

        SQLiteDatabase db =
                this.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM usuario " +
                                "WHERE email = ? AND senha = ?",
                        new String[]{
                                email,
                                senha
                        }
                );

        boolean existe =
                cursor.getCount() > 0;

        cursor.close();

        return existe;
    }

    public String buscarNomeUsuario(
            String email){

        SQLiteDatabase db =
                this.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT nome FROM usuario " +
                                "WHERE email = ?",
                        new String[]{
                                email
                        }
                );

        String nome = "";

        if(cursor.moveToFirst()){

            nome =
                    cursor.getString(0);

        }

        cursor.close();

        return nome;
    }

    public boolean horarioExiste(String horario){

        SQLiteDatabase db =
                this.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM agendamento " +
                                "WHERE horario = ?",
                        new String[]{
                                horario
                        }
                );

        boolean existe =
                cursor.getCount() > 0;

        cursor.close();

        return existe;
    }

    public boolean salvarAgendamento(
            String data,
            String horario,
            String estilo,
            String descricao){

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put("data", data);
        values.put("horario", horario);
        values.put("estilo", estilo);
        values.put("descricao", descricao);

        long resultado =
                db.insert(
                        "agendamento",
                        null,
                        values
                );

        return resultado != -1;
    }

    public String listarAgendamentos(){

        SQLiteDatabase db =
                this.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM agendamento",
                        null
                );

        StringBuilder dados =
                new StringBuilder();

        while(cursor.moveToNext()){

            dados.append("Data: ")
                    .append(cursor.getString(1))
                    .append("\n");

            dados.append("Horário: ")
                    .append(cursor.getString(2))
                    .append("\n");

            dados.append("Estilo: ")
                    .append(cursor.getString(3))
                    .append("\n");

            dados.append("Descrição: ")
                    .append(cursor.getString(4))
                    .append("\n\n");

        }

        cursor.close();

        return dados.toString();
    }
}