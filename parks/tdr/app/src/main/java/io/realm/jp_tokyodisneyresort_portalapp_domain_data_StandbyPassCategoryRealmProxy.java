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
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy extends StandbyPassCategory implements io.realm.internal.o, InterfaceC1518g4 {
    private static final OsObjectSchemaInfo g = fn();
    private a e;
    private J<StandbyPassCategory> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("StandbyPassCategory");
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

    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy() {
        this.f.k();
    }

    public static StandbyPassCategory bn(M m, a aVar, StandbyPassCategory standbyPassCategory, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(standbyPassCategory);
        if (oVar != null) {
            return (StandbyPassCategory) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(StandbyPassCategory.class), set);
        osObjectBuilder.n1(aVar.e, standbyPassCategory.getFacilityCategoryValue());
        osObjectBuilder.n1(aVar.f, standbyPassCategory.getTitle());
        osObjectBuilder.n1(aVar.g, standbyPassCategory.getCaution());
        osObjectBuilder.n1(aVar.h, standbyPassCategory.getButtonLabel());
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypasscategoryrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(standbyPassCategory, jp_tokyodisneyresort_portalapp_domain_data_standbypasscategoryrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_standbypasscategoryrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassCategory cn(M m, a aVar, StandbyPassCategory standbyPassCategory, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((standbyPassCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassCategory;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return standbyPassCategory;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(standbyPassCategory);
        return z2 != null ? (StandbyPassCategory) z2 : bn(m, aVar, standbyPassCategory, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassCategory en(StandbyPassCategory standbyPassCategory, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        StandbyPassCategory standbyPassCategory2;
        if (i > i2 || standbyPassCategory == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(standbyPassCategory);
        if (aVar == null) {
            standbyPassCategory2 = new StandbyPassCategory();
            map.put(standbyPassCategory, new io.realm.internal.o.a<>(i, standbyPassCategory2));
        } else {
            if (i >= aVar.a) {
                return (StandbyPassCategory) aVar.b;
            }
            StandbyPassCategory standbyPassCategory3 = (StandbyPassCategory) aVar.b;
            aVar.a = i;
            standbyPassCategory2 = standbyPassCategory3;
        }
        standbyPassCategory2.V0(standbyPassCategory.getFacilityCategoryValue());
        standbyPassCategory2.i(standbyPassCategory.getTitle());
        standbyPassCategory2.G(standbyPassCategory.getCaution());
        standbyPassCategory2.V2(standbyPassCategory.getButtonLabel());
        return standbyPassCategory2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "StandbyPassCategory", false, 4, 0);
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
    public static long hn(M m, StandbyPassCategory standbyPassCategory, Map<Z, Long> map) {
        if ((standbyPassCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassCategory;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassCategory.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassCategory, Long.valueOf(jCreateRow));
        String facilityCategoryValue = standbyPassCategory.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
        }
        String title = standbyPassCategory.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, title, false);
        }
        String caution = standbyPassCategory.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
        }
        String buttonLabel = standbyPassCategory.getButtonLabel();
        if (buttonLabel != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, buttonLabel, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassCategory.class);
        while (it.hasNext()) {
            StandbyPassCategory standbyPassCategory = (StandbyPassCategory) it.next();
            if (!map.containsKey(standbyPassCategory)) {
                if ((standbyPassCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassCategory)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassCategory;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassCategory, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassCategory, Long.valueOf(jCreateRow));
                String facilityCategoryValue = standbyPassCategory.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
                }
                String title = standbyPassCategory.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, title, false);
                }
                String caution = standbyPassCategory.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
                }
                String buttonLabel = standbyPassCategory.getButtonLabel();
                if (buttonLabel != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, buttonLabel, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, StandbyPassCategory standbyPassCategory, Map<Z, Long> map) {
        if ((standbyPassCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassCategory;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassCategory.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassCategory, Long.valueOf(jCreateRow));
        String facilityCategoryValue = standbyPassCategory.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String title = standbyPassCategory.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, title, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String caution = standbyPassCategory.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String buttonLabel = standbyPassCategory.getButtonLabel();
        if (buttonLabel != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, buttonLabel, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassCategory.class);
        while (it.hasNext()) {
            StandbyPassCategory standbyPassCategory = (StandbyPassCategory) it.next();
            if (!map.containsKey(standbyPassCategory)) {
                if ((standbyPassCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassCategory)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassCategory;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassCategory, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassCategory, Long.valueOf(jCreateRow));
                String facilityCategoryValue = standbyPassCategory.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCategoryValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String title = standbyPassCategory.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String caution = standbyPassCategory.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String buttonLabel = standbyPassCategory.getButtonLabel();
                if (buttonLabel != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, buttonLabel, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(StandbyPassCategory.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypasscategoryrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassCategoryRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_standbypasscategoryrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory, io.realm.InterfaceC1518g4
    /* JADX INFO: renamed from: D2 */
    public String getButtonLabel() {
        this.f.e().i();
        return this.f.f().O(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory, io.realm.InterfaceC1518g4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory, io.realm.InterfaceC1518g4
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
        J<StandbyPassCategory> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory, io.realm.InterfaceC1518g4
    /* JADX INFO: renamed from: U0 */
    public String getFacilityCategoryValue() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory, io.realm.InterfaceC1518g4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory, io.realm.InterfaceC1518g4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory, io.realm.InterfaceC1518g4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory, io.realm.InterfaceC1518g4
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
