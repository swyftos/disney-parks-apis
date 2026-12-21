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
import jp.tokyodisneyresort.portalapp.domain.data.FastPassReSelectionFacility;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy extends FastPassReSelectionFacility implements io.realm.internal.o, InterfaceC3503i2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35860e = Kn();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f35861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private J<FastPassReSelectionFacility> f35862d;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35863e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35864f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FastPassReSelectionFacility");
            this.f35863e = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.f35864f = a("hasSelected", "hasSelected", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35863e = aVar.f35863e;
            aVar2.f35864f = aVar.f35864f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy() {
        this.f35862d.k();
    }

    public static FastPassReSelectionFacility Gn(M m10, a aVar, FastPassReSelectionFacility fastPassReSelectionFacility, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(fastPassReSelectionFacility);
        if (oVar != null) {
            return (FastPassReSelectionFacility) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(FastPassReSelectionFacility.class), set);
        osObjectBuilder.n1(aVar.f35863e, fastPassReSelectionFacility.getFacilityCode());
        osObjectBuilder.b1(aVar.f35864f, Boolean.valueOf(fastPassReSelectionFacility.getHasSelected()));
        jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassreselectionfacilityrealmproxyQn = Qn(m10, osObjectBuilder.o1());
        map.put(fastPassReSelectionFacility, jp_tokyodisneyresort_portalapp_domain_data_fastpassreselectionfacilityrealmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassreselectionfacilityrealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassReSelectionFacility Hn(M m10, a aVar, FastPassReSelectionFacility fastPassReSelectionFacility, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((fastPassReSelectionFacility instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(fastPassReSelectionFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassReSelectionFacility;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return fastPassReSelectionFacility;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(fastPassReSelectionFacility);
        return z11 != null ? (FastPassReSelectionFacility) z11 : Gn(m10, aVar, fastPassReSelectionFacility, z10, map, set);
    }

    public static a In(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassReSelectionFacility Jn(FastPassReSelectionFacility fastPassReSelectionFacility, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        FastPassReSelectionFacility fastPassReSelectionFacility2;
        if (i10 > i11 || fastPassReSelectionFacility == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(fastPassReSelectionFacility);
        if (aVar == null) {
            fastPassReSelectionFacility2 = new FastPassReSelectionFacility();
            map.put(fastPassReSelectionFacility, new io.realm.internal.o.a<>(i10, fastPassReSelectionFacility2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (FastPassReSelectionFacility) aVar.f34853b;
            }
            FastPassReSelectionFacility fastPassReSelectionFacility3 = (FastPassReSelectionFacility) aVar.f34853b;
            aVar.f34852a = i10;
            fastPassReSelectionFacility2 = fastPassReSelectionFacility3;
        }
        fastPassReSelectionFacility2.g(fastPassReSelectionFacility.getFacilityCode());
        fastPassReSelectionFacility2.mc(fastPassReSelectionFacility.getHasSelected());
        return fastPassReSelectionFacility2;
    }

    private static OsObjectSchemaInfo Kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FastPassReSelectionFacility", false, 2, 0);
        bVar.b("", "facilityCode", RealmFieldType.STRING, false, false, true);
        bVar.b("", "hasSelected", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Ln() {
        return f35860e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Mn(M m10, FastPassReSelectionFacility fastPassReSelectionFacility, Map<Z, Long> map) {
        if ((fastPassReSelectionFacility instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(fastPassReSelectionFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassReSelectionFacility;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(FastPassReSelectionFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FastPassReSelectionFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassReSelectionFacility, Long.valueOf(jCreateRow));
        String facilityCode = fastPassReSelectionFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35863e, jCreateRow, facilityCode, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f35864f, jCreateRow, fastPassReSelectionFacility.getHasSelected(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Nn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(FastPassReSelectionFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FastPassReSelectionFacility.class);
        while (it.hasNext()) {
            FastPassReSelectionFacility fastPassReSelectionFacility = (FastPassReSelectionFacility) it.next();
            if (!map.containsKey(fastPassReSelectionFacility)) {
                if ((fastPassReSelectionFacility instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(fastPassReSelectionFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassReSelectionFacility;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(fastPassReSelectionFacility, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassReSelectionFacility, Long.valueOf(jCreateRow));
                String facilityCode = fastPassReSelectionFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35863e, jCreateRow, facilityCode, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f35864f, jCreateRow, fastPassReSelectionFacility.getHasSelected(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, FastPassReSelectionFacility fastPassReSelectionFacility, Map<Z, Long> map) {
        if ((fastPassReSelectionFacility instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(fastPassReSelectionFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassReSelectionFacility;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(FastPassReSelectionFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FastPassReSelectionFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassReSelectionFacility, Long.valueOf(jCreateRow));
        String facilityCode = fastPassReSelectionFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35863e, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35863e, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f35864f, jCreateRow, fastPassReSelectionFacility.getHasSelected(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(FastPassReSelectionFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FastPassReSelectionFacility.class);
        while (it.hasNext()) {
            FastPassReSelectionFacility fastPassReSelectionFacility = (FastPassReSelectionFacility) it.next();
            if (!map.containsKey(fastPassReSelectionFacility)) {
                if ((fastPassReSelectionFacility instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(fastPassReSelectionFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassReSelectionFacility;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(fastPassReSelectionFacility, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassReSelectionFacility, Long.valueOf(jCreateRow));
                String facilityCode = fastPassReSelectionFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35863e, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35863e, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f35864f, jCreateRow, fastPassReSelectionFacility.getHasSelected(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy Qn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(FastPassReSelectionFacility.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassreselectionfacilityrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassreselectionfacilityrealmproxy;
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35862d;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassReSelectionFacility, io.realm.InterfaceC3503i2
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.f35862d.e().i();
        return this.f35862d.f().O(this.f35861c.f35863e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassReSelectionFacility, io.realm.InterfaceC3503i2
    public void g(String str) {
        if (!this.f35862d.g()) {
            this.f35862d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.f35862d.f().a(this.f35861c.f35863e, str);
            return;
        }
        if (this.f35862d.c()) {
            io.realm.internal.q qVarF = this.f35862d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.f35861c.f35863e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassReSelectionFacility, io.realm.InterfaceC3503i2
    /* JADX INFO: renamed from: gi */
    public boolean getHasSelected() {
        this.f35862d.e().i();
        return this.f35862d.f().D(this.f35861c.f35864f);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35862d != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35861c = (a) dVar.c();
        J<FastPassReSelectionFacility> j10 = new J<>(this);
        this.f35862d = j10;
        j10.m(dVar.e());
        this.f35862d.n(dVar.f());
        this.f35862d.j(dVar.b());
        this.f35862d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassReSelectionFacility, io.realm.InterfaceC3503i2
    public void mc(boolean z10) {
        if (!this.f35862d.g()) {
            this.f35862d.e().i();
            this.f35862d.f().x(this.f35861c.f35864f, z10);
        } else if (this.f35862d.c()) {
            io.realm.internal.q qVarF = this.f35862d.f();
            qVarF.b().I(this.f35861c.f35864f, qVarF.S(), z10, true);
        }
    }
}
