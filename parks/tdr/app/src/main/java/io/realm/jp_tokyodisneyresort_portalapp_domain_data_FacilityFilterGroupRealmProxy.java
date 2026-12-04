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
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy extends FacilityFilterGroup implements io.realm.internal.o, InterfaceC1480a2 {
    private static final OsObjectSchemaInfo h = in();
    private a e;
    private J<FacilityFilterGroup> f;
    private W<FacilityFilter> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FacilityFilterGroup");
            this.e = a("facilityFilterGroupTypeValue", "facilityFilterGroupTypeValue", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.h = a("filters", "filters", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy() {
        this.f.k();
    }

    public static FacilityFilterGroup en(M m, a aVar, FacilityFilterGroup facilityFilterGroup, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(facilityFilterGroup);
        if (z3 != null) {
            return (FacilityFilterGroup) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FacilityFilterGroup.class), set);
        osObjectBuilder.n1(aVar.e, facilityFilterGroup.getFacilityFilterGroupTypeValue());
        osObjectBuilder.n1(aVar.f, facilityFilterGroup.getName());
        osObjectBuilder.n1(aVar.g, facilityFilterGroup.getAnalyticsName());
        jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy jp_tokyodisneyresort_portalapp_domain_data_facilityfiltergrouprealmproxyOn = on(m, osObjectBuilder.o1());
        map.put(facilityFilterGroup, jp_tokyodisneyresort_portalapp_domain_data_facilityfiltergrouprealmproxyOn);
        W<FacilityFilter> filters = facilityFilterGroup.getFilters();
        if (filters != null) {
            W<FacilityFilter> filters2 = jp_tokyodisneyresort_portalapp_domain_data_facilityfiltergrouprealmproxyOn.getFilters();
            filters2.clear();
            int i = 0;
            while (i < filters.size()) {
                FacilityFilter facilityFilter = filters.get(i);
                FacilityFilter facilityFilter2 = (FacilityFilter) map.get(facilityFilter);
                if (facilityFilter2 != null) {
                    filters2.add(facilityFilter2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    filters2.add(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.gn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.a) m.Y().h(FacilityFilter.class), facilityFilter, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_facilityfiltergrouprealmproxyOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityFilterGroup fn(M m, a aVar, FacilityFilterGroup facilityFilterGroup, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((facilityFilterGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilterGroup)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityFilterGroup;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return facilityFilterGroup;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(facilityFilterGroup);
        return z2 != null ? (FacilityFilterGroup) z2 : en(m, aVar, facilityFilterGroup, z, map, set);
    }

    public static a gn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityFilterGroup hn(FacilityFilterGroup facilityFilterGroup, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FacilityFilterGroup facilityFilterGroup2;
        if (i > i2 || facilityFilterGroup == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(facilityFilterGroup);
        if (aVar == null) {
            facilityFilterGroup2 = new FacilityFilterGroup();
            map.put(facilityFilterGroup, new io.realm.internal.o.a<>(i, facilityFilterGroup2));
        } else {
            if (i >= aVar.a) {
                return (FacilityFilterGroup) aVar.b;
            }
            FacilityFilterGroup facilityFilterGroup3 = (FacilityFilterGroup) aVar.b;
            aVar.a = i;
            facilityFilterGroup2 = facilityFilterGroup3;
        }
        facilityFilterGroup2.mo1if(facilityFilterGroup.getFacilityFilterGroupTypeValue());
        facilityFilterGroup2.b(facilityFilterGroup.getName());
        facilityFilterGroup2.q(facilityFilterGroup.getAnalyticsName());
        if (i == i2) {
            facilityFilterGroup2.m0(null);
            return facilityFilterGroup2;
        }
        W<FacilityFilter> filters = facilityFilterGroup.getFilters();
        W<FacilityFilter> w = new W<>();
        facilityFilterGroup2.m0(w);
        int i3 = i + 1;
        int size = filters.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.in(filters.get(i4), i3, i2, map));
        }
        return facilityFilterGroup2;
    }

    private static OsObjectSchemaInfo in() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FacilityFilterGroup", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "facilityFilterGroupTypeValue", realmFieldType, false, false, true);
        bVar.b("", "name", realmFieldType, false, false, true);
        bVar.b("", "analyticsName", realmFieldType, false, false, true);
        bVar.a("", "filters", RealmFieldType.LIST, "FacilityFilter");
        return bVar.d();
    }

    public static OsObjectSchemaInfo jn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, FacilityFilterGroup facilityFilterGroup, Map<Z, Long> map) {
        if ((facilityFilterGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilterGroup)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityFilterGroup;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilityFilterGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityFilterGroup.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityFilterGroup, Long.valueOf(jCreateRow));
        String facilityFilterGroupTypeValue = facilityFilterGroup.getFacilityFilterGroupTypeValue();
        if (facilityFilterGroupTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityFilterGroupTypeValue, false);
        }
        String name = facilityFilterGroup.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        }
        String analyticsName = facilityFilterGroup.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, analyticsName, false);
        }
        W<FacilityFilter> filters = facilityFilterGroup.getFilters();
        if (filters != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
            for (FacilityFilter facilityFilter : filters) {
                Long lValueOf = map.get(facilityFilter);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.ln(m, facilityFilter, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilityFilterGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityFilterGroup.class);
        while (it.hasNext()) {
            FacilityFilterGroup facilityFilterGroup = (FacilityFilterGroup) it.next();
            if (!map.containsKey(facilityFilterGroup)) {
                if ((facilityFilterGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilterGroup)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityFilterGroup;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilityFilterGroup, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityFilterGroup, Long.valueOf(jCreateRow));
                String facilityFilterGroupTypeValue = facilityFilterGroup.getFacilityFilterGroupTypeValue();
                if (facilityFilterGroupTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityFilterGroupTypeValue, false);
                }
                String name = facilityFilterGroup.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                }
                String analyticsName = facilityFilterGroup.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, analyticsName, false);
                }
                W<FacilityFilter> filters = facilityFilterGroup.getFilters();
                if (filters != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
                    for (FacilityFilter facilityFilter : filters) {
                        Long lValueOf = map.get(facilityFilter);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.ln(m, facilityFilter, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, FacilityFilterGroup facilityFilterGroup, Map<Z, Long> map) {
        if ((facilityFilterGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilterGroup)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityFilterGroup;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilityFilterGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityFilterGroup.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityFilterGroup, Long.valueOf(jCreateRow));
        String facilityFilterGroupTypeValue = facilityFilterGroup.getFacilityFilterGroupTypeValue();
        if (facilityFilterGroupTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityFilterGroupTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String name = facilityFilterGroup.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String analyticsName = facilityFilterGroup.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, analyticsName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
        W<FacilityFilter> filters = facilityFilterGroup.getFilters();
        if (filters == null || filters.size() != osList.Y()) {
            osList.K();
            if (filters != null) {
                for (FacilityFilter facilityFilter : filters) {
                    Long lValueOf = map.get(facilityFilter);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.nn(m, facilityFilter, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = filters.size();
            for (int i = 0; i < size; i++) {
                FacilityFilter facilityFilter2 = filters.get(i);
                Long lValueOf2 = map.get(facilityFilter2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.nn(m, facilityFilter2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilityFilterGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityFilterGroup.class);
        while (it.hasNext()) {
            FacilityFilterGroup facilityFilterGroup = (FacilityFilterGroup) it.next();
            if (!map.containsKey(facilityFilterGroup)) {
                if ((facilityFilterGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilterGroup)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityFilterGroup;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilityFilterGroup, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityFilterGroup, Long.valueOf(jCreateRow));
                String facilityFilterGroupTypeValue = facilityFilterGroup.getFacilityFilterGroupTypeValue();
                if (facilityFilterGroupTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityFilterGroupTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String name = facilityFilterGroup.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String analyticsName = facilityFilterGroup.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
                W<FacilityFilter> filters = facilityFilterGroup.getFilters();
                if (filters == null || filters.size() != osList.Y()) {
                    osList.K();
                    if (filters != null) {
                        for (FacilityFilter facilityFilter : filters) {
                            Long lValueOf = map.get(facilityFilter);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.nn(m, facilityFilter, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = filters.size();
                    for (int i = 0; i < size; i++) {
                        FacilityFilter facilityFilter2 = filters.get(i);
                        Long lValueOf2 = map.get(facilityFilter2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterRealmProxy.nn(m, facilityFilter2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy on(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FacilityFilterGroup.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy jp_tokyodisneyresort_portalapp_domain_data_facilityfiltergrouprealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_facilityfiltergrouprealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<FacilityFilterGroup> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup, io.realm.InterfaceC1480a2
    /* JADX INFO: renamed from: Yf */
    public String getFacilityFilterGroupTypeValue() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup, io.realm.InterfaceC1480a2
    public void b(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.f.f().a(this.e.f, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.e.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup, io.realm.InterfaceC1480a2
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup, io.realm.InterfaceC1480a2
    /* JADX INFO: renamed from: if */
    public void mo1if(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityFilterGroupTypeValue' to null.");
            }
            this.f.f().a(this.e.e, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityFilterGroupTypeValue' to null.");
            }
            qVarF.b().O(this.e.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup, io.realm.InterfaceC1480a2
    public void m0(W<FacilityFilter> w) {
        int i = 0;
        if (this.f.g()) {
            if (!this.f.c() || this.f.d().contains("filters")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.f.e();
                W<FacilityFilter> w2 = new W<>();
                for (FacilityFilter facilityFilter : w) {
                    if (facilityFilter == null || AbstractC1490c0.Wm(facilityFilter)) {
                        w2.add(facilityFilter);
                    } else {
                        w2.add((FacilityFilter) m.Z0(facilityFilter, new EnumC1610u[0]));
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
                Z z = (FacilityFilter) w.get(i);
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
            Z z2 = (FacilityFilter) w.get(i);
            this.f.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup, io.realm.InterfaceC1480a2
    /* JADX INFO: renamed from: n0 */
    public W<FacilityFilter> getFilters() {
        this.f.e().i();
        W<FacilityFilter> w = this.g;
        if (w != null) {
            return w;
        }
        W<FacilityFilter> w2 = new W<>(FacilityFilter.class, this.f.f().G(this.e.h), this.f.e());
        this.g = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup, io.realm.InterfaceC1480a2
    public void q(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.f.f().a(this.e.g, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.e.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup, io.realm.InterfaceC1480a2
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
