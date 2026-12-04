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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy extends SbpAttractionOffersResponse implements io.realm.internal.o, InterfaceC1527i1 {
    private static final OsObjectSchemaInfo h = hn();
    private a f;
    private J<SbpAttractionOffersResponse> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("SbpAttractionOffersResponse");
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

    jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy() {
        this.g.k();
    }

    public static SbpAttractionOffersResponse dn(M m, a aVar, SbpAttractionOffersResponse sbpAttractionOffersResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(sbpAttractionOffersResponse);
        if (oVar != null) {
            return (SbpAttractionOffersResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SbpAttractionOffersResponse.class), set);
        osObjectBuilder.b1(aVar.e, Boolean.valueOf(sbpAttractionOffersResponse.getHasOfferChanged()));
        osObjectBuilder.n1(aVar.f, sbpAttractionOffersResponse.getOfferId());
        osObjectBuilder.n1(aVar.g, sbpAttractionOffersResponse.getFacilityCode());
        osObjectBuilder.d1(aVar.h, sbpAttractionOffersResponse.getStartAt());
        osObjectBuilder.d1(aVar.i, sbpAttractionOffersResponse.getEndAt());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionoffersresponserealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(sbpAttractionOffersResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionoffersresponserealmproxyNn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionoffersresponserealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SbpAttractionOffersResponse en(M m, a aVar, SbpAttractionOffersResponse sbpAttractionOffersResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((sbpAttractionOffersResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionOffersResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffersResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return sbpAttractionOffersResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(sbpAttractionOffersResponse);
        return z2 != null ? (SbpAttractionOffersResponse) z2 : dn(m, aVar, sbpAttractionOffersResponse, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SbpAttractionOffersResponse gn(SbpAttractionOffersResponse sbpAttractionOffersResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SbpAttractionOffersResponse sbpAttractionOffersResponse2;
        if (i > i2 || sbpAttractionOffersResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(sbpAttractionOffersResponse);
        if (aVar == null) {
            sbpAttractionOffersResponse2 = new SbpAttractionOffersResponse();
            map.put(sbpAttractionOffersResponse, new io.realm.internal.o.a<>(i, sbpAttractionOffersResponse2));
        } else {
            if (i >= aVar.a) {
                return (SbpAttractionOffersResponse) aVar.b;
            }
            SbpAttractionOffersResponse sbpAttractionOffersResponse3 = (SbpAttractionOffersResponse) aVar.b;
            aVar.a = i;
            sbpAttractionOffersResponse2 = sbpAttractionOffersResponse3;
        }
        sbpAttractionOffersResponse2.s3(sbpAttractionOffersResponse.getHasOfferChanged());
        sbpAttractionOffersResponse2.X0(sbpAttractionOffersResponse.getOfferId());
        sbpAttractionOffersResponse2.g(sbpAttractionOffersResponse.getFacilityCode());
        sbpAttractionOffersResponse2.B(sbpAttractionOffersResponse.getStartAt());
        sbpAttractionOffersResponse2.E(sbpAttractionOffersResponse.getEndAt());
        return sbpAttractionOffersResponse2;
    }

    private static OsObjectSchemaInfo hn() {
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

    public static OsObjectSchemaInfo in() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, SbpAttractionOffersResponse sbpAttractionOffersResponse, Map<Z, Long> map) {
        if ((sbpAttractionOffersResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionOffersResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffersResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SbpAttractionOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionOffersResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(sbpAttractionOffersResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, sbpAttractionOffersResponse.getHasOfferChanged(), false);
        String offerId = sbpAttractionOffersResponse.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, offerId, false);
        }
        String facilityCode = sbpAttractionOffersResponse.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
        }
        Date startAt = sbpAttractionOffersResponse.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = sbpAttractionOffersResponse.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, endAt.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SbpAttractionOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionOffersResponse.class);
        while (it.hasNext()) {
            SbpAttractionOffersResponse sbpAttractionOffersResponse = (SbpAttractionOffersResponse) it.next();
            if (!map.containsKey(sbpAttractionOffersResponse)) {
                if ((sbpAttractionOffersResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionOffersResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffersResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(sbpAttractionOffersResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(sbpAttractionOffersResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, sbpAttractionOffersResponse.getHasOfferChanged(), false);
                String offerId = sbpAttractionOffersResponse.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, offerId, false);
                }
                String facilityCode = sbpAttractionOffersResponse.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
                }
                Date startAt = sbpAttractionOffersResponse.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = sbpAttractionOffersResponse.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, endAt.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, SbpAttractionOffersResponse sbpAttractionOffersResponse, Map<Z, Long> map) {
        if ((sbpAttractionOffersResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionOffersResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffersResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SbpAttractionOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionOffersResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(sbpAttractionOffersResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, sbpAttractionOffersResponse.getHasOfferChanged(), false);
        String offerId = sbpAttractionOffersResponse.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, offerId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String facilityCode = sbpAttractionOffersResponse.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Date startAt = sbpAttractionOffersResponse.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Date endAt = sbpAttractionOffersResponse.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, endAt.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SbpAttractionOffersResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionOffersResponse.class);
        while (it.hasNext()) {
            SbpAttractionOffersResponse sbpAttractionOffersResponse = (SbpAttractionOffersResponse) it.next();
            if (!map.containsKey(sbpAttractionOffersResponse)) {
                if ((sbpAttractionOffersResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionOffersResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffersResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(sbpAttractionOffersResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(sbpAttractionOffersResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, sbpAttractionOffersResponse.getHasOfferChanged(), false);
                String offerId = sbpAttractionOffersResponse.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, offerId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String facilityCode = sbpAttractionOffersResponse.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Date startAt = sbpAttractionOffersResponse.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Date endAt = sbpAttractionOffersResponse.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SbpAttractionOffersResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionoffersresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionOffersResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_sbpattractionoffersresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC1527i1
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

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC1527i1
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

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC1527i1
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
        J<SbpAttractionOffersResponse> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC1527i1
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

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC1527i1
    /* JADX INFO: renamed from: X3 */
    public boolean getHasOfferChanged() {
        this.g.e().i();
        return this.g.f().D(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC1527i1
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.g.e().i();
        return this.g.f().O(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC1527i1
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

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC1527i1
    /* JADX INFO: renamed from: p1 */
    public String getOfferId() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC1527i1
    public void s3(boolean z) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().x(this.f.e, z);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().I(this.f.e, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse, io.realm.InterfaceC1527i1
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
