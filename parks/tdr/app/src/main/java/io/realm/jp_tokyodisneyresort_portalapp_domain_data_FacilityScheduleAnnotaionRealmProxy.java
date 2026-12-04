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
import jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy extends FacilityScheduleAnnotaion implements io.realm.internal.o, InterfaceC1492c2 {
    private static final OsObjectSchemaInfo e = en();
    private a c;
    private J<FacilityScheduleAnnotaion> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FacilityScheduleAnnotaion");
            this.e = a("annotation", "annotation", osObjectSchemaInfoB);
            this.f = a("weight", "weight", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy() {
        this.d.k();
    }

    public static FacilityScheduleAnnotaion an(M m, a aVar, FacilityScheduleAnnotaion facilityScheduleAnnotaion, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(facilityScheduleAnnotaion);
        if (oVar != null) {
            return (FacilityScheduleAnnotaion) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FacilityScheduleAnnotaion.class), set);
        osObjectBuilder.n1(aVar.e, facilityScheduleAnnotaion.getAnnotation());
        osObjectBuilder.i1(aVar.f, Long.valueOf(facilityScheduleAnnotaion.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_facilityscheduleannotaionrealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(facilityScheduleAnnotaion, jp_tokyodisneyresort_portalapp_domain_data_facilityscheduleannotaionrealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_data_facilityscheduleannotaionrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityScheduleAnnotaion bn(M m, a aVar, FacilityScheduleAnnotaion facilityScheduleAnnotaion, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((facilityScheduleAnnotaion instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityScheduleAnnotaion)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleAnnotaion;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return facilityScheduleAnnotaion;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(facilityScheduleAnnotaion);
        return z2 != null ? (FacilityScheduleAnnotaion) z2 : an(m, aVar, facilityScheduleAnnotaion, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityScheduleAnnotaion dn(FacilityScheduleAnnotaion facilityScheduleAnnotaion, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FacilityScheduleAnnotaion facilityScheduleAnnotaion2;
        if (i > i2 || facilityScheduleAnnotaion == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(facilityScheduleAnnotaion);
        if (aVar == null) {
            facilityScheduleAnnotaion2 = new FacilityScheduleAnnotaion();
            map.put(facilityScheduleAnnotaion, new io.realm.internal.o.a<>(i, facilityScheduleAnnotaion2));
        } else {
            if (i >= aVar.a) {
                return (FacilityScheduleAnnotaion) aVar.b;
            }
            FacilityScheduleAnnotaion facilityScheduleAnnotaion3 = (FacilityScheduleAnnotaion) aVar.b;
            aVar.a = i;
            facilityScheduleAnnotaion2 = facilityScheduleAnnotaion3;
        }
        facilityScheduleAnnotaion2.U5(facilityScheduleAnnotaion.getAnnotation());
        facilityScheduleAnnotaion2.h(facilityScheduleAnnotaion.getWeight());
        return facilityScheduleAnnotaion2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FacilityScheduleAnnotaion", false, 2, 0);
        bVar.b("", "annotation", RealmFieldType.STRING, false, false, true);
        bVar.b("", "weight", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, FacilityScheduleAnnotaion facilityScheduleAnnotaion, Map<Z, Long> map) {
        if ((facilityScheduleAnnotaion instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityScheduleAnnotaion)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleAnnotaion;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilityScheduleAnnotaion.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityScheduleAnnotaion.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityScheduleAnnotaion, Long.valueOf(jCreateRow));
        String annotation = facilityScheduleAnnotaion.getAnnotation();
        if (annotation != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, annotation, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, facilityScheduleAnnotaion.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilityScheduleAnnotaion.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityScheduleAnnotaion.class);
        while (it.hasNext()) {
            FacilityScheduleAnnotaion facilityScheduleAnnotaion = (FacilityScheduleAnnotaion) it.next();
            if (!map.containsKey(facilityScheduleAnnotaion)) {
                if ((facilityScheduleAnnotaion instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityScheduleAnnotaion)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleAnnotaion;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilityScheduleAnnotaion, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityScheduleAnnotaion, Long.valueOf(jCreateRow));
                String annotation = facilityScheduleAnnotaion.getAnnotation();
                if (annotation != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, annotation, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, facilityScheduleAnnotaion.getWeight(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, FacilityScheduleAnnotaion facilityScheduleAnnotaion, Map<Z, Long> map) {
        if ((facilityScheduleAnnotaion instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityScheduleAnnotaion)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleAnnotaion;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilityScheduleAnnotaion.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityScheduleAnnotaion.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityScheduleAnnotaion, Long.valueOf(jCreateRow));
        String annotation = facilityScheduleAnnotaion.getAnnotation();
        if (annotation != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, annotation, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, facilityScheduleAnnotaion.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilityScheduleAnnotaion.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilityScheduleAnnotaion.class);
        while (it.hasNext()) {
            FacilityScheduleAnnotaion facilityScheduleAnnotaion = (FacilityScheduleAnnotaion) it.next();
            if (!map.containsKey(facilityScheduleAnnotaion)) {
                if ((facilityScheduleAnnotaion instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilityScheduleAnnotaion)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleAnnotaion;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilityScheduleAnnotaion, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityScheduleAnnotaion, Long.valueOf(jCreateRow));
                String annotation = facilityScheduleAnnotaion.getAnnotation();
                if (annotation != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, annotation, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, facilityScheduleAnnotaion.getWeight(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FacilityScheduleAnnotaion.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_facilityscheduleannotaionrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_facilityscheduleannotaionrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<FacilityScheduleAnnotaion> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion, io.realm.InterfaceC1492c2
    /* JADX INFO: renamed from: M4 */
    public String getAnnotation() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion, io.realm.InterfaceC1492c2
    public void U5(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'annotation' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'annotation' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion, io.realm.InterfaceC1492c2
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.d.e().i();
        return this.d.f().E(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion, io.realm.InterfaceC1492c2
    public void h(long j) {
        if (!this.d.g()) {
            this.d.e().i();
            this.d.f().j(this.c.f, j);
        } else if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            qVarF.b().M(this.c.f, qVarF.T(), j, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
