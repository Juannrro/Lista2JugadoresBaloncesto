package com.example.lista2jugadoresbaloncesto;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    protected TextView texto1;
    protected ImageView img1;
    protected ListView list1;

    protected ArrayList<String> nombreJugadores = new ArrayList<String>();
    protected ArrayAdapter<String> adapter;

    protected String contenidoItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //Referenciado de componentes
        texto1 = (TextView) findViewById(R.id.text1_main);
        img1 = (ImageView) findViewById(R.id.img1_main);
        list1 = (ListView) findViewById(R.id.list1_main);

        //Llenar el array de la lista
        nombreJugadores.add("Curry");
        nombreJugadores.add("Jordan");
        nombreJugadores.add("Lebron");

        //Definimos el adaptador
        adapter = new ArrayAdapter<String>(MainActivity.this, android.R.layout.simple_list_item_1, nombreJugadores);

        //Le pasamos el adaptador a la lista
        list1.setAdapter(adapter);

        //Para cuando hagamos un click mantenido podamos borrar un item
        list1.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {

                //Cogemos el contenido de item en la posicion y lo convertimos en String
                contenidoItem = parent.getItemAtPosition(position).toString();
                Toast.makeText(MainActivity.this, "Borrado con Long click de: " + contenidoItem, Toast.LENGTH_SHORT).show();

                nombreJugadores.remove(position);
                adapter.notifyDataSetChanged();

                return true;
            }
        });



        list1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                //Cogemos el contenido de item en la posicion y lo convertimos en String
                contenidoItem = parent.getItemAtPosition(position).toString();

                if(contenidoItem.equalsIgnoreCase("Curry")){
                    img1.setImageResource(R.drawable.curry);
                }
                if(contenidoItem.equalsIgnoreCase("Lebron")){
                    img1.setImageResource(R.drawable.lebron);
                }
                if(contenidoItem.equalsIgnoreCase("Jordan")){
                    img1.setImageResource(R.drawable.jordan);
                }

                Toast.makeText(MainActivity.this, "He pulsado un item: " + contenidoItem, Toast.LENGTH_SHORT).show();
            }
        });


    }
}