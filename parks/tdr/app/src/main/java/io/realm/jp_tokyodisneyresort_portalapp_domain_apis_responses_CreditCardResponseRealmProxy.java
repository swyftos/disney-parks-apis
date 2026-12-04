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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy extends CreditCardResponse implements io.realm.internal.o, InterfaceC1592q0 {
    private static final OsObjectSchemaInfo f = gn();
    private a d;
    private J<CreditCardResponse> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("CreditCardResponse");
            this.e = a("cardNumber", "cardNumber", osObjectSchemaInfoB);
            this.f = a("cardExpire", "cardExpire", osObjectSchemaInfoB);
            this.g = a("cardholderName", "cardholderName", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy() {
        this.e.k();
    }

    public static CreditCardResponse cn(M m, a aVar, CreditCardResponse creditCardResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(creditCardResponse);
        if (oVar != null) {
            return (CreditCardResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(CreditCardResponse.class), set);
        osObjectBuilder.n1(aVar.e, creditCardResponse.getCardNumber());
        osObjectBuilder.n1(aVar.f, creditCardResponse.getCardExpire());
        osObjectBuilder.n1(aVar.g, creditCardResponse.getCardholderName());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_creditcardresponserealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(creditCardResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_creditcardresponserealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_creditcardresponserealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CreditCardResponse dn(M m, a aVar, CreditCardResponse creditCardResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((creditCardResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(creditCardResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) creditCardResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return creditCardResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(creditCardResponse);
        return z2 != null ? (CreditCardResponse) z2 : cn(m, aVar, creditCardResponse, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CreditCardResponse fn(CreditCardResponse creditCardResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        CreditCardResponse creditCardResponse2;
        if (i > i2 || creditCardResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(creditCardResponse);
        if (aVar == null) {
            creditCardResponse2 = new CreditCardResponse();
            map.put(creditCardResponse, new io.realm.internal.o.a<>(i, creditCardResponse2));
        } else {
            if (i >= aVar.a) {
                return (CreditCardResponse) aVar.b;
            }
            CreditCardResponse creditCardResponse3 = (CreditCardResponse) aVar.b;
            aVar.a = i;
            creditCardResponse2 = creditCardResponse3;
        }
        creditCardResponse2.Wg(creditCardResponse.getCardNumber());
        creditCardResponse2.hf(creditCardResponse.getCardExpire());
        creditCardResponse2.Wi(creditCardResponse.getCardholderName());
        return creditCardResponse2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "CreditCardResponse", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "cardNumber", realmFieldType, false, false, false);
        bVar.b("", "cardExpire", realmFieldType, false, false, false);
        bVar.b("", "cardholderName", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, CreditCardResponse creditCardResponse, Map<Z, Long> map) {
        if ((creditCardResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(creditCardResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) creditCardResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(CreditCardResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CreditCardResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(creditCardResponse, Long.valueOf(jCreateRow));
        String cardNumber = creditCardResponse.getCardNumber();
        if (cardNumber != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, cardNumber, false);
        }
        String cardExpire = creditCardResponse.getCardExpire();
        if (cardExpire != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, cardExpire, false);
        }
        String cardholderName = creditCardResponse.getCardholderName();
        if (cardholderName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, cardholderName, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(CreditCardResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CreditCardResponse.class);
        while (it.hasNext()) {
            CreditCardResponse creditCardResponse = (CreditCardResponse) it.next();
            if (!map.containsKey(creditCardResponse)) {
                if ((creditCardResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(creditCardResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) creditCardResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(creditCardResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(creditCardResponse, Long.valueOf(jCreateRow));
                String cardNumber = creditCardResponse.getCardNumber();
                if (cardNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, cardNumber, false);
                }
                String cardExpire = creditCardResponse.getCardExpire();
                if (cardExpire != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, cardExpire, false);
                }
                String cardholderName = creditCardResponse.getCardholderName();
                if (cardholderName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, cardholderName, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, CreditCardResponse creditCardResponse, Map<Z, Long> map) {
        if ((creditCardResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(creditCardResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) creditCardResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(CreditCardResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CreditCardResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(creditCardResponse, Long.valueOf(jCreateRow));
        String cardNumber = creditCardResponse.getCardNumber();
        if (cardNumber != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, cardNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String cardExpire = creditCardResponse.getCardExpire();
        if (cardExpire != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, cardExpire, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String cardholderName = creditCardResponse.getCardholderName();
        if (cardholderName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, cardholderName, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(CreditCardResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CreditCardResponse.class);
        while (it.hasNext()) {
            CreditCardResponse creditCardResponse = (CreditCardResponse) it.next();
            if (!map.containsKey(creditCardResponse)) {
                if ((creditCardResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(creditCardResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) creditCardResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(creditCardResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(creditCardResponse, Long.valueOf(jCreateRow));
                String cardNumber = creditCardResponse.getCardNumber();
                if (cardNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, cardNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String cardExpire = creditCardResponse.getCardExpire();
                if (cardExpire != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, cardExpire, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String cardholderName = creditCardResponse.getCardholderName();
                if (cardholderName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, cardholderName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(CreditCardResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_creditcardresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_CreditCardResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_creditcardresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<CreditCardResponse> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse, io.realm.InterfaceC1592q0
    /* JADX INFO: renamed from: Wb */
    public String getCardNumber() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse, io.realm.InterfaceC1592q0
    public void Wg(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse, io.realm.InterfaceC1592q0
    public void Wi(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.g);
                return;
            } else {
                this.e.f().a(this.d.g, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse, io.realm.InterfaceC1592q0
    public void hf(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse, io.realm.InterfaceC1592q0
    /* JADX INFO: renamed from: kg */
    public String getCardExpire() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse, io.realm.InterfaceC1592q0
    /* JADX INFO: renamed from: mb */
    public String getCardholderName() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
