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
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy extends EntryRequestMasterV2 implements io.realm.internal.o, R1 {
    private static final OsObjectSchemaInfo g = fn();
    private a e;
    private J<EntryRequestMasterV2> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestMasterV2");
            this.e = a("title", "title", osObjectSchemaInfoB);
            this.f = a("caution", "caution", osObjectSchemaInfoB);
            this.g = a("buttonLabel", "buttonLabel", osObjectSchemaInfoB);
            this.h = a("characterGreetingDisplayFlg", "characterGreetingDisplayFlg", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy() {
        this.f.k();
    }

    public static EntryRequestMasterV2 bn(M m, a aVar, EntryRequestMasterV2 entryRequestMasterV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(entryRequestMasterV2);
        if (oVar != null) {
            return (EntryRequestMasterV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntryRequestMasterV2.class), set);
        osObjectBuilder.n1(aVar.e, entryRequestMasterV2.getTitle());
        osObjectBuilder.n1(aVar.f, entryRequestMasterV2.getCaution());
        osObjectBuilder.n1(aVar.g, entryRequestMasterV2.getButtonLabel());
        osObjectBuilder.b1(aVar.h, Boolean.valueOf(entryRequestMasterV2.getCharacterGreetingDisplayFlg()));
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestmasterv2realmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(entryRequestMasterV2, jp_tokyodisneyresort_portalapp_domain_data_entryrequestmasterv2realmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestmasterv2realmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestMasterV2 cn(M m, a aVar, EntryRequestMasterV2 entryRequestMasterV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entryRequestMasterV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestMasterV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestMasterV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entryRequestMasterV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entryRequestMasterV2);
        return z2 != null ? (EntryRequestMasterV2) z2 : bn(m, aVar, entryRequestMasterV2, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestMasterV2 en(EntryRequestMasterV2 entryRequestMasterV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestMasterV2 entryRequestMasterV3;
        if (i > i2 || entryRequestMasterV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestMasterV2);
        if (aVar == null) {
            entryRequestMasterV3 = new EntryRequestMasterV2();
            map.put(entryRequestMasterV2, new io.realm.internal.o.a<>(i, entryRequestMasterV3));
        } else {
            if (i >= aVar.a) {
                return (EntryRequestMasterV2) aVar.b;
            }
            EntryRequestMasterV2 entryRequestMasterV4 = (EntryRequestMasterV2) aVar.b;
            aVar.a = i;
            entryRequestMasterV3 = entryRequestMasterV4;
        }
        entryRequestMasterV3.i(entryRequestMasterV2.getTitle());
        entryRequestMasterV3.G(entryRequestMasterV2.getCaution());
        entryRequestMasterV3.V2(entryRequestMasterV2.getButtonLabel());
        entryRequestMasterV3.Fh(entryRequestMasterV2.getCharacterGreetingDisplayFlg());
        return entryRequestMasterV3;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestMasterV2", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "title", realmFieldType, false, false, false);
        bVar.b("", "caution", realmFieldType, false, false, false);
        bVar.b("", "buttonLabel", realmFieldType, false, false, false);
        bVar.b("", "characterGreetingDisplayFlg", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, EntryRequestMasterV2 entryRequestMasterV2, Map<Z, Long> map) {
        if ((entryRequestMasterV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestMasterV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestMasterV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestMasterV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestMasterV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestMasterV2, Long.valueOf(jCreateRow));
        String title = entryRequestMasterV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, title, false);
        }
        String caution = entryRequestMasterV2.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, caution, false);
        }
        String buttonLabel = entryRequestMasterV2.getButtonLabel();
        if (buttonLabel != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, buttonLabel, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, entryRequestMasterV2.getCharacterGreetingDisplayFlg(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestMasterV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestMasterV2.class);
        while (it.hasNext()) {
            EntryRequestMasterV2 entryRequestMasterV2 = (EntryRequestMasterV2) it.next();
            if (!map.containsKey(entryRequestMasterV2)) {
                if ((entryRequestMasterV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestMasterV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestMasterV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestMasterV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestMasterV2, Long.valueOf(jCreateRow));
                String title = entryRequestMasterV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, title, false);
                }
                String caution = entryRequestMasterV2.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, caution, false);
                }
                String buttonLabel = entryRequestMasterV2.getButtonLabel();
                if (buttonLabel != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, buttonLabel, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, entryRequestMasterV2.getCharacterGreetingDisplayFlg(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, EntryRequestMasterV2 entryRequestMasterV2, Map<Z, Long> map) {
        if ((entryRequestMasterV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestMasterV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestMasterV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestMasterV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestMasterV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestMasterV2, Long.valueOf(jCreateRow));
        String title = entryRequestMasterV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, title, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String caution = entryRequestMasterV2.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, caution, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String buttonLabel = entryRequestMasterV2.getButtonLabel();
        if (buttonLabel != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, buttonLabel, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, entryRequestMasterV2.getCharacterGreetingDisplayFlg(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestMasterV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestMasterV2.class);
        while (it.hasNext()) {
            EntryRequestMasterV2 entryRequestMasterV2 = (EntryRequestMasterV2) it.next();
            if (!map.containsKey(entryRequestMasterV2)) {
                if ((entryRequestMasterV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestMasterV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestMasterV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestMasterV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestMasterV2, Long.valueOf(jCreateRow));
                String title = entryRequestMasterV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String caution = entryRequestMasterV2.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, caution, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String buttonLabel = entryRequestMasterV2.getButtonLabel();
                if (buttonLabel != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, buttonLabel, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, entryRequestMasterV2.getCharacterGreetingDisplayFlg(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntryRequestMasterV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestmasterv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestmasterv2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.R1
    /* JADX INFO: renamed from: D2 */
    public String getButtonLabel() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.R1
    public void Fh(boolean z) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().x(this.e.h, z);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().I(this.e.h, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.R1
    public void G(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.R1
    /* JADX INFO: renamed from: J */
    public String getCaution() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<EntryRequestMasterV2> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.R1
    public void V2(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.R1
    public void i(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.R1
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.R1
    /* JADX INFO: renamed from: xa */
    public boolean getCharacterGreetingDisplayFlg() {
        this.f.e().i();
        return this.f.f().D(this.e.h);
    }
}
