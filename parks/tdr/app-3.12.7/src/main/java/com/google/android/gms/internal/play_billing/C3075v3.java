package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3075v3 extends AbstractC3062t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f29264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f29265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f29266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f29267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f29268e;

    C3075v3(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(null);
        this.f29264a = atomicReferenceFieldUpdater;
        this.f29265b = atomicReferenceFieldUpdater2;
        this.f29266c = atomicReferenceFieldUpdater3;
        this.f29267d = atomicReferenceFieldUpdater4;
        this.f29268e = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3062t0
    final void a(U3 u10, U3 u11) {
        this.f29265b.lazySet(u10, u11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3062t0
    final void b(U3 u10, Thread thread) {
        this.f29264a.lazySet(u10, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3062t0
    final boolean c(W3 w10, C3069u2 c3069u2, C3069u2 c3069u3) {
        return U2.a(this.f29267d, w10, c3069u2, c3069u3);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3062t0
    final boolean d(W3 w10, Object obj, Object obj2) {
        return U2.a(this.f29268e, w10, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3062t0
    final boolean e(W3 w10, U3 u10, U3 u11) {
        return U2.a(this.f29266c, w10, u10, u11);
    }
}
