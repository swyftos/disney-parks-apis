package com.snap.camerakit.internal;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class x42 {
    public static final Logger a = Logger.getLogger(x42.class.getName());
    public static final x42 b = new x42();

    public static x42 c() {
        ((dy5) pk1.a).getClass();
        x42 x42Var = (x42) dy5.b.get();
        if (x42Var == null) {
            x42Var = b;
        }
        return x42Var == null ? b : x42Var;
    }

    public final x42 a() {
        ((dy5) pk1.a).getClass();
        ThreadLocal threadLocal = dy5.b;
        x42 x42Var = (x42) threadLocal.get();
        if (x42Var == null) {
            x42Var = b;
        }
        threadLocal.set(this);
        return x42Var == null ? b : x42Var;
    }

    public final void b(x42 x42Var) {
        if (x42Var == null) {
            throw new NullPointerException("toAttach");
        }
        ((dy5) pk1.a).getClass();
        ThreadLocal threadLocal = dy5.b;
        x42 x42Var2 = (x42) threadLocal.get();
        if (x42Var2 == null) {
            x42Var2 = b;
        }
        if (x42Var2 != this) {
            dy5.a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (x42Var != b) {
            threadLocal.set(x42Var);
        } else {
            threadLocal.set(null);
        }
    }
}
