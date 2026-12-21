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
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmDouble;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy extends RealmDouble implements io.realm.internal.o, R4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final OsObjectSchemaInfo f37482d = Kn();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f37483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J<RealmDouble> f37484c;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f37485e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.f37485e = a("value", "value", osSchemaInfo.b("RealmDouble"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).f37485e = ((a) cVar).f37485e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy() {
        this.f37484c.k();
    }

    public static RealmDouble Gn(M m10, a aVar, RealmDouble realmDouble, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(realmDouble);
        if (oVar != null) {
            return (RealmDouble) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(RealmDouble.class), set);
        osObjectBuilder.f1(aVar.f37485e, Double.valueOf(realmDouble.getValue()));
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmdoublerealmproxyQn = Qn(m10, osObjectBuilder.o1());
        map.put(realmDouble, jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmdoublerealmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmdoublerealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmDouble Hn(M m10, a aVar, RealmDouble realmDouble, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((realmDouble instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmDouble)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmDouble;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return realmDouble;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(realmDouble);
        return z11 != null ? (RealmDouble) z11 : Gn(m10, aVar, realmDouble, z10, map, set);
    }

    public static a In(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmDouble Jn(RealmDouble realmDouble, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        RealmDouble realmDouble2;
        if (i10 > i11 || realmDouble == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(realmDouble);
        if (aVar == null) {
            realmDouble2 = new RealmDouble();
            map.put(realmDouble, new io.realm.internal.o.a<>(i10, realmDouble2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (RealmDouble) aVar.f34853b;
            }
            RealmDouble realmDouble3 = (RealmDouble) aVar.f34853b;
            aVar.f34852a = i10;
            realmDouble2 = realmDouble3;
        }
        realmDouble2.ad(realmDouble.getValue());
        return realmDouble2;
    }

    private static OsObjectSchemaInfo Kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RealmDouble", false, 1, 0);
        bVar.b("", "value", RealmFieldType.DOUBLE, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Ln() {
        return f37482d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Mn(M m10, RealmDouble realmDouble, Map<Z, Long> map) {
        if ((realmDouble instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmDouble)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmDouble;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(RealmDouble.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmDouble.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmDouble, Long.valueOf(jCreateRow));
        Table.nativeSetDouble(nativePtr, aVar.f37485e, jCreateRow, realmDouble.getValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Nn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(RealmDouble.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmDouble.class);
        while (it.hasNext()) {
            RealmDouble realmDouble = (RealmDouble) it.next();
            if (!map.containsKey(realmDouble)) {
                if ((realmDouble instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmDouble)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmDouble;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(realmDouble, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmDouble, Long.valueOf(jCreateRow));
                Table.nativeSetDouble(nativePtr, aVar.f37485e, jCreateRow, realmDouble.getValue(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, RealmDouble realmDouble, Map<Z, Long> map) {
        if ((realmDouble instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmDouble)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmDouble;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(RealmDouble.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmDouble.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmDouble, Long.valueOf(jCreateRow));
        Table.nativeSetDouble(nativePtr, aVar.f37485e, jCreateRow, realmDouble.getValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(RealmDouble.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmDouble.class);
        while (it.hasNext()) {
            RealmDouble realmDouble = (RealmDouble) it.next();
            if (!map.containsKey(realmDouble)) {
                if ((realmDouble instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmDouble)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmDouble;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(realmDouble, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmDouble, Long.valueOf(jCreateRow));
                Table.nativeSetDouble(nativePtr, aVar.f37485e, jCreateRow, realmDouble.getValue(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy Qn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(RealmDouble.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmdoublerealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmDoubleRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmdoublerealmproxy;
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f37484c;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmDouble, io.realm.R4
    public void ad(double d10) {
        if (!this.f37484c.g()) {
            this.f37484c.e().i();
            this.f37484c.f().R(this.f37483b.f37485e, d10);
        } else if (this.f37484c.c()) {
            io.realm.internal.q qVarF = this.f37484c.f();
            qVarF.b().K(this.f37483b.f37485e, qVarF.S(), d10, true);
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f37484c != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f37483b = (a) dVar.c();
        J<RealmDouble> j10 = new J<>(this);
        this.f37484c = j10;
        j10.m(dVar.e());
        this.f37484c.n(dVar.f());
        this.f37484c.j(dVar.b());
        this.f37484c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmDouble, io.realm.R4
    /* JADX INFO: renamed from: s2 */
    public double getValue() {
        this.f37484c.e().i();
        return this.f37484c.f().p(this.f37483b.f37485e);
    }
}
