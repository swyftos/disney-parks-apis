package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class R0 extends Q0 {
    R0() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.Q0
    final void a(Object obj) {
        ((AbstractC1056b1) obj).zzb.g();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.Q0
    final void b(E2 e2, Map.Entry entry) throws IOException {
        C1061c1 c1061c1 = (C1061c1) entry.getKey();
        C2 c2 = C2.b;
        switch (c1061c1.b.ordinal()) {
            case 0:
                e2.g(c1061c1.a, ((Double) entry.getValue()).doubleValue());
                break;
            case 1:
                e2.o(c1061c1.a, ((Float) entry.getValue()).floatValue());
                break;
            case 2:
                e2.c(c1061c1.a, ((Long) entry.getValue()).longValue());
                break;
            case 3:
                e2.H(c1061c1.a, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                e2.f(c1061c1.a, ((Integer) entry.getValue()).intValue());
                break;
            case 5:
                e2.r(c1061c1.a, ((Long) entry.getValue()).longValue());
                break;
            case 6:
                e2.k(c1061c1.a, ((Integer) entry.getValue()).intValue());
                break;
            case 7:
                e2.b(c1061c1.a, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 8:
                e2.s(c1061c1.a, (String) entry.getValue());
                break;
            case 9:
                e2.K(c1061c1.a, entry.getValue(), Q1.a().b(entry.getValue().getClass()));
                break;
            case 10:
                e2.I(c1061c1.a, entry.getValue(), Q1.a().b(entry.getValue().getClass()));
                break;
            case 11:
                e2.J(c1061c1.a, (D0) entry.getValue());
                break;
            case 12:
                e2.z(c1061c1.a, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                e2.f(c1061c1.a, ((Integer) entry.getValue()).intValue());
                break;
            case 14:
                e2.w(c1061c1.a, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                e2.C(c1061c1.a, ((Long) entry.getValue()).longValue());
                break;
            case 16:
                e2.x(c1061c1.a, ((Integer) entry.getValue()).intValue());
                break;
            case 17:
                e2.u(c1061c1.a, ((Long) entry.getValue()).longValue());
                break;
        }
    }
}
