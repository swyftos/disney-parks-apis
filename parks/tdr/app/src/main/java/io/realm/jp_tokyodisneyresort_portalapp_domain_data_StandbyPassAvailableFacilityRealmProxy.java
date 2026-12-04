package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy extends StandbyPassAvailableFacility implements io.realm.internal.o, InterfaceC1500d4 {
    private static final OsObjectSchemaInfo h = fn();
    private a e;
    private J<StandbyPassAvailableFacility> f;
    private W<RealmString> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("StandbyPassAvailableFacility");
            this.e = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.f = a("available", "available", osObjectSchemaInfoB);
            this.g = a("caution", "caution", osObjectSchemaInfoB);
            this.h = a("conflicts", "conflicts", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy() {
        this.f.k();
    }

    public static StandbyPassAvailableFacility bn(M m, a aVar, StandbyPassAvailableFacility standbyPassAvailableFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(standbyPassAvailableFacility);
        if (z3 != null) {
            return (StandbyPassAvailableFacility) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(StandbyPassAvailableFacility.class), set);
        osObjectBuilder.n1(aVar.e, standbyPassAvailableFacility.getFacilityCode());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(standbyPassAvailableFacility.getAvailable()));
        osObjectBuilder.n1(aVar.g, standbyPassAvailableFacility.getCaution());
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypassavailablefacilityrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(standbyPassAvailableFacility, jp_tokyodisneyresort_portalapp_domain_data_standbypassavailablefacilityrealmproxyLn);
        W<RealmString> conflicts = standbyPassAvailableFacility.getConflicts();
        if (conflicts != null) {
            W<RealmString> conflicts2 = jp_tokyodisneyresort_portalapp_domain_data_standbypassavailablefacilityrealmproxyLn.getConflicts();
            conflicts2.clear();
            int i = 0;
            while (i < conflicts.size()) {
                RealmString realmString = conflicts.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    conflicts2.add(realmString2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    conflicts2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_standbypassavailablefacilityrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassAvailableFacility cn(M m, a aVar, StandbyPassAvailableFacility standbyPassAvailableFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((standbyPassAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassAvailableFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassAvailableFacility;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return standbyPassAvailableFacility;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(standbyPassAvailableFacility);
        return z2 != null ? (StandbyPassAvailableFacility) z2 : bn(m, aVar, standbyPassAvailableFacility, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassAvailableFacility en(StandbyPassAvailableFacility standbyPassAvailableFacility, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        StandbyPassAvailableFacility standbyPassAvailableFacility2;
        if (i > i2 || standbyPassAvailableFacility == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(standbyPassAvailableFacility);
        if (aVar == null) {
            standbyPassAvailableFacility2 = new StandbyPassAvailableFacility();
            map.put(standbyPassAvailableFacility, new io.realm.internal.o.a<>(i, standbyPassAvailableFacility2));
        } else {
            if (i >= aVar.a) {
                return (StandbyPassAvailableFacility) aVar.b;
            }
            StandbyPassAvailableFacility standbyPassAvailableFacility3 = (StandbyPassAvailableFacility) aVar.b;
            aVar.a = i;
            standbyPassAvailableFacility2 = standbyPassAvailableFacility3;
        }
        standbyPassAvailableFacility2.g(standbyPassAvailableFacility.getFacilityCode());
        standbyPassAvailableFacility2.A4(standbyPassAvailableFacility.getAvailable());
        standbyPassAvailableFacility2.G(standbyPassAvailableFacility.getCaution());
        if (i == i2) {
            standbyPassAvailableFacility2.t2(null);
            return standbyPassAvailableFacility2;
        }
        W<RealmString> conflicts = standbyPassAvailableFacility.getConflicts();
        W<RealmString> w = new W<>();
        standbyPassAvailableFacility2.t2(w);
        int i3 = i + 1;
        int size = conflicts.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(conflicts.get(i4), i3, i2, map));
        }
        return standbyPassAvailableFacility2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "StandbyPassAvailableFacility", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "facilityCode", realmFieldType, false, false, true);
        bVar.b("", "available", RealmFieldType.BOOLEAN, false, false, true);
        bVar.b("", "caution", realmFieldType, false, false, true);
        bVar.a("", "conflicts", RealmFieldType.LIST, "RealmString");
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, StandbyPassAvailableFacility standbyPassAvailableFacility, Map<Z, Long> map) {
        if ((standbyPassAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassAvailableFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassAvailableFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassAvailableFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassAvailableFacility, Long.valueOf(jCreateRow));
        String facilityCode = standbyPassAvailableFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, standbyPassAvailableFacility.getAvailable(), false);
        String caution = standbyPassAvailableFacility.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
        }
        W<RealmString> conflicts = standbyPassAvailableFacility.getConflicts();
        if (conflicts != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
            for (RealmString realmString : conflicts) {
                Long lValueOf = map.get(realmString);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassAvailableFacility.class);
        while (it.hasNext()) {
            StandbyPassAvailableFacility standbyPassAvailableFacility = (StandbyPassAvailableFacility) it.next();
            if (!map.containsKey(standbyPassAvailableFacility)) {
                if ((standbyPassAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassAvailableFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassAvailableFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassAvailableFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassAvailableFacility, Long.valueOf(jCreateRow));
                String facilityCode = standbyPassAvailableFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, standbyPassAvailableFacility.getAvailable(), false);
                String caution = standbyPassAvailableFacility.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
                }
                W<RealmString> conflicts = standbyPassAvailableFacility.getConflicts();
                if (conflicts != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
                    for (RealmString realmString : conflicts) {
                        Long lValueOf = map.get(realmString);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, StandbyPassAvailableFacility standbyPassAvailableFacility, Map<Z, Long> map) {
        if ((standbyPassAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassAvailableFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassAvailableFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassAvailableFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassAvailableFacility, Long.valueOf(jCreateRow));
        String facilityCode = standbyPassAvailableFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, standbyPassAvailableFacility.getAvailable(), false);
        String caution = standbyPassAvailableFacility.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
        W<RealmString> conflicts = standbyPassAvailableFacility.getConflicts();
        if (conflicts == null || conflicts.size() != osList.Y()) {
            osList.K();
            if (conflicts != null) {
                for (RealmString realmString : conflicts) {
                    Long lValueOf = map.get(realmString);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = conflicts.size();
            for (int i = 0; i < size; i++) {
                RealmString realmString2 = conflicts.get(i);
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassAvailableFacility.class);
        while (it.hasNext()) {
            StandbyPassAvailableFacility standbyPassAvailableFacility = (StandbyPassAvailableFacility) it.next();
            if (!map.containsKey(standbyPassAvailableFacility)) {
                if ((standbyPassAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassAvailableFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassAvailableFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassAvailableFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassAvailableFacility, Long.valueOf(jCreateRow));
                String facilityCode = standbyPassAvailableFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, standbyPassAvailableFacility.getAvailable(), false);
                String caution = standbyPassAvailableFacility.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
                W<RealmString> conflicts = standbyPassAvailableFacility.getConflicts();
                if (conflicts == null || conflicts.size() != osList.Y()) {
                    osList.K();
                    if (conflicts != null) {
                        for (RealmString realmString : conflicts) {
                            Long lValueOf = map.get(realmString);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = conflicts.size();
                    for (int i = 0; i < size; i++) {
                        RealmString realmString2 = conflicts.get(i);
                        Long lValueOf2 = map.get(realmString2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(StandbyPassAvailableFacility.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypassavailablefacilityrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassAvailableFacilityRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_standbypassavailablefacilityrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableFacility, io.realm.InterfaceC1500d4
    public void A4(boolean z) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().x(this.e.f, z);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().I(this.e.f, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableFacility, io.realm.InterfaceC1500d4
    public void G(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'caution' to null.");
            }
            this.f.f().a(this.e.g, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'caution' to null.");
            }
            qVarF.b().O(this.e.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableFacility, io.realm.InterfaceC1500d4
    /* JADX INFO: renamed from: J */
    public String getCaution() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<StandbyPassAvailableFacility> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableFacility, io.realm.InterfaceC1500d4
    /* JADX INFO: renamed from: R4 */
    public boolean getAvailable() {
        this.f.e().i();
        return this.f.f().D(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableFacility, io.realm.InterfaceC1500d4
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableFacility, io.realm.InterfaceC1500d4
    public void g(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.f.f().a(this.e.e, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.e.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableFacility, io.realm.InterfaceC1500d4
    public void t2(W<RealmString> w) {
        int i = 0;
        if (this.f.g()) {
            if (!this.f.c() || this.f.d().contains("conflicts")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.f.e();
                W<RealmString> w2 = new W<>();
                for (RealmString realmString : w) {
                    if (realmString == null || AbstractC1490c0.Wm(realmString)) {
                        w2.add(realmString);
                    } else {
                        w2.add((RealmString) m.Z0(realmString, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.f.e().i();
        OsList osListG = this.f.f().G(this.e.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.f.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (RealmString) w.get(i);
            this.f.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableFacility, io.realm.InterfaceC1500d4
    /* JADX INFO: renamed from: w2 */
    public W<RealmString> getConflicts() {
        this.f.e().i();
        W<RealmString> w = this.g;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.f.f().G(this.e.h), this.f.e());
        this.g = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
