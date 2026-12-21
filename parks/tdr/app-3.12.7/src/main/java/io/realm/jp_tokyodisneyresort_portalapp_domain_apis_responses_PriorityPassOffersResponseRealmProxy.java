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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy extends PriorityPassOffersResponse implements io.realm.internal.o, InterfaceC3460b1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35209h = Nn();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f35210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private J<PriorityPassOffersResponse> f35211g;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35212e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35213f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35214g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35215h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f35216i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PriorityPassOffersResponse");
            this.f35212e = a("hasOfferChanged", "hasOfferChanged", osObjectSchemaInfoB);
            this.f35213f = a("offerId", "offerId", osObjectSchemaInfoB);
            this.f35214g = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.f35215h = a("startAt", "startAt", osObjectSchemaInfoB);
            this.f35216i = a("endAt", "endAt", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35212e = aVar.f35212e;
            aVar2.f35213f = aVar.f35213f;
            aVar2.f35214g = aVar.f35214g;
            aVar2.f35215h = aVar.f35215h;
            aVar2.f35216i = aVar.f35216i;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy() {
        this.f35211g.k();
    }

    public static PriorityPassOffersResponse Jn(M m10, a aVar, PriorityPassOffersResponse priorityPassOffersResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(priorityPassOffersResponse);
        if (oVar != null) {
            return (PriorityPassOffersResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PriorityPassOffersResponse.class), set);
        osObjectBuilder.b1(aVar.f35212e, Boolean.valueOf(priorityPassOffersResponse.getHasOfferChanged()));
        osObjectBuilder.n1(aVar.f35213f, priorityPassOffersResponse.getOfferId());
        osObjectBuilder.n1(aVar.f35214g, priorityPassOffersResponse.getFacilityCode());
        osObjectBuilder.d1(aVar.f35215h, priorityPassOffersResponse.getStartAt());
        osObjectBuilder.d1(aVar.f35216i, priorityPassOffersResponse.getEndAt());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassoffersresponserealmproxyTn = Tn(m10, osObjectBuilder.o1());
        map.put(priorityPassOffersResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassoffersresponserealmproxyTn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassoffersresponserealmproxyTn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassOffersResponse Kn(M m10, a aVar, PriorityPassOffersResponse priorityPassOffersResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((priorityPassOffersResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(priorityPassOffersResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassOffersResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return priorityPassOffersResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(priorityPassOffersResponse);
        return z11 != null ? (PriorityPassOffersResponse) z11 : Jn(m10, aVar, priorityPassOffersResponse, z10, map, set);
    }

    public static a Ln(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassOffersResponse Mn(PriorityPassOffersResponse priorityPassOffersResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PriorityPassOffersResponse priorityPassOffersResponse2;
        if (i10 > i11 || priorityPassOffersResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(priorityPassOffersResponse);
        if (aVar == null) {
            priorityPassOffersResponse2 = new PriorityPassOffersResponse();
            map.put(priorityPassOffersResponse, new io.realm.internal.o.a<>(i10, priorityPassOffersResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PriorityPassOffersResponse) aVar.f34853b;
            }
            PriorityPassOffersResponse priorityPassOffersResponse3 = (PriorityPassOffersResponse) aVar.f34853b;
            aVar.f34852a = i10;
            priorityPassOffersResponse2 = priorityPassOffersResponse3;
        }
        priorityPassOffersResponse2.s3(priorityPassOffersResponse.getHasOfferChanged());
        priorityPassOffersResponse2.X0(priorityPassOffersResponse.getOfferId());
        priorityPassOffersResponse2.g(priorityPassOffersResponse.getFacilityCode());
        priorityPassOffersResponse2.B(priorityPassOffersResponse.getStartAt());
        priorityPassOffersResponse2.E(priorityPassOffersResponse.getEndAt());
        return priorityPassOffersResponse2;
    }

    private static OsObjectSchemaInfo Nn() {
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

    public static OsObjectSchemaInfo On() {
        return f35209h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, PriorityPassOffersResponse priorityPassOffersResponse, Map<Z, Long> map) {
        if ((priorityPassOffersResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(priorityPassOffersResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassOffersResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PriorityPassOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PriorityPassOffersResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassOffersResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.f35212e, jCreateRow, priorityPassOffersResponse.getHasOfferChanged(), false);
        String offerId = priorityPassOffersResponse.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.f35213f, jCreateRow, offerId, false);
        }
        String facilityCode = priorityPassOffersResponse.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35214g, jCreateRow, facilityCode, false);
        }
        Date startAt = priorityPassOffersResponse.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35215h, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = priorityPassOffersResponse.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35216i, jCreateRow, endAt.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PriorityPassOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PriorityPassOffersResponse.class);
        while (it.hasNext()) {
            PriorityPassOffersResponse priorityPassOffersResponse = (PriorityPassOffersResponse) it.next();
            if (!map.containsKey(priorityPassOffersResponse)) {
                if ((priorityPassOffersResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(priorityPassOffersResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassOffersResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(priorityPassOffersResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassOffersResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.f35212e, jCreateRow, priorityPassOffersResponse.getHasOfferChanged(), false);
                String offerId = priorityPassOffersResponse.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.f35213f, jCreateRow, offerId, false);
                }
                String facilityCode = priorityPassOffersResponse.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35214g, jCreateRow, facilityCode, false);
                }
                Date startAt = priorityPassOffersResponse.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35215h, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = priorityPassOffersResponse.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35216i, jCreateRow, endAt.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Rn(M m10, PriorityPassOffersResponse priorityPassOffersResponse, Map<Z, Long> map) {
        if ((priorityPassOffersResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(priorityPassOffersResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassOffersResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PriorityPassOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PriorityPassOffersResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassOffersResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.f35212e, jCreateRow, priorityPassOffersResponse.getHasOfferChanged(), false);
        String offerId = priorityPassOffersResponse.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.f35213f, jCreateRow, offerId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35213f, jCreateRow, false);
        }
        String facilityCode = priorityPassOffersResponse.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35214g, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35214g, jCreateRow, false);
        }
        Date startAt = priorityPassOffersResponse.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35215h, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35215h, jCreateRow, false);
        }
        Date endAt = priorityPassOffersResponse.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35216i, jCreateRow, endAt.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35216i, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Sn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PriorityPassOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PriorityPassOffersResponse.class);
        while (it.hasNext()) {
            PriorityPassOffersResponse priorityPassOffersResponse = (PriorityPassOffersResponse) it.next();
            if (!map.containsKey(priorityPassOffersResponse)) {
                if ((priorityPassOffersResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(priorityPassOffersResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassOffersResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(priorityPassOffersResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassOffersResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.f35212e, jCreateRow, priorityPassOffersResponse.getHasOfferChanged(), false);
                String offerId = priorityPassOffersResponse.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.f35213f, jCreateRow, offerId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35213f, jCreateRow, false);
                }
                String facilityCode = priorityPassOffersResponse.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35214g, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35214g, jCreateRow, false);
                }
                Date startAt = priorityPassOffersResponse.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35215h, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35215h, jCreateRow, false);
                }
                Date endAt = priorityPassOffersResponse.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35216i, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35216i, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy Tn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PriorityPassOffersResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassoffersresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PriorityPassOffersResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_prioritypassoffersresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC3460b1
    public void B(Date date) {
        if (!this.f35211g.g()) {
            this.f35211g.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.f35211g.f().t(this.f35210f.f35215h, date);
            return;
        }
        if (this.f35211g.c()) {
            io.realm.internal.q qVarF = this.f35211g.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.f35210f.f35215h, qVarF.S(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC3460b1
    public void E(Date date) {
        if (!this.f35211g.g()) {
            this.f35211g.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            this.f35211g.f().t(this.f35210f.f35216i, date);
            return;
        }
        if (this.f35211g.c()) {
            io.realm.internal.q qVarF = this.f35211g.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            qVarF.b().J(this.f35210f.f35216i, qVarF.S(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC3460b1
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.f35211g.e().i();
        return this.f35211g.f().H(this.f35210f.f35216i);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35211g;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC3460b1
    public void X0(String str) {
        if (!this.f35211g.g()) {
            this.f35211g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'offerId' to null.");
            }
            this.f35211g.f().a(this.f35210f.f35213f, str);
            return;
        }
        if (this.f35211g.c()) {
            io.realm.internal.q qVarF = this.f35211g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'offerId' to null.");
            }
            qVarF.b().O(this.f35210f.f35213f, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC3460b1
    /* JADX INFO: renamed from: X3 */
    public boolean getHasOfferChanged() {
        this.f35211g.e().i();
        return this.f35211g.f().D(this.f35210f.f35212e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC3460b1
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.f35211g.e().i();
        return this.f35211g.f().O(this.f35210f.f35214g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC3460b1
    public void g(String str) {
        if (!this.f35211g.g()) {
            this.f35211g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.f35211g.f().a(this.f35210f.f35214g, str);
            return;
        }
        if (this.f35211g.c()) {
            io.realm.internal.q qVarF = this.f35211g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.f35210f.f35214g, qVarF.S(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35211g != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35210f = (a) dVar.c();
        J<PriorityPassOffersResponse> j10 = new J<>(this);
        this.f35211g = j10;
        j10.m(dVar.e());
        this.f35211g.n(dVar.f());
        this.f35211g.j(dVar.b());
        this.f35211g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC3460b1
    /* JADX INFO: renamed from: p1 */
    public String getOfferId() {
        this.f35211g.e().i();
        return this.f35211g.f().O(this.f35210f.f35213f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC3460b1
    public void s3(boolean z10) {
        if (!this.f35211g.g()) {
            this.f35211g.e().i();
            this.f35211g.f().x(this.f35210f.f35212e, z10);
        } else if (this.f35211g.c()) {
            io.realm.internal.q qVarF = this.f35211g.f();
            qVarF.b().I(this.f35210f.f35212e, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse, io.realm.InterfaceC3460b1
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.f35211g.e().i();
        return this.f35211g.f().H(this.f35210f.f35215h);
    }
}
