package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3059s2 extends C3089y2 {
    C3059s2() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.C3089y2
    public final void a() {
        if (!j()) {
            for (int i10 = 0; i10 < c(); i10++) {
                Map.Entry entryG = g(i10);
                if (((InterfaceC3058s1) ((C3064t2) entryG).a()).e()) {
                    entryG.setValue(Collections.unmodifiableList((List) entryG.getValue()));
                }
            }
            for (Map.Entry entry : d()) {
                if (((InterfaceC3058s1) entry.getKey()).e()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
