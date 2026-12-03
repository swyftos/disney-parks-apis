package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1286v3 extends AbstractC1273t0 {
    final AtomicReferenceFieldUpdater a;
    final AtomicReferenceFieldUpdater b;
    final AtomicReferenceFieldUpdater c;
    final AtomicReferenceFieldUpdater d;
    final AtomicReferenceFieldUpdater e;

    C1286v3(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(null);
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1273t0
    final void a(U3 u3, U3 u9) {
        this.b.lazySet(u3, u9);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1273t0
    final void b(U3 u3, Thread thread) {
        this.a.lazySet(u3, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1273t0
    final boolean c(W3 w3, C1280u2 c1280u2, C1280u2 c1280u3) {
        return U2.a(this.d, w3, c1280u2, c1280u3);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1273t0
    final boolean d(W3 w3, Object obj, Object obj2) {
        return U2.a(this.e, w3, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1273t0
    final boolean e(W3 w3, U3 u3, U3 u9) {
        return U2.a(this.c, w3, u3, u9);
    }
}
