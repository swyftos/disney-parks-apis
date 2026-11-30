package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class y2 {
    public static final boolean a;
    public static final nw5 b;
    public static final h66 c;
    public static final j64 d;
    public static final js4 e;
    public static final jc5 f;

    static {
        boolean z;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        a = z;
        if (z) {
            b = new nw5();
            c = new h66();
            d = ji4.b;
            e = m25.b;
            f = im5.b;
            return;
        }
        b = null;
        c = null;
        d = null;
        e = null;
        f = null;
    }
}
