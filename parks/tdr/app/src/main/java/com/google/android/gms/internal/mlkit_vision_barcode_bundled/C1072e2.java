package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1072e2 extends C1107l2 {
    C1072e2() {
        super(null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1107l2
    public final void a() {
        if (!k()) {
            for (int i = 0; i < c(); i++) {
                ((T0) ((C1077f2) g(i)).a()).h();
            }
            Iterator it = d().iterator();
            while (it.hasNext()) {
                ((T0) ((Map.Entry) it.next()).getKey()).h();
            }
        }
        super.a();
    }
}
