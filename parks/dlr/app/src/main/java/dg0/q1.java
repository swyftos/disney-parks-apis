package dg0;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public final class q1 implements SensorEventListener {
    public final e1 a;
    public final Sensor d;
    public final SensorManager e;
    public int f;
    public final Handler i;
    public kf0.a b = null;
    public final AtomicBoolean c = new AtomicBoolean(true);
    public long g = -1;
    public Timer h = null;

    public q1(Context context, e1 e1Var) {
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.e = sensorManager;
        this.a = e1Var;
        this.d = sensorManager.getDefaultSensor(1);
        this.f = Math.round(83.333336f) * com.google.protobuf.p.c.EDITION_2023_VALUE;
        this.i = new Handler();
    }

    public final void a() {
        com.microblink.blinkcard.util.b.k(this, "Registering accelerometer sensor listener {}", this);
        boolean zRegisterListener = this.e.registerListener(this, this.d, this.f);
        this.c.set(true);
        this.b.b();
        if (zRegisterListener) {
            Timer timer = new Timer("Accelerometer timer");
            this.h = timer;
            timer.schedule(new l4(this), 0L, this.f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0093  */
    /* JADX WARN: Code duplicated, block: B:14:0x009b  */
    /* JADX WARN: Code duplicated, block: B:16:0x00b5  */
    public final void b(float[] fArr) {
        float f;
        float f2;
        float f3;
        if (this.g >= 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
            if (jCurrentTimeMillis > 0) {
                int i = (int) ((jCurrentTimeMillis * 1000 * 0.33999997f) + (this.f * 0.66f));
                this.f = i;
                e1 e1Var = this.a;
                float f4 = (i / 1000.0f) / 1000.0f;
                e1Var.getClass();
                e1Var.g = f4 / ((f4 * 1.0f) + f4);
            }
        }
        e1 e1Var2 = this.a;
        float f5 = fArr[0];
        float f6 = fArr[1];
        float f7 = fArr[2];
        float f8 = e1Var2.g;
        float f9 = 1.0f - f8;
        float f10 = (e1Var2.d * f9) + (f5 * f8);
        e1Var2.d = f10;
        float f11 = (e1Var2.e * f9) + (f6 * f8);
        e1Var2.e = f11;
        float f12 = (f9 * e1Var2.f) + (f8 * f7);
        e1Var2.f = f12;
        e1Var2.a = f5 - f10;
        e1Var2.b = f6 - f11;
        e1Var2.c = f7 - f12;
        if (!this.c.get()) {
            e1 e1Var3 = this.a;
            float f13 = e1Var3.a;
            float f14 = e1Var3.b;
            float f15 = e1Var3.c;
            if (((float) Math.sqrt((f15 * f15) + (f14 * f14) + (f13 * f13))) > 0.47f) {
                this.c.set(true);
                this.b.b();
            } else if (this.c.get()) {
                e1 e1Var4 = this.a;
                f = e1Var4.a;
                f2 = e1Var4.b;
                f3 = e1Var4.c;
                if (((float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f))) < 0.2f) {
                    this.c.set(false);
                    this.b.a();
                }
            }
        } else if (this.c.get()) {
            e1 e1Var5 = this.a;
            f = e1Var5.a;
            f2 = e1Var5.b;
            f3 = e1Var5.c;
            if (((float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f))) < 0.2f) {
                this.c.set(false);
                this.b.a();
            }
        }
        this.g = System.currentTimeMillis();
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        com.microblink.blinkcard.util.b.g(this, "Accelerometer accuracy has changed", new Object[0]);
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        b(sensorEvent.values);
    }
}
