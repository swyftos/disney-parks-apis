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
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy extends PremierAccessAvailableFacility implements io.realm.internal.o, InterfaceC1554j3 {
    private static final OsObjectSchemaInfo f = fn();
    private a d;
    private J<PremierAccessAvailableFacility> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PremierAccessAvailableFacility");
            this.e = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.f = a("facilityCategoryValue", "facilityCategoryValue", osObjectSchemaInfoB);
            this.g = a("originalFacilityCode", "originalFacilityCode", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy() {
        this.e.k();
    }

    public static PremierAccessAvailableFacility bn(M m, a aVar, PremierAccessAvailableFacility premierAccessAvailableFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(premierAccessAvailableFacility);
        if (oVar != null) {
            return (PremierAccessAvailableFacility) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PremierAccessAvailableFacility.class), set);
        osObjectBuilder.n1(aVar.e, premierAccessAvailableFacility.getFacilityCode());
        osObjectBuilder.n1(aVar.f, premierAccessAvailableFacility.getFacilityCategoryValue());
        osObjectBuilder.n1(aVar.g, premierAccessAvailableFacility.getOriginalFacilityCode());
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccessavailablefacilityrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(premierAccessAvailableFacility, jp_tokyodisneyresort_portalapp_domain_data_premieraccessavailablefacilityrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccessavailablefacilityrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessAvailableFacility cn(M m, a aVar, PremierAccessAvailableFacility premierAccessAvailableFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((premierAccessAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessAvailableFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessAvailableFacility;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return premierAccessAvailableFacility;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(premierAccessAvailableFacility);
        return z2 != null ? (PremierAccessAvailableFacility) z2 : bn(m, aVar, premierAccessAvailableFacility, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessAvailableFacility en(PremierAccessAvailableFacility premierAccessAvailableFacility, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PremierAccessAvailableFacility premierAccessAvailableFacility2;
        if (i > i2 || premierAccessAvailableFacility == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(premierAccessAvailableFacility);
        if (aVar == null) {
            premierAccessAvailableFacility2 = new PremierAccessAvailableFacility();
            map.put(premierAccessAvailableFacility, new io.realm.internal.o.a<>(i, premierAccessAvailableFacility2));
        } else {
            if (i >= aVar.a) {
                return (PremierAccessAvailableFacility) aVar.b;
            }
            PremierAccessAvailableFacility premierAccessAvailableFacility3 = (PremierAccessAvailableFacility) aVar.b;
            aVar.a = i;
            premierAccessAvailableFacility2 = premierAccessAvailableFacility3;
        }
        premierAccessAvailableFacility2.g(premierAccessAvailableFacility.getFacilityCode());
        premierAccessAvailableFacility2.V0(premierAccessAvailableFacility.getFacilityCategoryValue());
        premierAccessAvailableFacility2.E6(premierAccessAvailableFacility.getOriginalFacilityCode());
        return premierAccessAvailableFacility2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PremierAccessAvailableFacility", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "facilityCode", realmFieldType, false, false, true);
        bVar.b("", "facilityCategoryValue", realmFieldType, false, false, true);
        bVar.b("", "originalFacilityCode", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, PremierAccessAvailableFacility premierAccessAvailableFacility, Map<Z, Long> map) {
        if ((premierAccessAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessAvailableFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessAvailableFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessAvailableFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessAvailableFacility, Long.valueOf(jCreateRow));
        String facilityCode = premierAccessAvailableFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
        }
        String facilityCategoryValue = premierAccessAvailableFacility.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityCategoryValue, false);
        }
        String originalFacilityCode = premierAccessAvailableFacility.getOriginalFacilityCode();
        if (originalFacilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, originalFacilityCode, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PremierAccessAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessAvailableFacility.class);
        while (it.hasNext()) {
            PremierAccessAvailableFacility premierAccessAvailableFacility = (PremierAccessAvailableFacility) it.next();
            if (!map.containsKey(premierAccessAvailableFacility)) {
                if ((premierAccessAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessAvailableFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessAvailableFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessAvailableFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessAvailableFacility, Long.valueOf(jCreateRow));
                String facilityCode = premierAccessAvailableFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
                }
                String facilityCategoryValue = premierAccessAvailableFacility.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityCategoryValue, false);
                }
                String originalFacilityCode = premierAccessAvailableFacility.getOriginalFacilityCode();
                if (originalFacilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, originalFacilityCode, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PremierAccessAvailableFacility premierAccessAvailableFacility, Map<Z, Long> map) {
        if ((premierAccessAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessAvailableFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessAvailableFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessAvailableFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessAvailableFacility, Long.valueOf(jCreateRow));
        String facilityCode = premierAccessAvailableFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String facilityCategoryValue = premierAccessAvailableFacility.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityCategoryValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String originalFacilityCode = premierAccessAvailableFacility.getOriginalFacilityCode();
        if (originalFacilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, originalFacilityCode, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PremierAccessAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessAvailableFacility.class);
        while (it.hasNext()) {
            PremierAccessAvailableFacility premierAccessAvailableFacility = (PremierAccessAvailableFacility) it.next();
            if (!map.containsKey(premierAccessAvailableFacility)) {
                if ((premierAccessAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessAvailableFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessAvailableFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessAvailableFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessAvailableFacility, Long.valueOf(jCreateRow));
                String facilityCode = premierAccessAvailableFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String facilityCategoryValue = premierAccessAvailableFacility.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityCategoryValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String originalFacilityCode = premierAccessAvailableFacility.getOriginalFacilityCode();
                if (originalFacilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, originalFacilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PremierAccessAvailableFacility.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccessavailablefacilityrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessAvailableFacilityRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccessavailablefacilityrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility, io.realm.InterfaceC1554j3
    public void E6(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'originalFacilityCode' to null.");
            }
            this.e.f().a(this.d.g, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'originalFacilityCode' to null.");
            }
            qVarF.b().O(this.d.g, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<PremierAccessAvailableFacility> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility, io.realm.InterfaceC1554j3
    /* JADX INFO: renamed from: O5 */
    public String getOriginalFacilityCode() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility, io.realm.InterfaceC1554j3
    /* JADX INFO: renamed from: U0 */
    public String getFacilityCategoryValue() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility, io.realm.InterfaceC1554j3
    public void V0(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCategoryValue' to null.");
            }
            this.e.f().a(this.d.f, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCategoryValue' to null.");
            }
            qVarF.b().O(this.d.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility, io.realm.InterfaceC1554j3
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility, io.realm.InterfaceC1554j3
    public void g(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.e.f().a(this.d.e, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.d.e, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
