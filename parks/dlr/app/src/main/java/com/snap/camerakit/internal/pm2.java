package com.snap.camerakit.internal;

import com.looksery.sdk.audio.AudioTrack;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pm2 implements AudioTrack {
    public final c45 a;
    public final e33 b;
    public final le2 c;
    public AudioTrack.Client d;

    public pm2(c45 c45Var, e33 e33Var, le2 le2Var) {
        this.a = c45Var;
        this.b = e33Var;
        this.c = le2Var;
        kc2 kc2Var = new kc2(this);
        if (e33Var.a == 1) {
            le2Var.v();
            th3 th3Var = le2Var.d;
            if (th3Var.d.length == 1) {
                th3Var.y(kc2Var);
                return;
            }
        }
        throw new IllegalArgumentException("Player must use exactly one audio renderer");
    }

    public final void doPause() {
        this.c.s(false);
    }

    public final void doPlay(int i) {
        this.c.p(new p13(this.a, i), true);
        this.c.s(true);
    }

    public final void doPlayInfinitely() {
        this.c.p(new p13(this.a, IntCompanionObject.MAX_VALUE), true);
        this.c.s(true);
    }

    public final void doResume() {
        this.c.s(true);
    }

    public final void doStop() {
        le2 le2Var = this.c;
        le2Var.v();
        d64 d64Var = le2Var.h;
        le2Var.v();
        d64Var.a(1, le2Var.d.A.l);
        le2Var.d.t(null);
    }

    public final long getDurationMillis() {
        le2 le2Var = this.c;
        le2Var.v();
        long jO = le2Var.d.O();
        if (jO == -9223372036854775807L) {
            return -2L;
        }
        return jO;
    }

    public final long getPositionMillis() {
        return this.c.g();
    }

    public final void initialize(AudioTrack.Client client) {
        vc0.j(client, "client");
        this.d = client;
    }

    public final void release() {
        this.c.u();
    }

    public final void setPositionMillis(long j) {
        le2 le2Var = this.c;
        le2Var.b(le2Var.e(), j);
    }

    public final void setStereoVolume(float f, float f2) {
        fu0.a.a("ExoPlayerAudioTrack", "ExoPlayer does not support stereo volume ", new Object[0]);
    }

    public final void setVolumeGain(float f) {
        le2 le2Var = this.c;
        e33 e33Var = this.b;
        le2Var.v();
        th3 th3Var = le2Var.d;
        cn5 cn5Var = new cn5(th3Var.h, e33Var, th3Var.A.a, th3Var.e(), th3Var.q, th3Var.h.j);
        if (cn5Var.g) {
            throw new IllegalStateException();
        }
        cn5Var.d = 2;
        Float fValueOf = Float.valueOf(f);
        if (cn5Var.g) {
            throw new IllegalStateException();
        }
        cn5Var.e = fValueOf;
        cn5Var.a();
    }
}
