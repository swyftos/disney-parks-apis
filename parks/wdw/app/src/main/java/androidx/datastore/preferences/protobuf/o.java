package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile o f7548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final o f7549c = new o(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, x.e<?, ?>> f7550a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f7551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7552b;

        a(Object obj, int i6) {
            this.f7551a = obj;
            this.f7552b = i6;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f7551a == aVar.f7551a && this.f7552b == aVar.f7552b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f7551a) * 65535) + this.f7552b;
        }
    }

    o() {
        this.f7550a = new HashMap();
    }

    public static o b() {
        o oVarA;
        if (c1.f7428d) {
            return f7549c;
        }
        o oVar = f7548b;
        if (oVar != null) {
            return oVar;
        }
        synchronized (o.class) {
            try {
                oVarA = f7548b;
                if (oVarA == null) {
                    oVarA = n.a();
                    f7548b = oVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVarA;
    }

    public <ContainingType extends r0> x.e<ContainingType, ?> a(ContainingType containingtype, int i6) {
        return (x.e) this.f7550a.get(new a(containingtype, i6));
    }

    o(boolean z5) {
        this.f7550a = Collections.EMPTY_MAP;
    }
}
