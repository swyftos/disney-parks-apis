package xg0;

import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class k5 {
    public static volatile k5 c;
    public final w4 a;
    public final HashMap b = new HashMap();

    public k5() {
        this.a = null;
        w4 w4Var = new w4("IntentDataIO");
        this.a = w4Var;
        w4Var.start();
    }

    public static k5 a() {
        if (c == null) {
            synchronized (k5.class) {
                try {
                    if (c == null) {
                        c = new k5();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }
}
