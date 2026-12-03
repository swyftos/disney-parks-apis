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
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy extends FastPassAvailableFacility implements io.realm.internal.o, InterfaceC1498d2 {
    private static final OsObjectSchemaInfo e = en();
    private a c;
    private J<FastPassAvailableFacility> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FastPassAvailableFacility");
            this.e = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.f = a("facilityCategoryValue", "facilityCategoryValue", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy() {
        this.d.k();
    }

    public static FastPassAvailableFacility an(M m, a aVar, FastPassAvailableFacility fastPassAvailableFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(fastPassAvailableFacility);
        if (oVar != null) {
            return (FastPassAvailableFacility) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FastPassAvailableFacility.class), set);
        osObjectBuilder.n1(aVar.e, fastPassAvailableFacility.getFacilityCode());
        osObjectBuilder.n1(aVar.f, fastPassAvailableFacility.getFacilityCategoryValue());
        jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassavailablefacilityrealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(fastPassAvailableFacility, jp_tokyodisneyresort_portalapp_domain_data_fastpassavailablefacilityrealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassavailablefacilityrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassAvailableFacility bn(M m, a aVar, FastPassAvailableFacility fastPassAvailableFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((fastPassAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassAvailableFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassAvailableFacility;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return fastPassAvailableFacility;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(fastPassAvailableFacility);
        return z2 != null ? (FastPassAvailableFacility) z2 : an(m, aVar, fastPassAvailableFacility, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassAvailableFacility dn(FastPassAvailableFacility fastPassAvailableFacility, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FastPassAvailableFacility fastPassAvailableFacility2;
        if (i > i2 || fastPassAvailableFacility == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(fastPassAvailableFacility);
        if (aVar == null) {
            fastPassAvailableFacility2 = new FastPassAvailableFacility();
            map.put(fastPassAvailableFacility, new io.realm.internal.o.a<>(i, fastPassAvailableFacility2));
        } else {
            if (i >= aVar.a) {
                return (FastPassAvailableFacility) aVar.b;
            }
            FastPassAvailableFacility fastPassAvailableFacility3 = (FastPassAvailableFacility) aVar.b;
            aVar.a = i;
            fastPassAvailableFacility2 = fastPassAvailableFacility3;
        }
        fastPassAvailableFacility2.g(fastPassAvailableFacility.getFacilityCode());
        fastPassAvailableFacility2.V0(fastPassAvailableFacility.getFacilityCategoryValue());
        return fastPassAvailableFacility2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FastPassAvailableFacility", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "facilityCode", realmFieldType, false, false, true);
        bVar.b("", "facilityCategoryValue", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, FastPassAvailableFacility fastPassAvailableFacility, Map<Z, Long> map) {
        if ((fastPassAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassAvailableFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassAvailableFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassAvailableFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassAvailableFacility, Long.valueOf(jCreateRow));
        String facilityCode = fastPassAvailableFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
        }
        String facilityCategoryValue = fastPassAvailableFacility.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityCategoryValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassAvailableFacility.class);
        while (it.hasNext()) {
            FastPassAvailableFacility fastPassAvailableFacility = (FastPassAvailableFacility) it.next();
            if (!map.containsKey(fastPassAvailableFacility)) {
                if ((fastPassAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassAvailableFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassAvailableFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassAvailableFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassAvailableFacility, Long.valueOf(jCreateRow));
                String facilityCode = fastPassAvailableFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
                }
                String facilityCategoryValue = fastPassAvailableFacility.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityCategoryValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, FastPassAvailableFacility fastPassAvailableFacility, Map<Z, Long> map) {
        if ((fastPassAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassAvailableFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassAvailableFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassAvailableFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassAvailableFacility, Long.valueOf(jCreateRow));
        String facilityCode = fastPassAvailableFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String facilityCategoryValue = fastPassAvailableFacility.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityCategoryValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassAvailableFacility.class);
        while (it.hasNext()) {
            FastPassAvailableFacility fastPassAvailableFacility = (FastPassAvailableFacility) it.next();
            if (!map.containsKey(fastPassAvailableFacility)) {
                if ((fastPassAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassAvailableFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassAvailableFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassAvailableFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassAvailableFacility, Long.valueOf(jCreateRow));
                String facilityCode = fastPassAvailableFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String facilityCategoryValue = fastPassAvailableFacility.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityCategoryValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FastPassAvailableFacility.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassavailablefacilityrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FastPassAvailableFacilityRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassavailablefacilityrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<FastPassAvailableFacility> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility, io.realm.InterfaceC1498d2
    /* JADX INFO: renamed from: U0 */
    public String getFacilityCategoryValue() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility, io.realm.InterfaceC1498d2
    public void V0(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCategoryValue' to null.");
            }
            this.d.f().a(this.c.f, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCategoryValue' to null.");
            }
            qVarF.b().O(this.c.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility, io.realm.InterfaceC1498d2
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility, io.realm.InterfaceC1498d2
    public void g(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
