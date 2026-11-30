package com.snap.camerakit.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class sg2 {
    public final Context a;
    public final Handler b;
    public final ju1 c;
    public final pl3 d;
    public y62 e;
    public int f;
    public boolean g;

    public sg2(Context context, Handler handler, pl3 pl3Var, ju1 ju1Var) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = handler;
        this.c = ju1Var;
        this.f = 3;
        this.d = pl3Var;
        try {
            pl3Var.a.getStreamVolume(3);
        } catch (RuntimeException e) {
            LogInstrumentation.w("DefaultAudioManager", bn5.a("Could not retrieve stream volume for stream type 3", e));
            pl3Var.a.getStreamMaxVolume(3);
        }
        this.g = pl3Var.b(this.f);
        y62 y62Var = new y62(this);
        try {
            applicationContext.registerReceiver(y62Var, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.e = y62Var;
        } catch (RuntimeException e2) {
            LogInstrumentation.w("StreamVolumeManager", bn5.a("Error registering stream volume receiver", e2));
        }
    }

    public final void a(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        b(-1);
        ju1 ju1Var = this.c;
        sg2 sg2Var = ju1Var.a.i;
        int iA = sg2Var.d.a(sg2Var.f);
        pl3 pl3Var = sg2Var.d;
        y00 y00Var = new y00(0, iA, pl3Var.a.getStreamMaxVolume(sg2Var.f));
        if (y00Var.equals(ju1Var.a.v)) {
            return;
        }
        le2 le2Var = ju1Var.a;
        le2Var.v = y00Var;
        Iterator it = le2Var.e.iterator();
        while (it.hasNext()) {
            ((gj4) it.next()).getClass();
        }
    }

    public final void b(int i) {
        int streamMaxVolume;
        boolean zB;
        if (i == -1) {
            pl3 pl3Var = this.d;
            int i2 = this.f;
            pl3Var.getClass();
            try {
                streamMaxVolume = pl3Var.a.getStreamVolume(i2);
            } catch (RuntimeException e) {
                LogInstrumentation.w("DefaultAudioManager", bn5.a("Could not retrieve stream volume for stream type " + i2, e));
                streamMaxVolume = pl3Var.a.getStreamMaxVolume(i2);
            }
        } else {
            streamMaxVolume = i;
        }
        if (i == -1) {
            zB = this.d.b(this.f);
        } else {
            zB = i == 0;
        }
        if (i == streamMaxVolume && this.g == zB) {
            return;
        }
        this.g = zB;
        Iterator it = this.c.a.e.iterator();
        while (it.hasNext()) {
            ((gj4) it.next()).getClass();
        }
    }
}
