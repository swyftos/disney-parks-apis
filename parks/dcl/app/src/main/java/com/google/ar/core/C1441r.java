package com.google.ar.core;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.ar.core.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InstallActivity.java */
/* JADX INFO: loaded from: classes6.dex */
final class C1441r implements h {
    final /* synthetic */ AtomicReference a;

    C1441r(AtomicReference atomicReference) {
        this.a = atomicReference;
    }

    @Override // com.google.ar.core.h
    public final void a(ArCoreApk.Availability availability) {
        this.a.set(availability);
    }
}
