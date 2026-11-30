package com.google.ar.core;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
final class i0 implements y {
    final /* synthetic */ AtomicReference a;

    i0(AtomicReference atomicReference) {
        this.a = atomicReference;
    }

    @Override // com.google.ar.core.y
    public final void a(ArCoreApk.Availability availability) {
        this.a.set(availability);
    }
}
