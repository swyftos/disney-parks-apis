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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy extends SbpAttractionOffersResponse implements io.realm.internal.o, InterfaceC3502i1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35267h = Nn();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f35268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private J<SbpAttractionOffersResponse> f35269g;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35270e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35271f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35272g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35273h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f35274i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("SbpAttractionOffersResponse");
            this.f35270e = a("hasOfferChanged", "hasOfferChanged", osObjectSchemaInfoB);
            this.f35271f = a("offerId", "offerId", osObjectSchemaInfoB);
            this.f35272g = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.f35273h = a("startAt", "startAt", osObjectSchemaInfoB);
            this.f35274i = a("endAt", "endAt", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35270e = aVar.f35270e;
            aVar2.f35271f = aVar.f35271f;
            aVar2.f35272g = aVar.f35272g;
            aVar2.f35273h = aVar.f35273h;
            aVar2.f35274i = aVar.f35274i;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy() {
        this.f35269g.k();
    }

    public static SbpAttractionOffersResponse Jn(M m10, a aVar, SbpAttractionOffersResponse sbpAttractionOffersResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(sbpAttractionOffersResponse);
        if (oVar != null) {
            return (SbpAttractionOffersResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(SbpAttractionOffersResponse.class), set);
        osObjectBuilder.b1(aVar.f35270e, Boolean.valueOf(sbpAttractionOffersResponse.getHasOfferChanged()));
        osObjectBuilder.n1(aVar.f35271f, sbpAttractionOffersResponse.getOfferId());
        osObjectBuilder.n1(aVar.f35272g, sbpAttractionOffersResponse.getFacilityCode());
        osObjectBuilder.d1(aVar.f35273h, sbpAttractionOffersResponse.getStartAt());
        osObjectBuilder.d1(aVar.f35274i, sbpAttractionOffersResponse.getEndAt());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionoffersresponserealmproxyTn = Tn(m10, osObjectBuilder.o1());
        map.put(sbpAttractionOffersResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionoffersresponserealmproxyTn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionoffersresponserealmproxyTn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SbpAttractionOffersResponse Kn(M m10, a aVar, SbpAttractionOffersResponse sbpAttractionOffersResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((sbpAttractionOffersResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(sbpAttractionOffersResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffersResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return sbpAttractionOffersResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(sbpAttractionOffersResponse);
        return z11 != null ? (SbpAttractionOffersResponse) z11 : Jn(m10, aVar, sbpAttractionOffersResponse, z10, map, set);
    }

    public static a Ln(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SbpAttractionOffersResponse Mn(SbpAttractionOffersResponse sbpAttractionOffersResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        SbpAttractionOffersResponse sbpAttractionOffersResponse2;
        if (i10 > i11 || sbpAttractionOffersResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(sbpAttractionOffersResponse);
        if (aVar == null) {
            sbpAttractionOffersResponse2 = new SbpAttractionOffersResponse();
            map.put(sbpAttractionOffersResponse, new io.realm.internal.o.a<>(i10, sbpAttractionOffersResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (SbpAttractionOffersResponse) aVar.f34853b;
            }
            SbpAttractionOffersResponse sbpAttractionOffersResponse3 = (SbpAttractionOffersResponse) aVar.f34853b;
            aVar.f34852a = i10;
            sbpAttractionOffersResponse2 = sbpAttractionOffersResponse3;
        }
        sbpAttractionOffersResponse2.s3(sbpAttractionOffersResponse.getHasOfferChanged());
        sbpAttractionOffersResponse2.X0(sbpAttractionOffersResponse.getOfferId());
        sbpAttractionOffersResponse2.g(sbpAttractionOffersResponse.getFacilityCode());
        sbpAttractionOffersResponse2.B(sbpAttractionOffersResponse.getStartAt());
        sbpAttractionOffersResponse2.E(sbpAttractionOffersResponse.getEndAt());
        return sbpAttractionOffersResponse2;
    }

    private static OsObjectSchemaInfo Nn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SbpAttractionOffersResponse", false, 5, 0);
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
        return f35267h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, SbpAttractionOffersResponse sbpAttractionOffersResponse, Map<Z, Long> map) {
        if ((sbpAttractionOffersResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(sbpAttractionOffersResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffersResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(SbpAttractionOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(SbpAttractionOffersResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(sbpAttractionOffersResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.f35270e, jCreateRow, sbpAttractionOffersResponse.getHasOfferChanged(), false);
        String offerId = sbpAttractionOffersResponse.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.f35271f, jCreateRow, offerId, false);
        }
        String facilityCode = sbpAttractionOffersResponse.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35272g, jCreateRow, facilityCode, false);
        }
        Date startAt = sbpAttractionOffersResponse.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35273h, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = sbpAttractionOffersResponse.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35274i, jCreateRow, endAt.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(SbpAttractionOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(SbpAttractionOffersResponse.class);
        while (it.hasNext()) {
            SbpAttractionOffersResponse sbpAttractionOffersResponse = (SbpAttractionOffersResponse) it.next();
            if (!map.containsKey(sbpAttractionOffersResponse)) {
                if ((sbpAttractionOffersResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(sbpAttractionOffersResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffersResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(sbpAttractionOffersResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(sbpAttractionOffersResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.f35270e, jCreateRow, sbpAttractionOffersResponse.getHasOfferChanged(), false);
                String offerId = sbpAttractionOffersResponse.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.f35271f, jCreateRow, offerId, false);
                }
                String facilityCode = sbpAttractionOffersResponse.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35272g, jCreateRow, facilityCode, false);
                }
                Date startAt = sbpAttractionOffersResponse.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35273h, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = sbpAttractionOffersResponse.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35274i, jCreateRow, endAt.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Rn(M m10, SbpAttractionOffersResponse sbpAttractionOffersResponse, Map<Z, Long> map) {
        if ((sbpAttractionOffersResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(sbpAttractionOffersResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffersResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(SbpAttractionOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(SbpAttractionOffersResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(sbpAttractionOffersResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.f35270e, jCreateRow, sbpAttractionOffersResponse.getHasOfferChanged(), false);
        String offerId = sbpAttractionOffersResponse.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.f35271f, jCreateRow, offerId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35271f, jCreateRow, false);
        }
        String facilityCode = sbpAttractionOffersResponse.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35272g, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35272g, jCreateRow, false);
        }
        Date startAt = sbpAttractionOffersResponse.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35273h, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35273h, jCreateRow, false);
        }
        Date endAt = sbpAttractionOffersResponse.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35274i, jCreateRow, endAt.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35274i, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Sn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(SbpAttractionOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(SbpAttractionOffersResponse.class);
        while (it.hasNext()) {
            SbpAttractionOffersResponse sbpAttractionOffersResponse = (SbpAttractionOffersResponse) it.next();
            if (!map.containsKey(sbpAttractionOffersResponse)) {
                if ((sbpAttractionOffersResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(sbpAttractionOffersResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffersResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(sbpAttractionOffersResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(sbpAttractionOffersResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.f35270e, jCreateRow, sbpAttractionOffersResponse.getHasOfferChanged(), false);
                String offerId = sbpAttractionOffersResponse.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.f35271f, jCreateRow, offerId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35271f, jCreateRow, false);
                }
                String facilityCode = sbpAttractionOffersResponse.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35272g, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35272g, jCreateRow, false);
                }
                Date startAt = sbpAttractionOffersResponse.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35273h, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35273h, jCreateRow, false);
                }
                Date endAt = sbpAttractionOffersResponse.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35274i, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35274i, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy Tn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(SbpAttractionOffersResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionoffersresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionoffersresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC3502i1
    public void B(Date date) {
        if (!this.f35269g.g()) {
            this.f35269g.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.f35269g.f().t(this.f35268f.f35273h, date);
            return;
        }
        if (this.f35269g.c()) {
            io.realm.internal.q qVarF = this.f35269g.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.f35268f.f35273h, qVarF.S(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC3502i1
    public void E(Date date) {
        if (!this.f35269g.g()) {
            this.f35269g.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            this.f35269g.f().t(this.f35268f.f35274i, date);
            return;
        }
        if (this.f35269g.c()) {
            io.realm.internal.q qVarF = this.f35269g.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            qVarF.b().J(this.f35268f.f35274i, qVarF.S(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC3502i1
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.f35269g.e().i();
        return this.f35269g.f().H(this.f35268f.f35274i);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35269g;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC3502i1
    public void X0(String str) {
        if (!this.f35269g.g()) {
            this.f35269g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'offerId' to null.");
            }
            this.f35269g.f().a(this.f35268f.f35271f, str);
            return;
        }
        if (this.f35269g.c()) {
            io.realm.internal.q qVarF = this.f35269g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'offerId' to null.");
            }
            qVarF.b().O(this.f35268f.f35271f, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC3502i1
    /* JADX INFO: renamed from: X3 */
    public boolean getHasOfferChanged() {
        this.f35269g.e().i();
        return this.f35269g.f().D(this.f35268f.f35270e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC3502i1
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.f35269g.e().i();
        return this.f35269g.f().O(this.f35268f.f35272g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC3502i1
    public void g(String str) {
        if (!this.f35269g.g()) {
            this.f35269g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.f35269g.f().a(this.f35268f.f35272g, str);
            return;
        }
        if (this.f35269g.c()) {
            io.realm.internal.q qVarF = this.f35269g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.f35268f.f35272g, qVarF.S(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35269g != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35268f = (a) dVar.c();
        J<SbpAttractionOffersResponse> j10 = new J<>(this);
        this.f35269g = j10;
        j10.m(dVar.e());
        this.f35269g.n(dVar.f());
        this.f35269g.j(dVar.b());
        this.f35269g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC3502i1
    /* JADX INFO: renamed from: p1 */
    public String getOfferId() {
        this.f35269g.e().i();
        return this.f35269g.f().O(this.f35268f.f35271f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC3502i1
    public void s3(boolean z10) {
        if (!this.f35269g.g()) {
            this.f35269g.e().i();
            this.f35269g.f().x(this.f35268f.f35270e, z10);
        } else if (this.f35269g.c()) {
            io.realm.internal.q qVarF = this.f35269g.f();
            qVarF.b().I(this.f35268f.f35270e, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC3502i1
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.f35269g.e().i();
        return this.f35269g.f().H(this.f35268f.f35273h);
    }
}
