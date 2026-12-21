package io.realm;

import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy extends RealmString implements io.realm.internal.o, U4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final OsObjectSchemaInfo f37494d = Kn();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f37495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J<RealmString> f37496c;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f37497e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.f37497e = a("value", "value", osSchemaInfo.b("RealmString"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).f37497e = ((a) cVar).f37497e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy() {
        this.f37496c.k();
    }

    public static RealmString Gn(M m10, a aVar, RealmString realmString, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(realmString);
        if (oVar != null) {
            return (RealmString) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(RealmString.class), set);
        osObjectBuilder.n1(aVar.f37497e, realmString.getValue());
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmstringrealmproxyQn = Qn(m10, osObjectBuilder.o1());
        map.put(realmString, jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmstringrealmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmstringrealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmString Hn(M m10, a aVar, RealmString realmString, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((realmString instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmString)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmString;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return realmString;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(realmString);
        return z11 != null ? (RealmString) z11 : Gn(m10, aVar, realmString, z10, map, set);
    }

    public static a In(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmString Jn(RealmString realmString, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        RealmString realmString2;
        if (i10 > i11 || realmString == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(realmString);
        if (aVar == null) {
            realmString2 = new RealmString();
            map.put(realmString, new io.realm.internal.o.a<>(i10, realmString2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (RealmString) aVar.f34853b;
            }
            RealmString realmString3 = (RealmString) aVar.f34853b;
            aVar.f34852a = i10;
            realmString2 = realmString3;
        }
        realmString2.Bh(realmString.getValue());
        return realmString2;
    }

    private static OsObjectSchemaInfo Kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RealmString", false, 1, 0);
        bVar.b("", "value", RealmFieldType.STRING, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Ln() {
        return f37494d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Mn(M m10, RealmString realmString, Map<Z, Long> map) {
        if ((realmString instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmString)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmString;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(RealmString.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmString.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmString, Long.valueOf(jCreateRow));
        String value = realmString.getValue();
        if (value != null) {
            Table.nativeSetString(nativePtr, aVar.f37497e, jCreateRow, value, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Nn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(RealmString.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmString.class);
        while (it.hasNext()) {
            RealmString realmString = (RealmString) it.next();
            if (!map.containsKey(realmString)) {
                if ((realmString instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmString)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmString;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(realmString, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmString, Long.valueOf(jCreateRow));
                String value = realmString.getValue();
                if (value != null) {
                    Table.nativeSetString(nativePtr, aVar.f37497e, jCreateRow, value, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, RealmString realmString, Map<Z, Long> map) {
        if ((realmString instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmString)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmString;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(RealmString.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmString.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmString, Long.valueOf(jCreateRow));
        String value = realmString.getValue();
        if (value != null) {
            Table.nativeSetString(nativePtr, aVar.f37497e, jCreateRow, value, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f37497e, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(RealmString.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmString.class);
        while (it.hasNext()) {
            RealmString realmString = (RealmString) it.next();
            if (!map.containsKey(realmString)) {
                if ((realmString instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmString)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmString;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(realmString, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmString, Long.valueOf(jCreateRow));
                String value = realmString.getValue();
                if (value != null) {
                    Table.nativeSetString(nativePtr, aVar.f37497e, jCreateRow, value, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f37497e, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy Qn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(RealmString.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmstringrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmstringrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString, io.realm.U4
    public void Bh(String str) {
        if (!this.f37496c.g()) {
            this.f37496c.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'value' to null.");
            }
            this.f37496c.f().a(this.f37495b.f37497e, str);
            return;
        }
        if (this.f37496c.c()) {
            io.realm.internal.q qVarF = this.f37496c.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'value' to null.");
            }
            qVarF.b().O(this.f37495b.f37497e, qVarF.S(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f37496c;
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f37496c != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f37495b = (a) dVar.c();
        J<RealmString> j10 = new J<>(this);
        this.f37496c = j10;
        j10.m(dVar.e());
        this.f37496c.n(dVar.f());
        this.f37496c.j(dVar.b());
        this.f37496c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString, io.realm.U4
    /* JADX INFO: renamed from: s2 */
    public String getValue() {
        this.f37496c.e().i();
        return this.f37496c.f().O(this.f37495b.f37497e);
    }
}
