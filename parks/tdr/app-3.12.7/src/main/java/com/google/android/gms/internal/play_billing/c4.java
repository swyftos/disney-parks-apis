package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c4 {
    public static InterfaceFutureC3057s0 a(Z3 z10) {
        X3 x10 = new X3();
        b4 b4Var = new b4(x10);
        x10.f28914b = b4Var;
        x10.f28913a = z10.getClass();
        try {
            x10.f28913a = z10.a(x10);
            return b4Var;
        } catch (Exception e10) {
            b4Var.b(e10);
            return b4Var;
        }
    }
}
