package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1270s2 extends C1300y2 {
    C1270s2() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.C1300y2
    public final void a() {
        if (!k()) {
            for (int i = 0; i < c(); i++) {
                Map.Entry entryG = g(i);
                if (((InterfaceC1269s1) ((C1275t2) entryG).a()).e()) {
                    entryG.setValue(Collections.unmodifiableList((List) entryG.getValue()));
                }
            }
            for (Map.Entry entry : d()) {
                if (((InterfaceC1269s1) entry.getKey()).e()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
