package daniel.eliseu.trocartelasacme;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Tela3Activity extends AppCompatActivity {

    Button btnTela1, btnTela2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_tela3);

        btnTela1 = (Button) findViewById(R.id.btnTela1);
        btnTela2 = (Button) findViewById(R.id.btnTela2);

        btnTela1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent trocarTela = new Intent(Tela3Activity.this, MainActivity.class);
                Tela3Activity.this.startActivity(trocarTela);
                Tela3Activity.this.finish();
            }
        });

        btnTela2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent trocarTela = new Intent(Tela3Activity.this, Tela2Activity.class);
                Tela3Activity.this.startActivity(trocarTela);
                Tela3Activity.this.finish();
            }
        });
    }
}