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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy extends PhotoCvsResponse implements io.realm.internal.o, O0 {
    private static final OsObjectSchemaInfo f = gn();
    private a d;
    private J<PhotoCvsResponse> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoCvsResponse");
            this.e = a("receiptNumber", "receiptNumber", osObjectSchemaInfoB);
            this.f = a("haraikomiUrl", "haraikomiUrl", osObjectSchemaInfoB);
            this.g = a("payLimit", "payLimit", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy() {
        this.e.k();
    }

    public static PhotoCvsResponse cn(M m, a aVar, PhotoCvsResponse photoCvsResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoCvsResponse);
        if (oVar != null) {
            return (PhotoCvsResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoCvsResponse.class), set);
        osObjectBuilder.n1(aVar.e, photoCvsResponse.getReceiptNumber());
        osObjectBuilder.n1(aVar.f, photoCvsResponse.getHaraikomiUrl());
        osObjectBuilder.d1(aVar.g, photoCvsResponse.getPayLimit());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photocvsresponserealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(photoCvsResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photocvsresponserealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photocvsresponserealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoCvsResponse dn(M m, a aVar, PhotoCvsResponse photoCvsResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoCvsResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoCvsResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoCvsResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoCvsResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoCvsResponse);
        return z2 != null ? (PhotoCvsResponse) z2 : cn(m, aVar, photoCvsResponse, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoCvsResponse fn(PhotoCvsResponse photoCvsResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoCvsResponse photoCvsResponse2;
        if (i > i2 || photoCvsResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoCvsResponse);
        if (aVar == null) {
            photoCvsResponse2 = new PhotoCvsResponse();
            map.put(photoCvsResponse, new io.realm.internal.o.a<>(i, photoCvsResponse2));
        } else {
            if (i >= aVar.a) {
                return (PhotoCvsResponse) aVar.b;
            }
            PhotoCvsResponse photoCvsResponse3 = (PhotoCvsResponse) aVar.b;
            aVar.a = i;
            photoCvsResponse2 = photoCvsResponse3;
        }
        photoCvsResponse2.Zj(photoCvsResponse.getReceiptNumber());
        photoCvsResponse2.Fb(photoCvsResponse.getHaraikomiUrl());
        photoCvsResponse2.l5(photoCvsResponse.getPayLimit());
        return photoCvsResponse2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoCvsResponse", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "receiptNumber", realmFieldType, false, false, false);
        bVar.b("", "haraikomiUrl", realmFieldType, false, false, false);
        bVar.b("", "payLimit", RealmFieldType.DATE, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PhotoCvsResponse photoCvsResponse, Map<Z, Long> map) {
        if ((photoCvsResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoCvsResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoCvsResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoCvsResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoCvsResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoCvsResponse, Long.valueOf(jCreateRow));
        String receiptNumber = photoCvsResponse.getReceiptNumber();
        if (receiptNumber != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, receiptNumber, false);
        }
        String haraikomiUrl = photoCvsResponse.getHaraikomiUrl();
        if (haraikomiUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, haraikomiUrl, false);
        }
        Date payLimit = photoCvsResponse.getPayLimit();
        if (payLimit != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, payLimit.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoCvsResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoCvsResponse.class);
        while (it.hasNext()) {
            PhotoCvsResponse photoCvsResponse = (PhotoCvsResponse) it.next();
            if (!map.containsKey(photoCvsResponse)) {
                if ((photoCvsResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoCvsResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoCvsResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoCvsResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoCvsResponse, Long.valueOf(jCreateRow));
                String receiptNumber = photoCvsResponse.getReceiptNumber();
                if (receiptNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, receiptNumber, false);
                }
                String haraikomiUrl = photoCvsResponse.getHaraikomiUrl();
                if (haraikomiUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, haraikomiUrl, false);
                }
                Date payLimit = photoCvsResponse.getPayLimit();
                if (payLimit != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, payLimit.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, PhotoCvsResponse photoCvsResponse, Map<Z, Long> map) {
        if ((photoCvsResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoCvsResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoCvsResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoCvsResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoCvsResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoCvsResponse, Long.valueOf(jCreateRow));
        String receiptNumber = photoCvsResponse.getReceiptNumber();
        if (receiptNumber != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, receiptNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String haraikomiUrl = photoCvsResponse.getHaraikomiUrl();
        if (haraikomiUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, haraikomiUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Date payLimit = photoCvsResponse.getPayLimit();
        if (payLimit != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, payLimit.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoCvsResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoCvsResponse.class);
        while (it.hasNext()) {
            PhotoCvsResponse photoCvsResponse = (PhotoCvsResponse) it.next();
            if (!map.containsKey(photoCvsResponse)) {
                if ((photoCvsResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoCvsResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoCvsResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoCvsResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoCvsResponse, Long.valueOf(jCreateRow));
                String receiptNumber = photoCvsResponse.getReceiptNumber();
                if (receiptNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, receiptNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String haraikomiUrl = photoCvsResponse.getHaraikomiUrl();
                if (haraikomiUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, haraikomiUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Date payLimit = photoCvsResponse.getPayLimit();
                if (payLimit != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, payLimit.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoCvsResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photocvsresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoCvsResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photocvsresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse, io.realm.O0
    /* JADX INFO: renamed from: Af */
    public String getHaraikomiUrl() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse, io.realm.O0
    public void Fb(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.f);
                return;
            } else {
                this.e.f().a(this.d.f, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<PhotoCvsResponse> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse, io.realm.O0
    public void Zj(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.e);
                return;
            } else {
                this.e.f().a(this.d.e, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse, io.realm.O0
    /* JADX INFO: renamed from: ea */
    public String getReceiptNumber() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse, io.realm.O0
    public void l5(Date date) {
        if (!this.e.g()) {
            this.e.e().i();
            if (date == null) {
                this.e.f().n(this.d.g);
                return;
            } else {
                this.e.f().t(this.d.g, date);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (date == null) {
                qVarF.b().N(this.d.g, qVarF.T(), true);
            } else {
                qVarF.b().J(this.d.g, qVarF.T(), date, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse, io.realm.O0
    /* JADX INFO: renamed from: y4 */
    public Date getPayLimit() {
        this.e.e().i();
        if (this.e.f().k(this.d.g)) {
            return null;
        }
        return this.e.f().H(this.d.g);
    }
}
