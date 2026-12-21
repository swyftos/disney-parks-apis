package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class K2 implements Serializable {
    K2() {
    }

    public static K2 c() {
        return I2.f27135a;
    }

    public static K2 d(Object obj) {
        return new L2(obj);
    }

    public abstract Object a();

    public abstract boolean b();
}
