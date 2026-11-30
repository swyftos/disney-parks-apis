package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile o f7731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final o f7732c = new o(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, x.e<?, ?>> f7733a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f7734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7735b;

        a(Object obj, int i6) {
            this.f7734a = obj;
            this.f7735b = i6;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f7734a == aVar.f7734a && this.f7735b == aVar.f7735b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f7734a) * 65535) + this.f7735b;
        }
    }

    o() {
        this.f7733a = new HashMap();
    }

    public static o b() {
        o oVarA;
        if (c1.f7611d) {
            return f7732c;
        }
        o oVar = f7731b;
        if (oVar != null) {
            return oVar;
        }
        synchronized (o.class) {
            try {
                oVarA = f7731b;
                if (oVarA == null) {
                    oVarA = n.a();
                    f7731b = oVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVarA;
    }

    public <ContainingType extends r0> x.e<ContainingType, ?> a(ContainingType containingtype, int i6) {
        return (x.e) this.f7733a.get(new a(containingtype, i6));
    }

    o(boolean z5) {
        this.f7733a = Collections.EMPTY_MAP;
    }
}
