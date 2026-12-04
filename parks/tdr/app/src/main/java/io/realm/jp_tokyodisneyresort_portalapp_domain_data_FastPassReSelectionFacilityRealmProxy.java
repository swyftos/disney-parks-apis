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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy extends FastPassReSelectionFacility implements io.realm.internal.o, InterfaceC1522h2 {
    private static final OsObjectSchemaInfo e = en();
    private a c;
    private J<FastPassReSelectionFacility> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FastPassReSelectionFacility");
            this.e = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.f = a("hasSelected", "hasSelected", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy() {
        this.d.k();
    }

    public static FastPassReSelectionFacility an(M m, a aVar, FastPassReSelectionFacility fastPassReSelectionFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(fastPassReSelectionFacility);
        if (oVar != null) {
            return (FastPassReSelectionFacility) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FastPassReSelectionFacility.class), set);
        osObjectBuilder.n1(aVar.e, fastPassReSelectionFacility.getFacilityCode());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(fastPassReSelectionFacility.getHasSelected()));
        jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassreselectionfacilityrealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(fastPassReSelectionFacility, jp_tokyodisneyresort_portalapp_domain_data_fastpassreselectionfacilityrealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassreselectionfacilityrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassReSelectionFacility bn(M m, a aVar, FastPassReSelectionFacility fastPassReSelectionFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((fastPassReSelectionFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassReSelectionFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassReSelectionFacility;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return fastPassReSelectionFacility;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(fastPassReSelectionFacility);
        return z2 != null ? (FastPassReSelectionFacility) z2 : an(m, aVar, fastPassReSelectionFacility, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassReSelectionFacility dn(FastPassReSelectionFacility fastPassReSelectionFacility, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FastPassReSelectionFacility fastPassReSelectionFacility2;
        if (i > i2 || fastPassReSelectionFacility == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(fastPassReSelectionFacility);
        if (aVar == null) {
            fastPassReSelectionFacility2 = new FastPassReSelectionFacility();
            map.put(fastPassReSelectionFacility, new io.realm.internal.o.a<>(i, fastPassReSelectionFacility2));
        } else {
            if (i >= aVar.a) {
                return (FastPassReSelectionFacility) aVar.b;
            }
            FastPassReSelectionFacility fastPassReSelectionFacility3 = (FastPassReSelectionFacility) aVar.b;
            aVar.a = i;
            fastPassReSelectionFacility2 = fastPassReSelectionFacility3;
        }
        fastPassReSelectionFacility2.g(fastPassReSelectionFacility.getFacilityCode());
        fastPassReSelectionFacility2.ac(fastPassReSelectionFacility.getHasSelected());
        return fastPassReSelectionFacility2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FastPassReSelectionFacility", false, 2, 0);
        bVar.b("", "facilityCode", RealmFieldType.STRING, false, false, true);
        bVar.b("", "hasSelected", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, FastPassReSelectionFacility fastPassReSelectionFacility, Map<Z, Long> map) {
        if ((fastPassReSelectionFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassReSelectionFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassReSelectionFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassReSelectionFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassReSelectionFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassReSelectionFacility, Long.valueOf(jCreateRow));
        String facilityCode = fastPassReSelectionFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, fastPassReSelectionFacility.getHasSelected(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassReSelectionFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassReSelectionFacility.class);
        while (it.hasNext()) {
            FastPassReSelectionFacility fastPassReSelectionFacility = (FastPassReSelectionFacility) it.next();
            if (!map.containsKey(fastPassReSelectionFacility)) {
                if ((fastPassReSelectionFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassReSelectionFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassReSelectionFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassReSelectionFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassReSelectionFacility, Long.valueOf(jCreateRow));
                String facilityCode = fastPassReSelectionFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, fastPassReSelectionFacility.getHasSelected(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, FastPassReSelectionFacility fastPassReSelectionFacility, Map<Z, Long> map) {
        if ((fastPassReSelectionFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassReSelectionFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassReSelectionFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassReSelectionFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassReSelectionFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassReSelectionFacility, Long.valueOf(jCreateRow));
        String facilityCode = fastPassReSelectionFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, fastPassReSelectionFacility.getHasSelected(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassReSelectionFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassReSelectionFacility.class);
        while (it.hasNext()) {
            FastPassReSelectionFacility fastPassReSelectionFacility = (FastPassReSelectionFacility) it.next();
            if (!map.containsKey(fastPassReSelectionFacility)) {
                if ((fastPassReSelectionFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassReSelectionFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassReSelectionFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassReSelectionFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassReSelectionFacility, Long.valueOf(jCreateRow));
                String facilityCode = fastPassReSelectionFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, fastPassReSelectionFacility.getHasSelected(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FastPassReSelectionFacility.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassreselectionfacilityrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FastPassReSelectionFacilityRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassreselectionfacilityrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassReSelectionFacility, io.realm.InterfaceC1522h2
    /* JADX INFO: renamed from: Kh */
    public boolean getHasSelected() {
        this.d.e().i();
        return this.d.f().D(this.c.f);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<FastPassReSelectionFacility> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassReSelectionFacility, io.realm.InterfaceC1522h2
    public void ac(boolean z) {
        if (!this.d.g()) {
            this.d.e().i();
            this.d.f().x(this.c.f, z);
        } else if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            qVarF.b().I(this.c.f, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassReSelectionFacility, io.realm.InterfaceC1522h2
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassReSelectionFacility, io.realm.InterfaceC1522h2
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
