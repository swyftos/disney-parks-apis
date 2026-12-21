package com.microblink.blinkcard.secured;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.microblink.blinkcard.hardware.accelerometer.ShakeCallback;
import com.microblink.blinkcard.util.Log;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIllIlIIl implements SensorEventListener {
    public final SensorManager IllIIIIllI;
    public final Handler lIIIIIllll;
    public int lIlIIIIlIl;
    public final Sensor llIIIlllll;
    public final IlIIllIlII llIIlIlIIl;
    public ShakeCallback IlIllIlIIl = null;
    public final AtomicBoolean IllIIIllII = new AtomicBoolean(true);
    public long llIIlIIlll = -1;
    public Timer IIlIIIllIl = null;

    public IlIllIlIIl(Context context, IlIIllIlII ilIIllIlII) {
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.IllIIIIllI = sensorManager;
        this.llIIlIlIIl = ilIIllIlII;
        this.llIIIlllll = sensorManager.getDefaultSensor(1);
        this.lIlIIIIlIl = Math.round(83.333336f) * 1000;
        this.lIIIIIllll = new Handler();
    }

    public final void llIIlIlIIl() {
        Log.v(this, "Registering accelerometer sensor listener {}", this);
        boolean zRegisterListener = this.IllIIIIllI.registerListener(this, this.llIIIlllll, this.lIlIIIIlIl);
        this.IllIIIllII.set(true);
        this.IlIllIlIIl.onShakingStarted();
        if (zRegisterListener) {
            Timer timer = new Timer("Accelerometer timer");
            this.IIlIIIllIl = timer;
            timer.schedule(new llIIlIlIIl(this), 0L, this.lIlIIIIlIl);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        Log.i(this, "Accelerometer accuracy has changed", new Object[0]);
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        llIIlIlIIl(sensorEvent.values);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0093  */
    /* JADX WARN: Code duplicated, block: B:14:0x009b  */
    /* JADX WARN: Code duplicated, block: B:16:0x00b5  */
    public final void llIIlIlIIl(float[] fArr) {
        float f;
        float f2;
        float f3;
        if (this.llIIlIIlll >= 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.llIIlIIlll;
            if (jCurrentTimeMillis > 0) {
                int i = (int) ((jCurrentTimeMillis * 1000 * 0.33999997f) + (this.lIlIIIIlIl * 0.66f));
                this.lIlIIIIlIl = i;
                IlIIllIlII ilIIllIlII = this.llIIlIlIIl;
                float f4 = (i / 1000.0f) / 1000.0f;
                ilIIllIlII.getClass();
                ilIIllIlII.llIIlIIlll = f4 / ((f4 * 1.0f) + f4);
            }
        }
        IlIIllIlII ilIIllIlII2 = this.llIIlIlIIl;
        float f5 = fArr[0];
        float f6 = fArr[1];
        float f7 = fArr[2];
        float f8 = ilIIllIlII2.llIIlIIlll;
        float f9 = 1.0f - f8;
        float f10 = (ilIIllIlII2.llIIIlllll * f9) + (f5 * f8);
        ilIIllIlII2.llIIIlllll = f10;
        float f11 = (ilIIllIlII2.IllIIIIllI * f9) + (f6 * f8);
        ilIIllIlII2.IllIIIIllI = f11;
        float f12 = (f9 * ilIIllIlII2.lIlIIIIlIl) + (f8 * f7);
        ilIIllIlII2.lIlIIIIlIl = f12;
        ilIIllIlII2.llIIlIlIIl = f5 - f10;
        ilIIllIlII2.IlIllIlIIl = f6 - f11;
        ilIIllIlII2.IllIIIllII = f7 - f12;
        if (!this.IllIIIllII.get()) {
            IlIIllIlII ilIIllIlII3 = this.llIIlIlIIl;
            float f13 = ilIIllIlII3.llIIlIlIIl;
            float f14 = ilIIllIlII3.IlIllIlIIl;
            float f15 = ilIIllIlII3.IllIIIllII;
            if (((float) Math.sqrt((f15 * f15) + (f14 * f14) + (f13 * f13))) > 0.47f) {
                this.IllIIIllII.set(true);
                this.IlIllIlIIl.onShakingStarted();
            } else if (this.IllIIIllII.get()) {
                IlIIllIlII ilIIllIlII4 = this.llIIlIlIIl;
                f = ilIIllIlII4.llIIlIlIIl;
                f2 = ilIIllIlII4.IlIllIlIIl;
                f3 = ilIIllIlII4.IllIIIllII;
                if (((float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f))) < 0.2f) {
                    this.IllIIIllII.set(false);
                    this.IlIllIlIIl.onShakingStopped();
                }
            }
        } else if (this.IllIIIllII.get()) {
            IlIIllIlII ilIIllIlII5 = this.llIIlIlIIl;
            f = ilIIllIlII5.llIIlIlIIl;
            f2 = ilIIllIlII5.IlIllIlIIl;
            f3 = ilIIllIlII5.IllIIIllII;
            if (((float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f))) < 0.2f) {
                this.IllIIIllII.set(false);
                this.IlIllIlIIl.onShakingStopped();
            }
        }
        this.llIIlIIlll = System.currentTimeMillis();
    }
}
