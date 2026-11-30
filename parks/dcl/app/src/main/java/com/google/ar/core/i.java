package com.google.ar.core;

/* JADX INFO: compiled from: ArCoreApkImpl.java */
/* JADX INFO: loaded from: classes6.dex */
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
