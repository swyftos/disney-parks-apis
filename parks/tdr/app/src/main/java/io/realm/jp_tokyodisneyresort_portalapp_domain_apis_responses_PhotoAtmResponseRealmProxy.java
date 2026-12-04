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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy extends PhotoAtmResponse implements io.realm.internal.o, N0 {
    private static final OsObjectSchemaInfo g = hn();
    private a e;
    private J<PhotoAtmResponse> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoAtmResponse");
            this.e = a("shunoKikanNumber", "shunoKikanNumber", osObjectSchemaInfoB);
            this.f = a("customerNumber", "customerNumber", osObjectSchemaInfoB);
            this.g = a("confirmNumber", "confirmNumber", osObjectSchemaInfoB);
            this.h = a("payLimit", "payLimit", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy() {
        this.f.k();
    }

    public static PhotoAtmResponse dn(M m, a aVar, PhotoAtmResponse photoAtmResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoAtmResponse);
        if (oVar != null) {
            return (PhotoAtmResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoAtmResponse.class), set);
        osObjectBuilder.n1(aVar.e, photoAtmResponse.getShunoKikanNumber());
        osObjectBuilder.n1(aVar.f, photoAtmResponse.getCustomerNumber());
        osObjectBuilder.n1(aVar.g, photoAtmResponse.getConfirmNumber());
        osObjectBuilder.d1(aVar.h, photoAtmResponse.getPayLimit());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoatmresponserealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(photoAtmResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoatmresponserealmproxyNn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoatmresponserealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoAtmResponse en(M m, a aVar, PhotoAtmResponse photoAtmResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoAtmResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoAtmResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoAtmResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoAtmResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoAtmResponse);
        return z2 != null ? (PhotoAtmResponse) z2 : dn(m, aVar, photoAtmResponse, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoAtmResponse gn(PhotoAtmResponse photoAtmResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoAtmResponse photoAtmResponse2;
        if (i > i2 || photoAtmResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoAtmResponse);
        if (aVar == null) {
            photoAtmResponse2 = new PhotoAtmResponse();
            map.put(photoAtmResponse, new io.realm.internal.o.a<>(i, photoAtmResponse2));
        } else {
            if (i >= aVar.a) {
                return (PhotoAtmResponse) aVar.b;
            }
            PhotoAtmResponse photoAtmResponse3 = (PhotoAtmResponse) aVar.b;
            aVar.a = i;
            photoAtmResponse2 = photoAtmResponse3;
        }
        photoAtmResponse2.eg(photoAtmResponse.getShunoKikanNumber());
        photoAtmResponse2.Sb(photoAtmResponse.getCustomerNumber());
        photoAtmResponse2.nh(photoAtmResponse.getConfirmNumber());
        photoAtmResponse2.l5(photoAtmResponse.getPayLimit());
        return photoAtmResponse2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoAtmResponse", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "shunoKikanNumber", realmFieldType, false, false, false);
        bVar.b("", "customerNumber", realmFieldType, false, false, false);
        bVar.b("", "confirmNumber", realmFieldType, false, false, false);
        bVar.b("", "payLimit", RealmFieldType.DATE, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PhotoAtmResponse photoAtmResponse, Map<Z, Long> map) {
        if ((photoAtmResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoAtmResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoAtmResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoAtmResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoAtmResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoAtmResponse, Long.valueOf(jCreateRow));
        String shunoKikanNumber = photoAtmResponse.getShunoKikanNumber();
        if (shunoKikanNumber != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, shunoKikanNumber, false);
        }
        String customerNumber = photoAtmResponse.getCustomerNumber();
        if (customerNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, customerNumber, false);
        }
        String confirmNumber = photoAtmResponse.getConfirmNumber();
        if (confirmNumber != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, confirmNumber, false);
        }
        Date payLimit = photoAtmResponse.getPayLimit();
        if (payLimit != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, payLimit.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoAtmResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoAtmResponse.class);
        while (it.hasNext()) {
            PhotoAtmResponse photoAtmResponse = (PhotoAtmResponse) it.next();
            if (!map.containsKey(photoAtmResponse)) {
                if ((photoAtmResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoAtmResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoAtmResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoAtmResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoAtmResponse, Long.valueOf(jCreateRow));
                String shunoKikanNumber = photoAtmResponse.getShunoKikanNumber();
                if (shunoKikanNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, shunoKikanNumber, false);
                }
                String customerNumber = photoAtmResponse.getCustomerNumber();
                if (customerNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, customerNumber, false);
                }
                String confirmNumber = photoAtmResponse.getConfirmNumber();
                if (confirmNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, confirmNumber, false);
                }
                Date payLimit = photoAtmResponse.getPayLimit();
                if (payLimit != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, payLimit.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, PhotoAtmResponse photoAtmResponse, Map<Z, Long> map) {
        if ((photoAtmResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoAtmResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoAtmResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoAtmResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoAtmResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoAtmResponse, Long.valueOf(jCreateRow));
        String shunoKikanNumber = photoAtmResponse.getShunoKikanNumber();
        if (shunoKikanNumber != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, shunoKikanNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String customerNumber = photoAtmResponse.getCustomerNumber();
        if (customerNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, customerNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String confirmNumber = photoAtmResponse.getConfirmNumber();
        if (confirmNumber != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, confirmNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Date payLimit = photoAtmResponse.getPayLimit();
        if (payLimit != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, payLimit.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoAtmResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoAtmResponse.class);
        while (it.hasNext()) {
            PhotoAtmResponse photoAtmResponse = (PhotoAtmResponse) it.next();
            if (!map.containsKey(photoAtmResponse)) {
                if ((photoAtmResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoAtmResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoAtmResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoAtmResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoAtmResponse, Long.valueOf(jCreateRow));
                String shunoKikanNumber = photoAtmResponse.getShunoKikanNumber();
                if (shunoKikanNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, shunoKikanNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String customerNumber = photoAtmResponse.getCustomerNumber();
                if (customerNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, customerNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String confirmNumber = photoAtmResponse.getConfirmNumber();
                if (confirmNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, confirmNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Date payLimit = photoAtmResponse.getPayLimit();
                if (payLimit != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, payLimit.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoAtmResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoatmresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAtmResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoatmresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<PhotoAtmResponse> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    /* JADX INFO: renamed from: Na */
    public String getConfirmNumber() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    public void Sb(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.f);
                return;
            } else {
                this.f.f().a(this.e.f, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    /* JADX INFO: renamed from: d9 */
    public String getShunoKikanNumber() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    public void eg(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.e);
                return;
            } else {
                this.f.f().a(this.e.e, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    /* JADX INFO: renamed from: kk */
    public String getCustomerNumber() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    public void l5(Date date) {
        if (!this.f.g()) {
            this.f.e().i();
            if (date == null) {
                this.f.f().n(this.e.h);
                return;
            } else {
                this.f.f().t(this.e.h, date);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (date == null) {
                qVarF.b().N(this.e.h, qVarF.T(), true);
            } else {
                qVarF.b().J(this.e.h, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    public void nh(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.g);
                return;
            } else {
                this.f.f().a(this.e.g, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse, io.realm.N0
    /* JADX INFO: renamed from: y4 */
    public Date getPayLimit() {
        this.f.e().i();
        if (this.f.f().k(this.e.h)) {
            return null;
        }
        return this.f.f().H(this.e.h);
    }
}
