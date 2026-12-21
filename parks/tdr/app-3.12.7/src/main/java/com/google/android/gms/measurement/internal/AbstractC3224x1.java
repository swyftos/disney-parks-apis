package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractC3224x1 extends C3116c1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f30373b;

    AbstractC3224x1(W1 w10) {
        super(w10);
        this.f30193a.i();
    }

    protected final void i() {
        if (!m()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (this.f30373b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (n()) {
            return;
        }
        this.f30193a.g();
        this.f30373b = true;
    }

    public final void k() {
        if (this.f30373b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        l();
        this.f30193a.g();
        this.f30373b = true;
    }

    final boolean m() {
        return this.f30373b;
    }

    protected abstract boolean n();

    protected void l() {
    }
}
