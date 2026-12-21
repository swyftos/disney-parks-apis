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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy extends CreditCardResponse implements io.realm.internal.o, InterfaceC3568q0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final OsObjectSchemaInfo f34938f = Mn();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f34939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private J<CreditCardResponse> f34940e;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f34941e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f34942f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f34943g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("CreditCardResponse");
            this.f34941e = a("cardNumber", "cardNumber", osObjectSchemaInfoB);
            this.f34942f = a("cardExpire", "cardExpire", osObjectSchemaInfoB);
            this.f34943g = a("cardholderName", "cardholderName", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f34941e = aVar.f34941e;
            aVar2.f34942f = aVar.f34942f;
            aVar2.f34943g = aVar.f34943g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy() {
        this.f34940e.k();
    }

    public static CreditCardResponse In(M m10, a aVar, CreditCardResponse creditCardResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(creditCardResponse);
        if (oVar != null) {
            return (CreditCardResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(CreditCardResponse.class), set);
        osObjectBuilder.n1(aVar.f34941e, creditCardResponse.getCardNumber());
        osObjectBuilder.n1(aVar.f34942f, creditCardResponse.getCardExpire());
        osObjectBuilder.n1(aVar.f34943g, creditCardResponse.getCardholderName());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_creditcardresponserealmproxySn = Sn(m10, osObjectBuilder.o1());
        map.put(creditCardResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_creditcardresponserealmproxySn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_creditcardresponserealmproxySn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CreditCardResponse Jn(M m10, a aVar, CreditCardResponse creditCardResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((creditCardResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(creditCardResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) creditCardResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return creditCardResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(creditCardResponse);
        return z11 != null ? (CreditCardResponse) z11 : In(m10, aVar, creditCardResponse, z10, map, set);
    }

    public static a Kn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CreditCardResponse Ln(CreditCardResponse creditCardResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        CreditCardResponse creditCardResponse2;
        if (i10 > i11 || creditCardResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(creditCardResponse);
        if (aVar == null) {
            creditCardResponse2 = new CreditCardResponse();
            map.put(creditCardResponse, new io.realm.internal.o.a<>(i10, creditCardResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (CreditCardResponse) aVar.f34853b;
            }
            CreditCardResponse creditCardResponse3 = (CreditCardResponse) aVar.f34853b;
            aVar.f34852a = i10;
            creditCardResponse2 = creditCardResponse3;
        }
        creditCardResponse2.ph(creditCardResponse.getCardNumber());
        creditCardResponse2.xf(creditCardResponse.getCardExpire());
        creditCardResponse2.wj(creditCardResponse.getCardholderName());
        return creditCardResponse2;
    }

    private static OsObjectSchemaInfo Mn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "CreditCardResponse", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "cardNumber", realmFieldType, false, false, false);
        bVar.b("", "cardExpire", realmFieldType, false, false, false);
        bVar.b("", "cardholderName", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Nn() {
        return f34938f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, CreditCardResponse creditCardResponse, Map<Z, Long> map) {
        if ((creditCardResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(creditCardResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) creditCardResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(CreditCardResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(CreditCardResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(creditCardResponse, Long.valueOf(jCreateRow));
        String cardNumber = creditCardResponse.getCardNumber();
        if (cardNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f34941e, jCreateRow, cardNumber, false);
        }
        String cardExpire = creditCardResponse.getCardExpire();
        if (cardExpire != null) {
            Table.nativeSetString(nativePtr, aVar.f34942f, jCreateRow, cardExpire, false);
        }
        String cardholderName = creditCardResponse.getCardholderName();
        if (cardholderName != null) {
            Table.nativeSetString(nativePtr, aVar.f34943g, jCreateRow, cardholderName, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(CreditCardResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(CreditCardResponse.class);
        while (it.hasNext()) {
            CreditCardResponse creditCardResponse = (CreditCardResponse) it.next();
            if (!map.containsKey(creditCardResponse)) {
                if ((creditCardResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(creditCardResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) creditCardResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(creditCardResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(creditCardResponse, Long.valueOf(jCreateRow));
                String cardNumber = creditCardResponse.getCardNumber();
                if (cardNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f34941e, jCreateRow, cardNumber, false);
                }
                String cardExpire = creditCardResponse.getCardExpire();
                if (cardExpire != null) {
                    Table.nativeSetString(nativePtr, aVar.f34942f, jCreateRow, cardExpire, false);
                }
                String cardholderName = creditCardResponse.getCardholderName();
                if (cardholderName != null) {
                    Table.nativeSetString(nativePtr, aVar.f34943g, jCreateRow, cardholderName, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Qn(M m10, CreditCardResponse creditCardResponse, Map<Z, Long> map) {
        if ((creditCardResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(creditCardResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) creditCardResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(CreditCardResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(CreditCardResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(creditCardResponse, Long.valueOf(jCreateRow));
        String cardNumber = creditCardResponse.getCardNumber();
        if (cardNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f34941e, jCreateRow, cardNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f34941e, jCreateRow, false);
        }
        String cardExpire = creditCardResponse.getCardExpire();
        if (cardExpire != null) {
            Table.nativeSetString(nativePtr, aVar.f34942f, jCreateRow, cardExpire, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f34942f, jCreateRow, false);
        }
        String cardholderName = creditCardResponse.getCardholderName();
        if (cardholderName != null) {
            Table.nativeSetString(nativePtr, aVar.f34943g, jCreateRow, cardholderName, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f34943g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Rn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(CreditCardResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(CreditCardResponse.class);
        while (it.hasNext()) {
            CreditCardResponse creditCardResponse = (CreditCardResponse) it.next();
            if (!map.containsKey(creditCardResponse)) {
                if ((creditCardResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(creditCardResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) creditCardResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(creditCardResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(creditCardResponse, Long.valueOf(jCreateRow));
                String cardNumber = creditCardResponse.getCardNumber();
                if (cardNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f34941e, jCreateRow, cardNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f34941e, jCreateRow, false);
                }
                String cardExpire = creditCardResponse.getCardExpire();
                if (cardExpire != null) {
                    Table.nativeSetString(nativePtr, aVar.f34942f, jCreateRow, cardExpire, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f34942f, jCreateRow, false);
                }
                String cardholderName = creditCardResponse.getCardholderName();
                if (cardholderName != null) {
                    Table.nativeSetString(nativePtr, aVar.f34943g, jCreateRow, cardholderName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f34943g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy Sn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(CreditCardResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_creditcardresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_creditcardresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse, io.realm.InterfaceC3568q0
    /* JADX INFO: renamed from: Cg */
    public String getCardExpire() {
        this.f34940e.e().i();
        return this.f34940e.f().O(this.f34939d.f34942f);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f34940e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse, io.realm.InterfaceC3568q0
    /* JADX INFO: renamed from: hc */
    public String getCardNumber() {
        this.f34940e.e().i();
        return this.f34940e.f().O(this.f34939d.f34941e);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f34940e != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f34939d = (a) dVar.c();
        J<CreditCardResponse> j10 = new J<>(this);
        this.f34940e = j10;
        j10.m(dVar.e());
        this.f34940e.n(dVar.f());
        this.f34940e.j(dVar.b());
        this.f34940e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse, io.realm.InterfaceC3568q0
    public void ph(String str) {
        if (!this.f34940e.g()) {
            this.f34940e.e().i();
            if (str == null) {
                this.f34940e.f().n(this.f34939d.f34941e);
                return;
            } else {
                this.f34940e.f().a(this.f34939d.f34941e, str);
                return;
            }
        }
        if (this.f34940e.c()) {
            io.realm.internal.q qVarF = this.f34940e.f();
            if (str == null) {
                qVarF.b().N(this.f34939d.f34941e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f34939d.f34941e, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse, io.realm.InterfaceC3568q0
    /* JADX INFO: renamed from: wb */
    public String getCardholderName() {
        this.f34940e.e().i();
        return this.f34940e.f().O(this.f34939d.f34943g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse, io.realm.InterfaceC3568q0
    public void wj(String str) {
        if (!this.f34940e.g()) {
            this.f34940e.e().i();
            if (str == null) {
                this.f34940e.f().n(this.f34939d.f34943g);
                return;
            } else {
                this.f34940e.f().a(this.f34939d.f34943g, str);
                return;
            }
        }
        if (this.f34940e.c()) {
            io.realm.internal.q qVarF = this.f34940e.f();
            if (str == null) {
                qVarF.b().N(this.f34939d.f34943g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f34939d.f34943g, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse, io.realm.InterfaceC3568q0
    public void xf(String str) {
        if (!this.f34940e.g()) {
            this.f34940e.e().i();
            if (str == null) {
                this.f34940e.f().n(this.f34939d.f34942f);
                return;
            } else {
                this.f34940e.f().a(this.f34939d.f34942f, str);
                return;
            }
        }
        if (this.f34940e.c()) {
            io.realm.internal.q qVarF = this.f34940e.f();
            if (str == null) {
                qVarF.b().N(this.f34939d.f34942f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f34939d.f34942f, qVarF.S(), str, true);
            }
        }
    }
}
