package dg0;

import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class l5 {
    public static volatile l5 c;
    public final x4 a;
    public final HashMap b = new HashMap();

    public l5() {
        this.a = null;
        x4 x4Var = new x4("IntentDataIO");
        this.a = x4Var;
        x4Var.start();
    }

    public static l5 a() {
        if (c == null) {
            synchronized (l5.class) {
                try {
                    if (c == null) {
                        c = new l5();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }
}
