package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class V1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f27905a = new ArrayDeque();

    /* synthetic */ V1(U1 u10) {
    }

    static /* bridge */ /* synthetic */ D0 a(V1 v10, D0 d10, D0 d11) {
        v10.b(d10);
        v10.b(d11);
        D0 c2841a2 = (D0) v10.f27905a.pop();
        while (!v10.f27905a.isEmpty()) {
            c2841a2 = new C2841a2((D0) v10.f27905a.pop(), c2841a2);
        }
        return c2841a2;
    }

    private final void b(D0 d10) {
        Z1 z10;
        if (!d10.k()) {
            if (!(d10 instanceof C2841a2)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(d10.getClass())));
            }
            C2841a2 c2841a2 = (C2841a2) d10;
            b(c2841a2.f27923d);
            b(c2841a2.f27924e);
            return;
        }
        int iC = c(d10.h());
        ArrayDeque arrayDeque = this.f27905a;
        int iK = C2841a2.K(iC + 1);
        if (arrayDeque.isEmpty() || ((D0) this.f27905a.peek()).h() >= iK) {
            this.f27905a.push(d10);
            return;
        }
        int iK2 = C2841a2.K(iC);
        D0 c2841a3 = (D0) this.f27905a.pop();
        while (true) {
            z10 = null;
            if (this.f27905a.isEmpty() || ((D0) this.f27905a.peek()).h() >= iK2) {
                break;
            } else {
                c2841a3 = new C2841a2((D0) this.f27905a.pop(), c2841a3);
            }
        }
        C2841a2 c2841a4 = new C2841a2(c2841a3, d10);
        while (!this.f27905a.isEmpty()) {
            int iC2 = c(c2841a4.h()) + 1;
            ArrayDeque arrayDeque2 = this.f27905a;
            if (((D0) arrayDeque2.peek()).h() >= C2841a2.K(iC2)) {
                break;
            } else {
                c2841a4 = new C2841a2((D0) this.f27905a.pop(), c2841a4);
            }
        }
        this.f27905a.push(c2841a4);
    }

    private static final int c(int i10) {
        int iBinarySearch = Arrays.binarySearch(C2841a2.f27921h, i10);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }
}
