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
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmInt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy extends RealmInt implements io.realm.internal.o, S4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final OsObjectSchemaInfo f37486d = Kn();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f37487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J<RealmInt> f37488c;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f37489e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.f37489e = a("value", "value", osSchemaInfo.b("RealmInt"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).f37489e = ((a) cVar).f37489e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy() {
        this.f37488c.k();
    }

    public static RealmInt Gn(M m10, a aVar, RealmInt realmInt, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(realmInt);
        if (oVar != null) {
            return (RealmInt) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(RealmInt.class), set);
        osObjectBuilder.h1(aVar.f37489e, Integer.valueOf(realmInt.getValue()));
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmintrealmproxyQn = Qn(m10, osObjectBuilder.o1());
        map.put(realmInt, jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmintrealmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmintrealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmInt Hn(M m10, a aVar, RealmInt realmInt, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((realmInt instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmInt)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmInt;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return realmInt;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(realmInt);
        return z11 != null ? (RealmInt) z11 : Gn(m10, aVar, realmInt, z10, map, set);
    }

    public static a In(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RealmInt Jn(RealmInt realmInt, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        RealmInt realmInt2;
        if (i10 > i11 || realmInt == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(realmInt);
        if (aVar == null) {
            realmInt2 = new RealmInt();
            map.put(realmInt, new io.realm.internal.o.a<>(i10, realmInt2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (RealmInt) aVar.f34853b;
            }
            RealmInt realmInt3 = (RealmInt) aVar.f34853b;
            aVar.f34852a = i10;
            realmInt2 = realmInt3;
        }
        realmInt2.Pc(realmInt.getValue());
        return realmInt2;
    }

    private static OsObjectSchemaInfo Kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RealmInt", false, 1, 0);
        bVar.b("", "value", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Ln() {
        return f37486d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Mn(M m10, RealmInt realmInt, Map<Z, Long> map) {
        if ((realmInt instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmInt)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmInt;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(RealmInt.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmInt.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmInt, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.f37489e, jCreateRow, realmInt.getValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Nn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(RealmInt.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmInt.class);
        while (it.hasNext()) {
            RealmInt realmInt = (RealmInt) it.next();
            if (!map.containsKey(realmInt)) {
                if ((realmInt instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmInt)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmInt;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(realmInt, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmInt, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.f37489e, jCreateRow, realmInt.getValue(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, RealmInt realmInt, Map<Z, Long> map) {
        if ((realmInt instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmInt)) {
            io.realm.internal.o oVar = (io.realm.internal.o) realmInt;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(RealmInt.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmInt.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(realmInt, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.f37489e, jCreateRow, realmInt.getValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(RealmInt.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RealmInt.class);
        while (it.hasNext()) {
            RealmInt realmInt = (RealmInt) it.next();
            if (!map.containsKey(realmInt)) {
                if ((realmInt instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(realmInt)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) realmInt;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(realmInt, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(realmInt, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.f37489e, jCreateRow, realmInt.getValue(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy Qn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(RealmInt.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmintrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmIntRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_primitives_realmintrealmproxy;
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f37488c;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmInt, io.realm.S4
    public void Pc(int i10) {
        if (!this.f37488c.g()) {
            this.f37488c.e().i();
            this.f37488c.f().j(this.f37487b.f37489e, i10);
        } else if (this.f37488c.c()) {
            io.realm.internal.q qVarF = this.f37488c.f();
            qVarF.b().M(this.f37487b.f37489e, qVarF.S(), i10, true);
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f37488c != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f37487b = (a) dVar.c();
        J<RealmInt> j10 = new J<>(this);
        this.f37488c = j10;
        j10.m(dVar.e());
        this.f37488c.n(dVar.f());
        this.f37488c.j(dVar.b());
        this.f37488c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmInt, io.realm.S4
    /* JADX INFO: renamed from: s2 */
    public int getValue() {
        this.f37488c.e().i();
        return (int) this.f37488c.f().F(this.f37487b.f37489e);
    }
}
