package io.realm;

import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy extends PhotoOrderRegistResponse implements io.realm.internal.o, W0 {
    private static final OsObjectSchemaInfo j = kn();
    private a h;
    private J<PhotoOrderRegistResponse> i;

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
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoOrderRegistResponse");
            this.e = a("orderUniqueId", "orderUniqueId", osObjectSchemaInfoB);
            this.f = a("paymentFee", "paymentFee", osObjectSchemaInfoB);
            this.g = a("shippingFee", "shippingFee", osObjectSchemaInfoB);
            this.h = a("subTotal", "subTotal", osObjectSchemaInfoB);
            this.i = a("totalAmount", "totalAmount", osObjectSchemaInfoB);
            this.j = a("numberOfCd", "numberOfCd", osObjectSchemaInfoB);
            this.k = a("totalAmountLimit", "totalAmountLimit", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy() {
        this.i.k();
    }

    public static PhotoOrderRegistResponse gn(M m, a aVar, PhotoOrderRegistResponse photoOrderRegistResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoOrderRegistResponse);
        if (oVar != null) {
            return (PhotoOrderRegistResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoOrderRegistResponse.class), set);
        osObjectBuilder.n1(aVar.e, photoOrderRegistResponse.getOrderUniqueId());
        osObjectBuilder.h1(aVar.f, Integer.valueOf(photoOrderRegistResponse.getPaymentFee()));
        osObjectBuilder.h1(aVar.g, Integer.valueOf(photoOrderRegistResponse.getShippingFee()));
        osObjectBuilder.h1(aVar.h, photoOrderRegistResponse.getSubTotal());
        osObjectBuilder.h1(aVar.i, Integer.valueOf(photoOrderRegistResponse.getTotalAmount()));
        osObjectBuilder.h1(aVar.j, photoOrderRegistResponse.getNumberOfCd());
        osObjectBuilder.h1(aVar.k, Integer.valueOf(photoOrderRegistResponse.getTotalAmountLimit()));
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderregistresponserealmproxyQn = qn(m, osObjectBuilder.o1());
        map.put(photoOrderRegistResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderregistresponserealmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderregistresponserealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderRegistResponse hn(M m, a aVar, PhotoOrderRegistResponse photoOrderRegistResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoOrderRegistResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderRegistResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderRegistResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoOrderRegistResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoOrderRegistResponse);
        return z2 != null ? (PhotoOrderRegistResponse) z2 : gn(m, aVar, photoOrderRegistResponse, z, map, set);
    }

    public static a in(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderRegistResponse jn(PhotoOrderRegistResponse photoOrderRegistResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoOrderRegistResponse photoOrderRegistResponse2;
        if (i > i2 || photoOrderRegistResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoOrderRegistResponse);
        if (aVar == null) {
            photoOrderRegistResponse2 = new PhotoOrderRegistResponse();
            map.put(photoOrderRegistResponse, new io.realm.internal.o.a<>(i, photoOrderRegistResponse2));
        } else {
            if (i >= aVar.a) {
                return (PhotoOrderRegistResponse) aVar.b;
            }
            PhotoOrderRegistResponse photoOrderRegistResponse3 = (PhotoOrderRegistResponse) aVar.b;
            aVar.a = i;
            photoOrderRegistResponse2 = photoOrderRegistResponse3;
        }
        photoOrderRegistResponse2.Ih(photoOrderRegistResponse.getOrderUniqueId());
        photoOrderRegistResponse2.Ad(photoOrderRegistResponse.getPaymentFee());
        photoOrderRegistResponse2.Sf(photoOrderRegistResponse.getShippingFee());
        photoOrderRegistResponse2.T4(photoOrderRegistResponse.getSubTotal());
        photoOrderRegistResponse2.kh(photoOrderRegistResponse.getTotalAmount());
        photoOrderRegistResponse2.D6(photoOrderRegistResponse.getNumberOfCd());
        photoOrderRegistResponse2.bf(photoOrderRegistResponse.getTotalAmountLimit());
        return photoOrderRegistResponse2;
    }

    private static OsObjectSchemaInfo kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoOrderRegistResponse", false, 7, 0);
        bVar.b("", "orderUniqueId", RealmFieldType.STRING, false, false, true);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "paymentFee", realmFieldType, false, false, true);
        bVar.b("", "shippingFee", realmFieldType, false, false, true);
        bVar.b("", "subTotal", realmFieldType, false, false, false);
        bVar.b("", "totalAmount", realmFieldType, false, false, true);
        bVar.b("", "numberOfCd", realmFieldType, false, false, false);
        bVar.b("", "totalAmountLimit", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo ln() {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, PhotoOrderRegistResponse photoOrderRegistResponse, Map<Z, Long> map) {
        if ((photoOrderRegistResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderRegistResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderRegistResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderRegistResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderRegistResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderRegistResponse, Long.valueOf(jCreateRow));
        String orderUniqueId = photoOrderRegistResponse.getOrderUniqueId();
        if (orderUniqueId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderUniqueId, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, photoOrderRegistResponse.getPaymentFee(), false);
        Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, photoOrderRegistResponse.getShippingFee(), false);
        Integer subTotal = photoOrderRegistResponse.getSubTotal();
        if (subTotal != null) {
            Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, subTotal.longValue(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, photoOrderRegistResponse.getTotalAmount(), false);
        Integer numberOfCd = photoOrderRegistResponse.getNumberOfCd();
        if (numberOfCd != null) {
            Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, numberOfCd.longValue(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, photoOrderRegistResponse.getTotalAmountLimit(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderRegistResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderRegistResponse.class);
        while (it.hasNext()) {
            PhotoOrderRegistResponse photoOrderRegistResponse = (PhotoOrderRegistResponse) it.next();
            if (!map.containsKey(photoOrderRegistResponse)) {
                if ((photoOrderRegistResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderRegistResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderRegistResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderRegistResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderRegistResponse, Long.valueOf(jCreateRow));
                String orderUniqueId = photoOrderRegistResponse.getOrderUniqueId();
                if (orderUniqueId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderUniqueId, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, photoOrderRegistResponse.getPaymentFee(), false);
                Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, photoOrderRegistResponse.getShippingFee(), false);
                Integer subTotal = photoOrderRegistResponse.getSubTotal();
                if (subTotal != null) {
                    Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, subTotal.longValue(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, photoOrderRegistResponse.getTotalAmount(), false);
                Integer numberOfCd = photoOrderRegistResponse.getNumberOfCd();
                if (numberOfCd != null) {
                    Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, numberOfCd.longValue(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, photoOrderRegistResponse.getTotalAmountLimit(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, PhotoOrderRegistResponse photoOrderRegistResponse, Map<Z, Long> map) {
        if ((photoOrderRegistResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderRegistResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderRegistResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderRegistResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderRegistResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderRegistResponse, Long.valueOf(jCreateRow));
        String orderUniqueId = photoOrderRegistResponse.getOrderUniqueId();
        if (orderUniqueId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderUniqueId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, photoOrderRegistResponse.getPaymentFee(), false);
        Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, photoOrderRegistResponse.getShippingFee(), false);
        Integer subTotal = photoOrderRegistResponse.getSubTotal();
        if (subTotal != null) {
            Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, subTotal.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, photoOrderRegistResponse.getTotalAmount(), false);
        Integer numberOfCd = photoOrderRegistResponse.getNumberOfCd();
        if (numberOfCd != null) {
            Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, numberOfCd.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, photoOrderRegistResponse.getTotalAmountLimit(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderRegistResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderRegistResponse.class);
        while (it.hasNext()) {
            PhotoOrderRegistResponse photoOrderRegistResponse = (PhotoOrderRegistResponse) it.next();
            if (!map.containsKey(photoOrderRegistResponse)) {
                if ((photoOrderRegistResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderRegistResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderRegistResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderRegistResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderRegistResponse, Long.valueOf(jCreateRow));
                String orderUniqueId = photoOrderRegistResponse.getOrderUniqueId();
                if (orderUniqueId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderUniqueId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, photoOrderRegistResponse.getPaymentFee(), false);
                Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, photoOrderRegistResponse.getShippingFee(), false);
                Integer subTotal = photoOrderRegistResponse.getSubTotal();
                if (subTotal != null) {
                    Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, subTotal.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, photoOrderRegistResponse.getTotalAmount(), false);
                Integer numberOfCd = photoOrderRegistResponse.getNumberOfCd();
                if (numberOfCd != null) {
                    Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, numberOfCd.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, photoOrderRegistResponse.getTotalAmountLimit(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy qn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoOrderRegistResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderregistresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderregistresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void Ad(int i) {
        if (!this.i.g()) {
            this.i.e().i();
            this.i.f().j(this.h.f, i);
        } else if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            qVarF.b().M(this.h.f, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void D6(Integer num) {
        if (!this.i.g()) {
            this.i.e().i();
            if (num == null) {
                this.i.f().n(this.h.j);
                return;
            } else {
                this.i.f().j(this.h.j, num.intValue());
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (num == null) {
                qVarF.b().N(this.h.j, qVarF.T(), true);
            } else {
                qVarF.b().M(this.h.j, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: Fk */
    public String getOrderUniqueId() {
        this.i.e().i();
        return this.i.f().O(this.h.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void Ih(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'orderUniqueId' to null.");
            }
            this.i.f().a(this.h.e, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'orderUniqueId' to null.");
            }
            qVarF.b().O(this.h.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: J4 */
    public int getShippingFee() {
        this.i.e().i();
        return (int) this.i.f().E(this.h.g);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.i != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.h = (a) dVar.c();
        J<PhotoOrderRegistResponse> j2 = new J<>(this);
        this.i = j2;
        j2.m(dVar.e());
        this.i.n(dVar.f());
        this.i.j(dVar.b());
        this.i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: R5 */
    public int getPaymentFee() {
        this.i.e().i();
        return (int) this.i.f().E(this.h.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void Sf(int i) {
        if (!this.i.g()) {
            this.i.e().i();
            this.i.f().j(this.h.g, i);
        } else if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            qVarF.b().M(this.h.g, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void T4(Integer num) {
        if (!this.i.g()) {
            this.i.e().i();
            if (num == null) {
                this.i.f().n(this.h.h);
                return;
            } else {
                this.i.f().j(this.h.h, num.intValue());
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (num == null) {
                qVarF.b().N(this.h.h, qVarF.T(), true);
            } else {
                qVarF.b().M(this.h.h, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: U4 */
    public Integer getNumberOfCd() {
        this.i.e().i();
        if (this.i.f().k(this.h.j)) {
            return null;
        }
        return Integer.valueOf((int) this.i.f().E(this.h.j));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void bf(int i) {
        if (!this.i.g()) {
            this.i.e().i();
            this.i.f().j(this.h.k, i);
        } else if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            qVarF.b().M(this.h.k, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: gm */
    public int getTotalAmountLimit() {
        this.i.e().i();
        return (int) this.i.f().E(this.h.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void kh(int i) {
        if (!this.i.g()) {
            this.i.e().i();
            this.i.f().j(this.h.i, i);
        } else if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            qVarF.b().M(this.h.i, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: m4 */
    public Integer getSubTotal() {
        this.i.e().i();
        if (this.i.f().k(this.h.h)) {
            return null;
        }
        return Integer.valueOf((int) this.i.f().E(this.h.h));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: t6 */
    public int getTotalAmount() {
        this.i.e().i();
        return (int) this.i.f().E(this.h.i);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.i;
    }
}
