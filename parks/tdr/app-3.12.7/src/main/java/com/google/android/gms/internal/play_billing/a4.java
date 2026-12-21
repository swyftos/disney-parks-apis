package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class a4 extends W3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ b4 f29072h;

    a4(b4 b4Var) {
        Objects.requireNonNull(b4Var);
        this.f29072h = b4Var;
    }

    @Override // com.google.android.gms.internal.play_billing.W3
    protected final String a() {
        X3 x10 = (X3) this.f29072h.f29079a.get();
        if (x10 == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + String.valueOf(x10.f28913a) + "]";
    }
}
