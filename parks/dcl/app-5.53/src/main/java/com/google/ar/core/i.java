package com.google.ar.core;

/* JADX INFO: compiled from: ArCoreApkImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class i implements h {
    final /* synthetic */ k a;

    i(k kVar) {
        this.a = kVar;
    }

    @Override // com.google.ar.core.h
    public final void a(ArCoreApk.Availability availability) {
        synchronized (this.a) {
            this.a.f(availability);
            this.a.g();
        }
    }
}
