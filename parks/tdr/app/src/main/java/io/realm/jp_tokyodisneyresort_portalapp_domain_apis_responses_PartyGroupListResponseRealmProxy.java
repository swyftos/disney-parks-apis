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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupListResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy extends PartyGroupListResponse implements io.realm.internal.o, K0 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<PartyGroupListResponse> c;
    private W<PartyGroup> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("partyGroups", "partyGroups", osSchemaInfo.b("PartyGroupListResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy() {
        this.c.k();
    }

    public static PartyGroupListResponse an(M m, a aVar, PartyGroupListResponse partyGroupListResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(partyGroupListResponse);
        if (z3 != null) {
            return (PartyGroupListResponse) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_partygrouplistresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(PartyGroupListResponse.class), set).o1());
        map.put(partyGroupListResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_partygrouplistresponserealmproxyKn);
        W<PartyGroup> partyGroups = partyGroupListResponse.getPartyGroups();
        if (partyGroups != null) {
            W<PartyGroup> partyGroups2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_partygrouplistresponserealmproxyKn.getPartyGroups();
            partyGroups2.clear();
            int i = 0;
            while (i < partyGroups.size()) {
                PartyGroup partyGroup = partyGroups.get(i);
                PartyGroup partyGroup2 = (PartyGroup) map.get(partyGroup);
                if (partyGroup2 != null) {
                    partyGroups2.add(partyGroup2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    partyGroups2.add(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.a) m.Y().h(PartyGroup.class), partyGroup, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_partygrouplistresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroupListResponse bn(M m, a aVar, PartyGroupListResponse partyGroupListResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((partyGroupListResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupListResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupListResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return partyGroupListResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(partyGroupListResponse);
        return z2 != null ? (PartyGroupListResponse) z2 : an(m, aVar, partyGroupListResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroupListResponse dn(PartyGroupListResponse partyGroupListResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PartyGroupListResponse partyGroupListResponse2;
        if (i > i2 || partyGroupListResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(partyGroupListResponse);
        if (aVar == null) {
            partyGroupListResponse2 = new PartyGroupListResponse();
            map.put(partyGroupListResponse, new io.realm.internal.o.a<>(i, partyGroupListResponse2));
        } else {
            if (i >= aVar.a) {
                return (PartyGroupListResponse) aVar.b;
            }
            PartyGroupListResponse partyGroupListResponse3 = (PartyGroupListResponse) aVar.b;
            aVar.a = i;
            partyGroupListResponse2 = partyGroupListResponse3;
        }
        if (i == i2) {
            partyGroupListResponse2.Nk(null);
            return partyGroupListResponse2;
        }
        W<PartyGroup> partyGroups = partyGroupListResponse.getPartyGroups();
        W<PartyGroup> w = new W<>();
        partyGroupListResponse2.Nk(w);
        int i3 = i + 1;
        int size = partyGroups.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.fn(partyGroups.get(i4), i3, i2, map));
        }
        return partyGroupListResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PartyGroupListResponse", false, 1, 0);
        bVar.a("", "partyGroups", RealmFieldType.LIST, "PartyGroup");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, PartyGroupListResponse partyGroupListResponse, Map<Z, Long> map) {
        if ((partyGroupListResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupListResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupListResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PartyGroupListResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupListResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroupListResponse, Long.valueOf(jCreateRow));
        W<PartyGroup> partyGroups = partyGroupListResponse.getPartyGroups();
        if (partyGroups != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (PartyGroup partyGroup : partyGroups) {
                Long lValueOf = map.get(partyGroup);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.in(m, partyGroup, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PartyGroupListResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupListResponse.class);
        while (it.hasNext()) {
            PartyGroupListResponse partyGroupListResponse = (PartyGroupListResponse) it.next();
            if (!map.containsKey(partyGroupListResponse)) {
                if ((partyGroupListResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupListResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroupListResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(partyGroupListResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroupListResponse, Long.valueOf(jCreateRow));
                W<PartyGroup> partyGroups = partyGroupListResponse.getPartyGroups();
                if (partyGroups != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (PartyGroup partyGroup : partyGroups) {
                        Long lValueOf = map.get(partyGroup);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.in(m, partyGroup, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PartyGroupListResponse partyGroupListResponse, Map<Z, Long> map) {
        if ((partyGroupListResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupListResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupListResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PartyGroupListResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupListResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroupListResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<PartyGroup> partyGroups = partyGroupListResponse.getPartyGroups();
        if (partyGroups == null || partyGroups.size() != osList.Y()) {
            osList.K();
            if (partyGroups != null) {
                for (PartyGroup partyGroup : partyGroups) {
                    Long lValueOf = map.get(partyGroup);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.kn(m, partyGroup, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = partyGroups.size();
            for (int i = 0; i < size; i++) {
                PartyGroup partyGroup2 = partyGroups.get(i);
                Long lValueOf2 = map.get(partyGroup2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.kn(m, partyGroup2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PartyGroupListResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupListResponse.class);
        while (it.hasNext()) {
            PartyGroupListResponse partyGroupListResponse = (PartyGroupListResponse) it.next();
            if (!map.containsKey(partyGroupListResponse)) {
                if ((partyGroupListResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupListResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroupListResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(partyGroupListResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroupListResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<PartyGroup> partyGroups = partyGroupListResponse.getPartyGroups();
                if (partyGroups == null || partyGroups.size() != osList.Y()) {
                    osList.K();
                    if (partyGroups != null) {
                        for (PartyGroup partyGroup : partyGroups) {
                            Long lValueOf = map.get(partyGroup);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.kn(m, partyGroup, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = partyGroups.size();
                    for (int i = 0; i < size; i++) {
                        PartyGroup partyGroup2 = partyGroups.get(i);
                        Long lValueOf2 = map.get(partyGroup2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.kn(m, partyGroup2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PartyGroupListResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_partygrouplistresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupListResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_partygrouplistresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<PartyGroupListResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupListResponse, io.realm.K0
    public void Nk(W<PartyGroup> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("partyGroups")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<PartyGroup> w2 = new W<>();
                for (PartyGroup partyGroup : w) {
                    if (partyGroup == null || AbstractC1490c0.Wm(partyGroup)) {
                        w2.add(partyGroup);
                    } else {
                        w2.add((PartyGroup) m.Z0(partyGroup, new EnumC1610u[0]));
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
                Z z = (PartyGroup) w.get(i);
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
            Z z2 = (PartyGroup) w.get(i);
            this.c.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupListResponse, io.realm.K0
    /* JADX INFO: renamed from: me */
    public W<PartyGroup> getPartyGroups() {
        this.c.e().i();
        W<PartyGroup> w = this.d;
        if (w != null) {
            return w;
        }
        W<PartyGroup> w2 = new W<>(PartyGroup.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
