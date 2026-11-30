package com.google.ar.core;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
final class z implements y {
    final /* synthetic */ b0 a;

    z(b0 b0Var) {
        this.a = b0Var;
    }

    @Override // com.google.ar.core.y
    public final void a(ArCoreApk.Availability availability) {
        b0 b0Var = this.a;
        synchronized (b0Var) {
            b0Var.f(availability);
            b0Var.g();
        }
    }
}
