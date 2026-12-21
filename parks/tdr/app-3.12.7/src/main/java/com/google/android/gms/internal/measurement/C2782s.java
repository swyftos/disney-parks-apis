package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2782s implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27604a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C2796u f27605b;

    C2782s(C2796u c2796u) {
        this.f27605b = c2796u;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27604a < this.f27605b.f27630a.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i10 = this.f27604a;
        if (i10 >= this.f27605b.f27630a.length()) {
            throw new NoSuchElementException();
        }
        this.f27604a = i10 + 1;
        return new C2796u(String.valueOf(i10));
    }
}
