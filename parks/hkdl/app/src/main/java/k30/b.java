package k30;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements SensorEventListener {
    private j30.h cameraManager;
    private j30.i cameraSettings;
    private Context context;
    private Handler handler = new Handler();
    private Sensor lightSensor;

    public b(Context context, j30.h hVar, j30.i iVar) {
        this.context = context;
        this.cameraManager = hVar;
        this.cameraSettings = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z) {
        this.cameraManager.t(z);
    }

    private void c(final boolean z) {
        this.handler.post(new Runnable() { // from class: k30.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(z);
            }
        });
    }

    public void d() {
        if (this.cameraSettings.d()) {
            SensorManager sensorManager = (SensorManager) this.context.getSystemService("sensor");
            Sensor defaultSensor = sensorManager.getDefaultSensor(5);
            this.lightSensor = defaultSensor;
            if (defaultSensor != null) {
                sensorManager.registerListener(this, defaultSensor, 3);
            }
        }
    }

    public void e() {
        if (this.lightSensor != null) {
            ((SensorManager) this.context.getSystemService("sensor")).unregisterListener(this);
            this.lightSensor = null;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float f = sensorEvent.values[0];
        if (this.cameraManager != null) {
            if (f <= 45.0f) {
                c(true);
            } else if (f >= 450.0f) {
                c(false);
            }
        }
    }
}
