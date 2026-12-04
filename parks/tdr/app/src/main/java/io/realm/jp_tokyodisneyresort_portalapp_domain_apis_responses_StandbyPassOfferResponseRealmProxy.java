package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy extends StandbyPassOfferResponse implements io.realm.internal.o, InterfaceC1576n1 {
    private static final OsObjectSchemaInfo k = jn();
    private a h;
    private J<StandbyPassOfferResponse> i;
    private W<RealmString> j;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;

        a(OsSchemaInfo osSchemaInfo) {
            super(7);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("StandbyPassOfferResponse");
            this.e = a("hasOfferChanged", "hasOfferChanged", osObjectSchemaInfoB);
            this.f = a("requestId", "requestId", osObjectSchemaInfoB);
            this.g = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.h = a("offerId", "offerId", osObjectSchemaInfoB);
            this.i = a("startAt", "startAt", osObjectSchemaInfoB);
            this.j = a("endAt", "endAt", osObjectSchemaInfoB);
            this.k = a("conflicts", "conflicts", osObjectSchemaInfoB);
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
            aVar2.k = aVar.k;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy() {
        this.i.k();
    }

    public static StandbyPassOfferResponse fn(M m, a aVar, StandbyPassOfferResponse standbyPassOfferResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(standbyPassOfferResponse);
        if (z3 != null) {
            return (StandbyPassOfferResponse) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(StandbyPassOfferResponse.class), set);
        osObjectBuilder.b1(aVar.e, Boolean.valueOf(standbyPassOfferResponse.getHasOfferChanged()));
        osObjectBuilder.n1(aVar.f, standbyPassOfferResponse.getRequestId());
        osObjectBuilder.n1(aVar.g, standbyPassOfferResponse.getFacilityCode());
        osObjectBuilder.n1(aVar.h, standbyPassOfferResponse.getOfferId());
        osObjectBuilder.d1(aVar.i, standbyPassOfferResponse.getStartAt());
        osObjectBuilder.d1(aVar.j, standbyPassOfferResponse.getEndAt());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassofferresponserealmproxyPn = pn(m, osObjectBuilder.o1());
        map.put(standbyPassOfferResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassofferresponserealmproxyPn);
        W<RealmString> conflicts = standbyPassOfferResponse.getConflicts();
        if (conflicts != null) {
            W<RealmString> conflicts2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassofferresponserealmproxyPn.getConflicts();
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
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassofferresponserealmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassOfferResponse gn(M m, a aVar, StandbyPassOfferResponse standbyPassOfferResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((standbyPassOfferResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassOfferResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassOfferResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return standbyPassOfferResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(standbyPassOfferResponse);
        return z2 != null ? (StandbyPassOfferResponse) z2 : fn(m, aVar, standbyPassOfferResponse, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassOfferResponse in(StandbyPassOfferResponse standbyPassOfferResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        StandbyPassOfferResponse standbyPassOfferResponse2;
        if (i > i2 || standbyPassOfferResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(standbyPassOfferResponse);
        if (aVar == null) {
            standbyPassOfferResponse2 = new StandbyPassOfferResponse();
            map.put(standbyPassOfferResponse, new io.realm.internal.o.a<>(i, standbyPassOfferResponse2));
        } else {
            if (i >= aVar.a) {
                return (StandbyPassOfferResponse) aVar.b;
            }
            StandbyPassOfferResponse standbyPassOfferResponse3 = (StandbyPassOfferResponse) aVar.b;
            aVar.a = i;
            standbyPassOfferResponse2 = standbyPassOfferResponse3;
        }
        standbyPassOfferResponse2.s3(standbyPassOfferResponse.getHasOfferChanged());
        standbyPassOfferResponse2.Km(standbyPassOfferResponse.getRequestId());
        standbyPassOfferResponse2.g(standbyPassOfferResponse.getFacilityCode());
        standbyPassOfferResponse2.X0(standbyPassOfferResponse.getOfferId());
        standbyPassOfferResponse2.B(standbyPassOfferResponse.getStartAt());
        standbyPassOfferResponse2.E(standbyPassOfferResponse.getEndAt());
        if (i == i2) {
            standbyPassOfferResponse2.t2(null);
            return standbyPassOfferResponse2;
        }
        W<RealmString> conflicts = standbyPassOfferResponse.getConflicts();
        W<RealmString> w = new W<>();
        standbyPassOfferResponse2.t2(w);
        int i3 = i + 1;
        int size = conflicts.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(conflicts.get(i4), i3, i2, map));
        }
        return standbyPassOfferResponse2;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "StandbyPassOfferResponse", false, 7, 0);
        bVar.b("", "hasOfferChanged", RealmFieldType.BOOLEAN, false, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "requestId", realmFieldType, false, false, true);
        bVar.b("", "facilityCode", realmFieldType, false, false, true);
        bVar.b("", "offerId", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.DATE;
        bVar.b("", "startAt", realmFieldType2, false, false, true);
        bVar.b("", "endAt", realmFieldType2, false, false, true);
        bVar.a("", "conflicts", RealmFieldType.LIST, "RealmString");
        return bVar.d();
    }

    public static OsObjectSchemaInfo kn() {
        return k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, StandbyPassOfferResponse standbyPassOfferResponse, Map<Z, Long> map) {
        if ((standbyPassOfferResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassOfferResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassOfferResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassOfferResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassOfferResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassOfferResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, standbyPassOfferResponse.getHasOfferChanged(), false);
        String requestId = standbyPassOfferResponse.getRequestId();
        if (requestId != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, requestId, false);
        }
        String facilityCode = standbyPassOfferResponse.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
        }
        String offerId = standbyPassOfferResponse.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, offerId, false);
        }
        Date startAt = standbyPassOfferResponse.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = standbyPassOfferResponse.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, endAt.getTime(), false);
        }
        W<RealmString> conflicts = standbyPassOfferResponse.getConflicts();
        if (conflicts != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.k);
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
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassOfferResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassOfferResponse.class);
        while (it.hasNext()) {
            StandbyPassOfferResponse standbyPassOfferResponse = (StandbyPassOfferResponse) it.next();
            if (!map.containsKey(standbyPassOfferResponse)) {
                if ((standbyPassOfferResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassOfferResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassOfferResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassOfferResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassOfferResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, standbyPassOfferResponse.getHasOfferChanged(), false);
                String requestId = standbyPassOfferResponse.getRequestId();
                if (requestId != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, requestId, false);
                }
                String facilityCode = standbyPassOfferResponse.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
                }
                String offerId = standbyPassOfferResponse.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, offerId, false);
                }
                Date startAt = standbyPassOfferResponse.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = standbyPassOfferResponse.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, endAt.getTime(), false);
                }
                W<RealmString> conflicts = standbyPassOfferResponse.getConflicts();
                if (conflicts != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.k);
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
    public static long nn(M m, StandbyPassOfferResponse standbyPassOfferResponse, Map<Z, Long> map) {
        if ((standbyPassOfferResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassOfferResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassOfferResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassOfferResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassOfferResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassOfferResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, standbyPassOfferResponse.getHasOfferChanged(), false);
        String requestId = standbyPassOfferResponse.getRequestId();
        if (requestId != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, requestId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String facilityCode = standbyPassOfferResponse.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String offerId = standbyPassOfferResponse.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, offerId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Date startAt = standbyPassOfferResponse.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        Date endAt = standbyPassOfferResponse.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, endAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.k);
        W<RealmString> conflicts = standbyPassOfferResponse.getConflicts();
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
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassOfferResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassOfferResponse.class);
        while (it.hasNext()) {
            StandbyPassOfferResponse standbyPassOfferResponse = (StandbyPassOfferResponse) it.next();
            if (!map.containsKey(standbyPassOfferResponse)) {
                if ((standbyPassOfferResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassOfferResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassOfferResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassOfferResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassOfferResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, standbyPassOfferResponse.getHasOfferChanged(), false);
                String requestId = standbyPassOfferResponse.getRequestId();
                if (requestId != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, requestId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String facilityCode = standbyPassOfferResponse.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String offerId = standbyPassOfferResponse.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, offerId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Date startAt = standbyPassOfferResponse.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                Date endAt = standbyPassOfferResponse.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.k);
                W<RealmString> conflicts = standbyPassOfferResponse.getConflicts();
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

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(StandbyPassOfferResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassofferresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_StandbyPassOfferResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_standbypassofferresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    public void B(Date date) {
        if (!this.i.g()) {
            this.i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.i.f().t(this.h.i, date);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.h.i, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    public void E(Date date) {
        if (!this.i.g()) {
            this.i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            this.i.f().t(this.h.j, date);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            qVarF.b().J(this.h.j, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.i.e().i();
        return this.i.f().H(this.h.j);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.i != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.h = (a) dVar.c();
        J<StandbyPassOfferResponse> j = new J<>(this);
        this.i = j;
        j.m(dVar.e());
        this.i.n(dVar.f());
        this.i.j(dVar.b());
        this.i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    public void Km(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'requestId' to null.");
            }
            this.i.f().a(this.h.f, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'requestId' to null.");
            }
            qVarF.b().O(this.h.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    public void X0(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'offerId' to null.");
            }
            this.i.f().a(this.h.h, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'offerId' to null.");
            }
            qVarF.b().O(this.h.h, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    /* JADX INFO: renamed from: X3 */
    public boolean getHasOfferChanged() {
        this.i.e().i();
        return this.i.f().D(this.h.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.i.e().i();
        return this.i.f().O(this.h.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    public void g(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.i.f().a(this.h.g, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.h.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    /* JADX INFO: renamed from: p1 */
    public String getOfferId() {
        this.i.e().i();
        return this.i.f().O(this.h.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    public void s3(boolean z) {
        if (!this.i.g()) {
            this.i.e().i();
            this.i.f().x(this.h.e, z);
        } else if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            qVarF.b().I(this.h.e, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    public void t2(W<RealmString> w) {
        int i = 0;
        if (this.i.g()) {
            if (!this.i.c() || this.i.d().contains("conflicts")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.i.e();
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
        this.i.e().i();
        OsList osListG = this.i.f().G(this.h.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.i.b(z);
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
            this.i.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    /* JADX INFO: renamed from: tb */
    public String getRequestId() {
        this.i.e().i();
        return this.i.f().O(this.h.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.i.e().i();
        return this.i.f().H(this.h.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse, io.realm.InterfaceC1576n1
    /* JADX INFO: renamed from: w2 */
    public W<RealmString> getConflicts() {
        this.i.e().i();
        W<RealmString> w = this.j;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.i.f().G(this.h.k), this.i.e());
        this.j = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.i;
    }
}
