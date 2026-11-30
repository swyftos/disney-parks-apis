package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class rm2 {
    public static final mc2 a;
    public static final mc2 b;

    static {
        mc2 mc2Var = null;
        try {
            mc2Var = (mc2) Class.forName("com.google.protobuf.t1").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = mc2Var;
        b = new mc2();
    }
}
