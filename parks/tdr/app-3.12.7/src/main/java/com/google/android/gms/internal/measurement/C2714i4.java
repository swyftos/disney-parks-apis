package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2714i4 {
    C2714i4() {
    }

    public static final int a(int i10, Object obj, Object obj2) {
        C2706h4 c2706h4 = (C2706h4) obj;
        if (c2706h4.isEmpty()) {
            return 0;
        }
        Iterator it = c2706h4.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object b(Object obj, Object obj2) {
        C2706h4 c2706h4D = (C2706h4) obj;
        C2706h4 c2706h4 = (C2706h4) obj2;
        if (!c2706h4.isEmpty()) {
            if (!c2706h4D.g()) {
                c2706h4D = c2706h4D.d();
            }
            c2706h4D.f(c2706h4);
        }
        return c2706h4D;
    }
}
