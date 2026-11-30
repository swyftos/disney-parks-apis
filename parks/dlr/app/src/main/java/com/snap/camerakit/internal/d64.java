package com.snap.camerakit.internal;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d64 {
    public final AudioManager a;
    public final cv3 b;
    public ju1 c;
    public int d;
    public int e;
    public float f = 1.0f;

    public d64(Context context, Handler handler, ju1 ju1Var) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        audioManager.getClass();
        this.a = audioManager;
        this.c = ju1Var;
        this.b = new cv3(this, handler);
        this.d = 0;
    }

    public final int a(int i, boolean z) {
        if (i == 1 || this.e != 1) {
            b();
            return z ? 1 : -1;
        }
        if (!z) {
            return -1;
        }
        if (this.d == 1) {
            return 1;
        }
        if (up3.a < 26) {
            throw null;
        }
        new AudioFocusRequest.Builder(this.e);
        throw null;
    }

    public final void b() {
        if (this.d == 0) {
            return;
        }
        if (up3.a < 26) {
            this.a.abandonAudioFocus(this.b);
        }
        c(0);
    }

    public final void c(int i) {
        if (this.d == i) {
            return;
        }
        this.d = i;
        float f = i == 3 ? 0.2f : 1.0f;
        if (this.f == f) {
            return;
        }
        this.f = f;
        ju1 ju1Var = this.c;
        if (ju1Var != null) {
            le2 le2Var = ju1Var.a;
            le2Var.m(1, 2, Float.valueOf(le2Var.s * le2Var.h.f));
        }
    }
}
