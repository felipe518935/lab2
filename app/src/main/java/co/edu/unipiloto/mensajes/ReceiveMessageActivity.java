package co.edu.unipiloto.mensajes;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ReceiveMessageActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receive_message);

        // Recibir el intent de MainActivity
        Intent intent = getIntent();
        String messageText = intent.getStringExtra(MainActivity.EXTRA_MESSAGE);

        // Mostrar el texto en el TextView
        TextView messageView = findViewById(R.id.message);
        messageView.setText(messageText);
    }
}
