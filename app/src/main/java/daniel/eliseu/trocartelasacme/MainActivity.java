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

public class MainActivity extends AppCompatActivity {

    Button btnTela2, btnTela3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        btnTela2 = (Button) findViewById(R.id.btnTela2);
        btnTela3 = (Button) findViewById(R.id.btnTela3);

        btnTela2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent trocarTela = new Intent(MainActivity.this, Tela2Activity.class);
                MainActivity.this.startActivity(trocarTela);
                MainActivity.this.finish();
            }
        });

        btnTela3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent trocarTela = new Intent(MainActivity.this, Tela3Activity.class);
                MainActivity.this.startActivity(trocarTela);
                MainActivity.this.finish();
            }
        });

    }
}