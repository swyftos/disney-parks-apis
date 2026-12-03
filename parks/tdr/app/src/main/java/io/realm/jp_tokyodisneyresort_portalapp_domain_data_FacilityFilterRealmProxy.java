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
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy extends FacilityFilter implements io.realm.internal.o, InterfaceC1486b2 {
    private static final OsObjectSchemaInfo j = jn();
    private a g;
    private J<FacilityFilter> h;
    private W<RealmString> i;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FacilityFilter");
            this.e = a("type", "type", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("weight", "weight", osObjectSchemaInfoB);
            this.h = a("facilityCategoriesEnumValues", "facilityCategoriesEnumValues", osObjectSchemaInfoB);
            this.i = a("facilityFilterConditionTypeValue", "facilityFilterConditionTypeValue", osObjectSchemaInfoB);
            this.j = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
            aVar2.i = aVar.i;
            aVar2.j = aVar.j;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy() {
        this.h.k();
    }

    public static FacilityFilter fn(M m, a aVar, FacilityFilter facilityFilter, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(facilityFilter);
        if (z3 != null) {
            return (FacilityFilter) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FacilityFilter.class), set);
        osObjectBuilder.n1(aVar.e, facilityFilter.getType());
        osObjectBuilder.n1(aVar.f, facilityFilter.getName());
        osObjectBuilder.i1(aVar.g, Long.valueOf(facilityFilter.getWeight()));
        osObjectBuilder.n1(aVar.i, facilityFilter.getFacilityFilterConditionTypeValue());
        osObjectBuilder.n1(aVar.j, facilityFilter.getAnalyticsName());
        jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_facilityfilterrealmproxyPn = pn(m, osObjectBuilder.o1());
        map.put(facilityFilter, jp_tokyodisneyresort_portalapp_domain_data_facilityfilterrealmproxyPn);
        W<RealmString> facilityCategoriesEnumValues = facilityFilter.getFacilityCategoriesEnumValues();
        if (facilityCategoriesEnumValues != null) {
            W<RealmString> facilityCategoriesEnumValues2 = jp_tokyodisneyresort_portalapp_domain_data_facilityfilterrealmproxyPn.getFacilityCategoriesEnumValues();
            facilityCategoriesEnumValues2.clear();
            int i = 0;
            while (i < facilityCategoriesEnumValues.size()) {
                RealmString realmString = facilityCategoriesEnumValues.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    facilityCategoriesEnumValues2.add(realmString2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    facilityCategoriesEnumValues2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_facilityfilterrealmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityFilter gn(M m, a aVar, FacilityFilter facilityFilter, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((facilityFilter instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilter)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityFilter;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return facilityFilter;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(facilityFilter);
        return z2 != null ? (FacilityFilter) z2 : fn(m, aVar, facilityFilter, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityFilter in(FacilityFilter facilityFilter, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FacilityFilter facilityFilter2;
        if (i > i2 || facilityFilter == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(facilityFilter);
        if (aVar == null) {
            facilityFilter2 = new FacilityFilter();
            map.put(facilityFilter, new io.realm.internal.o.a<>(i, facilityFilter2));
        } else {
            if (i >= aVar.a) {
                return (FacilityFilter) aVar.b;
            }
            FacilityFilter facilityFilter3 = (FacilityFilter) aVar.b;
            aVar.a = i;
            facilityFilter2 = facilityFilter3;
        }
        facilityFilter2.zb(facilityFilter.getType());
        facilityFilter2.b(facilityFilter.getName());
        facilityFilter2.h(facilityFilter.getWeight());
        if (i == i2) {
            facilityFilter2.va(null);
        } else {
            W<RealmString> facilityCategoriesEnumValues = facilityFilter.getFacilityCategoriesEnumValues();
            W<RealmString> w = new W<>();
            facilityFilter2.va(w);
            int i3 = i + 1;
            int size = facilityCategoriesEnumValues.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(facilityCategoriesEnumValues.get(i4), i3, i2, map));
            }
        }
        facilityFilter2.Wa(facilityFilter.getFacilityFilterConditionTypeValue());
        facilityFilter2.q(facilityFilter.getAnalyticsName());
        return facilityFilter2;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FacilityFilter", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "type", realmFieldType, false, false, true);
        bVar.b("", "name", realmFieldType, false, false, true);
        bVar.b("", "weight", RealmFieldType.INTEGER, false, false, true);
        bVar.a("", "facilityCategoriesEnumValues", RealmFieldType.LIST, "RealmString");
        bVar.b("", "facilityFilterConditionTypeValue", realmFieldType, false, false, false);
        bVar.b("", "analyticsName", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo kn() {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, FacilityFilter facilityFilter, Map<Z, Long> map) {
        if ((facilityFilter instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilter)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityFilter;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilityFilter.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityFilter.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityFilter, Long.valueOf(jCreateRow));
        String type = facilityFilter.getType();
        if (type != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, type, false);
        }
        String name = facilityFilter.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, facilityFilter.getWeight(), false);
        W<RealmString> facilityCategoriesEnumValues = facilityFilter.getFacilityCategoriesEnumValues();
        if (facilityCategoriesEnumValues != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
            for (RealmString realmString : facilityCategoriesEnumValues) {
                Long lValueOf = map.get(realmString);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        String facilityFilterConditionTypeValue = facilityFilter.getFacilityFilterConditionTypeValue();
        if (facilityFilterConditionTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, facilityFilterConditionTypeValue, false);
        }
        String analyticsName = facilityFilter.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, analyticsName, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilityFilter.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityFilter.class);
        while (it.hasNext()) {
            FacilityFilter facilityFilter = (FacilityFilter) it.next();
            if (!map.containsKey(facilityFilter)) {
                if ((facilityFilter instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilter)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityFilter;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilityFilter, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityFilter, Long.valueOf(jCreateRow));
                String type = facilityFilter.getType();
                if (type != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, type, false);
                }
                String name = facilityFilter.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, facilityFilter.getWeight(), false);
                W<RealmString> facilityCategoriesEnumValues = facilityFilter.getFacilityCategoriesEnumValues();
                if (facilityCategoriesEnumValues != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
                    for (RealmString realmString : facilityCategoriesEnumValues) {
                        Long lValueOf = map.get(realmString);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                String facilityFilterConditionTypeValue = facilityFilter.getFacilityFilterConditionTypeValue();
                if (facilityFilterConditionTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, facilityFilterConditionTypeValue, false);
                }
                String analyticsName = facilityFilter.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, analyticsName, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, FacilityFilter facilityFilter, Map<Z, Long> map) {
        if ((facilityFilter instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilter)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityFilter;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilityFilter.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityFilter.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityFilter, Long.valueOf(jCreateRow));
        String type = facilityFilter.getType();
        if (type != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, type, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String name = facilityFilter.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, facilityFilter.getWeight(), false);
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
        W<RealmString> facilityCategoriesEnumValues = facilityFilter.getFacilityCategoriesEnumValues();
        if (facilityCategoriesEnumValues == null || facilityCategoriesEnumValues.size() != osList.Y()) {
            osList.K();
            if (facilityCategoriesEnumValues != null) {
                for (RealmString realmString : facilityCategoriesEnumValues) {
                    Long lValueOf = map.get(realmString);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = facilityCategoriesEnumValues.size();
            for (int i = 0; i < size; i++) {
                RealmString realmString2 = facilityCategoriesEnumValues.get(i);
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        String facilityFilterConditionTypeValue = facilityFilter.getFacilityFilterConditionTypeValue();
        if (facilityFilterConditionTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, facilityFilterConditionTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String analyticsName = facilityFilter.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, analyticsName, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j2;
        long j3;
        long j4;
        Table tableN1 = m.n1(FacilityFilter.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityFilter.class);
        while (it.hasNext()) {
            FacilityFilter facilityFilter = (FacilityFilter) it.next();
            if (!map.containsKey(facilityFilter)) {
                if ((facilityFilter instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilter)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityFilter;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilityFilter, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityFilter, Long.valueOf(jCreateRow));
                String type = facilityFilter.getType();
                if (type != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, type, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String name = facilityFilter.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, facilityFilter.getWeight(), false);
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
                W<RealmString> facilityCategoriesEnumValues = facilityFilter.getFacilityCategoriesEnumValues();
                if (facilityCategoriesEnumValues == null || facilityCategoriesEnumValues.size() != osList.Y()) {
                    table = tableN1;
                    j2 = nativePtr;
                    j3 = jCreateRow;
                    osList.K();
                    if (facilityCategoriesEnumValues != null) {
                        for (RealmString realmString : facilityCategoriesEnumValues) {
                            Long lValueOf = map.get(realmString);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = facilityCategoriesEnumValues.size();
                    int i = 0;
                    while (i < size) {
                        RealmString realmString2 = facilityCategoriesEnumValues.get(i);
                        Long lValueOf2 = map.get(realmString2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        facilityCategoriesEnumValues = facilityCategoriesEnumValues;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        jCreateRow = jCreateRow;
                    }
                    table = tableN1;
                    j2 = nativePtr;
                    j3 = jCreateRow;
                }
                String facilityFilterConditionTypeValue = facilityFilter.getFacilityFilterConditionTypeValue();
                if (facilityFilterConditionTypeValue != null) {
                    nativePtr = j2;
                    j4 = j3;
                    Table.nativeSetString(nativePtr, aVar.i, j4, facilityFilterConditionTypeValue, false);
                } else {
                    nativePtr = j2;
                    j4 = j3;
                    Table.nativeSetNull(nativePtr, aVar.i, j4, false);
                }
                String analyticsName = facilityFilter.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j4, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, j4, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FacilityFilter.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_facilityfilterrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_facilityfilterrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<FacilityFilter> j2 = new J<>(this);
        this.h = j2;
        j2.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter, io.realm.InterfaceC1486b2
    public void Wa(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.i);
                return;
            } else {
                this.h.f().a(this.g.i, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter, io.realm.InterfaceC1486b2
    /* JADX INFO: renamed from: Wc */
    public String getFacilityFilterConditionTypeValue() {
        this.h.e().i();
        return this.h.f().O(this.g.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter, io.realm.InterfaceC1486b2
    public void b(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.h.f().a(this.g.f, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.g.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter, io.realm.InterfaceC1486b2
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.h.e().i();
        return this.h.f().O(this.g.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter, io.realm.InterfaceC1486b2
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.h.e().i();
        return this.h.f().E(this.g.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter, io.realm.InterfaceC1486b2
    public void h(long j2) {
        if (!this.h.g()) {
            this.h.e().i();
            this.h.f().j(this.g.g, j2);
        } else if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            qVarF.b().M(this.g.g, qVarF.T(), j2, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter, io.realm.InterfaceC1486b2
    /* JADX INFO: renamed from: m3 */
    public String getType() {
        this.h.e().i();
        return this.h.f().O(this.g.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter, io.realm.InterfaceC1486b2
    public void q(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.h.f().a(this.g.j, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.g.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter, io.realm.InterfaceC1486b2
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.h.e().i();
        return this.h.f().O(this.g.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter, io.realm.InterfaceC1486b2
    public void va(W<RealmString> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("facilityCategoriesEnumValues")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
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
        this.h.e().i();
        OsList osListG = this.h.f().G(this.g.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.h.b(z);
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
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter, io.realm.InterfaceC1486b2
    public void zb(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'type' to null.");
            }
            this.h.f().a(this.g.e, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'type' to null.");
            }
            qVarF.b().O(this.g.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter, io.realm.InterfaceC1486b2
    /* JADX INFO: renamed from: zl */
    public W<RealmString> getFacilityCategoriesEnumValues() {
        this.h.e().i();
        W<RealmString> w = this.i;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.h.f().G(this.g.h), this.h.e());
        this.i = w2;
        return w2;
    }
}
