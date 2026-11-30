package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class l25 {
    public static final oa4 a;

    static {
        Object obj;
        Class<?> cls;
        oa4 oa4Var;
        try {
            cls = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");
            obj = null;
        } catch (Throwable th) {
            obj = th;
            cls = null;
        }
        if (cls != null) {
            try {
                oa4Var = (oa4) cls.asSubclass(oa4.class).getConstructor(yn.class).newInstance(oa4.a);
            } catch (Throwable th2) {
                obj = th2;
                oa4Var = null;
            }
        } else {
            oa4Var = null;
        }
        if (oa4Var != null) {
            a = oa4Var;
        } else {
            a = new oa4();
        }
        if (obj != null) {
            try {
                if (Boolean.getBoolean("io.perfmark.PerfMark.debug")) {
                    Class<?> cls2 = Class.forName("java.util.logging.Logger");
                    Object objInvoke = cls2.getMethod("getLogger", String.class).invoke(null, l25.class.getName());
                    Class<?> cls3 = Class.forName("java.util.logging.Level");
                    cls2.getMethod("log", cls3, String.class, Throwable.class).invoke(objInvoke, cls3.getField("FINE").get(null), "Error during PerfMark.<clinit>", obj);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
