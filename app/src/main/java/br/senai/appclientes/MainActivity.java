package br.senai.appclientes;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    private ClienteDao dao;
    private ClienteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dao = new ClienteDao(this);

        EditText etNome = findViewById(R.id.etNome);
        EditText etTelefone = findViewById(R.id.etTelefone);
        Button btnSalvar = findViewById(R.id.btnSalvar);
        RecyclerView rv = findViewById(R.id.rvClientes);

        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ClienteAdapter(dao.listar());
        rv.setAdapter(adapter);

        btnSalvar.setOnClickListener(v -> {
            String nome = etNome.getText().toString();
            String tel = etTelefone.getText().toString();

            try {
                ClienteValidador.validar(nome, tel);
                dao.adicionar(nome, tel);
                adapter.atualizar(dao.listar());
                etNome.setText("");
                etTelefone.setText("");
                Toast.makeText(this, "Cliente salvo", Toast.LENGTH_SHORT).show();
            } catch (DadosInvalidosException e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}