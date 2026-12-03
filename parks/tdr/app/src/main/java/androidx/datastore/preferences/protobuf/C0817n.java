package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0817n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile C0817n f8838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final C0817n f8839c = new C0817n(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, AbstractC0825w.e<?, ?>> f8840a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n$a */
    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f8841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f8842b;

        a(Object obj, int i5) {
            this.f8841a = obj;
            this.f8842b = i5;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f8841a == aVar.f8841a && this.f8842b == aVar.f8842b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f8841a) * 65535) + this.f8842b;
        }
    }

    C0817n() {
        this.f8840a = new HashMap();
    }

    public static C0817n b() {
        C0817n c0817nA;
        if (b0.f8741d) {
            return f8839c;
        }
        C0817n c0817n = f8838b;
        if (c0817n != null) {
            return c0817n;
        }
        synchronized (C0817n.class) {
            try {
                c0817nA = f8838b;
                if (c0817nA == null) {
                    c0817nA = C0816m.a();
                    f8838b = c0817nA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0817nA;
    }

    public <ContainingType extends P> AbstractC0825w.e<ContainingType, ?> a(ContainingType containingtype, int i5) {
        return (AbstractC0825w.e) this.f8840a.get(new a(containingtype, i5));
    }

    C0817n(boolean z4) {
        this.f8840a = Collections.EMPTY_MAP;
    }
}
