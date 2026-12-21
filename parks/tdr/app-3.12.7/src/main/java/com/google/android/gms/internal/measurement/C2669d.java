package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2669d implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f27394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f27395b;

    C2669d(C2685f c2685f, Iterator it, Iterator it2) {
        this.f27394a = it;
        this.f27395b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f27394a.hasNext()) {
            return true;
        }
        return this.f27395b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.f27394a.hasNext()) {
            return new C2796u(((Integer) this.f27394a.next()).toString());
        }
        if (this.f27395b.hasNext()) {
            return new C2796u((String) this.f27395b.next());
        }
        throw new NoSuchElementException();
    }
}
