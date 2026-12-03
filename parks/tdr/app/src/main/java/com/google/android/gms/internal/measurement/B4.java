package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class B4 extends M4 {
    B4(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.measurement.M4
    public final void a() {
        if (!k()) {
            for (int i = 0; i < b(); i++) {
                Map.Entry entryG = g(i);
                if (((InterfaceC1046z3) entryG.getKey()).c()) {
                    entryG.setValue(Collections.unmodifiableList((List) entryG.getValue()));
                }
            }
            for (Map.Entry entry : c()) {
                if (((InterfaceC1046z3) entry.getKey()).c()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
