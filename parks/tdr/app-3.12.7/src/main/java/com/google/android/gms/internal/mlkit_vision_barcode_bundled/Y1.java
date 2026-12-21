package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Y1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f27912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private B0 f27913b;

    /* synthetic */ Y1(D0 d10, X1 x10) {
        if (!(d10 instanceof C2841a2)) {
            this.f27912a = null;
            this.f27913b = (B0) d10;
            return;
        }
        C2841a2 c2841a2 = (C2841a2) d10;
        ArrayDeque arrayDeque = new ArrayDeque(c2841a2.j());
        this.f27912a = arrayDeque;
        arrayDeque.push(c2841a2);
        this.f27913b = b(c2841a2.f27923d);
    }

    private final B0 b(D0 d10) {
        while (d10 instanceof C2841a2) {
            C2841a2 c2841a2 = (C2841a2) d10;
            this.f27912a.push(c2841a2);
            d10 = c2841a2.f27923d;
        }
        return (B0) d10;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final B0 next() {
        B0 b0B;
        B0 b10 = this.f27913b;
        if (b10 == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.f27912a;
            b0B = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            b0B = b(((C2841a2) this.f27912a.pop()).f27924e);
        } while (b0B.h() == 0);
        this.f27913b = b0B;
        return b10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27913b != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
