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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy extends FacilityScheduleAnnotaion implements io.realm.internal.o, InterfaceC3473d2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35803e = Kn();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f35804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private J<FacilityScheduleAnnotaion> f35805d;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35806e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35807f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FacilityScheduleAnnotaion");
            this.f35806e = a("annotation", "annotation", osObjectSchemaInfoB);
            this.f35807f = a("weight", "weight", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35806e = aVar.f35806e;
            aVar2.f35807f = aVar.f35807f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy() {
        this.f35805d.k();
    }

    public static FacilityScheduleAnnotaion Gn(M m10, a aVar, FacilityScheduleAnnotaion facilityScheduleAnnotaion, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(facilityScheduleAnnotaion);
        if (oVar != null) {
            return (FacilityScheduleAnnotaion) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(FacilityScheduleAnnotaion.class), set);
        osObjectBuilder.n1(aVar.f35806e, facilityScheduleAnnotaion.getAnnotation());
        osObjectBuilder.i1(aVar.f35807f, Long.valueOf(facilityScheduleAnnotaion.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_facilityscheduleannotaionrealmproxyQn = Qn(m10, osObjectBuilder.o1());
        map.put(facilityScheduleAnnotaion, jp_tokyodisneyresort_portalapp_domain_data_facilityscheduleannotaionrealmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_data_facilityscheduleannotaionrealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityScheduleAnnotaion Hn(M m10, a aVar, FacilityScheduleAnnotaion facilityScheduleAnnotaion, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((facilityScheduleAnnotaion instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(facilityScheduleAnnotaion)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleAnnotaion;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return facilityScheduleAnnotaion;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(facilityScheduleAnnotaion);
        return z11 != null ? (FacilityScheduleAnnotaion) z11 : Gn(m10, aVar, facilityScheduleAnnotaion, z10, map, set);
    }

    public static a In(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilityScheduleAnnotaion Jn(FacilityScheduleAnnotaion facilityScheduleAnnotaion, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        FacilityScheduleAnnotaion facilityScheduleAnnotaion2;
        if (i10 > i11 || facilityScheduleAnnotaion == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(facilityScheduleAnnotaion);
        if (aVar == null) {
            facilityScheduleAnnotaion2 = new FacilityScheduleAnnotaion();
            map.put(facilityScheduleAnnotaion, new io.realm.internal.o.a<>(i10, facilityScheduleAnnotaion2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (FacilityScheduleAnnotaion) aVar.f34853b;
            }
            FacilityScheduleAnnotaion facilityScheduleAnnotaion3 = (FacilityScheduleAnnotaion) aVar.f34853b;
            aVar.f34852a = i10;
            facilityScheduleAnnotaion2 = facilityScheduleAnnotaion3;
        }
        facilityScheduleAnnotaion2.U5(facilityScheduleAnnotaion.getAnnotation());
        facilityScheduleAnnotaion2.j(facilityScheduleAnnotaion.getWeight());
        return facilityScheduleAnnotaion2;
    }

    private static OsObjectSchemaInfo Kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FacilityScheduleAnnotaion", false, 2, 0);
        bVar.b("", "annotation", RealmFieldType.STRING, false, false, true);
        bVar.b("", "weight", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Ln() {
        return f35803e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Mn(M m10, FacilityScheduleAnnotaion facilityScheduleAnnotaion, Map<Z, Long> map) {
        if ((facilityScheduleAnnotaion instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(facilityScheduleAnnotaion)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleAnnotaion;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(FacilityScheduleAnnotaion.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FacilityScheduleAnnotaion.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityScheduleAnnotaion, Long.valueOf(jCreateRow));
        String annotation = facilityScheduleAnnotaion.getAnnotation();
        if (annotation != null) {
            Table.nativeSetString(nativePtr, aVar.f35806e, jCreateRow, annotation, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f35807f, jCreateRow, facilityScheduleAnnotaion.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Nn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(FacilityScheduleAnnotaion.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FacilityScheduleAnnotaion.class);
        while (it.hasNext()) {
            FacilityScheduleAnnotaion facilityScheduleAnnotaion = (FacilityScheduleAnnotaion) it.next();
            if (!map.containsKey(facilityScheduleAnnotaion)) {
                if ((facilityScheduleAnnotaion instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(facilityScheduleAnnotaion)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleAnnotaion;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(facilityScheduleAnnotaion, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityScheduleAnnotaion, Long.valueOf(jCreateRow));
                String annotation = facilityScheduleAnnotaion.getAnnotation();
                if (annotation != null) {
                    Table.nativeSetString(nativePtr, aVar.f35806e, jCreateRow, annotation, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f35807f, jCreateRow, facilityScheduleAnnotaion.getWeight(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, FacilityScheduleAnnotaion facilityScheduleAnnotaion, Map<Z, Long> map) {
        if ((facilityScheduleAnnotaion instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(facilityScheduleAnnotaion)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleAnnotaion;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(FacilityScheduleAnnotaion.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FacilityScheduleAnnotaion.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilityScheduleAnnotaion, Long.valueOf(jCreateRow));
        String annotation = facilityScheduleAnnotaion.getAnnotation();
        if (annotation != null) {
            Table.nativeSetString(nativePtr, aVar.f35806e, jCreateRow, annotation, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35806e, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f35807f, jCreateRow, facilityScheduleAnnotaion.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(FacilityScheduleAnnotaion.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FacilityScheduleAnnotaion.class);
        while (it.hasNext()) {
            FacilityScheduleAnnotaion facilityScheduleAnnotaion = (FacilityScheduleAnnotaion) it.next();
            if (!map.containsKey(facilityScheduleAnnotaion)) {
                if ((facilityScheduleAnnotaion instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(facilityScheduleAnnotaion)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilityScheduleAnnotaion;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(facilityScheduleAnnotaion, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilityScheduleAnnotaion, Long.valueOf(jCreateRow));
                String annotation = facilityScheduleAnnotaion.getAnnotation();
                if (annotation != null) {
                    Table.nativeSetString(nativePtr, aVar.f35806e, jCreateRow, annotation, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35806e, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f35807f, jCreateRow, facilityScheduleAnnotaion.getWeight(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy Qn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(FacilityScheduleAnnotaion.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_facilityscheduleannotaionrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FacilityScheduleAnnotaionRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_facilityscheduleannotaionrealmproxy;
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35805d;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion, io.realm.InterfaceC3473d2
    /* JADX INFO: renamed from: M4 */
    public String getAnnotation() {
        this.f35805d.e().i();
        return this.f35805d.f().O(this.f35804c.f35806e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion, io.realm.InterfaceC3473d2
    public void U5(String str) {
        if (!this.f35805d.g()) {
            this.f35805d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'annotation' to null.");
            }
            this.f35805d.f().a(this.f35804c.f35806e, str);
            return;
        }
        if (this.f35805d.c()) {
            io.realm.internal.q qVarF = this.f35805d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'annotation' to null.");
            }
            qVarF.b().O(this.f35804c.f35806e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion, io.realm.InterfaceC3473d2
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.f35805d.e().i();
        return this.f35805d.f().F(this.f35804c.f35807f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion, io.realm.InterfaceC3473d2
    public void j(long j10) {
        if (!this.f35805d.g()) {
            this.f35805d.e().i();
            this.f35805d.f().j(this.f35804c.f35807f, j10);
        } else if (this.f35805d.c()) {
            io.realm.internal.q qVarF = this.f35805d.f();
            qVarF.b().M(this.f35804c.f35807f, qVarF.S(), j10, true);
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35805d != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35804c = (a) dVar.c();
        J<FacilityScheduleAnnotaion> j10 = new J<>(this);
        this.f35805d = j10;
        j10.m(dVar.e());
        this.f35805d.n(dVar.f());
        this.f35805d.j(dVar.b());
        this.f35805d.l(dVar.d());
    }
}
