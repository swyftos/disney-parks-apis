package com.snap.camerakit.internal;

import android.media.AudioTrack;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ks4 {
    public final ki4 a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;

    public ks4(AudioTrack audioTrack) {
        if (up3.a >= 19) {
            this.a = new ki4(audioTrack);
            a();
        } else {
            this.a = null;
            b(3);
        }
    }

    public final void a() {
        if (this.a != null) {
            b(0);
        }
    }

    public final void b(int i) {
        this.b = i;
        if (i == 0) {
            this.e = 0L;
            this.f = -1L;
            this.c = System.nanoTime() / 1000;
            this.d = 10000L;
            return;
        }
        if (i == 1) {
            this.d = 10000L;
            return;
        }
        if (i == 2 || i == 3) {
            this.d = 10000000L;
        } else {
            if (i != 4) {
                throw new IllegalStateException();
            }
            this.d = 500000L;
        }
    }
}
