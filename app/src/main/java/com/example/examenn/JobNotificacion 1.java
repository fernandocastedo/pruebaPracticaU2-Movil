package com.example.examenn;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

public class JobNotificacion extends JobService {

    @Override
    public boolean onStartJob(final JobParameters params) {
        Thread backgroundThread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    String context = null;
                    // Simula una tarea en segundo plano de 5 segundos
                    Toast.makeText(null,"Trabajando", 5000).show();



                } catch (InterruptedException e) {
                    Log.e("JobNotificacionStatus", "Hilo interrumpido, hubo error", e);
                }

                Handler handler = new Handler(Looper.getMainLooper());
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        //Completa el toast
                        Context context = null;
                        Toast.makeText(null,"funciona", JobNotificacion.this);
                    }
                });

                jobFinished(params, false);
            }
        });backgroundThread.start();
        //Completar el inicio del thread


        return true;
    }

    @Override
    public boolean onStopJob(JobParameters params) {
        return false;
    }
}