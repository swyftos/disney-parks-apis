package com.google.ar.core;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class h0 implements x {
    final /* synthetic */ AtomicReference a;

    h0(AtomicReference atomicReference) {
        this.a = atomicReference;
    }

    @Override // com.google.ar.core.x
    public final void a(ArCoreApk.Availability availability) {
        this.a.set(availability);
    }
}
