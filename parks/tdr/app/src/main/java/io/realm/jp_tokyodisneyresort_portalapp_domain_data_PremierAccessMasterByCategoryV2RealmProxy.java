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
import jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy extends PremierAccessMasterByCategoryV2 implements io.realm.internal.o, InterfaceC1572m3 {
    private static final OsObjectSchemaInfo h = gn();
    private a f;
    private J<PremierAccessMasterByCategoryV2> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PremierAccessMasterByCategoryV2");
            this.e = a("facilityCategoryValue", "facilityCategoryValue", osObjectSchemaInfoB);
            this.f = a("title", "title", osObjectSchemaInfoB);
            this.g = a("caution", "caution", osObjectSchemaInfoB);
            this.h = a("buttonLabel", "buttonLabel", osObjectSchemaInfoB);
            this.i = a("checkBeforeRequest", "checkBeforeRequest", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy() {
        this.g.k();
    }

    public static PremierAccessMasterByCategoryV2 cn(M m, a aVar, PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(premierAccessMasterByCategoryV2);
        if (oVar != null) {
            return (PremierAccessMasterByCategoryV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PremierAccessMasterByCategoryV2.class), set);
        osObjectBuilder.n1(aVar.e, premierAccessMasterByCategoryV2.getFacilityCategoryValue());
        osObjectBuilder.n1(aVar.f, premierAccessMasterByCategoryV2.getTitle());
        osObjectBuilder.n1(aVar.g, premierAccessMasterByCategoryV2.getCaution());
        osObjectBuilder.n1(aVar.h, premierAccessMasterByCategoryV2.getButtonLabel());
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterbycategoryv2realmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(premierAccessMasterByCategoryV2, jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterbycategoryv2realmproxyMn);
        PremierAccessCheckBeforeRequest checkBeforeRequest = premierAccessMasterByCategoryV2.getCheckBeforeRequest();
        if (checkBeforeRequest == null) {
            jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterbycategoryv2realmproxyMn.Ql(null);
            return jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterbycategoryv2realmproxyMn;
        }
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest = (PremierAccessCheckBeforeRequest) map.get(checkBeforeRequest);
        if (premierAccessCheckBeforeRequest != null) {
            jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterbycategoryv2realmproxyMn.Ql(premierAccessCheckBeforeRequest);
            return jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterbycategoryv2realmproxyMn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterbycategoryv2realmproxyMn.Ql(jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.en(m, (jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.a) m.Y().h(PremierAccessCheckBeforeRequest.class), checkBeforeRequest, z, map, set));
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterbycategoryv2realmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessMasterByCategoryV2 dn(M m, a aVar, PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((premierAccessMasterByCategoryV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessMasterByCategoryV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessMasterByCategoryV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return premierAccessMasterByCategoryV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(premierAccessMasterByCategoryV2);
        return z2 != null ? (PremierAccessMasterByCategoryV2) z2 : cn(m, aVar, premierAccessMasterByCategoryV2, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessMasterByCategoryV2 fn(PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV3;
        if (i > i2 || premierAccessMasterByCategoryV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(premierAccessMasterByCategoryV2);
        if (aVar == null) {
            premierAccessMasterByCategoryV3 = new PremierAccessMasterByCategoryV2();
            map.put(premierAccessMasterByCategoryV2, new io.realm.internal.o.a<>(i, premierAccessMasterByCategoryV3));
        } else {
            if (i >= aVar.a) {
                return (PremierAccessMasterByCategoryV2) aVar.b;
            }
            PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV4 = (PremierAccessMasterByCategoryV2) aVar.b;
            aVar.a = i;
            premierAccessMasterByCategoryV3 = premierAccessMasterByCategoryV4;
        }
        premierAccessMasterByCategoryV3.V0(premierAccessMasterByCategoryV2.getFacilityCategoryValue());
        premierAccessMasterByCategoryV3.i(premierAccessMasterByCategoryV2.getTitle());
        premierAccessMasterByCategoryV3.G(premierAccessMasterByCategoryV2.getCaution());
        premierAccessMasterByCategoryV3.V2(premierAccessMasterByCategoryV2.getButtonLabel());
        premierAccessMasterByCategoryV3.Ql(jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.gn(premierAccessMasterByCategoryV2.getCheckBeforeRequest(), i + 1, i2, map));
        return premierAccessMasterByCategoryV3;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PremierAccessMasterByCategoryV2", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "facilityCategoryValue", realmFieldType, false, false, true);
        bVar.b("", "title", realmFieldType, false, false, false);
        bVar.b("", "caution", realmFieldType, false, false, false);
        bVar.b("", "buttonLabel", realmFieldType, false, false, false);
        bVar.a("", "checkBeforeRequest", RealmFieldType.OBJECT, "PremierAccessCheckBeforeRequest");
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2, Map<Z, Long> map) {
        if ((premierAccessMasterByCategoryV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessMasterByCategoryV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessMasterByCategoryV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessMasterByCategoryV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessMasterByCategoryV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessMasterByCategoryV2, Long.valueOf(jCreateRow));
        String facilityCategoryValue = premierAccessMasterByCategoryV2.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
        }
        String title = premierAccessMasterByCategoryV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, title, false);
        }
        String caution = premierAccessMasterByCategoryV2.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
        }
        String buttonLabel = premierAccessMasterByCategoryV2.getButtonLabel();
        if (buttonLabel != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, buttonLabel, false);
        }
        PremierAccessCheckBeforeRequest checkBeforeRequest = premierAccessMasterByCategoryV2.getCheckBeforeRequest();
        if (checkBeforeRequest != null) {
            Long lValueOf = map.get(checkBeforeRequest);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.jn(m, checkBeforeRequest, map));
            }
            Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf.longValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PremierAccessMasterByCategoryV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessMasterByCategoryV2.class);
        while (it.hasNext()) {
            PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2 = (PremierAccessMasterByCategoryV2) it.next();
            if (!map.containsKey(premierAccessMasterByCategoryV2)) {
                if ((premierAccessMasterByCategoryV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessMasterByCategoryV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessMasterByCategoryV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessMasterByCategoryV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessMasterByCategoryV2, Long.valueOf(jCreateRow));
                String facilityCategoryValue = premierAccessMasterByCategoryV2.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
                }
                String title = premierAccessMasterByCategoryV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, title, false);
                }
                String caution = premierAccessMasterByCategoryV2.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
                }
                String buttonLabel = premierAccessMasterByCategoryV2.getButtonLabel();
                if (buttonLabel != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, buttonLabel, false);
                }
                PremierAccessCheckBeforeRequest checkBeforeRequest = premierAccessMasterByCategoryV2.getCheckBeforeRequest();
                if (checkBeforeRequest != null) {
                    Long lValueOf = map.get(checkBeforeRequest);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.jn(m, checkBeforeRequest, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf.longValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2, Map<Z, Long> map) {
        if ((premierAccessMasterByCategoryV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessMasterByCategoryV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessMasterByCategoryV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessMasterByCategoryV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessMasterByCategoryV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessMasterByCategoryV2, Long.valueOf(jCreateRow));
        String facilityCategoryValue = premierAccessMasterByCategoryV2.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String title = premierAccessMasterByCategoryV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, title, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String caution = premierAccessMasterByCategoryV2.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String buttonLabel = premierAccessMasterByCategoryV2.getButtonLabel();
        if (buttonLabel != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, buttonLabel, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        PremierAccessCheckBeforeRequest checkBeforeRequest = premierAccessMasterByCategoryV2.getCheckBeforeRequest();
        if (checkBeforeRequest == null) {
            Table.nativeNullifyLink(nativePtr, aVar.i, jCreateRow);
            return jCreateRow;
        }
        Long lValueOf = map.get(checkBeforeRequest);
        if (lValueOf == null) {
            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.ln(m, checkBeforeRequest, map));
        }
        Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf.longValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PremierAccessMasterByCategoryV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessMasterByCategoryV2.class);
        while (it.hasNext()) {
            PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2 = (PremierAccessMasterByCategoryV2) it.next();
            if (!map.containsKey(premierAccessMasterByCategoryV2)) {
                if ((premierAccessMasterByCategoryV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessMasterByCategoryV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessMasterByCategoryV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessMasterByCategoryV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessMasterByCategoryV2, Long.valueOf(jCreateRow));
                String facilityCategoryValue = premierAccessMasterByCategoryV2.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String title = premierAccessMasterByCategoryV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String caution = premierAccessMasterByCategoryV2.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String buttonLabel = premierAccessMasterByCategoryV2.getButtonLabel();
                if (buttonLabel != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, buttonLabel, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                PremierAccessCheckBeforeRequest checkBeforeRequest = premierAccessMasterByCategoryV2.getCheckBeforeRequest();
                if (checkBeforeRequest != null) {
                    Long lValueOf = map.get(checkBeforeRequest);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_apis_form_PremierAccessCheckBeforeRequestRealmProxy.ln(m, checkBeforeRequest, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.i, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.i, jCreateRow);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PremierAccessMasterByCategoryV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterbycategoryv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessMasterByCategoryV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccessmasterbycategoryv2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2, io.realm.InterfaceC1572m3
    /* JADX INFO: renamed from: D2 */
    public String getButtonLabel() {
        this.g.e().i();
        return this.g.f().O(this.f.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2, io.realm.InterfaceC1572m3
    public void G(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2, io.realm.InterfaceC1572m3
    /* JADX INFO: renamed from: J */
    public String getCaution() {
        this.g.e().i();
        return this.g.f().O(this.f.g);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<PremierAccessMasterByCategoryV2> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2, io.realm.InterfaceC1572m3
    public void Ql(PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.g.e();
        if (!this.g.g()) {
            this.g.e().i();
            if (premierAccessCheckBeforeRequest == 0) {
                this.g.f().J(this.f.i);
                return;
            } else {
                this.g.b(premierAccessCheckBeforeRequest);
                this.g.f().i(this.f.i, ((io.realm.internal.o) premierAccessCheckBeforeRequest).wd().f().T());
                return;
            }
        }
        if (this.g.c()) {
            if (this.g.d().contains("checkBeforeRequest")) {
                abstractC1490c0 = premierAccessCheckBeforeRequest;
                return;
            }
            if (premierAccessCheckBeforeRequest != 0) {
                boolean zWm = AbstractC1490c0.Wm(premierAccessCheckBeforeRequest);
                abstractC1490c0 = premierAccessCheckBeforeRequest;
                if (!zWm) {
                    abstractC1490c0 = (PremierAccessCheckBeforeRequest) m.Z0(premierAccessCheckBeforeRequest, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.g.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.f.i);
            } else {
                this.g.b(abstractC1490c0);
                qVarF.b().L(this.f.i, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2, io.realm.InterfaceC1572m3
    /* JADX INFO: renamed from: U0 */
    public String getFacilityCategoryValue() {
        this.g.e().i();
        return this.g.f().O(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2, io.realm.InterfaceC1572m3
    public void V0(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCategoryValue' to null.");
            }
            this.g.f().a(this.f.e, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCategoryValue' to null.");
            }
            qVarF.b().O(this.f.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2, io.realm.InterfaceC1572m3
    public void V2(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2, io.realm.InterfaceC1572m3
    /* JADX INFO: renamed from: ch */
    public PremierAccessCheckBeforeRequest getCheckBeforeRequest() {
        this.g.e().i();
        if (this.g.f().N(this.f.i)) {
            return null;
        }
        return (PremierAccessCheckBeforeRequest) this.g.e().Q(PremierAccessCheckBeforeRequest.class, this.g.f().q(this.f.i), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2, io.realm.InterfaceC1572m3
    public void i(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2, io.realm.InterfaceC1572m3
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }
}
