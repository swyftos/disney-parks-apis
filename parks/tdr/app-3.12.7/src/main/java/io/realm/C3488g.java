package io.realm;

import io.realm.internal.OsObjectStore;
import io.realm.internal.Util;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: io.realm.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectionUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C3488g {
    static boolean a(AbstractC3452a abstractC3452a, Z z10, String str, String str2) {
        if (!(z10 instanceof io.realm.internal.o)) {
            return true;
        }
        io.realm.internal.o oVar = (io.realm.internal.o) z10;
        if (!(oVar instanceof DynamicRealmObject)) {
            if (oVar.Kd().f() == null || !oVar.Kd().e().getPath().equals(abstractC3452a.getPath())) {
                return true;
            }
            if (abstractC3452a == oVar.Kd().e()) {
                return false;
            }
            throw new IllegalArgumentException("Cannot pass an object from another Realm instance.");
        }
        if (oVar.Kd().e() != abstractC3452a) {
            if (abstractC3452a.f34658b == oVar.Kd().e().f34658b) {
                throw new IllegalArgumentException("Cannot pass DynamicRealmObject between Realm instances.");
            }
            throw new IllegalStateException("Cannot pass an object to a Realm instance created in another thread.");
        }
        String strMn = ((DynamicRealmObject) z10).Mn();
        if (str.equals(N.class.getCanonicalName()) || str.equals(strMn)) {
            return false;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "The object has a different type from %s's. Type of the %s is '%s', type of object is '%s'.", str2, str2, str, strMn));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E extends Z> E b(AbstractC3452a abstractC3452a, E e10) {
        M m10 = (M) abstractC3452a;
        return OsObjectStore.c(m10.X(), m10.U().n().m(e10.getClass())) != null ? (E) m10.b1(e10, new EnumC3590u[0]) : (E) m10.Z0(e10, new EnumC3590u[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static N c(AbstractC3452a abstractC3452a, N n10) {
        if (n10.c() == N.a.OBJECT) {
            Class<?> clsD = n10.d();
            Z zA = n10.a(clsD);
            if (zA instanceof io.realm.internal.o) {
                io.realm.internal.o oVar = (io.realm.internal.o) zA;
                if (oVar instanceof DynamicRealmObject) {
                    if (oVar.Kd().e() != abstractC3452a) {
                        if (abstractC3452a.f34658b == oVar.Kd().e().f34658b) {
                            throw new IllegalArgumentException("Cannot copy DynamicRealmObject between Realm instances.");
                        }
                        throw new IllegalStateException("Cannot copy an object to a Realm instance created in another thread.");
                    }
                } else {
                    if (abstractC3452a.W().k(clsD).p()) {
                        throw new IllegalArgumentException("Embedded objects are not supported by RealmAny.");
                    }
                    if (oVar.Kd().f() != null && oVar.Kd().e().getPath().equals(abstractC3452a.getPath())) {
                        if (abstractC3452a != oVar.Kd().e()) {
                            throw new IllegalArgumentException("Cannot copy an object from another Realm instance.");
                        }
                    }
                }
            }
            return N.e(b(abstractC3452a, zA));
        }
        return n10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean d(AbstractC3452a abstractC3452a, Z z10) {
        if (abstractC3452a instanceof M) {
            return abstractC3452a.W().k(z10.getClass()).p();
        }
        return abstractC3452a.W().l(((DynamicRealmObject) z10).Mn()).p();
    }

    static void e(M m10, Z z10, long j10) {
        io.realm.internal.p pVarN = m10.U().n();
        Class<? extends Z> clsC = Util.c(z10.getClass());
        pVarN.x(m10, z10, pVarN.v(clsC, m10, m10.n1(clsC).v(j10), m10.W().h(clsC), true, Collections.EMPTY_LIST), new HashMap(), Collections.EMPTY_SET);
    }
}
