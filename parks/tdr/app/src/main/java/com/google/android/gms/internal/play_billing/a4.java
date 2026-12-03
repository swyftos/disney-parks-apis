package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class a4 extends W3 {
    final /* synthetic */ b4 h;

    a4(b4 b4Var) {
        Objects.requireNonNull(b4Var);
        this.h = b4Var;
    }

    @Override // com.google.android.gms.internal.play_billing.W3
    protected final String a() {
        X3 x3 = (X3) this.h.a.get();
        if (x3 == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + String.valueOf(x3.a) + "]";
    }
}
