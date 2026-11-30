package d70;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class a implements SensorEventListener {
    private a70.c cameraManager;
    private final Context context;
    private Sensor lightSensor;
    private Bundle prefs;

    public a(Context context, Bundle bundle) {
        this.context = context;
        this.prefs = bundle;
    }

    public void a(a70.c cVar) {
        this.cameraManager = cVar;
        if (a70.d.readPref(this.prefs) == a70.d.AUTO) {
            SensorManager sensorManager = (SensorManager) this.context.getSystemService("sensor");
            Sensor defaultSensor = sensorManager.getDefaultSensor(5);
            this.lightSensor = defaultSensor;
            if (defaultSensor != null) {
                sensorManager.registerListener(this, defaultSensor, 3);
            }
        }
    }

    public void b() {
        if (this.lightSensor != null) {
            ((SensorManager) this.context.getSystemService("sensor")).unregisterListener(this);
            this.cameraManager = null;
            this.lightSensor = null;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float f = sensorEvent.values[0];
        a70.c cVar = this.cameraManager;
        if (cVar != null) {
            if (f <= 25.0f) {
                cVar.m(true);
            } else if (f >= 50.0f) {
                cVar.m(false);
            }
        }
    }
}
