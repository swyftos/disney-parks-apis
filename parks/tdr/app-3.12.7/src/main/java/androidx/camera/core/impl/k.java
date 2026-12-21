package androidx.camera.core.impl;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Config.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface k {

    /* JADX INFO: compiled from: Config.java */
    public static abstract class a<T> {
        a() {
        }

        public static <T> a<T> a(String str, Class<?> cls) {
            return b(str, cls, null);
        }

        public static <T> a<T> b(String str, Class<?> cls, Object obj) {
            return new C2274c(str, cls, obj);
        }

        public abstract String c();

        public abstract Object d();

        public abstract Class<T> e();
    }

    /* JADX INFO: compiled from: Config.java */
    public interface b {
        boolean a(a<?> aVar);
    }

    /* JADX INFO: compiled from: Config.java */
    public enum c {
        ALWAYS_OVERRIDE,
        HIGH_PRIORITY_REQUIRED,
        REQUIRED,
        OPTIONAL
    }

    static boolean C(c cVar, c cVar2) {
        c cVar3 = c.REQUIRED;
        return cVar == cVar3 && cVar2 == cVar3;
    }

    static void H(s sVar, k kVar, k kVar2, a<?> aVar) {
        if (!Objects.equals(aVar, q.f16880v)) {
            sVar.p(aVar, kVar2.h(aVar), kVar2.a(aVar));
            return;
        }
        J.c cVar = (J.c) kVar2.g(aVar, null);
        sVar.p(aVar, kVar2.h(aVar), p313y.n.a((J.c) kVar.g(aVar, null), cVar));
    }

    static k Q(k kVar, k kVar2) {
        if (kVar == null && kVar2 == null) {
            return t.Z();
        }
        s sVarC0 = kVar2 != null ? s.c0(kVar2) : s.b0();
        if (kVar != null) {
            Iterator<a<?>> it = kVar.e().iterator();
            while (it.hasNext()) {
                H(sVarC0, kVar2, kVar, it.next());
            }
        }
        return t.a0(sVarC0);
    }

    <ValueT> ValueT a(a<ValueT> aVar);

    boolean b(a<?> aVar);

    void c(String str, b bVar);

    <ValueT> ValueT d(a<ValueT> aVar, c cVar);

    Set<a<?>> e();

    Set<c> f(a<?> aVar);

    <ValueT> ValueT g(a<ValueT> aVar, ValueT valuet);

    c h(a<?> aVar);
}
