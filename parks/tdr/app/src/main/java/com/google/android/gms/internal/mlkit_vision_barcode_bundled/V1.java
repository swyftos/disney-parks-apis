package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class V1 {
    private final ArrayDeque a = new ArrayDeque();

    /* synthetic */ V1(U1 u1) {
    }

    static /* bridge */ /* synthetic */ D0 a(V1 v1, D0 d0, D0 d1) {
        v1.b(d0);
        v1.b(d1);
        D0 c1052a2 = (D0) v1.a.pop();
        while (!v1.a.isEmpty()) {
            c1052a2 = new C1052a2((D0) v1.a.pop(), c1052a2);
        }
        return c1052a2;
    }

    private final void b(D0 d0) {
        Z1 z1;
        if (!d0.k()) {
            if (!(d0 instanceof C1052a2)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(d0.getClass())));
            }
            C1052a2 c1052a2 = (C1052a2) d0;
            b(c1052a2.d);
            b(c1052a2.e);
            return;
        }
        int iC = c(d0.h());
        ArrayDeque arrayDeque = this.a;
        int iK = C1052a2.K(iC + 1);
        if (arrayDeque.isEmpty() || ((D0) this.a.peek()).h() >= iK) {
            this.a.push(d0);
            return;
        }
        int iK2 = C1052a2.K(iC);
        D0 c1052a3 = (D0) this.a.pop();
        while (true) {
            z1 = null;
            if (this.a.isEmpty() || ((D0) this.a.peek()).h() >= iK2) {
                break;
            } else {
                c1052a3 = new C1052a2((D0) this.a.pop(), c1052a3);
            }
        }
        C1052a2 c1052a4 = new C1052a2(c1052a3, d0);
        while (!this.a.isEmpty()) {
            int iC2 = c(c1052a4.h()) + 1;
            ArrayDeque arrayDeque2 = this.a;
            if (((D0) arrayDeque2.peek()).h() >= C1052a2.K(iC2)) {
                break;
            } else {
                c1052a4 = new C1052a2((D0) this.a.pop(), c1052a4);
            }
        }
        this.a.push(c1052a4);
    }

    private static final int c(int i) {
        int iBinarySearch = Arrays.binarySearch(C1052a2.h, i);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }
}
