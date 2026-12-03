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
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy extends PriorityPassMasterByCategory implements io.realm.internal.o, InterfaceC1599r3 {
    private static final OsObjectSchemaInfo g = fn();
    private a e;
    private J<PriorityPassMasterByCategory> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PriorityPassMasterByCategory");
            this.e = a("facilityCategoryValue", "facilityCategoryValue", osObjectSchemaInfoB);
            this.f = a("title", "title", osObjectSchemaInfoB);
            this.g = a("caution", "caution", osObjectSchemaInfoB);
            this.h = a("buttonLabel", "buttonLabel", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy() {
        this.f.k();
    }

    public static PriorityPassMasterByCategory bn(M m, a aVar, PriorityPassMasterByCategory priorityPassMasterByCategory, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(priorityPassMasterByCategory);
        if (oVar != null) {
            return (PriorityPassMasterByCategory) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PriorityPassMasterByCategory.class), set);
        osObjectBuilder.n1(aVar.e, priorityPassMasterByCategory.getFacilityCategoryValue());
        osObjectBuilder.n1(aVar.f, priorityPassMasterByCategory.getTitle());
        osObjectBuilder.n1(aVar.g, priorityPassMasterByCategory.getCaution());
        osObjectBuilder.n1(aVar.h, priorityPassMasterByCategory.getButtonLabel());
        jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy jp_tokyodisneyresort_portalapp_domain_data_prioritypassmasterbycategoryrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(priorityPassMasterByCategory, jp_tokyodisneyresort_portalapp_domain_data_prioritypassmasterbycategoryrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_prioritypassmasterbycategoryrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassMasterByCategory cn(M m, a aVar, PriorityPassMasterByCategory priorityPassMasterByCategory, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((priorityPassMasterByCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassMasterByCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassMasterByCategory;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return priorityPassMasterByCategory;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(priorityPassMasterByCategory);
        return z2 != null ? (PriorityPassMasterByCategory) z2 : bn(m, aVar, priorityPassMasterByCategory, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PriorityPassMasterByCategory en(PriorityPassMasterByCategory priorityPassMasterByCategory, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PriorityPassMasterByCategory priorityPassMasterByCategory2;
        if (i > i2 || priorityPassMasterByCategory == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(priorityPassMasterByCategory);
        if (aVar == null) {
            priorityPassMasterByCategory2 = new PriorityPassMasterByCategory();
            map.put(priorityPassMasterByCategory, new io.realm.internal.o.a<>(i, priorityPassMasterByCategory2));
        } else {
            if (i >= aVar.a) {
                return (PriorityPassMasterByCategory) aVar.b;
            }
            PriorityPassMasterByCategory priorityPassMasterByCategory3 = (PriorityPassMasterByCategory) aVar.b;
            aVar.a = i;
            priorityPassMasterByCategory2 = priorityPassMasterByCategory3;
        }
        priorityPassMasterByCategory2.V0(priorityPassMasterByCategory.getFacilityCategoryValue());
        priorityPassMasterByCategory2.i(priorityPassMasterByCategory.getTitle());
        priorityPassMasterByCategory2.G(priorityPassMasterByCategory.getCaution());
        priorityPassMasterByCategory2.V2(priorityPassMasterByCategory.getButtonLabel());
        return priorityPassMasterByCategory2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PriorityPassMasterByCategory", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "facilityCategoryValue", realmFieldType, false, false, true);
        bVar.b("", "title", realmFieldType, false, false, false);
        bVar.b("", "caution", realmFieldType, false, false, false);
        bVar.b("", "buttonLabel", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, PriorityPassMasterByCategory priorityPassMasterByCategory, Map<Z, Long> map) {
        if ((priorityPassMasterByCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassMasterByCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassMasterByCategory;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassMasterByCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassMasterByCategory.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassMasterByCategory, Long.valueOf(jCreateRow));
        String facilityCategoryValue = priorityPassMasterByCategory.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
        }
        String title = priorityPassMasterByCategory.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, title, false);
        }
        String caution = priorityPassMasterByCategory.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
        }
        String buttonLabel = priorityPassMasterByCategory.getButtonLabel();
        if (buttonLabel != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, buttonLabel, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassMasterByCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassMasterByCategory.class);
        while (it.hasNext()) {
            PriorityPassMasterByCategory priorityPassMasterByCategory = (PriorityPassMasterByCategory) it.next();
            if (!map.containsKey(priorityPassMasterByCategory)) {
                if ((priorityPassMasterByCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassMasterByCategory)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassMasterByCategory;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassMasterByCategory, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassMasterByCategory, Long.valueOf(jCreateRow));
                String facilityCategoryValue = priorityPassMasterByCategory.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
                }
                String title = priorityPassMasterByCategory.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, title, false);
                }
                String caution = priorityPassMasterByCategory.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
                }
                String buttonLabel = priorityPassMasterByCategory.getButtonLabel();
                if (buttonLabel != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, buttonLabel, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PriorityPassMasterByCategory priorityPassMasterByCategory, Map<Z, Long> map) {
        if ((priorityPassMasterByCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassMasterByCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) priorityPassMasterByCategory;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PriorityPassMasterByCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassMasterByCategory.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(priorityPassMasterByCategory, Long.valueOf(jCreateRow));
        String facilityCategoryValue = priorityPassMasterByCategory.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String title = priorityPassMasterByCategory.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, title, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String caution = priorityPassMasterByCategory.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String buttonLabel = priorityPassMasterByCategory.getButtonLabel();
        if (buttonLabel != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, buttonLabel, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PriorityPassMasterByCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PriorityPassMasterByCategory.class);
        while (it.hasNext()) {
            PriorityPassMasterByCategory priorityPassMasterByCategory = (PriorityPassMasterByCategory) it.next();
            if (!map.containsKey(priorityPassMasterByCategory)) {
                if ((priorityPassMasterByCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(priorityPassMasterByCategory)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) priorityPassMasterByCategory;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(priorityPassMasterByCategory, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(priorityPassMasterByCategory, Long.valueOf(jCreateRow));
                String facilityCategoryValue = priorityPassMasterByCategory.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String title = priorityPassMasterByCategory.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String caution = priorityPassMasterByCategory.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String buttonLabel = priorityPassMasterByCategory.getButtonLabel();
                if (buttonLabel != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, buttonLabel, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PriorityPassMasterByCategory.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy jp_tokyodisneyresort_portalapp_domain_data_prioritypassmasterbycategoryrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PriorityPassMasterByCategoryRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_prioritypassmasterbycategoryrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory, io.realm.InterfaceC1599r3
    /* JADX INFO: renamed from: D2 */
    public String getButtonLabel() {
        this.f.e().i();
        return this.f.f().O(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory, io.realm.InterfaceC1599r3
    public void G(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory, io.realm.InterfaceC1599r3
    /* JADX INFO: renamed from: J */
    public String getCaution() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<PriorityPassMasterByCategory> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory, io.realm.InterfaceC1599r3
    /* JADX INFO: renamed from: U0 */
    public String getFacilityCategoryValue() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory, io.realm.InterfaceC1599r3
    public void V0(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCategoryValue' to null.");
            }
            this.f.f().a(this.e.e, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCategoryValue' to null.");
            }
            qVarF.b().O(this.e.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory, io.realm.InterfaceC1599r3
    public void V2(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.h);
                return;
            } else {
                this.f.f().a(this.e.h, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory, io.realm.InterfaceC1599r3
    public void i(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory, io.realm.InterfaceC1599r3
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
