package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2290n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile C2290n f18190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final C2290n f18191c = new C2290n(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, AbstractC2298w.e<?, ?>> f18192a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n$a */
    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f18193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18194b;

        a(Object obj, int i10) {
            this.f18193a = obj;
            this.f18194b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f18193a == aVar.f18193a && this.f18194b == aVar.f18194b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f18193a) * 65535) + this.f18194b;
        }
    }

    C2290n() {
        this.f18192a = new HashMap();
    }

    public static C2290n b() {
        C2290n c2290nA;
        if (b0.f18093d) {
            return f18191c;
        }
        C2290n c2290n = f18190b;
        if (c2290n != null) {
            return c2290n;
        }
        synchronized (C2290n.class) {
            try {
                c2290nA = f18190b;
                if (c2290nA == null) {
                    c2290nA = C2289m.a();
                    f18190b = c2290nA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2290nA;
    }

    public <ContainingType extends P> AbstractC2298w.e<ContainingType, ?> a(ContainingType containingtype, int i10) {
        return (AbstractC2298w.e) this.f18192a.get(new a(containingtype, i10));
    }

    C2290n(boolean z10) {
        this.f18192a = Collections.EMPTY_MAP;
    }
}
