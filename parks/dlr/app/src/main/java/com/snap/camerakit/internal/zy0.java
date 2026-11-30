package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class zy0 {
    public static final yo0 a = new yo0();
    public static final yo0 b;

    static {
        yo0 yo0Var = null;
        try {
            yo0Var = (yo0) Class.forName("com.google.protobuf.b0").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = yo0Var;
    }
}
