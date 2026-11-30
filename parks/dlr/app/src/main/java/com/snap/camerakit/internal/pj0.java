package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class pj0 {
    public static final p90 a;
    public static final p90 b;

    static {
        p90 p90Var = null;
        try {
            p90Var = (p90) Class.forName("com.google.protobuf.e1").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = p90Var;
        b = new p90();
    }
}
