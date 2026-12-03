package com.google.android.gms.measurement.internal;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1408s implements Iterator {
    final Iterator a;
    final /* synthetic */ C1413t b;

    C1408s(C1413t c1413t) {
        this.b = c1413t;
        this.a = c1413t.a.keySet().iterator();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return (String) this.a.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
