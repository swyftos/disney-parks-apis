package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2861e2 extends C2896l2 {
    C2861e2() {
        super(null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2896l2
    public final void a() {
        if (!j()) {
            for (int i10 = 0; i10 < c(); i10++) {
                ((T0) ((C2866f2) g(i10)).a()).h();
            }
            Iterator it = d().iterator();
            while (it.hasNext()) {
                ((T0) ((Map.Entry) it.next()).getKey()).h();
            }
        }
        super.a();
    }
}
