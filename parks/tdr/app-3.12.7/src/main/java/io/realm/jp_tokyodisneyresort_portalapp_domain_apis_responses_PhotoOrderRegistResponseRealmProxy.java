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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy extends PhotoOrderRegistResponse implements io.realm.internal.o, W0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35177j = Qn();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f35178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private J<PhotoOrderRegistResponse> f35179i;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35180e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35181f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35182g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35183h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f35184i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f35185j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f35186k;

        a(OsSchemaInfo osSchemaInfo) {
            super(7);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoOrderRegistResponse");
            this.f35180e = a("orderUniqueId", "orderUniqueId", osObjectSchemaInfoB);
            this.f35181f = a("paymentFee", "paymentFee", osObjectSchemaInfoB);
            this.f35182g = a("shippingFee", "shippingFee", osObjectSchemaInfoB);
            this.f35183h = a("subTotal", "subTotal", osObjectSchemaInfoB);
            this.f35184i = a("totalAmount", "totalAmount", osObjectSchemaInfoB);
            this.f35185j = a("numberOfCd", "numberOfCd", osObjectSchemaInfoB);
            this.f35186k = a("totalAmountLimit", "totalAmountLimit", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35180e = aVar.f35180e;
            aVar2.f35181f = aVar.f35181f;
            aVar2.f35182g = aVar.f35182g;
            aVar2.f35183h = aVar.f35183h;
            aVar2.f35184i = aVar.f35184i;
            aVar2.f35185j = aVar.f35185j;
            aVar2.f35186k = aVar.f35186k;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy() {
        this.f35179i.k();
    }

    public static PhotoOrderRegistResponse Mn(M m10, a aVar, PhotoOrderRegistResponse photoOrderRegistResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(photoOrderRegistResponse);
        if (oVar != null) {
            return (PhotoOrderRegistResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PhotoOrderRegistResponse.class), set);
        osObjectBuilder.n1(aVar.f35180e, photoOrderRegistResponse.getOrderUniqueId());
        osObjectBuilder.h1(aVar.f35181f, Integer.valueOf(photoOrderRegistResponse.getPaymentFee()));
        osObjectBuilder.h1(aVar.f35182g, Integer.valueOf(photoOrderRegistResponse.getShippingFee()));
        osObjectBuilder.h1(aVar.f35183h, photoOrderRegistResponse.getSubTotal());
        osObjectBuilder.h1(aVar.f35184i, Integer.valueOf(photoOrderRegistResponse.getTotalAmount()));
        osObjectBuilder.h1(aVar.f35185j, photoOrderRegistResponse.getNumberOfCd());
        osObjectBuilder.h1(aVar.f35186k, Integer.valueOf(photoOrderRegistResponse.getTotalAmountLimit()));
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderregistresponserealmproxyWn = Wn(m10, osObjectBuilder.o1());
        map.put(photoOrderRegistResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderregistresponserealmproxyWn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderregistresponserealmproxyWn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderRegistResponse Nn(M m10, a aVar, PhotoOrderRegistResponse photoOrderRegistResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((photoOrderRegistResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderRegistResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderRegistResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return photoOrderRegistResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(photoOrderRegistResponse);
        return z11 != null ? (PhotoOrderRegistResponse) z11 : Mn(m10, aVar, photoOrderRegistResponse, z10, map, set);
    }

    public static a On(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderRegistResponse Pn(PhotoOrderRegistResponse photoOrderRegistResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoOrderRegistResponse photoOrderRegistResponse2;
        if (i10 > i11 || photoOrderRegistResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoOrderRegistResponse);
        if (aVar == null) {
            photoOrderRegistResponse2 = new PhotoOrderRegistResponse();
            map.put(photoOrderRegistResponse, new io.realm.internal.o.a<>(i10, photoOrderRegistResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PhotoOrderRegistResponse) aVar.f34853b;
            }
            PhotoOrderRegistResponse photoOrderRegistResponse3 = (PhotoOrderRegistResponse) aVar.f34853b;
            aVar.f34852a = i10;
            photoOrderRegistResponse2 = photoOrderRegistResponse3;
        }
        photoOrderRegistResponse2.ei(photoOrderRegistResponse.getOrderUniqueId());
        photoOrderRegistResponse2.Od(photoOrderRegistResponse.getPaymentFee());
        photoOrderRegistResponse2.jg(photoOrderRegistResponse.getShippingFee());
        photoOrderRegistResponse2.T4(photoOrderRegistResponse.getSubTotal());
        photoOrderRegistResponse2.Fh(photoOrderRegistResponse.getTotalAmount());
        photoOrderRegistResponse2.D6(photoOrderRegistResponse.getNumberOfCd());
        photoOrderRegistResponse2.rf(photoOrderRegistResponse.getTotalAmountLimit());
        return photoOrderRegistResponse2;
    }

    private static OsObjectSchemaInfo Qn() {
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

    public static OsObjectSchemaInfo Rn() {
        return f35177j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Sn(M m10, PhotoOrderRegistResponse photoOrderRegistResponse, Map<Z, Long> map) {
        if ((photoOrderRegistResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderRegistResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderRegistResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoOrderRegistResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoOrderRegistResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderRegistResponse, Long.valueOf(jCreateRow));
        String orderUniqueId = photoOrderRegistResponse.getOrderUniqueId();
        if (orderUniqueId != null) {
            Table.nativeSetString(nativePtr, aVar.f35180e, jCreateRow, orderUniqueId, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f35181f, jCreateRow, photoOrderRegistResponse.getPaymentFee(), false);
        Table.nativeSetLong(nativePtr, aVar.f35182g, jCreateRow, photoOrderRegistResponse.getShippingFee(), false);
        Integer subTotal = photoOrderRegistResponse.getSubTotal();
        if (subTotal != null) {
            Table.nativeSetLong(nativePtr, aVar.f35183h, jCreateRow, subTotal.longValue(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.f35184i, jCreateRow, photoOrderRegistResponse.getTotalAmount(), false);
        Integer numberOfCd = photoOrderRegistResponse.getNumberOfCd();
        if (numberOfCd != null) {
            Table.nativeSetLong(nativePtr, aVar.f35185j, jCreateRow, numberOfCd.longValue(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.f35186k, jCreateRow, photoOrderRegistResponse.getTotalAmountLimit(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Tn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoOrderRegistResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoOrderRegistResponse.class);
        while (it.hasNext()) {
            PhotoOrderRegistResponse photoOrderRegistResponse = (PhotoOrderRegistResponse) it.next();
            if (!map.containsKey(photoOrderRegistResponse)) {
                if ((photoOrderRegistResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderRegistResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderRegistResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoOrderRegistResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderRegistResponse, Long.valueOf(jCreateRow));
                String orderUniqueId = photoOrderRegistResponse.getOrderUniqueId();
                if (orderUniqueId != null) {
                    Table.nativeSetString(nativePtr, aVar.f35180e, jCreateRow, orderUniqueId, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f35181f, jCreateRow, photoOrderRegistResponse.getPaymentFee(), false);
                Table.nativeSetLong(nativePtr, aVar.f35182g, jCreateRow, photoOrderRegistResponse.getShippingFee(), false);
                Integer subTotal = photoOrderRegistResponse.getSubTotal();
                if (subTotal != null) {
                    Table.nativeSetLong(nativePtr, aVar.f35183h, jCreateRow, subTotal.longValue(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.f35184i, jCreateRow, photoOrderRegistResponse.getTotalAmount(), false);
                Integer numberOfCd = photoOrderRegistResponse.getNumberOfCd();
                if (numberOfCd != null) {
                    Table.nativeSetLong(nativePtr, aVar.f35185j, jCreateRow, numberOfCd.longValue(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.f35186k, jCreateRow, photoOrderRegistResponse.getTotalAmountLimit(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Un(M m10, PhotoOrderRegistResponse photoOrderRegistResponse, Map<Z, Long> map) {
        if ((photoOrderRegistResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderRegistResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderRegistResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoOrderRegistResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoOrderRegistResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderRegistResponse, Long.valueOf(jCreateRow));
        String orderUniqueId = photoOrderRegistResponse.getOrderUniqueId();
        if (orderUniqueId != null) {
            Table.nativeSetString(nativePtr, aVar.f35180e, jCreateRow, orderUniqueId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35180e, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f35181f, jCreateRow, photoOrderRegistResponse.getPaymentFee(), false);
        Table.nativeSetLong(nativePtr, aVar.f35182g, jCreateRow, photoOrderRegistResponse.getShippingFee(), false);
        Integer subTotal = photoOrderRegistResponse.getSubTotal();
        if (subTotal != null) {
            Table.nativeSetLong(nativePtr, aVar.f35183h, jCreateRow, subTotal.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35183h, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f35184i, jCreateRow, photoOrderRegistResponse.getTotalAmount(), false);
        Integer numberOfCd = photoOrderRegistResponse.getNumberOfCd();
        if (numberOfCd != null) {
            Table.nativeSetLong(nativePtr, aVar.f35185j, jCreateRow, numberOfCd.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35185j, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f35186k, jCreateRow, photoOrderRegistResponse.getTotalAmountLimit(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Vn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoOrderRegistResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoOrderRegistResponse.class);
        while (it.hasNext()) {
            PhotoOrderRegistResponse photoOrderRegistResponse = (PhotoOrderRegistResponse) it.next();
            if (!map.containsKey(photoOrderRegistResponse)) {
                if ((photoOrderRegistResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoOrderRegistResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderRegistResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoOrderRegistResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderRegistResponse, Long.valueOf(jCreateRow));
                String orderUniqueId = photoOrderRegistResponse.getOrderUniqueId();
                if (orderUniqueId != null) {
                    Table.nativeSetString(nativePtr, aVar.f35180e, jCreateRow, orderUniqueId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35180e, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f35181f, jCreateRow, photoOrderRegistResponse.getPaymentFee(), false);
                Table.nativeSetLong(nativePtr, aVar.f35182g, jCreateRow, photoOrderRegistResponse.getShippingFee(), false);
                Integer subTotal = photoOrderRegistResponse.getSubTotal();
                if (subTotal != null) {
                    Table.nativeSetLong(nativePtr, aVar.f35183h, jCreateRow, subTotal.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35183h, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f35184i, jCreateRow, photoOrderRegistResponse.getTotalAmount(), false);
                Integer numberOfCd = photoOrderRegistResponse.getNumberOfCd();
                if (numberOfCd != null) {
                    Table.nativeSetLong(nativePtr, aVar.f35185j, jCreateRow, numberOfCd.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35185j, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f35186k, jCreateRow, photoOrderRegistResponse.getTotalAmountLimit(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy Wn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PhotoOrderRegistResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderregistresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoOrderRegistResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoorderregistresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void D6(Integer num) {
        if (!this.f35179i.g()) {
            this.f35179i.e().i();
            if (num == null) {
                this.f35179i.f().n(this.f35178h.f35185j);
                return;
            } else {
                this.f35179i.f().j(this.f35178h.f35185j, num.intValue());
                return;
            }
        }
        if (this.f35179i.c()) {
            io.realm.internal.q qVarF = this.f35179i.f();
            if (num == null) {
                qVarF.b().N(this.f35178h.f35185j, qVarF.S(), true);
            } else {
                qVarF.b().M(this.f35178h.f35185j, qVarF.S(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void Fh(int i10) {
        if (!this.f35179i.g()) {
            this.f35179i.e().i();
            this.f35179i.f().j(this.f35178h.f35184i, i10);
        } else if (this.f35179i.c()) {
            io.realm.internal.q qVarF = this.f35179i.f();
            qVarF.b().M(this.f35178h.f35184i, qVarF.S(), i10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: J4 */
    public int getShippingFee() {
        this.f35179i.e().i();
        return (int) this.f35179i.f().F(this.f35178h.f35182g);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35179i;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: Km */
    public int getTotalAmountLimit() {
        this.f35179i.e().i();
        return (int) this.f35179i.f().F(this.f35178h.f35186k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void Od(int i10) {
        if (!this.f35179i.g()) {
            this.f35179i.e().i();
            this.f35179i.f().j(this.f35178h.f35181f, i10);
        } else if (this.f35179i.c()) {
            io.realm.internal.q qVarF = this.f35179i.f();
            qVarF.b().M(this.f35178h.f35181f, qVarF.S(), i10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: R5 */
    public int getPaymentFee() {
        this.f35179i.e().i();
        return (int) this.f35179i.f().F(this.f35178h.f35181f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void T4(Integer num) {
        if (!this.f35179i.g()) {
            this.f35179i.e().i();
            if (num == null) {
                this.f35179i.f().n(this.f35178h.f35183h);
                return;
            } else {
                this.f35179i.f().j(this.f35178h.f35183h, num.intValue());
                return;
            }
        }
        if (this.f35179i.c()) {
            io.realm.internal.q qVarF = this.f35179i.f();
            if (num == null) {
                qVarF.b().N(this.f35178h.f35183h, qVarF.S(), true);
            } else {
                qVarF.b().M(this.f35178h.f35183h, qVarF.S(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: U4 */
    public Integer getNumberOfCd() {
        this.f35179i.e().i();
        if (this.f35179i.f().k(this.f35178h.f35185j)) {
            return null;
        }
        return Integer.valueOf((int) this.f35179i.f().F(this.f35178h.f35185j));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void ei(String str) {
        if (!this.f35179i.g()) {
            this.f35179i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'orderUniqueId' to null.");
            }
            this.f35179i.f().a(this.f35178h.f35180e, str);
            return;
        }
        if (this.f35179i.c()) {
            io.realm.internal.q qVarF = this.f35179i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'orderUniqueId' to null.");
            }
            qVarF.b().O(this.f35178h.f35180e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: gl */
    public String getOrderUniqueId() {
        this.f35179i.e().i();
        return this.f35179i.f().O(this.f35178h.f35180e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void jg(int i10) {
        if (!this.f35179i.g()) {
            this.f35179i.e().i();
            this.f35179i.f().j(this.f35178h.f35182g, i10);
        } else if (this.f35179i.c()) {
            io.realm.internal.q qVarF = this.f35179i.f();
            qVarF.b().M(this.f35178h.f35182g, qVarF.S(), i10, true);
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35179i != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35178h = (a) dVar.c();
        J<PhotoOrderRegistResponse> j10 = new J<>(this);
        this.f35179i = j10;
        j10.m(dVar.e());
        this.f35179i.n(dVar.f());
        this.f35179i.j(dVar.b());
        this.f35179i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: m4 */
    public Integer getSubTotal() {
        this.f35179i.e().i();
        if (this.f35179i.f().k(this.f35178h.f35183h)) {
            return null;
        }
        return Integer.valueOf((int) this.f35179i.f().F(this.f35178h.f35183h));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    public void rf(int i10) {
        if (!this.f35179i.g()) {
            this.f35179i.e().i();
            this.f35179i.f().j(this.f35178h.f35186k, i10);
        } else if (this.f35179i.c()) {
            io.realm.internal.q qVarF = this.f35179i.f();
            qVarF.b().M(this.f35178h.f35186k, qVarF.S(), i10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse, io.realm.W0
    /* JADX INFO: renamed from: t6 */
    public int getTotalAmount() {
        this.f35179i.e().i();
        return (int) this.f35179i.f().F(this.f35178h.f35184i);
    }
}
