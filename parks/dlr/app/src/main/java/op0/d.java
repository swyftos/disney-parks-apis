package op0;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import op0.a;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class d<A extends a> {
    private final Logger a;
    private String b;
    private final Map<String, A> c = new LinkedHashMap();

    public d(String str, Class<A> cls) {
        this.b = str;
        this.a = LoggerFactory.getLogger(getClass().getName() + "->" + cls.getSimpleName());
    }

    private boolean c(A a) {
        try {
            return a.isAvailable();
        } catch (Throwable th) {
            this.a.debug("Unexpected problem checking for availability of " + a.h() + " algorithm: " + yp0.b.a(th));
            return false;
        }
    }

    public A a(String str) throws yp0.e {
        A a = this.c.get(str);
        if (a != null) {
            return a;
        }
        throw new yp0.e(str + " is an unknown, unsupported or unavailable " + this.b + " algorithm (not one of " + b() + ").");
    }

    public Set<String> b() {
        return Collections.unmodifiableSet(this.c.keySet());
    }

    public void d(A a) {
        String strH = a.h();
        if (!c(a)) {
            this.a.debug("{} is unavailable so will not be registered for {} algorithms.", strH, this.b);
        } else {
            this.c.put(strH, a);
            this.a.debug("{} registered for {} algorithm {}", a, this.b, strH);
        }
    }
}
