package com.example.examenn;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.service.settings.preferences.SetValueResult;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.w3c.dom.Text;

import java.util.Set;

import kotlinx.coroutines.Job;

public class BroadcastDinamicoActivity extends AppCompatActivity {
    
    private static final int JOB_ID = 1;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        final TextView txtV1 = (TextView) findViewById(R.id.txtV1);
        txtV1.setText("prueba");
    }
    
    private BroadcastReceiver airplaneReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            boolean isAirplaneModeOn = intent.getBooleanExtra("state", false);
            String mensaje = "Modo avio activadooo";
            String mensaje2 = "Job programado para cambiar modo avion";
            // Verifica el estado del modo avión y crea el mensaje correspondiente
            if(isAirplaneModeOn = true){
                Toast.makeText(context, mensaje, Toast.LENGTH_SHORT).show();
            }
            JobInfo jobInfo = getJobInfo(BroadcastDinamicoActivity.this);
            JobScheduler scheduler = (JobScheduler) context.getSystemService(Context.JOB_SCHEDULER_SERVICE);
            if (scheduler != null) {
                scheduler.cancel(JOB_ID);

                int result = scheduler.schedule(jobInfo);
                if (result == JobScheduler.RESULT_SUCCESS) {
                    //Modifica el mensaje para que se pueda ver en un textview
                    //Toast.makeText(context, "Job programado al cambiar modo avión", Toast.LENGTH_SHORT).show();
                    txtV1.setText = mensaje2;
                } else {
                    Toast.makeText(context, "Fallo al programar el job en el servicio", Toast.LENGTH_SHORT).show();
                }
            }
        }
    };

    private static JobInfo getJobInfo(BroadcastDinamicoActivity broadcastDinamicoActivity) {
        ComponentName componentName = new ComponentName(broadcastDinamicoActivity, JobNotificacion.class);

        return new JobInfo.Builder(JOB_ID, componentName)
                .setRequiredNetworkType(JobInfo.NETWORK_TYPE_ANY)
                .setMinimumLatency(2000)
                .setOverrideDeadline(5000)
                .setPersisted(false)
                .build();
    }

    @Override
    protected void onStart() {
        super.onStart();
        IntentFilter filter = new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED);
        registerReceiver(airplaneReceiver, filter);
    }

    @Override
    protected void onStop() {
        super.onStop();
        unregisterReceiver(airplaneReceiver);
    }
}