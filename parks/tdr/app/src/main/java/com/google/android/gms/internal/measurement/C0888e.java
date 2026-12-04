package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0888e implements Iterator {
    private int a = 0;
    final /* synthetic */ C0896f b;

    C0888e(C0896f c0896f) {
        this.b = c0896f;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b.s();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.a < this.b.s()) {
            C0896f c0896f = this.b;
            int i = this.a;
            this.a = i + 1;
            return c0896f.t(i);
        }
        throw new NoSuchElementException("Out of bounds index: " + this.a);
    }
}
