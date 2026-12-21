package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class T4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f27289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ U4 f27290b;

    T4(U4 u10) {
        this.f27290b = u10;
        this.f27289a = u10.f27296a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27289a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f27289a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
