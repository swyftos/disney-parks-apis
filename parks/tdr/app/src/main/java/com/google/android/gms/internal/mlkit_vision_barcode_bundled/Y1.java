package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Y1 implements Iterator {
    private final ArrayDeque a;
    private B0 b;

    /* synthetic */ Y1(D0 d0, X1 x1) {
        if (!(d0 instanceof C1052a2)) {
            this.a = null;
            this.b = (B0) d0;
            return;
        }
        C1052a2 c1052a2 = (C1052a2) d0;
        ArrayDeque arrayDeque = new ArrayDeque(c1052a2.j());
        this.a = arrayDeque;
        arrayDeque.push(c1052a2);
        this.b = b(c1052a2.d);
    }

    private final B0 b(D0 d0) {
        while (d0 instanceof C1052a2) {
            C1052a2 c1052a2 = (C1052a2) d0;
            this.a.push(c1052a2);
            d0 = c1052a2.d;
        }
        return (B0) d0;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final B0 next() {
        B0 b0B;
        B0 b0 = this.b;
        if (b0 == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.a;
            b0B = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            b0B = b(((C1052a2) this.a.pop()).e);
        } while (b0B.h() == 0);
        this.b = b0B;
        return b0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
