package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy extends PremierAccessCheckBeforeRequest implements io.realm.internal.o, InterfaceC1575n0 {
    private static final OsObjectSchemaInfo i = hn();
    private a f;
    private J<PremierAccessCheckBeforeRequest> g;
    private W<PremierAccessOfferOption> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PremierAccessCheckBeforeRequest");
            this.e = a("cautionTitle", "cautionTitle", osObjectSchemaInfoB);
            this.f = a("caution", "caution", osObjectSchemaInfoB);
            this.g = a("representationText", "representationText", osObjectSchemaInfoB);
            this.h = a("limitText", "limitText", osObjectSchemaInfoB);
            this.i = a("offerOptions", "offerOptions", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy() {
        this.g.k();
    }

    public static PremierAccessCheckBeforeRequest dn(M m, a aVar, PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(premierAccessCheckBeforeRequest);
        if (z3 != null) {
            return (PremierAccessCheckBeforeRequest) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PremierAccessCheckBeforeRequest.class), set);
        osObjectBuilder.n1(aVar.e, premierAccessCheckBeforeRequest.getCautionTitle());
        osObjectBuilder.n1(aVar.f, premierAccessCheckBeforeRequest.getCaution());
        osObjectBuilder.n1(aVar.g, premierAccessCheckBeforeRequest.getRepresentationText());
        osObjectBuilder.n1(aVar.h, premierAccessCheckBeforeRequest.getLimitText());
        jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_form_premieraccesscheckbeforerequestrealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(premierAccessCheckBeforeRequest, jp_tokyodisneyresort_portalapp_domain_apis_form_premieraccesscheckbeforerequestrealmproxyNn);
        W<PremierAccessOfferOption> offerOptions = premierAccessCheckBeforeRequest.getOfferOptions();
        if (offerOptions != null) {
            W<PremierAccessOfferOption> offerOptions2 = jp_tokyodisneyresort_portalapp_domain_apis_form_premieraccesscheckbeforerequestrealmproxyNn.getOfferOptions();
            offerOptions2.clear();
            int i2 = 0;
            while (i2 < offerOptions.size()) {
                PremierAccessOfferOption premierAccessOfferOption = offerOptions.get(i2);
                PremierAccessOfferOption premierAccessOfferOption2 = (PremierAccessOfferOption) map.get(premierAccessOfferOption);
                if (premierAccessOfferOption2 != null) {
                    offerOptions2.add(premierAccessOfferOption2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    offerOptions2.add(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.a) m.Y().h(PremierAccessOfferOption.class), premierAccessOfferOption, z2, map2, set2));
                }
                i2++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_form_premieraccesscheckbeforerequestrealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessCheckBeforeRequest en(M m, a aVar, PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((premierAccessCheckBeforeRequest instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessCheckBeforeRequest)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessCheckBeforeRequest;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return premierAccessCheckBeforeRequest;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(premierAccessCheckBeforeRequest);
        return z2 != null ? (PremierAccessCheckBeforeRequest) z2 : dn(m, aVar, premierAccessCheckBeforeRequest, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessCheckBeforeRequest gn(PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest2;
        if (i2 > i3 || premierAccessCheckBeforeRequest == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(premierAccessCheckBeforeRequest);
        if (aVar == null) {
            premierAccessCheckBeforeRequest2 = new PremierAccessCheckBeforeRequest();
            map.put(premierAccessCheckBeforeRequest, new io.realm.internal.o.a<>(i2, premierAccessCheckBeforeRequest2));
        } else {
            if (i2 >= aVar.a) {
                return (PremierAccessCheckBeforeRequest) aVar.b;
            }
            PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest3 = (PremierAccessCheckBeforeRequest) aVar.b;
            aVar.a = i2;
            premierAccessCheckBeforeRequest2 = premierAccessCheckBeforeRequest3;
        }
        premierAccessCheckBeforeRequest2.ca(premierAccessCheckBeforeRequest.getCautionTitle());
        premierAccessCheckBeforeRequest2.G(premierAccessCheckBeforeRequest.getCaution());
        premierAccessCheckBeforeRequest2.Ae(premierAccessCheckBeforeRequest.getRepresentationText());
        premierAccessCheckBeforeRequest2.Fj(premierAccessCheckBeforeRequest.getLimitText());
        if (i2 == i3) {
            premierAccessCheckBeforeRequest2.y6(null);
            return premierAccessCheckBeforeRequest2;
        }
        W<PremierAccessOfferOption> offerOptions = premierAccessCheckBeforeRequest.getOfferOptions();
        W<PremierAccessOfferOption> w = new W<>();
        premierAccessCheckBeforeRequest2.y6(w);
        int i4 = i2 + 1;
        int size = offerOptions.size();
        for (int i9 = 0; i9 < size; i9++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.fn(offerOptions.get(i9), i4, i3, map));
        }
        return premierAccessCheckBeforeRequest2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PremierAccessCheckBeforeRequest", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "cautionTitle", realmFieldType, false, false, false);
        bVar.b("", "caution", realmFieldType, false, false, false);
        bVar.b("", "representationText", realmFieldType, false, false, false);
        bVar.b("", "limitText", realmFieldType, false, false, false);
        bVar.a("", "offerOptions", RealmFieldType.LIST, "PremierAccessOfferOption");
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest, Map<Z, Long> map) {
        if ((premierAccessCheckBeforeRequest instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessCheckBeforeRequest)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessCheckBeforeRequest;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessCheckBeforeRequest.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessCheckBeforeRequest.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessCheckBeforeRequest, Long.valueOf(jCreateRow));
        String cautionTitle = premierAccessCheckBeforeRequest.getCautionTitle();
        if (cautionTitle != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, cautionTitle, false);
        }
        String caution = premierAccessCheckBeforeRequest.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, caution, false);
        }
        String representationText = premierAccessCheckBeforeRequest.getRepresentationText();
        if (representationText != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, representationText, false);
        }
        String limitText = premierAccessCheckBeforeRequest.getLimitText();
        if (limitText != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, limitText, false);
        }
        W<PremierAccessOfferOption> offerOptions = premierAccessCheckBeforeRequest.getOfferOptions();
        if (offerOptions != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.i);
            for (PremierAccessOfferOption premierAccessOfferOption : offerOptions) {
                Long lValueOf = map.get(premierAccessOfferOption);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.in(m, premierAccessOfferOption, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PremierAccessCheckBeforeRequest.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessCheckBeforeRequest.class);
        while (it.hasNext()) {
            PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest = (PremierAccessCheckBeforeRequest) it.next();
            if (!map.containsKey(premierAccessCheckBeforeRequest)) {
                if ((premierAccessCheckBeforeRequest instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessCheckBeforeRequest)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessCheckBeforeRequest;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessCheckBeforeRequest, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessCheckBeforeRequest, Long.valueOf(jCreateRow));
                String cautionTitle = premierAccessCheckBeforeRequest.getCautionTitle();
                if (cautionTitle != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, cautionTitle, false);
                }
                String caution = premierAccessCheckBeforeRequest.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, caution, false);
                }
                String representationText = premierAccessCheckBeforeRequest.getRepresentationText();
                if (representationText != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, representationText, false);
                }
                String limitText = premierAccessCheckBeforeRequest.getLimitText();
                if (limitText != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, limitText, false);
                }
                W<PremierAccessOfferOption> offerOptions = premierAccessCheckBeforeRequest.getOfferOptions();
                if (offerOptions != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.i);
                    for (PremierAccessOfferOption premierAccessOfferOption : offerOptions) {
                        Long lValueOf = map.get(premierAccessOfferOption);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.in(m, premierAccessOfferOption, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest, Map<Z, Long> map) {
        if ((premierAccessCheckBeforeRequest instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessCheckBeforeRequest)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessCheckBeforeRequest;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessCheckBeforeRequest.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessCheckBeforeRequest.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessCheckBeforeRequest, Long.valueOf(jCreateRow));
        String cautionTitle = premierAccessCheckBeforeRequest.getCautionTitle();
        if (cautionTitle != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, cautionTitle, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String caution = premierAccessCheckBeforeRequest.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, caution, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String representationText = premierAccessCheckBeforeRequest.getRepresentationText();
        if (representationText != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, representationText, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String limitText = premierAccessCheckBeforeRequest.getLimitText();
        if (limitText != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, limitText, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.i);
        W<PremierAccessOfferOption> offerOptions = premierAccessCheckBeforeRequest.getOfferOptions();
        if (offerOptions == null || offerOptions.size() != osList.Y()) {
            osList.K();
            if (offerOptions != null) {
                for (PremierAccessOfferOption premierAccessOfferOption : offerOptions) {
                    Long lValueOf = map.get(premierAccessOfferOption);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.kn(m, premierAccessOfferOption, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = offerOptions.size();
            for (int i2 = 0; i2 < size; i2++) {
                PremierAccessOfferOption premierAccessOfferOption2 = offerOptions.get(i2);
                Long lValueOf2 = map.get(premierAccessOfferOption2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.kn(m, premierAccessOfferOption2, map));
                }
                osList.V(i2, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PremierAccessCheckBeforeRequest.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessCheckBeforeRequest.class);
        while (it.hasNext()) {
            PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest = (PremierAccessCheckBeforeRequest) it.next();
            if (!map.containsKey(premierAccessCheckBeforeRequest)) {
                if ((premierAccessCheckBeforeRequest instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessCheckBeforeRequest)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessCheckBeforeRequest;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessCheckBeforeRequest, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessCheckBeforeRequest, Long.valueOf(jCreateRow));
                String cautionTitle = premierAccessCheckBeforeRequest.getCautionTitle();
                if (cautionTitle != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, cautionTitle, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String caution = premierAccessCheckBeforeRequest.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, caution, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String representationText = premierAccessCheckBeforeRequest.getRepresentationText();
                if (representationText != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, representationText, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String limitText = premierAccessCheckBeforeRequest.getLimitText();
                if (limitText != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, limitText, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.i);
                W<PremierAccessOfferOption> offerOptions = premierAccessCheckBeforeRequest.getOfferOptions();
                if (offerOptions == null || offerOptions.size() != osList.Y()) {
                    osList.K();
                    if (offerOptions != null) {
                        for (PremierAccessOfferOption premierAccessOfferOption : offerOptions) {
                            Long lValueOf = map.get(premierAccessOfferOption);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.kn(m, premierAccessOfferOption, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = offerOptions.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        PremierAccessOfferOption premierAccessOfferOption2 = offerOptions.get(i2);
                        Long lValueOf2 = map.get(premierAccessOfferOption2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy.kn(m, premierAccessOfferOption2, map));
                        }
                        osList.V(i2, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PremierAccessCheckBeforeRequest.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_form_premieraccesscheckbeforerequestrealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_form_premieraccesscheckbeforerequestrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest, io.realm.InterfaceC1575n0
    public void Ae(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.g);
                return;
            } else {
                this.g.f().a(this.f.g, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest, io.realm.InterfaceC1575n0
    public void Fj(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.h);
                return;
            } else {
                this.g.f().a(this.f.h, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest, io.realm.InterfaceC1575n0
    public void G(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.f);
                return;
            } else {
                this.g.f().a(this.f.f, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest, io.realm.InterfaceC1575n0
    /* JADX INFO: renamed from: J */
    public String getCaution() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<PremierAccessCheckBeforeRequest> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest, io.realm.InterfaceC1575n0
    /* JADX INFO: renamed from: Kj */
    public String getRepresentationText() {
        this.g.e().i();
        return this.g.f().O(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest, io.realm.InterfaceC1575n0
    /* JADX INFO: renamed from: Y5 */
    public W<PremierAccessOfferOption> getOfferOptions() {
        this.g.e().i();
        W<PremierAccessOfferOption> w = this.h;
        if (w != null) {
            return w;
        }
        W<PremierAccessOfferOption> w2 = new W<>(PremierAccessOfferOption.class, this.g.f().G(this.f.i), this.g.e());
        this.h = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest, io.realm.InterfaceC1575n0
    public void ca(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.e);
                return;
            } else {
                this.g.f().a(this.f.e, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest, io.realm.InterfaceC1575n0
    /* JADX INFO: renamed from: fe */
    public String getLimitText() {
        this.g.e().i();
        return this.g.f().O(this.f.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest, io.realm.InterfaceC1575n0
    /* JADX INFO: renamed from: vj */
    public String getCautionTitle() {
        this.g.e().i();
        return this.g.f().O(this.f.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest, io.realm.InterfaceC1575n0
    public void y6(W<PremierAccessOfferOption> w) {
        int i2 = 0;
        if (this.g.g()) {
            if (!this.g.c() || this.g.d().contains("offerOptions")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.g.e();
                W<PremierAccessOfferOption> w2 = new W<>();
                for (PremierAccessOfferOption premierAccessOfferOption : w) {
                    if (premierAccessOfferOption == null || AbstractC1490c0.Wm(premierAccessOfferOption)) {
                        w2.add(premierAccessOfferOption);
                    } else {
                        w2.add((PremierAccessOfferOption) m.Z0(premierAccessOfferOption, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.g.e().i();
        OsList osListG = this.g.f().G(this.f.i);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i2 < size) {
                Z z = (PremierAccessOfferOption) w.get(i2);
                this.g.b(z);
                osListG.V(i2, ((io.realm.internal.o) z).wd().f().T());
                i2++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i2 < size2) {
            Z z2 = (PremierAccessOfferOption) w.get(i2);
            this.g.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i2++;
        }
    }
}
