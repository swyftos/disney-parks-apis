package com.snap.camerakit.internal;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rr2 extends xh3 {
    public final ps2 d;
    public final int e;
    public final int f;
    public final int g;

    public rr2(ps2 ps2Var, int i) {
        super(new j44(i));
        this.d = ps2Var;
        int iA = ps2Var.a();
        this.e = iA;
        this.f = ps2Var.l();
        this.g = i;
        if (iA > 0) {
            if (!(i <= IntCompanionObject.MAX_VALUE / iA)) {
                throw new IllegalStateException("LoopingMediaSource contains too many periods");
            }
        }
    }

    @Override // com.snap.camerakit.internal.ps2
    public final int a() {
        return this.e * this.g;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final int l() {
        return this.f * this.g;
    }

    @Override // com.snap.camerakit.internal.xh3
    public final int q(int i) {
        return i / this.e;
    }

    @Override // com.snap.camerakit.internal.xh3
    public final int r(Object obj) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return -1;
    }

    @Override // com.snap.camerakit.internal.xh3
    public final int s(int i) {
        return i / this.f;
    }

    @Override // com.snap.camerakit.internal.xh3
    public final Object u(int i) {
        return Integer.valueOf(i);
    }

    @Override // com.snap.camerakit.internal.xh3
    public final int w(int i) {
        return i * this.e;
    }

    @Override // com.snap.camerakit.internal.xh3
    public final int x(int i) {
        return i * this.f;
    }

    @Override // com.snap.camerakit.internal.xh3
    public final ps2 y(int i) {
        return this.d;
    }
}
