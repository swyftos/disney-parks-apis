package com.google.ar.core;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class y implements x {
    final /* synthetic */ a0 a;

    y(a0 a0Var) {
        this.a = a0Var;
    }

    @Override // com.google.ar.core.x
    public final void a(ArCoreApk.Availability availability) {
        synchronized (this.a) {
            this.a.f(availability);
            this.a.g();
        }
    }
}
