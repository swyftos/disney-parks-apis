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
import jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy extends MeasureMasterByCategory implements io.realm.internal.o, C2 {
    private static final OsObjectSchemaInfo g = hn();
    private a e;
    private J<MeasureMasterByCategory> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("MeasureMasterByCategory");
            this.e = a("measureCategoryValue", "measureCategoryValue", osObjectSchemaInfoB);
            this.f = a("startTime", "startTime", osObjectSchemaInfoB);
            this.g = a("endTime", "endTime", osObjectSchemaInfoB);
            this.h = a("transmissionLimit", "transmissionLimit", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy() {
        this.f.k();
    }

    public static MeasureMasterByCategory dn(M m, a aVar, MeasureMasterByCategory measureMasterByCategory, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(measureMasterByCategory);
        if (oVar != null) {
            return (MeasureMasterByCategory) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(MeasureMasterByCategory.class), set);
        osObjectBuilder.n1(aVar.e, measureMasterByCategory.getMeasureCategoryValue());
        osObjectBuilder.n1(aVar.f, measureMasterByCategory.getStartTime());
        osObjectBuilder.n1(aVar.g, measureMasterByCategory.getEndTime());
        osObjectBuilder.h1(aVar.h, Integer.valueOf(measureMasterByCategory.getTransmissionLimit()));
        jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy jp_tokyodisneyresort_portalapp_domain_data_measuremasterbycategoryrealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(measureMasterByCategory, jp_tokyodisneyresort_portalapp_domain_data_measuremasterbycategoryrealmproxyNn);
        return jp_tokyodisneyresort_portalapp_domain_data_measuremasterbycategoryrealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MeasureMasterByCategory en(M m, a aVar, MeasureMasterByCategory measureMasterByCategory, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((measureMasterByCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(measureMasterByCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) measureMasterByCategory;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return measureMasterByCategory;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(measureMasterByCategory);
        return z2 != null ? (MeasureMasterByCategory) z2 : dn(m, aVar, measureMasterByCategory, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MeasureMasterByCategory gn(MeasureMasterByCategory measureMasterByCategory, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        MeasureMasterByCategory measureMasterByCategory2;
        if (i > i2 || measureMasterByCategory == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(measureMasterByCategory);
        if (aVar == null) {
            measureMasterByCategory2 = new MeasureMasterByCategory();
            map.put(measureMasterByCategory, new io.realm.internal.o.a<>(i, measureMasterByCategory2));
        } else {
            if (i >= aVar.a) {
                return (MeasureMasterByCategory) aVar.b;
            }
            MeasureMasterByCategory measureMasterByCategory3 = (MeasureMasterByCategory) aVar.b;
            aVar.a = i;
            measureMasterByCategory2 = measureMasterByCategory3;
        }
        measureMasterByCategory2.vm(measureMasterByCategory.getMeasureCategoryValue());
        measureMasterByCategory2.sk(measureMasterByCategory.getStartTime());
        measureMasterByCategory2.Se(measureMasterByCategory.getEndTime());
        measureMasterByCategory2.za(measureMasterByCategory.getTransmissionLimit());
        return measureMasterByCategory2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "MeasureMasterByCategory", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "measureCategoryValue", realmFieldType, false, false, true);
        bVar.b("", "startTime", realmFieldType, false, false, true);
        bVar.b("", "endTime", realmFieldType, false, false, true);
        bVar.b("", "transmissionLimit", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, MeasureMasterByCategory measureMasterByCategory, Map<Z, Long> map) {
        if ((measureMasterByCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(measureMasterByCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) measureMasterByCategory;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MeasureMasterByCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MeasureMasterByCategory.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(measureMasterByCategory, Long.valueOf(jCreateRow));
        String measureCategoryValue = measureMasterByCategory.getMeasureCategoryValue();
        if (measureCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, measureCategoryValue, false);
        }
        String startTime = measureMasterByCategory.getStartTime();
        if (startTime != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, startTime, false);
        }
        String endTime = measureMasterByCategory.getEndTime();
        if (endTime != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, endTime, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, measureMasterByCategory.getTransmissionLimit(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MeasureMasterByCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MeasureMasterByCategory.class);
        while (it.hasNext()) {
            MeasureMasterByCategory measureMasterByCategory = (MeasureMasterByCategory) it.next();
            if (!map.containsKey(measureMasterByCategory)) {
                if ((measureMasterByCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(measureMasterByCategory)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) measureMasterByCategory;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(measureMasterByCategory, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(measureMasterByCategory, Long.valueOf(jCreateRow));
                String measureCategoryValue = measureMasterByCategory.getMeasureCategoryValue();
                if (measureCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, measureCategoryValue, false);
                }
                String startTime = measureMasterByCategory.getStartTime();
                if (startTime != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, startTime, false);
                }
                String endTime = measureMasterByCategory.getEndTime();
                if (endTime != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, endTime, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, measureMasterByCategory.getTransmissionLimit(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, MeasureMasterByCategory measureMasterByCategory, Map<Z, Long> map) {
        if ((measureMasterByCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(measureMasterByCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) measureMasterByCategory;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MeasureMasterByCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MeasureMasterByCategory.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(measureMasterByCategory, Long.valueOf(jCreateRow));
        String measureCategoryValue = measureMasterByCategory.getMeasureCategoryValue();
        if (measureCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, measureCategoryValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String startTime = measureMasterByCategory.getStartTime();
        if (startTime != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, startTime, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String endTime = measureMasterByCategory.getEndTime();
        if (endTime != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, endTime, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, measureMasterByCategory.getTransmissionLimit(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MeasureMasterByCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MeasureMasterByCategory.class);
        while (it.hasNext()) {
            MeasureMasterByCategory measureMasterByCategory = (MeasureMasterByCategory) it.next();
            if (!map.containsKey(measureMasterByCategory)) {
                if ((measureMasterByCategory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(measureMasterByCategory)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) measureMasterByCategory;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(measureMasterByCategory, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(measureMasterByCategory, Long.valueOf(jCreateRow));
                String measureCategoryValue = measureMasterByCategory.getMeasureCategoryValue();
                if (measureCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, measureCategoryValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String startTime = measureMasterByCategory.getStartTime();
                if (startTime != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, startTime, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String endTime = measureMasterByCategory.getEndTime();
                if (endTime != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, endTime, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, measureMasterByCategory.getTransmissionLimit(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(MeasureMasterByCategory.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy jp_tokyodisneyresort_portalapp_domain_data_measuremasterbycategoryrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_measuremasterbycategoryrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.C2
    /* JADX INFO: renamed from: F7 */
    public String getMeasureCategoryValue() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<MeasureMasterByCategory> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.C2
    /* JADX INFO: renamed from: Rf */
    public String getStartTime() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.C2
    public void Se(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endTime' to null.");
            }
            this.f.f().a(this.e.g, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endTime' to null.");
            }
            qVarF.b().O(this.e.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.C2
    /* JADX INFO: renamed from: dl */
    public String getEndTime() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.C2
    /* JADX INFO: renamed from: e8 */
    public int getTransmissionLimit() {
        this.f.e().i();
        return (int) this.f.f().E(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.C2
    public void sk(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startTime' to null.");
            }
            this.f.f().a(this.e.f, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startTime' to null.");
            }
            qVarF.b().O(this.e.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.C2
    public void vm(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'measureCategoryValue' to null.");
            }
            this.f.f().a(this.e.e, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'measureCategoryValue' to null.");
            }
            qVarF.b().O(this.e.e, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.C2
    public void za(int i) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().j(this.e.h, i);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().M(this.e.h, qVarF.T(), i, true);
        }
    }
}
