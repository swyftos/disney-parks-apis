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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy extends MeasureMasterByCategory implements io.realm.internal.o, G2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36199g = Nn();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f36200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private J<MeasureMasterByCategory> f36201f;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36202e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f36203f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f36204g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f36205h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("MeasureMasterByCategory");
            this.f36202e = a("measureCategoryValue", "measureCategoryValue", osObjectSchemaInfoB);
            this.f36203f = a("startTime", "startTime", osObjectSchemaInfoB);
            this.f36204g = a("endTime", "endTime", osObjectSchemaInfoB);
            this.f36205h = a("transmissionLimit", "transmissionLimit", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f36202e = aVar.f36202e;
            aVar2.f36203f = aVar.f36203f;
            aVar2.f36204g = aVar.f36204g;
            aVar2.f36205h = aVar.f36205h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy() {
        this.f36201f.k();
    }

    public static MeasureMasterByCategory Jn(M m10, a aVar, MeasureMasterByCategory measureMasterByCategory, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(measureMasterByCategory);
        if (oVar != null) {
            return (MeasureMasterByCategory) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(MeasureMasterByCategory.class), set);
        osObjectBuilder.n1(aVar.f36202e, measureMasterByCategory.getMeasureCategoryValue());
        osObjectBuilder.n1(aVar.f36203f, measureMasterByCategory.getStartTime());
        osObjectBuilder.n1(aVar.f36204g, measureMasterByCategory.getEndTime());
        osObjectBuilder.h1(aVar.f36205h, Integer.valueOf(measureMasterByCategory.getTransmissionLimit()));
        jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy jp_tokyodisneyresort_portalapp_domain_data_measuremasterbycategoryrealmproxyTn = Tn(m10, osObjectBuilder.o1());
        map.put(measureMasterByCategory, jp_tokyodisneyresort_portalapp_domain_data_measuremasterbycategoryrealmproxyTn);
        return jp_tokyodisneyresort_portalapp_domain_data_measuremasterbycategoryrealmproxyTn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MeasureMasterByCategory Kn(M m10, a aVar, MeasureMasterByCategory measureMasterByCategory, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((measureMasterByCategory instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(measureMasterByCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) measureMasterByCategory;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return measureMasterByCategory;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(measureMasterByCategory);
        return z11 != null ? (MeasureMasterByCategory) z11 : Jn(m10, aVar, measureMasterByCategory, z10, map, set);
    }

    public static a Ln(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MeasureMasterByCategory Mn(MeasureMasterByCategory measureMasterByCategory, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        MeasureMasterByCategory measureMasterByCategory2;
        if (i10 > i11 || measureMasterByCategory == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(measureMasterByCategory);
        if (aVar == null) {
            measureMasterByCategory2 = new MeasureMasterByCategory();
            map.put(measureMasterByCategory, new io.realm.internal.o.a<>(i10, measureMasterByCategory2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (MeasureMasterByCategory) aVar.f34853b;
            }
            MeasureMasterByCategory measureMasterByCategory3 = (MeasureMasterByCategory) aVar.f34853b;
            aVar.f34852a = i10;
            measureMasterByCategory2 = measureMasterByCategory3;
        }
        measureMasterByCategory2.Zm(measureMasterByCategory.getMeasureCategoryValue());
        measureMasterByCategory2.Sk(measureMasterByCategory.getStartTime());
        measureMasterByCategory2.mo1if(measureMasterByCategory.getEndTime());
        measureMasterByCategory2.Ia(measureMasterByCategory.getTransmissionLimit());
        return measureMasterByCategory2;
    }

    private static OsObjectSchemaInfo Nn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "MeasureMasterByCategory", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "measureCategoryValue", realmFieldType, false, false, true);
        bVar.b("", "startTime", realmFieldType, false, false, true);
        bVar.b("", "endTime", realmFieldType, false, false, true);
        bVar.b("", "transmissionLimit", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo On() {
        return f36199g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, MeasureMasterByCategory measureMasterByCategory, Map<Z, Long> map) {
        if ((measureMasterByCategory instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(measureMasterByCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) measureMasterByCategory;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(MeasureMasterByCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MeasureMasterByCategory.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(measureMasterByCategory, Long.valueOf(jCreateRow));
        String measureCategoryValue = measureMasterByCategory.getMeasureCategoryValue();
        if (measureCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.f36202e, jCreateRow, measureCategoryValue, false);
        }
        String startTime = measureMasterByCategory.getStartTime();
        if (startTime != null) {
            Table.nativeSetString(nativePtr, aVar.f36203f, jCreateRow, startTime, false);
        }
        String endTime = measureMasterByCategory.getEndTime();
        if (endTime != null) {
            Table.nativeSetString(nativePtr, aVar.f36204g, jCreateRow, endTime, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f36205h, jCreateRow, measureMasterByCategory.getTransmissionLimit(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(MeasureMasterByCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MeasureMasterByCategory.class);
        while (it.hasNext()) {
            MeasureMasterByCategory measureMasterByCategory = (MeasureMasterByCategory) it.next();
            if (!map.containsKey(measureMasterByCategory)) {
                if ((measureMasterByCategory instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(measureMasterByCategory)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) measureMasterByCategory;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(measureMasterByCategory, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(measureMasterByCategory, Long.valueOf(jCreateRow));
                String measureCategoryValue = measureMasterByCategory.getMeasureCategoryValue();
                if (measureCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f36202e, jCreateRow, measureCategoryValue, false);
                }
                String startTime = measureMasterByCategory.getStartTime();
                if (startTime != null) {
                    Table.nativeSetString(nativePtr, aVar.f36203f, jCreateRow, startTime, false);
                }
                String endTime = measureMasterByCategory.getEndTime();
                if (endTime != null) {
                    Table.nativeSetString(nativePtr, aVar.f36204g, jCreateRow, endTime, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f36205h, jCreateRow, measureMasterByCategory.getTransmissionLimit(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Rn(M m10, MeasureMasterByCategory measureMasterByCategory, Map<Z, Long> map) {
        if ((measureMasterByCategory instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(measureMasterByCategory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) measureMasterByCategory;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(MeasureMasterByCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MeasureMasterByCategory.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(measureMasterByCategory, Long.valueOf(jCreateRow));
        String measureCategoryValue = measureMasterByCategory.getMeasureCategoryValue();
        if (measureCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.f36202e, jCreateRow, measureCategoryValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36202e, jCreateRow, false);
        }
        String startTime = measureMasterByCategory.getStartTime();
        if (startTime != null) {
            Table.nativeSetString(nativePtr, aVar.f36203f, jCreateRow, startTime, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36203f, jCreateRow, false);
        }
        String endTime = measureMasterByCategory.getEndTime();
        if (endTime != null) {
            Table.nativeSetString(nativePtr, aVar.f36204g, jCreateRow, endTime, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36204g, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f36205h, jCreateRow, measureMasterByCategory.getTransmissionLimit(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Sn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(MeasureMasterByCategory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MeasureMasterByCategory.class);
        while (it.hasNext()) {
            MeasureMasterByCategory measureMasterByCategory = (MeasureMasterByCategory) it.next();
            if (!map.containsKey(measureMasterByCategory)) {
                if ((measureMasterByCategory instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(measureMasterByCategory)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) measureMasterByCategory;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(measureMasterByCategory, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(measureMasterByCategory, Long.valueOf(jCreateRow));
                String measureCategoryValue = measureMasterByCategory.getMeasureCategoryValue();
                if (measureCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f36202e, jCreateRow, measureCategoryValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36202e, jCreateRow, false);
                }
                String startTime = measureMasterByCategory.getStartTime();
                if (startTime != null) {
                    Table.nativeSetString(nativePtr, aVar.f36203f, jCreateRow, startTime, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36203f, jCreateRow, false);
                }
                String endTime = measureMasterByCategory.getEndTime();
                if (endTime != null) {
                    Table.nativeSetString(nativePtr, aVar.f36204g, jCreateRow, endTime, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36204g, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f36205h, jCreateRow, measureMasterByCategory.getTransmissionLimit(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy Tn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(MeasureMasterByCategory.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy jp_tokyodisneyresort_portalapp_domain_data_measuremasterbycategoryrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_MeasureMasterByCategoryRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_measuremasterbycategoryrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.G2
    /* JADX INFO: renamed from: Fl */
    public String getEndTime() {
        this.f36201f.e().i();
        return this.f36201f.f().O(this.f36200e.f36204g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.G2
    /* JADX INFO: renamed from: H7 */
    public String getMeasureCategoryValue() {
        this.f36201f.e().i();
        return this.f36201f.f().O(this.f36200e.f36202e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.G2
    public void Ia(int i10) {
        if (!this.f36201f.g()) {
            this.f36201f.e().i();
            this.f36201f.f().j(this.f36200e.f36205h, i10);
        } else if (this.f36201f.c()) {
            io.realm.internal.q qVarF = this.f36201f.f();
            qVarF.b().M(this.f36200e.f36205h, qVarF.S(), i10, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36201f;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.G2
    public void Sk(String str) {
        if (!this.f36201f.g()) {
            this.f36201f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startTime' to null.");
            }
            this.f36201f.f().a(this.f36200e.f36203f, str);
            return;
        }
        if (this.f36201f.c()) {
            io.realm.internal.q qVarF = this.f36201f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startTime' to null.");
            }
            qVarF.b().O(this.f36200e.f36203f, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.G2
    public void Zm(String str) {
        if (!this.f36201f.g()) {
            this.f36201f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'measureCategoryValue' to null.");
            }
            this.f36201f.f().a(this.f36200e.f36202e, str);
            return;
        }
        if (this.f36201f.c()) {
            io.realm.internal.q qVarF = this.f36201f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'measureCategoryValue' to null.");
            }
            qVarF.b().O(this.f36200e.f36202e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.G2
    /* JADX INFO: renamed from: i8 */
    public int getTransmissionLimit() {
        this.f36201f.e().i();
        return (int) this.f36201f.f().F(this.f36200e.f36205h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.G2
    /* JADX INFO: renamed from: if */
    public void mo1if(String str) {
        if (!this.f36201f.g()) {
            this.f36201f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endTime' to null.");
            }
            this.f36201f.f().a(this.f36200e.f36204g, str);
            return;
        }
        if (this.f36201f.c()) {
            io.realm.internal.q qVarF = this.f36201f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endTime' to null.");
            }
            qVarF.b().O(this.f36200e.f36204g, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory, io.realm.G2
    /* JADX INFO: renamed from: ig */
    public String getStartTime() {
        this.f36201f.e().i();
        return this.f36201f.f().O(this.f36200e.f36203f);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36201f != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36200e = (a) dVar.c();
        J<MeasureMasterByCategory> j10 = new J<>(this);
        this.f36201f = j10;
        j10.m(dVar.e());
        this.f36201f.n(dVar.f());
        this.f36201f.j(dVar.b());
        this.f36201f.l(dVar.d());
    }
}
