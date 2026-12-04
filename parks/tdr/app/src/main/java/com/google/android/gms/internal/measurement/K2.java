package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class K2 implements Serializable {
    K2() {
    }

    public static K2 c() {
        return I2.a;
    }

    public static K2 d(Object obj) {
        return new L2(obj);
    }

    public abstract Object a();

    public abstract boolean b();
}
