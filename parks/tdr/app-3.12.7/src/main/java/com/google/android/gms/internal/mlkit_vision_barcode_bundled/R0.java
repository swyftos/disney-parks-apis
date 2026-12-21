package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class R0 extends Q0 {
    R0() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.Q0
    final void a(Object obj) {
        ((AbstractC2845b1) obj).zzb.g();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.Q0
    final void b(E2 e10, Map.Entry entry) throws IOException {
        C2850c1 c2850c1 = (C2850c1) entry.getKey();
        C2 c10 = C2.f27747b;
        switch (c2850c1.f27930b.ordinal()) {
            case 0:
                e10.g(c2850c1.f27929a, ((Double) entry.getValue()).doubleValue());
                break;
            case 1:
                e10.o(c2850c1.f27929a, ((Float) entry.getValue()).floatValue());
                break;
            case 2:
                e10.c(c2850c1.f27929a, ((Long) entry.getValue()).longValue());
                break;
            case 3:
                e10.H(c2850c1.f27929a, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                e10.f(c2850c1.f27929a, ((Integer) entry.getValue()).intValue());
                break;
            case 5:
                e10.r(c2850c1.f27929a, ((Long) entry.getValue()).longValue());
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                e10.k(c2850c1.f27929a, ((Integer) entry.getValue()).intValue());
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                e10.b(c2850c1.f27929a, ((Boolean) entry.getValue()).booleanValue());
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                e10.s(c2850c1.f27929a, (String) entry.getValue());
                break;
            case 9:
                e10.K(c2850c1.f27929a, entry.getValue(), Q1.a().b(entry.getValue().getClass()));
                break;
            case 10:
                e10.I(c2850c1.f27929a, entry.getValue(), Q1.a().b(entry.getValue().getClass()));
                break;
            case 11:
                e10.J(c2850c1.f27929a, (D0) entry.getValue());
                break;
            case 12:
                e10.z(c2850c1.f27929a, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                e10.f(c2850c1.f27929a, ((Integer) entry.getValue()).intValue());
                break;
            case 14:
                e10.w(c2850c1.f27929a, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                e10.C(c2850c1.f27929a, ((Long) entry.getValue()).longValue());
                break;
            case 16:
                e10.x(c2850c1.f27929a, ((Integer) entry.getValue()).intValue());
                break;
            case 17:
                e10.u(c2850c1.f27929a, ((Long) entry.getValue()).longValue());
                break;
        }
    }
}
