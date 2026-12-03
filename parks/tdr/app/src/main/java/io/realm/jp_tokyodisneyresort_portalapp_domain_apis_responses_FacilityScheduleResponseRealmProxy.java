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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityScheduleResponse;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy extends FacilityScheduleResponse implements io.realm.internal.o, InterfaceC1621w0 {
    private static final OsObjectSchemaInfo g = hn();
    private a c;
    private J<FacilityScheduleResponse> d;
    private W<GreetingSchedule> e;
    private W<EntertainmentSchedule> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FacilityScheduleResponse");
            this.e = a("greetings", "greetings", osObjectSchemaInfoB);
            this.f = a("entertainments", "entertainments", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy() {
        this.d.k();
    }

    public static FacilityScheduleResponse dn(M m, a aVar, FacilityScheduleResponse facilityScheduleResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(facilityScheduleResponse);
        if (oVar != null) {
            return (FacilityScheduleResponse) oVar;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityscheduleresponserealmproxyNn = nn(m, new OsObjectBuilder(m.n1(FacilityScheduleResponse.class), set).o1());
        map.put(facilityScheduleResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityscheduleresponserealmproxyNn);
        W<GreetingSchedule> greetings = facilityScheduleResponse.getGreetings();
        if (greetings != null) {
            W<GreetingSchedule> greetings2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityscheduleresponserealmproxyNn.getGreetings();
            greetings2.clear();
            for (int i = 0; i < greetings.size(); i++) {
                GreetingSchedule greetingSchedule = greetings.get(i);
                GreetingSchedule greetingSchedule2 = (GreetingSchedule) map.get(greetingSchedule);
                if (greetingSchedule2 != null) {
                    greetings2.add(greetingSchedule2);
                } else {
                    greetings2.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.a) m.Y().h(GreetingSchedule.class), greetingSchedule, z, map, set));
                }
            }
        }
        W<EntertainmentSchedule> entertainments = facilityScheduleResponse.getEntertainments();
        if (entertainments != null) {
            W<EntertainmentSchedule> entertainments2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityscheduleresponserealmproxyNn.getEntertainments();
            entertainments2.clear();
            for (int i2 = 0; i2 < entertainments.size(); i2++) {
                EntertainmentSchedule entertainmentSchedule = entertainments.get(i2);
                EntertainmentSchedule entertainmentSchedule2 = (EntertainmentSchedule) map.get(entertainmentSchedule);
                if (entertainmentSchedule2 != null) {
                    entertainments2.add(entertainmentSchedule2);
                } else {
                    entertainments2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.hn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.a) m.Y().h(EntertainmentSchedule.class), entertainmentSchedule, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityscheduleresponserealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityScheduleResponse en(M m, a aVar, FacilityScheduleResponse facilityScheduleResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((facilityScheduleResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityScheduleResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return facilityScheduleResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(facilityScheduleResponse);
        return z2 != null ? (FacilityScheduleResponse) z2 : dn(m, aVar, facilityScheduleResponse, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityScheduleResponse gn(FacilityScheduleResponse facilityScheduleResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FacilityScheduleResponse facilityScheduleResponse2;
        if (i > i2 || facilityScheduleResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(facilityScheduleResponse);
        if (aVar == null) {
            facilityScheduleResponse2 = new FacilityScheduleResponse();
            map.put(facilityScheduleResponse, new io.realm.internal.o.a<>(i, facilityScheduleResponse2));
        } else {
            if (i >= aVar.a) {
                return (FacilityScheduleResponse) aVar.b;
            }
            FacilityScheduleResponse facilityScheduleResponse3 = (FacilityScheduleResponse) aVar.b;
            aVar.a = i;
            facilityScheduleResponse2 = facilityScheduleResponse3;
        }
        if (i == i2) {
            facilityScheduleResponse2.k2(null);
        } else {
            W<GreetingSchedule> greetings = facilityScheduleResponse.getGreetings();
            W<GreetingSchedule> w = new W<>();
            facilityScheduleResponse2.k2(w);
            int i3 = i + 1;
            int size = greetings.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.gn(greetings.get(i4), i3, i2, map));
            }
        }
        if (i == i2) {
            facilityScheduleResponse2.E2(null);
            return facilityScheduleResponse2;
        }
        W<EntertainmentSchedule> entertainments = facilityScheduleResponse.getEntertainments();
        W<EntertainmentSchedule> w2 = new W<>();
        facilityScheduleResponse2.E2(w2);
        int i9 = i + 1;
        int size2 = entertainments.size();
        for (int i10 = 0; i10 < size2; i10++) {
            w2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.jn(entertainments.get(i10), i9, i2, map));
        }
        return facilityScheduleResponse2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FacilityScheduleResponse", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.LIST;
        bVar.a("", "greetings", realmFieldType, "GreetingSchedule");
        bVar.a("", "entertainments", realmFieldType, "EntertainmentSchedule");
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, FacilityScheduleResponse facilityScheduleResponse, Map<Z, Long> map) {
        if ((facilityScheduleResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityScheduleResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilityScheduleResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityScheduleResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityScheduleResponse, Long.valueOf(jCreateRow));
        W<GreetingSchedule> greetings = facilityScheduleResponse.getGreetings();
        if (greetings != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (GreetingSchedule greetingSchedule : greetings) {
                Long lValueOf = map.get(greetingSchedule);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.jn(m, greetingSchedule, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        W<EntertainmentSchedule> entertainments = facilityScheduleResponse.getEntertainments();
        if (entertainments != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (EntertainmentSchedule entertainmentSchedule : entertainments) {
                Long lValueOf2 = map.get(entertainmentSchedule);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.mn(m, entertainmentSchedule, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilityScheduleResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityScheduleResponse.class);
        while (it.hasNext()) {
            FacilityScheduleResponse facilityScheduleResponse = (FacilityScheduleResponse) it.next();
            if (!map.containsKey(facilityScheduleResponse)) {
                if ((facilityScheduleResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityScheduleResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilityScheduleResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityScheduleResponse, Long.valueOf(jCreateRow));
                W<GreetingSchedule> greetings = facilityScheduleResponse.getGreetings();
                if (greetings != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (GreetingSchedule greetingSchedule : greetings) {
                        Long lValueOf = map.get(greetingSchedule);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.jn(m, greetingSchedule, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                W<EntertainmentSchedule> entertainments = facilityScheduleResponse.getEntertainments();
                if (entertainments != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (EntertainmentSchedule entertainmentSchedule : entertainments) {
                        Long lValueOf2 = map.get(entertainmentSchedule);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.mn(m, entertainmentSchedule, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, FacilityScheduleResponse facilityScheduleResponse, Map<Z, Long> map) {
        if ((facilityScheduleResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityScheduleResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilityScheduleResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityScheduleResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityScheduleResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<GreetingSchedule> greetings = facilityScheduleResponse.getGreetings();
        if (greetings == null || greetings.size() != osList.Y()) {
            osList.K();
            if (greetings != null) {
                for (GreetingSchedule greetingSchedule : greetings) {
                    Long lValueOf = map.get(greetingSchedule);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.ln(m, greetingSchedule, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = greetings.size();
            for (int i = 0; i < size; i++) {
                GreetingSchedule greetingSchedule2 = greetings.get(i);
                Long lValueOf2 = map.get(greetingSchedule2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.ln(m, greetingSchedule2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<EntertainmentSchedule> entertainments = facilityScheduleResponse.getEntertainments();
        if (entertainments == null || entertainments.size() != osList2.Y()) {
            osList2.K();
            if (entertainments != null) {
                for (EntertainmentSchedule entertainmentSchedule : entertainments) {
                    Long lValueOf3 = map.get(entertainmentSchedule);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.on(m, entertainmentSchedule, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = entertainments.size();
            for (int i2 = 0; i2 < size2; i2++) {
                EntertainmentSchedule entertainmentSchedule2 = entertainments.get(i2);
                Long lValueOf4 = map.get(entertainmentSchedule2);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.on(m, entertainmentSchedule2, map));
                }
                osList2.V(i2, lValueOf4.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilityScheduleResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityScheduleResponse.class);
        while (it.hasNext()) {
            FacilityScheduleResponse facilityScheduleResponse = (FacilityScheduleResponse) it.next();
            if (!map.containsKey(facilityScheduleResponse)) {
                if ((facilityScheduleResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityScheduleResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilityScheduleResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityScheduleResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<GreetingSchedule> greetings = facilityScheduleResponse.getGreetings();
                if (greetings == null || greetings.size() != osList.Y()) {
                    osList.K();
                    if (greetings != null) {
                        for (GreetingSchedule greetingSchedule : greetings) {
                            Long lValueOf = map.get(greetingSchedule);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.ln(m, greetingSchedule, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = greetings.size();
                    for (int i = 0; i < size; i++) {
                        GreetingSchedule greetingSchedule2 = greetings.get(i);
                        Long lValueOf2 = map.get(greetingSchedule2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxy.ln(m, greetingSchedule2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<EntertainmentSchedule> entertainments = facilityScheduleResponse.getEntertainments();
                if (entertainments == null || entertainments.size() != osList2.Y()) {
                    osList2.K();
                    if (entertainments != null) {
                        for (EntertainmentSchedule entertainmentSchedule : entertainments) {
                            Long lValueOf3 = map.get(entertainmentSchedule);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.on(m, entertainmentSchedule, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = entertainments.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        EntertainmentSchedule entertainmentSchedule2 = entertainments.get(i2);
                        Long lValueOf4 = map.get(entertainmentSchedule2);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxy.on(m, entertainmentSchedule2, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FacilityScheduleResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityscheduleresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityScheduleResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_facilityscheduleresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityScheduleResponse, io.realm.InterfaceC1621w0
    public void E2(W<EntertainmentSchedule> w) {
        int i = 0;
        if (this.d.g()) {
            if (!this.d.c() || this.d.d().contains("entertainments")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.d.e();
                W<EntertainmentSchedule> w2 = new W<>();
                for (EntertainmentSchedule entertainmentSchedule : w) {
                    if (entertainmentSchedule == null || AbstractC1490c0.Wm(entertainmentSchedule)) {
                        w2.add(entertainmentSchedule);
                    } else {
                        w2.add((EntertainmentSchedule) m.b1(entertainmentSchedule, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.d.e().i();
        OsList osListG = this.d.f().G(this.c.f);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (EntertainmentSchedule) w.get(i);
                this.d.b(z);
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
            Z z2 = (EntertainmentSchedule) w.get(i);
            this.d.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<FacilityScheduleResponse> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityScheduleResponse, io.realm.InterfaceC1621w0
    /* JADX INFO: renamed from: Q1 */
    public W<GreetingSchedule> getGreetings() {
        this.d.e().i();
        W<GreetingSchedule> w = this.e;
        if (w != null) {
            return w;
        }
        W<GreetingSchedule> w2 = new W<>(GreetingSchedule.class, this.d.f().G(this.c.e), this.d.e());
        this.e = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityScheduleResponse, io.realm.InterfaceC1621w0
    public void k2(W<GreetingSchedule> w) {
        int i = 0;
        if (this.d.g()) {
            if (!this.d.c() || this.d.d().contains("greetings")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.d.e();
                W<GreetingSchedule> w2 = new W<>();
                for (GreetingSchedule greetingSchedule : w) {
                    if (greetingSchedule == null || AbstractC1490c0.Wm(greetingSchedule)) {
                        w2.add(greetingSchedule);
                    } else {
                        w2.add((GreetingSchedule) m.b1(greetingSchedule, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.d.e().i();
        OsList osListG = this.d.f().G(this.c.e);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (GreetingSchedule) w.get(i);
                this.d.b(z);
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
            Z z2 = (GreetingSchedule) w.get(i);
            this.d.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityScheduleResponse, io.realm.InterfaceC1621w0
    /* JADX INFO: renamed from: p2 */
    public W<EntertainmentSchedule> getEntertainments() {
        this.d.e().i();
        W<EntertainmentSchedule> w = this.f;
        if (w != null) {
            return w;
        }
        W<EntertainmentSchedule> w2 = new W<>(EntertainmentSchedule.class, this.d.f().G(this.c.f), this.d.e());
        this.f = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
