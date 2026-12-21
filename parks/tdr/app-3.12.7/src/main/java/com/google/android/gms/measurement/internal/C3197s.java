package com.google.android.gms.measurement.internal;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3197s implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f30284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C3202t f30285b;

    C3197s(C3202t c3202t) {
        this.f30285b = c3202t;
        this.f30284a = c3202t.f30301a.keySet().iterator();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return (String) this.f30284a.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f30284a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
