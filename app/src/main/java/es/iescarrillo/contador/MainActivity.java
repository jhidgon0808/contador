package es.iescarrillo.contador;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public int contador1;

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
    }

    public void incrementa (View vista){
        TextView texto2= findViewById(R.id.texto2);
        texto2.setText("El numero se incrementará en 1");

        contador1++;
        mostrarResult();
    }
    public void decrecer (View vista){
        CheckBox checkvox= findViewById(R.id.checkvox);
        TextView texto2= findViewById(R.id.texto2);
        texto2.setText("El numero se reducirá en 1");

        if (checkvox.isChecked()){
            contador1--;
            mostrarResult();
        } else{
            if (contador1>=1){
                contador1--;
                mostrarResult();
            } else {
                contador1 = 0;
                mostrarResult();
            }
        }


    }

    public void reset (View vista){
        EditText text= findViewById(R.id.numeros);
        int numero= Integer.valueOf(String.valueOf(text.getText()));
        if (text.getText().toString().isEmpty()){
            contador1=0;
        } else {
            contador1=numero;
        }

        mostrarResult();
    }

    public void mostrarResult(){
        TextView contador= findViewById(R.id.contador);
        contador.setText(""+contador1);
        contador.setVisibility(TextView.VISIBLE);
    }
}