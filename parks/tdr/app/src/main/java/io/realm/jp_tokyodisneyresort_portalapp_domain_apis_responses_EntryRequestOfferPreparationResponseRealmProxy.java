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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferPreparationResponse;
import jp.tokyodisneyresort.portalapp.domain.data.TicketStatus;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy extends EntryRequestOfferPreparationResponse implements io.realm.internal.o, InterfaceC1596r0 {
    private static final OsObjectSchemaInfo f = fn();
    private a c;
    private J<EntryRequestOfferPreparationResponse> d;
    private W<TicketStatus> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestOfferPreparationResponse");
            this.e = a("offerId", "offerId", osObjectSchemaInfoB);
            this.f = a("ticketStatuses", "ticketStatuses", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy() {
        this.d.k();
    }

    public static EntryRequestOfferPreparationResponse bn(M m, a aVar, EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(entryRequestOfferPreparationResponse);
        if (z3 != null) {
            return (EntryRequestOfferPreparationResponse) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntryRequestOfferPreparationResponse.class), set);
        osObjectBuilder.n1(aVar.e, entryRequestOfferPreparationResponse.getOfferId());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferpreparationresponserealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(entryRequestOfferPreparationResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferpreparationresponserealmproxyLn);
        W<TicketStatus> ticketStatuses = entryRequestOfferPreparationResponse.getTicketStatuses();
        if (ticketStatuses != null) {
            W<TicketStatus> ticketStatuses2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferpreparationresponserealmproxyLn.getTicketStatuses();
            ticketStatuses2.clear();
            int i = 0;
            while (i < ticketStatuses.size()) {
                TicketStatus ticketStatus = ticketStatuses.get(i);
                TicketStatus ticketStatus2 = (TicketStatus) map.get(ticketStatus);
                if (ticketStatus2 != null) {
                    ticketStatuses2.add(ticketStatus2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    ticketStatuses2.add(jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.a) m.Y().h(TicketStatus.class), ticketStatus, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferpreparationresponserealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferPreparationResponse cn(M m, a aVar, EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entryRequestOfferPreparationResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferPreparationResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferPreparationResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entryRequestOfferPreparationResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entryRequestOfferPreparationResponse);
        return z2 != null ? (EntryRequestOfferPreparationResponse) z2 : bn(m, aVar, entryRequestOfferPreparationResponse, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferPreparationResponse en(EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse2;
        if (i > i2 || entryRequestOfferPreparationResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestOfferPreparationResponse);
        if (aVar == null) {
            entryRequestOfferPreparationResponse2 = new EntryRequestOfferPreparationResponse();
            map.put(entryRequestOfferPreparationResponse, new io.realm.internal.o.a<>(i, entryRequestOfferPreparationResponse2));
        } else {
            if (i >= aVar.a) {
                return (EntryRequestOfferPreparationResponse) aVar.b;
            }
            EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse3 = (EntryRequestOfferPreparationResponse) aVar.b;
            aVar.a = i;
            entryRequestOfferPreparationResponse2 = entryRequestOfferPreparationResponse3;
        }
        entryRequestOfferPreparationResponse2.X0(entryRequestOfferPreparationResponse.getOfferId());
        if (i == i2) {
            entryRequestOfferPreparationResponse2.dk(null);
            return entryRequestOfferPreparationResponse2;
        }
        W<TicketStatus> ticketStatuses = entryRequestOfferPreparationResponse.getTicketStatuses();
        W<TicketStatus> w = new W<>();
        entryRequestOfferPreparationResponse2.dk(w);
        int i3 = i + 1;
        int size = ticketStatuses.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.en(ticketStatuses.get(i4), i3, i2, map));
        }
        return entryRequestOfferPreparationResponse2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestOfferPreparationResponse", false, 2, 0);
        bVar.b("", "offerId", RealmFieldType.STRING, false, false, true);
        bVar.a("", "ticketStatuses", RealmFieldType.LIST, "TicketStatus");
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse, Map<Z, Long> map) {
        if ((entryRequestOfferPreparationResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferPreparationResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferPreparationResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestOfferPreparationResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferPreparationResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferPreparationResponse, Long.valueOf(jCreateRow));
        String offerId = entryRequestOfferPreparationResponse.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, offerId, false);
        }
        W<TicketStatus> ticketStatuses = entryRequestOfferPreparationResponse.getTicketStatuses();
        if (ticketStatuses != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (TicketStatus ticketStatus : ticketStatuses) {
                Long lValueOf = map.get(ticketStatus);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.hn(m, ticketStatus, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestOfferPreparationResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferPreparationResponse.class);
        while (it.hasNext()) {
            EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse = (EntryRequestOfferPreparationResponse) it.next();
            if (!map.containsKey(entryRequestOfferPreparationResponse)) {
                if ((entryRequestOfferPreparationResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferPreparationResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferPreparationResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestOfferPreparationResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferPreparationResponse, Long.valueOf(jCreateRow));
                String offerId = entryRequestOfferPreparationResponse.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, offerId, false);
                }
                W<TicketStatus> ticketStatuses = entryRequestOfferPreparationResponse.getTicketStatuses();
                if (ticketStatuses != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (TicketStatus ticketStatus : ticketStatuses) {
                        Long lValueOf = map.get(ticketStatus);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.hn(m, ticketStatus, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse, Map<Z, Long> map) {
        if ((entryRequestOfferPreparationResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferPreparationResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferPreparationResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestOfferPreparationResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferPreparationResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferPreparationResponse, Long.valueOf(jCreateRow));
        String offerId = entryRequestOfferPreparationResponse.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, offerId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<TicketStatus> ticketStatuses = entryRequestOfferPreparationResponse.getTicketStatuses();
        if (ticketStatuses == null || ticketStatuses.size() != osList.Y()) {
            osList.K();
            if (ticketStatuses != null) {
                for (TicketStatus ticketStatus : ticketStatuses) {
                    Long lValueOf = map.get(ticketStatus);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.jn(m, ticketStatus, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = ticketStatuses.size();
            for (int i = 0; i < size; i++) {
                TicketStatus ticketStatus2 = ticketStatuses.get(i);
                Long lValueOf2 = map.get(ticketStatus2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.jn(m, ticketStatus2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestOfferPreparationResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferPreparationResponse.class);
        while (it.hasNext()) {
            EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse = (EntryRequestOfferPreparationResponse) it.next();
            if (!map.containsKey(entryRequestOfferPreparationResponse)) {
                if ((entryRequestOfferPreparationResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferPreparationResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferPreparationResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestOfferPreparationResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferPreparationResponse, Long.valueOf(jCreateRow));
                String offerId = entryRequestOfferPreparationResponse.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, offerId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<TicketStatus> ticketStatuses = entryRequestOfferPreparationResponse.getTicketStatuses();
                if (ticketStatuses == null || ticketStatuses.size() != osList.Y()) {
                    osList.K();
                    if (ticketStatuses != null) {
                        for (TicketStatus ticketStatus : ticketStatuses) {
                            Long lValueOf = map.get(ticketStatus);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.jn(m, ticketStatus, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = ticketStatuses.size();
                    for (int i = 0; i < size; i++) {
                        TicketStatus ticketStatus2 = ticketStatuses.get(i);
                        Long lValueOf2 = map.get(ticketStatus2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketStatusRealmProxy.jn(m, ticketStatus2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntryRequestOfferPreparationResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferpreparationresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferPreparationResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_entryrequestofferpreparationresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<EntryRequestOfferPreparationResponse> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferPreparationResponse, io.realm.InterfaceC1596r0
    public void X0(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'offerId' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'offerId' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferPreparationResponse, io.realm.InterfaceC1596r0
    public void dk(W<TicketStatus> w) {
        int i = 0;
        if (this.d.g()) {
            if (!this.d.c() || this.d.d().contains("ticketStatuses")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.d.e();
                W<TicketStatus> w2 = new W<>();
                for (TicketStatus ticketStatus : w) {
                    if (ticketStatus == null || AbstractC1490c0.Wm(ticketStatus)) {
                        w2.add(ticketStatus);
                    } else {
                        w2.add((TicketStatus) m.Z0(ticketStatus, new EnumC1610u[0]));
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
                Z z = (TicketStatus) w.get(i);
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
            Z z2 = (TicketStatus) w.get(i);
            this.d.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferPreparationResponse, io.realm.InterfaceC1596r0
    /* JADX INFO: renamed from: ii */
    public W<TicketStatus> getTicketStatuses() {
        this.d.e().i();
        W<TicketStatus> w = this.e;
        if (w != null) {
            return w;
        }
        W<TicketStatus> w2 = new W<>(TicketStatus.class, this.d.f().G(this.c.f), this.d.e());
        this.e = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferPreparationResponse, io.realm.InterfaceC1596r0
    /* JADX INFO: renamed from: p1 */
    public String getOfferId() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
