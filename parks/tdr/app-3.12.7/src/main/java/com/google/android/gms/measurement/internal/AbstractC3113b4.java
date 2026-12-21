package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractC3113b4 extends C3107a4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f29885c;

    AbstractC3113b4(m4 m4Var) {
        super(m4Var);
        this.f29868b.r();
    }

    protected final void i() {
        if (!k()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (this.f29885c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        l();
        this.f29868b.m();
        this.f29885c = true;
    }

    final boolean k() {
        return this.f29885c;
    }

    protected abstract boolean l();
}
