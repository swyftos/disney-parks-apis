package gi0;

import di0.e;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    private static final b a;

    static {
        a = e.c() < 9 ? new a() : new c();
    }

    public static b a() {
        return a;
    }

    public abstract void b(AccessibleObject accessibleObject);
}
