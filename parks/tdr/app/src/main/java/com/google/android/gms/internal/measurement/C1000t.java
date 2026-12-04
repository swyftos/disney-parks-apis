package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1000t implements Iterator {
    private int a = 0;
    final /* synthetic */ C1007u b;

    C1000t(C1007u c1007u) {
        this.b = c1007u;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b.a.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i = this.a;
        C1007u c1007u = this.b;
        if (i >= c1007u.a.length()) {
            throw new NoSuchElementException();
        }
        String str = c1007u.a;
        this.a = i + 1;
        return new C1007u(String.valueOf(str.charAt(i)));
    }
}
