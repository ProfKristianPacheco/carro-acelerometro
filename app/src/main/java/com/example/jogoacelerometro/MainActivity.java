package com.example.jogoacelerometro;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private ImageView carro;
    private Sensor acelerometro;
    private SensorManager manager;
    private SensorEventListener listener;
    private FrameLayout layout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        carro = findViewById(R.id.imageViewCarro);
        layout = findViewById(R.id.main);
        manager = (SensorManager) getSystemService(SENSOR_SERVICE);
        acelerometro = manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

        listener = new SensorEventListener() {
            @Override
            public void onAccuracyChanged(Sensor sensor, int accuracy) {

            }

            @Override
            public void onSensorChanged(SensorEvent event) {
                moveCarro(event.values[0], event.values[1]);
            }
        };
    }

    private void moveCarro(float eixoX, float eixoY) {
        float posicaoCarro = carro.getX();
        //float posicaoCarroEixoY = carro.getY();
        float larguraTela = layout.getWidth();
        if(posicaoCarro < 0){
            posicaoCarro = 0;
        }
        if(posicaoCarro > larguraTela - carro.getWidth()){
           posicaoCarro = larguraTela - carro.getWidth();
        }
        carro.setX(posicaoCarro - eixoX * 4);
        //carro.setY(posicaoCarroEixoY - eixoY * 4);

    }

    @Override
    protected void onResume() {
        super.onResume();
        manager.registerListener(listener, acelerometro, SensorManager.SENSOR_DELAY_GAME);
    }
}