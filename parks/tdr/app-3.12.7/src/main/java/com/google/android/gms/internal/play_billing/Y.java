package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Y extends X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater<C2973b0, Thread> f28917a = AtomicReferenceFieldUpdater.newUpdater(C2973b0.class, Thread.class, "a");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater<C2973b0, C2973b0> f28918b = AtomicReferenceFieldUpdater.newUpdater(C2973b0.class, C2973b0.class, "b");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater<? super AbstractC2978c0<?>, C2973b0> f28919c = AtomicReferenceFieldUpdater.newUpdater(AbstractC2978c0.class, C2973b0.class, "c");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater<? super AbstractC2978c0<?>, U> f28920d = AtomicReferenceFieldUpdater.newUpdater(AbstractC2978c0.class, U.class, "b");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater<? super AbstractC2978c0<?>, Object> f28921e = AtomicReferenceFieldUpdater.newUpdater(AbstractC2978c0.class, Object.class, "a");

    /* synthetic */ Y(C3003h0 c3003h0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final U a(AbstractC2978c0 abstractC2978c0, U u10) {
        return f28920d.getAndSet(abstractC2978c0, u10);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final C2973b0 b(AbstractC2978c0 abstractC2978c0, C2973b0 c2973b0) {
        return f28919c.getAndSet(abstractC2978c0, c2973b0);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final void c(C2973b0 c2973b0, C2973b0 c2973b1) {
        f28918b.lazySet(c2973b0, c2973b1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.X
    public final void d(C2973b0 c2973b0, Thread thread) {
        f28917a.lazySet(c2973b0, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean e(AbstractC2978c0 abstractC2978c0, U u10, U u11) {
        return C2983d0.a(f28920d, abstractC2978c0, u10, u11);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean f(AbstractC2978c0 abstractC2978c0, Object obj, Object obj2) {
        return C2983d0.a(f28921e, abstractC2978c0, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean g(AbstractC2978c0 abstractC2978c0, C2973b0 c2973b0, C2973b0 c2973b1) {
        return C2983d0.a(f28919c, abstractC2978c0, c2973b0, c2973b1);
    }
}
