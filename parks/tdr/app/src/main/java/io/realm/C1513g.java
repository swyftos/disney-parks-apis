package io.realm;

import io.realm.internal.OsObjectStore;
import io.realm.internal.Util;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: io.realm.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectionUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1513g {
    static boolean a(AbstractC1477a abstractC1477a, Z z, String str, String str2) {
        if (!(z instanceof io.realm.internal.o)) {
            return true;
        }
        io.realm.internal.o oVar = (io.realm.internal.o) z;
        if (!(oVar instanceof DynamicRealmObject)) {
            if (oVar.wd().f() == null || !oVar.wd().e().getPath().equals(abstractC1477a.getPath())) {
                return true;
            }
            if (abstractC1477a == oVar.wd().e()) {
                return false;
            }
            throw new IllegalArgumentException("Cannot pass an object from another Realm instance.");
        }
        if (oVar.wd().e() != abstractC1477a) {
            if (abstractC1477a.b == oVar.wd().e().b) {
                throw new IllegalArgumentException("Cannot pass DynamicRealmObject between Realm instances.");
            }
            throw new IllegalStateException("Cannot pass an object to a Realm instance created in another thread.");
        }
        String strGn = ((DynamicRealmObject) z).gn();
        if (str.equals(N.class.getCanonicalName()) || str.equals(strGn)) {
            return false;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "The object has a different type from %s's. Type of the %s is '%s', type of object is '%s'.", str2, str2, str, strGn));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E extends Z> E b(AbstractC1477a abstractC1477a, E e) {
        M m = (M) abstractC1477a;
        return OsObjectStore.c(m.Z(), m.U().n().m(e.getClass())) != null ? (E) m.b1(e, new EnumC1610u[0]) : (E) m.Z0(e, new EnumC1610u[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static N c(AbstractC1477a abstractC1477a, N n) {
        if (n.c() == N.a.OBJECT) {
            Class<?> clsD = n.d();
            Z zA = n.a(clsD);
            if (zA instanceof io.realm.internal.o) {
                io.realm.internal.o oVar = (io.realm.internal.o) zA;
                if (oVar instanceof DynamicRealmObject) {
                    if (oVar.wd().e() != abstractC1477a) {
                        if (abstractC1477a.b == oVar.wd().e().b) {
                            throw new IllegalArgumentException("Cannot copy DynamicRealmObject between Realm instances.");
                        }
                        throw new IllegalStateException("Cannot copy an object to a Realm instance created in another thread.");
                    }
                } else {
                    if (abstractC1477a.Y().k(clsD).p()) {
                        throw new IllegalArgumentException("Embedded objects are not supported by RealmAny.");
                    }
                    if (oVar.wd().f() != null && oVar.wd().e().getPath().equals(abstractC1477a.getPath())) {
                        if (abstractC1477a != oVar.wd().e()) {
                            throw new IllegalArgumentException("Cannot copy an object from another Realm instance.");
                        }
                    }
                }
            }
            return N.e(b(abstractC1477a, zA));
        }
        return n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean d(AbstractC1477a abstractC1477a, Z z) {
        if (abstractC1477a instanceof M) {
            return abstractC1477a.Y().k(z.getClass()).p();
        }
        return abstractC1477a.Y().l(((DynamicRealmObject) z).gn()).p();
    }

    static void e(M m, Z z, long j) {
        io.realm.internal.p pVarN = m.U().n();
        Class<? extends Z> clsC = Util.c(z.getClass());
        pVarN.x(m, z, pVarN.v(clsC, m, m.n1(clsC).v(j), m.Y().h(clsC), true, Collections.EMPTY_LIST), new HashMap(), Collections.EMPTY_SET);
    }
}
