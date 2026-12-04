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
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy extends EntryRequestOfferOption implements io.realm.internal.o, V1 {
    private static final OsObjectSchemaInfo e = gn();
    private a c;
    private J<EntryRequestOfferOption> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestOfferOption");
            this.e = a("message", "message", osObjectSchemaInfoB);
            this.f = a("typeEnumValue", "typeEnumValue", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy() {
        this.d.k();
    }

    public static EntryRequestOfferOption cn(M m, a aVar, EntryRequestOfferOption entryRequestOfferOption, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(entryRequestOfferOption);
        if (oVar != null) {
            return (EntryRequestOfferOption) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntryRequestOfferOption.class), set);
        osObjectBuilder.n1(aVar.e, entryRequestOfferOption.getMessage());
        osObjectBuilder.n1(aVar.f, entryRequestOfferOption.getTypeEnumValue());
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferoptionrealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(entryRequestOfferOption, jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferoptionrealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferoptionrealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferOption dn(M m, a aVar, EntryRequestOfferOption entryRequestOfferOption, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entryRequestOfferOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferOption;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entryRequestOfferOption;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entryRequestOfferOption);
        return z2 != null ? (EntryRequestOfferOption) z2 : cn(m, aVar, entryRequestOfferOption, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferOption fn(EntryRequestOfferOption entryRequestOfferOption, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestOfferOption entryRequestOfferOption2;
        if (i > i2 || entryRequestOfferOption == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestOfferOption);
        if (aVar == null) {
            entryRequestOfferOption2 = new EntryRequestOfferOption();
            map.put(entryRequestOfferOption, new io.realm.internal.o.a<>(i, entryRequestOfferOption2));
        } else {
            if (i >= aVar.a) {
                return (EntryRequestOfferOption) aVar.b;
            }
            EntryRequestOfferOption entryRequestOfferOption3 = (EntryRequestOfferOption) aVar.b;
            aVar.a = i;
            entryRequestOfferOption2 = entryRequestOfferOption3;
        }
        entryRequestOfferOption2.j2(entryRequestOfferOption.getMessage());
        entryRequestOfferOption2.Mb(entryRequestOfferOption.getTypeEnumValue());
        return entryRequestOfferOption2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestOfferOption", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "message", realmFieldType, false, false, false);
        bVar.b("", "typeEnumValue", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, EntryRequestOfferOption entryRequestOfferOption, Map<Z, Long> map) {
        if ((entryRequestOfferOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferOption;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestOfferOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferOption.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferOption, Long.valueOf(jCreateRow));
        String message = entryRequestOfferOption.getMessage();
        if (message != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, message, false);
        }
        String typeEnumValue = entryRequestOfferOption.getTypeEnumValue();
        if (typeEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, typeEnumValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestOfferOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferOption.class);
        while (it.hasNext()) {
            EntryRequestOfferOption entryRequestOfferOption = (EntryRequestOfferOption) it.next();
            if (!map.containsKey(entryRequestOfferOption)) {
                if ((entryRequestOfferOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferOption)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferOption;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestOfferOption, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferOption, Long.valueOf(jCreateRow));
                String message = entryRequestOfferOption.getMessage();
                if (message != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, message, false);
                }
                String typeEnumValue = entryRequestOfferOption.getTypeEnumValue();
                if (typeEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, typeEnumValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, EntryRequestOfferOption entryRequestOfferOption, Map<Z, Long> map) {
        if ((entryRequestOfferOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferOption;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestOfferOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferOption.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferOption, Long.valueOf(jCreateRow));
        String message = entryRequestOfferOption.getMessage();
        if (message != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, message, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String typeEnumValue = entryRequestOfferOption.getTypeEnumValue();
        if (typeEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, typeEnumValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestOfferOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferOption.class);
        while (it.hasNext()) {
            EntryRequestOfferOption entryRequestOfferOption = (EntryRequestOfferOption) it.next();
            if (!map.containsKey(entryRequestOfferOption)) {
                if ((entryRequestOfferOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferOption)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferOption;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestOfferOption, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferOption, Long.valueOf(jCreateRow));
                String message = entryRequestOfferOption.getMessage();
                if (message != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, message, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String typeEnumValue = entryRequestOfferOption.getTypeEnumValue();
                if (typeEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, typeEnumValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntryRequestOfferOption.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferoptionrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferOptionRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferoptionrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<EntryRequestOfferOption> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption, io.realm.V1
    public void Mb(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                this.d.f().n(this.c.f);
                return;
            } else {
                this.d.f().a(this.c.f, str);
                return;
            }
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                qVarF.b().N(this.c.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.c.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption, io.realm.V1
    /* JADX INFO: renamed from: Ti */
    public String getTypeEnumValue() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption, io.realm.V1
    /* JADX INFO: renamed from: X1 */
    public String getMessage() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption, io.realm.V1
    public void j2(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                this.d.f().n(this.c.e);
                return;
            } else {
                this.d.f().a(this.c.e, str);
                return;
            }
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                qVarF.b().N(this.c.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.c.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
