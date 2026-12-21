package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2789t implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27616a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C2796u f27617b;

    C2789t(C2796u c2796u) {
        this.f27617b = c2796u;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27616a < this.f27617b.f27630a.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i10 = this.f27616a;
        C2796u c2796u = this.f27617b;
        if (i10 >= c2796u.f27630a.length()) {
            throw new NoSuchElementException();
        }
        String str = c2796u.f27630a;
        this.f27616a = i10 + 1;
        return new C2796u(String.valueOf(str.charAt(i10)));
    }
}
