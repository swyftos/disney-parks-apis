package com.baidu.location.b;

import android.annotation.SuppressLint;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class w implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float[] f11551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SensorManager f11552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f11553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11557g;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final w f11558a = new w();
    }

    private w() {
        this.f11554d = false;
        this.f11555e = false;
        this.f11556f = false;
        this.f11557g = false;
    }

    public static w a() {
        return b.f11558a;
    }

    public synchronized void b() {
        Sensor defaultSensor;
        try {
            if (this.f11557g) {
                return;
            }
            if (this.f11554d || f()) {
                if (this.f11552b == null) {
                    this.f11552b = (SensorManager) com.baidu.location.f.getServiceContext().getSystemService("sensor");
                }
                SensorManager sensorManager = this.f11552b;
                if (sensorManager != null && (defaultSensor = sensorManager.getDefaultSensor(11)) != null && (this.f11554d || f())) {
                    this.f11552b.registerListener(this, defaultSensor, 3);
                }
                this.f11557g = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void c() {
        try {
            if (this.f11557g) {
                if (f()) {
                    return;
                }
                SensorManager sensorManager = this.f11552b;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(this);
                    this.f11552b = null;
                }
                this.f11557g = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean d() {
        return this.f11554d;
    }

    public float e() {
        return this.f11553c;
    }

    public boolean f() {
        return this.f11556f;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i6) {
    }

    @Override // android.hardware.SensorEventListener
    @SuppressLint({"NewApi"})
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 11) {
            return;
        }
        float[] fArr = (float[]) sensorEvent.values.clone();
        this.f11551a = fArr;
        float[] fArr2 = new float[9];
        try {
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
            float[] fArr3 = new float[3];
            SensorManager.getOrientation(fArr2, fArr3);
            float degrees = (float) Math.toDegrees(fArr3[0]);
            this.f11553c = degrees;
            if (degrees < 0.0f) {
                degrees += 360.0f;
            }
            this.f11553c = (float) Math.floor(degrees);
        } catch (Exception unused) {
            this.f11553c = 0.0f;
        }
    }

    public void a(boolean z6) {
        this.f11554d = z6;
    }
}
