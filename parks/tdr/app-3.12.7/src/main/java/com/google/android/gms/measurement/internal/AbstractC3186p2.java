package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractC3186p2 extends C3181o2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f30208b;

    AbstractC3186p2(W1 w10) {
        super(w10);
        this.f30193a.i();
    }

    protected abstract boolean j();

    protected final void k() {
        if (!n()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void l() {
        if (this.f30208b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (j()) {
            return;
        }
        this.f30193a.g();
        this.f30208b = true;
    }

    public final void m() {
        if (this.f30208b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        i();
        this.f30193a.g();
        this.f30208b = true;
    }

    final boolean n() {
        return this.f30208b;
    }

    protected void i() {
    }
}
