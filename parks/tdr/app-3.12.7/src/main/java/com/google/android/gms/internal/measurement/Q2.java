package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Q2 {
    public static M2 a(M2 m10) {
        if ((m10 instanceof O2) || (m10 instanceof N2)) {
            return m10;
        }
        return m10 instanceof Serializable ? new N2(m10) : new O2(m10);
    }

    public static M2 b(Object obj) {
        return new P2(obj);
    }
}
