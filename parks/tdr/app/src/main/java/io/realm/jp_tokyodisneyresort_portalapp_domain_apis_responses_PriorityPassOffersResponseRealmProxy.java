package io.realm;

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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy extends PriorityPassOffersResponse implements io.realm.internal.o, InterfaceC1485b1 {
    private static final OsObjectSchemaInfo h = hn();
    private a f;
    private J<PriorityPassOffersResponse> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PriorityPassOffersResponse");
            this.e = a("hasOfferChanged", "hasOfferChanged", osObjectSchemaInfoB);
            this.f = a("offerId", "offerId", osObjectSchemaInfoB);
            this.g = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.h = a("startAt", "startAt", osObjectSchemaInfoB);
            this.i = a("endAt", "endAt", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy() {
        this.g.k();
    }

    public static PriorityPassOffersResponse dn(M m, a aVar, PriorityPassOffersResponse priorityPassOffersResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(priorityPassOffersResponse);
        if (oVar != null) {
            return (PriorityPassOffersResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PriorityPassOffersResponse.class), set);
        osObjectBuilder.b1(aVar.e, Boolean.valueOf(priorityPassOffersResponse.getHasOfferChanged()));
        osObjectBuilder.n1(aVar.f, priorityPassOffersResponse.getOfferId());
        osObjectBuilder.n1(aVar.g, priorityPassOffersResponse.getFacilityCode());
        osObjectBuilder.d1(aVar.h, priorityPassOffersResponse.getStartAt());
        osObjectBuilder.d1(aVar.i, priorityPassOffersResponse.getEndAt());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassoffersresponserealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(priorityPassOffersResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassoffersresponserealmproxyNn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassoffersresponserealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassOffersResponse en(M m, a aVar, PriorityPassOffersResponse priorityPassOffersResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((priorityPassOffersResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassOffersResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassOffersResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return priorityPassOffersResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(priorityPassOffersResponse);
        return z2 != null ? (PriorityPassOffersResponse) z2 : dn(m, aVar, priorityPassOffersResponse, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassOffersResponse gn(PriorityPassOffersResponse priorityPassOffersResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PriorityPassOffersResponse priorityPassOffersResponse2;
        if (i > i2 || priorityPassOffersResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(priorityPassOffersResponse);
        if (aVar == null) {
            priorityPassOffersResponse2 = new PriorityPassOffersResponse();
            map.put(priorityPassOffersResponse, new io.realm.internal.o.a<>(i, priorityPassOffersResponse2));
        } else {
            if (i >= aVar.a) {
                return (PriorityPassOffersResponse) aVar.b;
            }
            PriorityPassOffersResponse priorityPassOffersResponse3 = (PriorityPassOffersResponse) aVar.b;
            aVar.a = i;
            priorityPassOffersResponse2 = priorityPassOffersResponse3;
        }
        priorityPassOffersResponse2.s3(priorityPassOffersResponse.getHasOfferChanged());
        priorityPassOffersResponse2.X0(priorityPassOffersResponse.getOfferId());
        priorityPassOffersResponse2.g(priorityPassOffersResponse.getFacilityCode());
        priorityPassOffersResponse2.B(priorityPassOffersResponse.getStartAt());
        priorityPassOffersResponse2.E(priorityPassOffersResponse.getEndAt());
        return priorityPassOffersResponse2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PriorityPassOffersResponse", false, 5, 0);
        bVar.b("", "hasOfferChanged", RealmFieldType.BOOLEAN, false, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "offerId", realmFieldType, false, false, true);
        bVar.b("", "facilityCode", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.DATE;
        bVar.b("", "startAt", realmFieldType2, false, false, true);
        bVar.b("", "endAt", realmFieldType2, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PriorityPassOffersResponse priorityPassOffersResponse, Map<Z, Long> map) {
        if ((priorityPassOffersResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassOffersResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassOffersResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassOffersResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassOffersResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, priorityPassOffersResponse.getHasOfferChanged(), false);
        String offerId = priorityPassOffersResponse.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, offerId, false);
        }
        String facilityCode = priorityPassOffersResponse.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
        }
        Date startAt = priorityPassOffersResponse.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = priorityPassOffersResponse.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, endAt.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassOffersResponse.class);
        while (it.hasNext()) {
            PriorityPassOffersResponse priorityPassOffersResponse = (PriorityPassOffersResponse) it.next();
            if (!map.containsKey(priorityPassOffersResponse)) {
                if ((priorityPassOffersResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassOffersResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassOffersResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassOffersResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassOffersResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, priorityPassOffersResponse.getHasOfferChanged(), false);
                String offerId = priorityPassOffersResponse.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, offerId, false);
                }
                String facilityCode = priorityPassOffersResponse.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
                }
                Date startAt = priorityPassOffersResponse.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = priorityPassOffersResponse.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, endAt.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, PriorityPassOffersResponse priorityPassOffersResponse, Map<Z, Long> map) {
        if ((priorityPassOffersResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassOffersResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassOffersResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassOffersResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassOffersResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, priorityPassOffersResponse.getHasOfferChanged(), false);
        String offerId = priorityPassOffersResponse.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, offerId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String facilityCode = priorityPassOffersResponse.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Date startAt = priorityPassOffersResponse.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Date endAt = priorityPassOffersResponse.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, endAt.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassOffersResponse.class);
        while (it.hasNext()) {
            PriorityPassOffersResponse priorityPassOffersResponse = (PriorityPassOffersResponse) it.next();
            if (!map.containsKey(priorityPassOffersResponse)) {
                if ((priorityPassOffersResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassOffersResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassOffersResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassOffersResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassOffersResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, priorityPassOffersResponse.getHasOfferChanged(), false);
                String offerId = priorityPassOffersResponse.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, offerId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String facilityCode = priorityPassOffersResponse.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Date startAt = priorityPassOffersResponse.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Date endAt = priorityPassOffersResponse.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PriorityPassOffersResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassoffersresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassoffersresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC1485b1
    public void B(Date date) {
        if (!this.g.g()) {
            this.g.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.g.f().t(this.f.h, date);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.f.h, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC1485b1
    public void E(Date date) {
        if (!this.g.g()) {
            this.g.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            this.g.f().t(this.f.i, date);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            qVarF.b().J(this.f.i, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC1485b1
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.g.e().i();
        return this.g.f().H(this.f.i);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<PriorityPassOffersResponse> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC1485b1
    public void X0(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'offerId' to null.");
            }
            this.g.f().a(this.f.f, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'offerId' to null.");
            }
            qVarF.b().O(this.f.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC1485b1
    /* JADX INFO: renamed from: X3 */
    public boolean getHasOfferChanged() {
        this.g.e().i();
        return this.g.f().D(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC1485b1
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.g.e().i();
        return this.g.f().O(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC1485b1
    public void g(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.g.f().a(this.f.g, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.f.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC1485b1
    /* JADX INFO: renamed from: p1 */
    public String getOfferId() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC1485b1
    public void s3(boolean z) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().x(this.f.e, z);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().I(this.f.e, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC1485b1
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.g.e().i();
        return this.g.f().H(this.f.h);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }
}
