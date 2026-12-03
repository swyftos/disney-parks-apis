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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityFilterResponse;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy extends FacilityFilterResponse implements io.realm.internal.o, InterfaceC1616v0 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<FacilityFilterResponse> c;
    private W<FacilityFilterGroup> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("groups", "groups", osSchemaInfo.b("FacilityFilterResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy() {
        this.c.k();
    }

    public static FacilityFilterResponse an(M m, a aVar, FacilityFilterResponse facilityFilterResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(facilityFilterResponse);
        if (z3 != null) {
            return (FacilityFilterResponse) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityfilterresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(FacilityFilterResponse.class), set).o1());
        map.put(facilityFilterResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityfilterresponserealmproxyKn);
        W<FacilityFilterGroup> groups = facilityFilterResponse.getGroups();
        if (groups != null) {
            W<FacilityFilterGroup> groups2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityfilterresponserealmproxyKn.getGroups();
            groups2.clear();
            int i = 0;
            while (i < groups.size()) {
                FacilityFilterGroup facilityFilterGroup = groups.get(i);
                FacilityFilterGroup facilityFilterGroup2 = (FacilityFilterGroup) map.get(facilityFilterGroup);
                if (facilityFilterGroup2 != null) {
                    groups2.add(facilityFilterGroup2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    groups2.add(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.fn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.a) m.Y().h(FacilityFilterGroup.class), facilityFilterGroup, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityfilterresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityFilterResponse bn(M m, a aVar, FacilityFilterResponse facilityFilterResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((facilityFilterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilterResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityFilterResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return facilityFilterResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(facilityFilterResponse);
        return z2 != null ? (FacilityFilterResponse) z2 : an(m, aVar, facilityFilterResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityFilterResponse dn(FacilityFilterResponse facilityFilterResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FacilityFilterResponse facilityFilterResponse2;
        if (i > i2 || facilityFilterResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(facilityFilterResponse);
        if (aVar == null) {
            facilityFilterResponse2 = new FacilityFilterResponse();
            map.put(facilityFilterResponse, new io.realm.internal.o.a<>(i, facilityFilterResponse2));
        } else {
            if (i >= aVar.a) {
                return (FacilityFilterResponse) aVar.b;
            }
            FacilityFilterResponse facilityFilterResponse3 = (FacilityFilterResponse) aVar.b;
            aVar.a = i;
            facilityFilterResponse2 = facilityFilterResponse3;
        }
        if (i == i2) {
            facilityFilterResponse2.K3(null);
            return facilityFilterResponse2;
        }
        W<FacilityFilterGroup> groups = facilityFilterResponse.getGroups();
        W<FacilityFilterGroup> w = new W<>();
        facilityFilterResponse2.K3(w);
        int i3 = i + 1;
        int size = groups.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.hn(groups.get(i4), i3, i2, map));
        }
        return facilityFilterResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FacilityFilterResponse", false, 1, 0);
        bVar.a("", "groups", RealmFieldType.LIST, "FacilityFilterGroup");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, FacilityFilterResponse facilityFilterResponse, Map<Z, Long> map) {
        if ((facilityFilterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilterResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityFilterResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilityFilterResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityFilterResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityFilterResponse, Long.valueOf(jCreateRow));
        W<FacilityFilterGroup> groups = facilityFilterResponse.getGroups();
        if (groups != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (FacilityFilterGroup facilityFilterGroup : groups) {
                Long lValueOf = map.get(facilityFilterGroup);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.kn(m, facilityFilterGroup, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilityFilterResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityFilterResponse.class);
        while (it.hasNext()) {
            FacilityFilterResponse facilityFilterResponse = (FacilityFilterResponse) it.next();
            if (!map.containsKey(facilityFilterResponse)) {
                if ((facilityFilterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilterResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityFilterResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilityFilterResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityFilterResponse, Long.valueOf(jCreateRow));
                W<FacilityFilterGroup> groups = facilityFilterResponse.getGroups();
                if (groups != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (FacilityFilterGroup facilityFilterGroup : groups) {
                        Long lValueOf = map.get(facilityFilterGroup);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.kn(m, facilityFilterGroup, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, FacilityFilterResponse facilityFilterResponse, Map<Z, Long> map) {
        if ((facilityFilterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilterResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityFilterResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilityFilterResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityFilterResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityFilterResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<FacilityFilterGroup> groups = facilityFilterResponse.getGroups();
        if (groups == null || groups.size() != osList.Y()) {
            osList.K();
            if (groups != null) {
                for (FacilityFilterGroup facilityFilterGroup : groups) {
                    Long lValueOf = map.get(facilityFilterGroup);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.mn(m, facilityFilterGroup, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = groups.size();
            for (int i = 0; i < size; i++) {
                FacilityFilterGroup facilityFilterGroup2 = groups.get(i);
                Long lValueOf2 = map.get(facilityFilterGroup2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.mn(m, facilityFilterGroup2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilityFilterResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityFilterResponse.class);
        while (it.hasNext()) {
            FacilityFilterResponse facilityFilterResponse = (FacilityFilterResponse) it.next();
            if (!map.containsKey(facilityFilterResponse)) {
                if ((facilityFilterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityFilterResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityFilterResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilityFilterResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityFilterResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<FacilityFilterGroup> groups = facilityFilterResponse.getGroups();
                if (groups == null || groups.size() != osList.Y()) {
                    osList.K();
                    if (groups != null) {
                        for (FacilityFilterGroup facilityFilterGroup : groups) {
                            Long lValueOf = map.get(facilityFilterGroup);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.mn(m, facilityFilterGroup, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = groups.size();
                    for (int i = 0; i < size; i++) {
                        FacilityFilterGroup facilityFilterGroup2 = groups.get(i);
                        Long lValueOf2 = map.get(facilityFilterGroup2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FacilityFilterGroupRealmProxy.mn(m, facilityFilterGroup2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FacilityFilterResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityfilterresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityFilterResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityfilterresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityFilterResponse, io.realm.InterfaceC1616v0
    public void K3(W<FacilityFilterGroup> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("groups")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<FacilityFilterGroup> w2 = new W<>();
                for (FacilityFilterGroup facilityFilterGroup : w) {
                    if (facilityFilterGroup == null || AbstractC1490c0.Wm(facilityFilterGroup)) {
                        w2.add(facilityFilterGroup);
                    } else {
                        w2.add((FacilityFilterGroup) m.Z0(facilityFilterGroup, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.c.e().i();
        OsList osListG = this.c.f().G(this.b.e);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (FacilityFilterGroup) w.get(i);
                this.c.b(z);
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
            Z z2 = (FacilityFilterGroup) w.get(i);
            this.c.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<FacilityFilterResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityFilterResponse, io.realm.InterfaceC1616v0
    /* JADX INFO: renamed from: d4 */
    public W<FacilityFilterGroup> getGroups() {
        this.c.e().i();
        W<FacilityFilterGroup> w = this.d;
        if (w != null) {
            return w;
        }
        W<FacilityFilterGroup> w2 = new W<>(FacilityFilterGroup.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
