package com.snap.camerakit.internal;

import android.media.AudioManager;
import android.os.Handler;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class cv3 implements AudioManager.OnAudioFocusChangeListener {
    public final Handler a;
    public final /* synthetic */ d64 b;

    public cv3(d64 d64Var, Handler handler) {
        this.b = d64Var;
        this.a = handler;
    }

    public final void a(int i) {
        d64 d64Var = this.b;
        if (i == -3 || i == -2) {
            if (i != -2) {
                d64Var.getClass();
                d64Var.c(3);
                return;
            }
            ju1 ju1Var = d64Var.c;
            if (ju1Var != null) {
                le2 le2Var = ju1Var.a;
                le2Var.v();
                boolean z = le2Var.d.A.l;
                ju1Var.a.n(0, z ? 2 : 1, z);
            }
            d64Var.c(2);
            return;
        }
        if (i == -1) {
            ju1 ju1Var2 = d64Var.c;
            if (ju1Var2 != null) {
                le2 le2Var2 = ju1Var2.a;
                le2Var2.v();
                boolean z2 = le2Var2.d.A.l;
                ju1Var2.a.n(-1, z2 ? 2 : 1, z2);
            }
            d64Var.b();
            return;
        }
        if (i != 1) {
            d64Var.getClass();
            LogInstrumentation.w("AudioFocusManager", "Unknown focus change type: " + i);
            return;
        }
        d64Var.c(1);
        ju1 ju1Var3 = d64Var.c;
        if (ju1Var3 != null) {
            le2 le2Var3 = ju1Var3.a;
            le2Var3.v();
            ju1Var3.a.n(1, 1, le2Var3.d.A.l);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(final int i) {
        this.a.post(new Runnable() { // from class: com.snap.camerakit.internal.wu3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(i);
            }
        });
    }
}
