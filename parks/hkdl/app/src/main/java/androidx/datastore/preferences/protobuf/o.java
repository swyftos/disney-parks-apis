package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile o f7813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final o f7814c = new o(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, x.e<?, ?>> f7815a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f7816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7817b;

        a(Object obj, int i6) {
            this.f7816a = obj;
            this.f7817b = i6;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f7816a == aVar.f7816a && this.f7817b == aVar.f7817b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f7816a) * 65535) + this.f7817b;
        }
    }

    o() {
        this.f7815a = new HashMap();
    }

    public static o b() {
        o oVarA;
        if (c1.f7693d) {
            return f7814c;
        }
        o oVar = f7813b;
        if (oVar != null) {
            return oVar;
        }
        synchronized (o.class) {
            try {
                oVarA = f7813b;
                if (oVarA == null) {
                    oVarA = n.a();
                    f7813b = oVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVarA;
    }

    public <ContainingType extends r0> x.e<ContainingType, ?> a(ContainingType containingtype, int i6) {
        return (x.e) this.f7815a.get(new a(containingtype, i6));
    }

    o(boolean z6) {
        this.f7815a = Collections.EMPTY_MAP;
    }
}
