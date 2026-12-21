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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy extends PhotoCvsResponse implements io.realm.internal.o, O0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35123f = Mn();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f35124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private J<PhotoCvsResponse> f35125e;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35126e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35127f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35128g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoCvsResponse");
            this.f35126e = a("receiptNumber", "receiptNumber", osObjectSchemaInfoB);
            this.f35127f = a("haraikomiUrl", "haraikomiUrl", osObjectSchemaInfoB);
            this.f35128g = a("payLimit", "payLimit", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35126e = aVar.f35126e;
            aVar2.f35127f = aVar.f35127f;
            aVar2.f35128g = aVar.f35128g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy() {
        this.f35125e.k();
    }

    public static PhotoCvsResponse In(M m10, a aVar, PhotoCvsResponse photoCvsResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(photoCvsResponse);
        if (oVar != null) {
            return (PhotoCvsResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PhotoCvsResponse.class), set);
        osObjectBuilder.n1(aVar.f35126e, photoCvsResponse.getReceiptNumber());
        osObjectBuilder.n1(aVar.f35127f, photoCvsResponse.getHaraikomiUrl());
        osObjectBuilder.d1(aVar.f35128g, photoCvsResponse.getPayLimit());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photocvsresponserealmproxySn = Sn(m10, osObjectBuilder.o1());
        map.put(photoCvsResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photocvsresponserealmproxySn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photocvsresponserealmproxySn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoCvsResponse Jn(M m10, a aVar, PhotoCvsResponse photoCvsResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((photoCvsResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoCvsResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoCvsResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return photoCvsResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(photoCvsResponse);
        return z11 != null ? (PhotoCvsResponse) z11 : In(m10, aVar, photoCvsResponse, z10, map, set);
    }

    public static a Kn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoCvsResponse Ln(PhotoCvsResponse photoCvsResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoCvsResponse photoCvsResponse2;
        if (i10 > i11 || photoCvsResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoCvsResponse);
        if (aVar == null) {
            photoCvsResponse2 = new PhotoCvsResponse();
            map.put(photoCvsResponse, new io.realm.internal.o.a<>(i10, photoCvsResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PhotoCvsResponse) aVar.f34853b;
            }
            PhotoCvsResponse photoCvsResponse3 = (PhotoCvsResponse) aVar.f34853b;
            aVar.f34852a = i10;
            photoCvsResponse2 = photoCvsResponse3;
        }
        photoCvsResponse2.zk(photoCvsResponse.getReceiptNumber());
        photoCvsResponse2.Qb(photoCvsResponse.getHaraikomiUrl());
        photoCvsResponse2.l5(photoCvsResponse.getPayLimit());
        return photoCvsResponse2;
    }

    private static OsObjectSchemaInfo Mn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoCvsResponse", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "receiptNumber", realmFieldType, false, false, false);
        bVar.b("", "haraikomiUrl", realmFieldType, false, false, false);
        bVar.b("", "payLimit", RealmFieldType.DATE, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Nn() {
        return f35123f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, PhotoCvsResponse photoCvsResponse, Map<Z, Long> map) {
        if ((photoCvsResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoCvsResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoCvsResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoCvsResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoCvsResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoCvsResponse, Long.valueOf(jCreateRow));
        String receiptNumber = photoCvsResponse.getReceiptNumber();
        if (receiptNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f35126e, jCreateRow, receiptNumber, false);
        }
        String haraikomiUrl = photoCvsResponse.getHaraikomiUrl();
        if (haraikomiUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f35127f, jCreateRow, haraikomiUrl, false);
        }
        Date payLimit = photoCvsResponse.getPayLimit();
        if (payLimit != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35128g, jCreateRow, payLimit.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoCvsResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoCvsResponse.class);
        while (it.hasNext()) {
            PhotoCvsResponse photoCvsResponse = (PhotoCvsResponse) it.next();
            if (!map.containsKey(photoCvsResponse)) {
                if ((photoCvsResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoCvsResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoCvsResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoCvsResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoCvsResponse, Long.valueOf(jCreateRow));
                String receiptNumber = photoCvsResponse.getReceiptNumber();
                if (receiptNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f35126e, jCreateRow, receiptNumber, false);
                }
                String haraikomiUrl = photoCvsResponse.getHaraikomiUrl();
                if (haraikomiUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f35127f, jCreateRow, haraikomiUrl, false);
                }
                Date payLimit = photoCvsResponse.getPayLimit();
                if (payLimit != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35128g, jCreateRow, payLimit.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Qn(M m10, PhotoCvsResponse photoCvsResponse, Map<Z, Long> map) {
        if ((photoCvsResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoCvsResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoCvsResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoCvsResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoCvsResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoCvsResponse, Long.valueOf(jCreateRow));
        String receiptNumber = photoCvsResponse.getReceiptNumber();
        if (receiptNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f35126e, jCreateRow, receiptNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35126e, jCreateRow, false);
        }
        String haraikomiUrl = photoCvsResponse.getHaraikomiUrl();
        if (haraikomiUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f35127f, jCreateRow, haraikomiUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35127f, jCreateRow, false);
        }
        Date payLimit = photoCvsResponse.getPayLimit();
        if (payLimit != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35128g, jCreateRow, payLimit.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35128g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Rn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoCvsResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoCvsResponse.class);
        while (it.hasNext()) {
            PhotoCvsResponse photoCvsResponse = (PhotoCvsResponse) it.next();
            if (!map.containsKey(photoCvsResponse)) {
                if ((photoCvsResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoCvsResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoCvsResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoCvsResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoCvsResponse, Long.valueOf(jCreateRow));
                String receiptNumber = photoCvsResponse.getReceiptNumber();
                if (receiptNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f35126e, jCreateRow, receiptNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35126e, jCreateRow, false);
                }
                String haraikomiUrl = photoCvsResponse.getHaraikomiUrl();
                if (haraikomiUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f35127f, jCreateRow, haraikomiUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35127f, jCreateRow, false);
                }
                Date payLimit = photoCvsResponse.getPayLimit();
                if (payLimit != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35128g, jCreateRow, payLimit.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35128g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy Sn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PhotoCvsResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photocvsresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photocvsresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35125e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse, io.realm.O0
    public void Qb(String str) {
        if (!this.f35125e.g()) {
            this.f35125e.e().i();
            if (str == null) {
                this.f35125e.f().n(this.f35124d.f35127f);
                return;
            } else {
                this.f35125e.f().a(this.f35124d.f35127f, str);
                return;
            }
        }
        if (this.f35125e.c()) {
            io.realm.internal.q qVarF = this.f35125e.f();
            if (str == null) {
                qVarF.b().N(this.f35124d.f35127f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35124d.f35127f, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse, io.realm.O0
    /* JADX INFO: renamed from: Rf */
    public String getHaraikomiUrl() {
        this.f35125e.e().i();
        return this.f35125e.f().O(this.f35124d.f35127f);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35125e != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35124d = (a) dVar.c();
        J<PhotoCvsResponse> j10 = new J<>(this);
        this.f35125e = j10;
        j10.m(dVar.e());
        this.f35125e.n(dVar.f());
        this.f35125e.j(dVar.b());
        this.f35125e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse, io.realm.O0
    public void l5(Date date) {
        if (!this.f35125e.g()) {
            this.f35125e.e().i();
            if (date == null) {
                this.f35125e.f().n(this.f35124d.f35128g);
                return;
            } else {
                this.f35125e.f().t(this.f35124d.f35128g, date);
                return;
            }
        }
        if (this.f35125e.c()) {
            io.realm.internal.q qVarF = this.f35125e.f();
            if (date == null) {
                qVarF.b().N(this.f35124d.f35128g, qVarF.S(), true);
            } else {
                qVarF.b().J(this.f35124d.f35128g, qVarF.S(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse, io.realm.O0
    /* JADX INFO: renamed from: la */
    public String getReceiptNumber() {
        this.f35125e.e().i();
        return this.f35125e.f().O(this.f35124d.f35126e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse, io.realm.O0
    /* JADX INFO: renamed from: y4 */
    public Date getPayLimit() {
        this.f35125e.e().i();
        if (this.f35125e.f().k(this.f35124d.f35128g)) {
            return null;
        }
        return this.f35125e.f().H(this.f35124d.f35128g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse, io.realm.O0
    public void zk(String str) {
        if (!this.f35125e.g()) {
            this.f35125e.e().i();
            if (str == null) {
                this.f35125e.f().n(this.f35124d.f35126e);
                return;
            } else {
                this.f35125e.f().a(this.f35124d.f35126e, str);
                return;
            }
        }
        if (this.f35125e.c()) {
            io.realm.internal.q qVarF = this.f35125e.f();
            if (str == null) {
                qVarF.b().N(this.f35124d.f35126e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35124d.f35126e, qVarF.S(), str, true);
            }
        }
    }
}
