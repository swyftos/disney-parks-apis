package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Y extends X {
    private static final AtomicReferenceFieldUpdater<C1184b0, Thread> a = AtomicReferenceFieldUpdater.newUpdater(C1184b0.class, Thread.class, "a");
    private static final AtomicReferenceFieldUpdater<C1184b0, C1184b0> b = AtomicReferenceFieldUpdater.newUpdater(C1184b0.class, C1184b0.class, "b");
    private static final AtomicReferenceFieldUpdater<? super AbstractC1189c0<?>, C1184b0> c = AtomicReferenceFieldUpdater.newUpdater(AbstractC1189c0.class, C1184b0.class, "c");
    private static final AtomicReferenceFieldUpdater<? super AbstractC1189c0<?>, U> d = AtomicReferenceFieldUpdater.newUpdater(AbstractC1189c0.class, U.class, "b");
    private static final AtomicReferenceFieldUpdater<? super AbstractC1189c0<?>, Object> e = AtomicReferenceFieldUpdater.newUpdater(AbstractC1189c0.class, Object.class, "a");

    /* synthetic */ Y(C1214h0 c1214h0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final U a(AbstractC1189c0 abstractC1189c0, U u) {
        return d.getAndSet(abstractC1189c0, u);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final C1184b0 b(AbstractC1189c0 abstractC1189c0, C1184b0 c1184b0) {
        return c.getAndSet(abstractC1189c0, c1184b0);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final void c(C1184b0 c1184b0, C1184b0 c1184b1) {
        b.lazySet(c1184b0, c1184b1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.X
    public final void d(C1184b0 c1184b0, Thread thread) {
        a.lazySet(c1184b0, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean e(AbstractC1189c0 abstractC1189c0, U u, U u2) {
        return C1194d0.a(d, abstractC1189c0, u, u2);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean f(AbstractC1189c0 abstractC1189c0, Object obj, Object obj2) {
        return C1194d0.a(e, abstractC1189c0, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean g(AbstractC1189c0 abstractC1189c0, C1184b0 c1184b0, C1184b0 c1184b1) {
        return C1194d0.a(c, abstractC1189c0, c1184b0, c1184b1);
    }
}
