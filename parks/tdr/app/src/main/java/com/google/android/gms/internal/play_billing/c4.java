package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c4 {
    public static InterfaceFutureC1268s0 a(Z3 z3) {
        X3 x3 = new X3();
        b4 b4Var = new b4(x3);
        x3.b = b4Var;
        x3.a = z3.getClass();
        try {
            x3.a = z3.a(x3);
            return b4Var;
        } catch (Exception e) {
            b4Var.c(e);
            return b4Var;
        }
    }
}
