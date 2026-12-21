package com.google.ar.core;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.ar.core.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InstallActivity.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class C0088r implements h {
    final /* synthetic */ AtomicReference a;

    C0088r(AtomicReference atomicReference) {
        this.a = atomicReference;
    }

    @Override // com.google.ar.core.h
    public final void a(ArCoreApk.Availability availability) {
        this.a.set(availability);
    }
}
