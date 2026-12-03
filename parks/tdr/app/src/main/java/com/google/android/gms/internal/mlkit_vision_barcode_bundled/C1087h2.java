package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1087h2 implements Iterator {
    private int a = -1;
    private boolean b;
    private Iterator c;
    final /* synthetic */ C1107l2 d;

    /* synthetic */ C1087h2(C1107l2 c1107l2, C1082g2 c1082g2) {
        this.d = c1107l2;
    }

    private final Iterator a() {
        if (this.c == null) {
            this.c = this.d.c.entrySet().iterator();
        }
        return this.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a + 1;
        C1107l2 c1107l2 = this.d;
        if (i >= c1107l2.b) {
            return !c1107l2.c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        C1107l2 c1107l2 = this.d;
        return i < c1107l2.b ? (C1077f2) c1107l2.a[i] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.b = false;
        this.d.p();
        int i = this.a;
        C1107l2 c1107l2 = this.d;
        if (i >= c1107l2.b) {
            a().remove();
        } else {
            this.a = i - 1;
            c1107l2.n(i);
        }
    }
}
