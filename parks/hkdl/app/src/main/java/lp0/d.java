package lp0;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import lp0.a;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class d<A extends a> {
    private final dq0.c a;
    private String b;
    private final Map<String, A> c = new LinkedHashMap();

    public d(String str, Class<A> cls) {
        this.b = str;
        this.a = dq0.e.m(getClass().getName() + "->" + cls.getSimpleName());
    }

    private boolean c(A a) {
        try {
            return a.isAvailable();
        } catch (Throwable th) {
            this.a.debug("Unexpected problem checking for availability of " + a.f() + " algorithm: " + vp0.b.a(th));
            return false;
        }
    }

    public A a(String str) throws vp0.e {
        A a = this.c.get(str);
        if (a != null) {
            return a;
        }
        throw new vp0.e(str + " is an unknown, unsupported or unavailable " + this.b + " algorithm (not one of " + b() + ").");
    }

    public Set<String> b() {
        return Collections.unmodifiableSet(this.c.keySet());
    }

    public void d(A a) {
        String strF = a.f();
        if (!c(a)) {
            this.a.a("{} is unavailable so will not be registered for {} algorithms.", strF, this.b);
        } else {
            this.c.put(strF, a);
            this.a.u("{} registered for {} algorithm {}", a, this.b, strF);
        }
    }
}
