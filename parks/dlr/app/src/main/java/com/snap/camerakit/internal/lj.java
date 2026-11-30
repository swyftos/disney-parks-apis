package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lj {
    public static volatile lj a;
    public static final lj b = new lj();

    public static lj a() {
        lj ljVar;
        lj ljVar2 = a;
        if (ljVar2 != null) {
            return ljVar2;
        }
        synchronized (lj.class) {
            ljVar = a;
            if (ljVar == null) {
                Class cls = h9.a;
                lj ljVar3 = null;
                if (cls != null) {
                    try {
                        ljVar3 = (lj) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                ljVar = ljVar3 != null ? ljVar3 : b;
                a = ljVar;
            }
        }
        return ljVar;
    }
}
