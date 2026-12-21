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
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmLong;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy extends RealmLong implements io.realm.internal.o, T4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final OsObjectSchemaInfo f37490d = Kn();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f37491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J<RealmLong> f37492c;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f37493e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.f37493e = a("value", "value", osSchemaInfo.b("RealmLong"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).f37493e = ((a) cVar).f37493e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy() {
        this.f37492c.k();
    }

    public static RealmLong Gn(M m10, a aVar, RealmLong realmLong, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(realmLong);
        if (oVar != null) {
            return (RealmLong) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(RealmLong.class), set);
        osObjectBuilder.i1(aVar.f37493e, Long.valueOf(realmLong.getValue()));
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmlongrealmproxyQn = Qn(m10, osObjectBuilder.o1());
        map.put(realmLong, jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmlongrealmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmlongrealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmLong Hn(M m10, a aVar, RealmLong realmLong, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((realmLong instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmLong)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmLong;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return realmLong;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(realmLong);
        return z11 != null ? (RealmLong) z11 : Gn(m10, aVar, realmLong, z10, map, set);
    }

    public static a In(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmLong Jn(RealmLong realmLong, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        RealmLong realmLong2;
        if (i10 > i11 || realmLong == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(realmLong);
        if (aVar == null) {
            realmLong2 = new RealmLong();
            map.put(realmLong, new io.realm.internal.o.a<>(i10, realmLong2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (RealmLong) aVar.f34853b;
            }
            RealmLong realmLong3 = (RealmLong) aVar.f34853b;
            aVar.f34852a = i10;
            realmLong2 = realmLong3;
        }
        realmLong2.Hc(realmLong.getValue());
        return realmLong2;
    }

    private static OsObjectSchemaInfo Kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RealmLong", false, 1, 0);
        bVar.b("", "value", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Ln() {
        return f37490d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Mn(M m10, RealmLong realmLong, Map<Z, Long> map) {
        if ((realmLong instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmLong)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmLong;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(RealmLong.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmLong.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmLong, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.f37493e, jCreateRow, realmLong.getValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Nn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(RealmLong.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmLong.class);
        while (it.hasNext()) {
            RealmLong realmLong = (RealmLong) it.next();
            if (!map.containsKey(realmLong)) {
                if ((realmLong instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmLong)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmLong;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(realmLong, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmLong, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.f37493e, jCreateRow, realmLong.getValue(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, RealmLong realmLong, Map<Z, Long> map) {
        if ((realmLong instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmLong)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmLong;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(RealmLong.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmLong.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmLong, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.f37493e, jCreateRow, realmLong.getValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(RealmLong.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmLong.class);
        while (it.hasNext()) {
            RealmLong realmLong = (RealmLong) it.next();
            if (!map.containsKey(realmLong)) {
                if ((realmLong instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmLong)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmLong;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(realmLong, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmLong, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.f37493e, jCreateRow, realmLong.getValue(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy Qn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(RealmLong.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmlongrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmLongRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmlongrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmLong, io.realm.T4
    public void Hc(long j10) {
        if (!this.f37492c.g()) {
            this.f37492c.e().i();
            this.f37492c.f().j(this.f37491b.f37493e, j10);
        } else if (this.f37492c.c()) {
            io.realm.internal.q qVarF = this.f37492c.f();
            qVarF.b().M(this.f37491b.f37493e, qVarF.S(), j10, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f37492c;
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f37492c != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f37491b = (a) dVar.c();
        J<RealmLong> j10 = new J<>(this);
        this.f37492c = j10;
        j10.m(dVar.e());
        this.f37492c.n(dVar.f());
        this.f37492c.j(dVar.b());
        this.f37492c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmLong, io.realm.T4
    /* JADX INFO: renamed from: s2 */
    public long getValue() {
        this.f37492c.e().i();
        return this.f37492c.f().F(this.f37491b.f37493e);
    }
}
