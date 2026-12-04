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
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy extends PremierAccessOfferOption implements io.realm.internal.o, InterfaceC1584o3 {
    private static final OsObjectSchemaInfo f = gn();
    private a d;
    private J<PremierAccessOfferOption> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PremierAccessOfferOption");
            this.e = a("weight", "weight", osObjectSchemaInfoB);
            this.f = a("message", "message", osObjectSchemaInfoB);
            this.g = a("premierAccessOfferOptionTypeValue", "premierAccessOfferOptionTypeValue", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy() {
        this.e.k();
    }

    public static PremierAccessOfferOption cn(M m, a aVar, PremierAccessOfferOption premierAccessOfferOption, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(premierAccessOfferOption);
        if (oVar != null) {
            return (PremierAccessOfferOption) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PremierAccessOfferOption.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(premierAccessOfferOption.getWeight()));
        osObjectBuilder.n1(aVar.f, premierAccessOfferOption.getMessage());
        osObjectBuilder.n1(aVar.g, premierAccessOfferOption.getPremierAccessOfferOptionTypeValue());
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccessofferoptionrealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(premierAccessOfferOption, jp_tokyodisneyresort_portalapp_domain_data_premieraccessofferoptionrealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccessofferoptionrealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessOfferOption dn(M m, a aVar, PremierAccessOfferOption premierAccessOfferOption, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((premierAccessOfferOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessOfferOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessOfferOption;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return premierAccessOfferOption;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(premierAccessOfferOption);
        return z2 != null ? (PremierAccessOfferOption) z2 : cn(m, aVar, premierAccessOfferOption, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PremierAccessOfferOption fn(PremierAccessOfferOption premierAccessOfferOption, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PremierAccessOfferOption premierAccessOfferOption2;
        if (i > i2 || premierAccessOfferOption == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(premierAccessOfferOption);
        if (aVar == null) {
            premierAccessOfferOption2 = new PremierAccessOfferOption();
            map.put(premierAccessOfferOption, new io.realm.internal.o.a<>(i, premierAccessOfferOption2));
        } else {
            if (i >= aVar.a) {
                return (PremierAccessOfferOption) aVar.b;
            }
            PremierAccessOfferOption premierAccessOfferOption3 = (PremierAccessOfferOption) aVar.b;
            aVar.a = i;
            premierAccessOfferOption2 = premierAccessOfferOption3;
        }
        premierAccessOfferOption2.h(premierAccessOfferOption.getWeight());
        premierAccessOfferOption2.j2(premierAccessOfferOption.getMessage());
        premierAccessOfferOption2.ud(premierAccessOfferOption.getPremierAccessOfferOptionTypeValue());
        return premierAccessOfferOption2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PremierAccessOfferOption", false, 3, 0);
        bVar.b("", "weight", RealmFieldType.INTEGER, false, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "message", realmFieldType, false, false, true);
        bVar.b("", "premierAccessOfferOptionTypeValue", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PremierAccessOfferOption premierAccessOfferOption, Map<Z, Long> map) {
        if ((premierAccessOfferOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessOfferOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessOfferOption;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessOfferOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessOfferOption.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessOfferOption, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, premierAccessOfferOption.getWeight(), false);
        String message = premierAccessOfferOption.getMessage();
        if (message != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, message, false);
        }
        String premierAccessOfferOptionTypeValue = premierAccessOfferOption.getPremierAccessOfferOptionTypeValue();
        if (premierAccessOfferOptionTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, premierAccessOfferOptionTypeValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PremierAccessOfferOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessOfferOption.class);
        while (it.hasNext()) {
            PremierAccessOfferOption premierAccessOfferOption = (PremierAccessOfferOption) it.next();
            if (!map.containsKey(premierAccessOfferOption)) {
                if ((premierAccessOfferOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessOfferOption)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessOfferOption;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessOfferOption, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessOfferOption, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, premierAccessOfferOption.getWeight(), false);
                String message = premierAccessOfferOption.getMessage();
                if (message != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, message, false);
                }
                String premierAccessOfferOptionTypeValue = premierAccessOfferOption.getPremierAccessOfferOptionTypeValue();
                if (premierAccessOfferOptionTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, premierAccessOfferOptionTypeValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, PremierAccessOfferOption premierAccessOfferOption, Map<Z, Long> map) {
        if ((premierAccessOfferOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessOfferOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) premierAccessOfferOption;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PremierAccessOfferOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessOfferOption.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(premierAccessOfferOption, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, premierAccessOfferOption.getWeight(), false);
        String message = premierAccessOfferOption.getMessage();
        if (message != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, message, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String premierAccessOfferOptionTypeValue = premierAccessOfferOption.getPremierAccessOfferOptionTypeValue();
        if (premierAccessOfferOptionTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, premierAccessOfferOptionTypeValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PremierAccessOfferOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PremierAccessOfferOption.class);
        while (it.hasNext()) {
            PremierAccessOfferOption premierAccessOfferOption = (PremierAccessOfferOption) it.next();
            if (!map.containsKey(premierAccessOfferOption)) {
                if ((premierAccessOfferOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(premierAccessOfferOption)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) premierAccessOfferOption;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(premierAccessOfferOption, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(premierAccessOfferOption, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, premierAccessOfferOption.getWeight(), false);
                String message = premierAccessOfferOption.getMessage();
                if (message != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, message, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String premierAccessOfferOptionTypeValue = premierAccessOfferOption.getPremierAccessOfferOptionTypeValue();
                if (premierAccessOfferOptionTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, premierAccessOfferOptionTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PremierAccessOfferOption.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_premieraccessofferoptionrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PremierAccessOfferOptionRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_premieraccessofferoptionrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<PremierAccessOfferOption> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption, io.realm.InterfaceC1584o3
    /* JADX INFO: renamed from: X1 */
    public String getMessage() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption, io.realm.InterfaceC1584o3
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.e.e().i();
        return this.e.f().E(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption, io.realm.InterfaceC1584o3
    public void h(long j) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().j(this.d.e, j);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().M(this.d.e, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption, io.realm.InterfaceC1584o3
    public void j2(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'message' to null.");
            }
            this.e.f().a(this.d.f, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'message' to null.");
            }
            qVarF.b().O(this.d.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption, io.realm.InterfaceC1584o3
    public void ud(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'premierAccessOfferOptionTypeValue' to null.");
            }
            this.e.f().a(this.d.g, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'premierAccessOfferOptionTypeValue' to null.");
            }
            qVarF.b().O(this.d.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption, io.realm.InterfaceC1584o3
    /* JADX INFO: renamed from: uf */
    public String getPremierAccessOfferOptionTypeValue() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
