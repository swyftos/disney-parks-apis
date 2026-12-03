package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy extends CameramanConditionV2 implements io.realm.internal.o, C1 {
    private static final OsObjectSchemaInfo i = in();
    private a f;
    private J<CameramanConditionV2> g;
    private W<CameramanOperatingV2> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("CameramanConditionV2");
            this.e = a("facilityStatusValue", "facilityStatusValue", osObjectSchemaInfoB);
            this.f = a("facilityStatusMessage", "facilityStatusMessage", osObjectSchemaInfoB);
            this.g = a("facilityPhotoStatusValue", "facilityPhotoStatusValue", osObjectSchemaInfoB);
            this.h = a("facilityPhotoStatusMessage", "facilityPhotoStatusMessage", osObjectSchemaInfoB);
            this.i = a("operatings", "operatings", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy() {
        this.g.k();
    }

    public static CameramanConditionV2 en(M m, a aVar, CameramanConditionV2 cameramanConditionV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(cameramanConditionV2);
        if (z3 != null) {
            return (CameramanConditionV2) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(CameramanConditionV2.class), set);
        osObjectBuilder.n1(aVar.e, cameramanConditionV2.getFacilityStatusValue());
        osObjectBuilder.n1(aVar.f, cameramanConditionV2.getFacilityStatusMessage());
        osObjectBuilder.n1(aVar.g, cameramanConditionV2.getFacilityPhotoStatusValue());
        osObjectBuilder.n1(aVar.h, cameramanConditionV2.getFacilityPhotoStatusMessage());
        jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_cameramanconditionv2realmproxyOn = on(m, osObjectBuilder.o1());
        map.put(cameramanConditionV2, jp_tokyodisneyresort_portalapp_domain_data_cameramanconditionv2realmproxyOn);
        W<CameramanOperatingV2> operatings = cameramanConditionV2.getOperatings();
        if (operatings != null) {
            W<CameramanOperatingV2> operatings2 = jp_tokyodisneyresort_portalapp_domain_data_cameramanconditionv2realmproxyOn.getOperatings();
            operatings2.clear();
            int i2 = 0;
            while (i2 < operatings.size()) {
                CameramanOperatingV2 cameramanOperatingV2 = operatings.get(i2);
                CameramanOperatingV2 cameramanOperatingV3 = (CameramanOperatingV2) map.get(cameramanOperatingV2);
                if (cameramanOperatingV3 != null) {
                    operatings2.add(cameramanOperatingV3);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    operatings2.add(jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.hn(m2, (jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.a) m.Y().h(CameramanOperatingV2.class), cameramanOperatingV2, z2, map2, set2));
                }
                i2++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_cameramanconditionv2realmproxyOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CameramanConditionV2 fn(M m, a aVar, CameramanConditionV2 cameramanConditionV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((cameramanConditionV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(cameramanConditionV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) cameramanConditionV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return cameramanConditionV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(cameramanConditionV2);
        return z2 != null ? (CameramanConditionV2) z2 : en(m, aVar, cameramanConditionV2, z, map, set);
    }

    public static a gn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CameramanConditionV2 hn(CameramanConditionV2 cameramanConditionV2, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        CameramanConditionV2 cameramanConditionV3;
        if (i2 > i3 || cameramanConditionV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(cameramanConditionV2);
        if (aVar == null) {
            cameramanConditionV3 = new CameramanConditionV2();
            map.put(cameramanConditionV2, new io.realm.internal.o.a<>(i2, cameramanConditionV3));
        } else {
            if (i2 >= aVar.a) {
                return (CameramanConditionV2) aVar.b;
            }
            CameramanConditionV2 cameramanConditionV4 = (CameramanConditionV2) aVar.b;
            aVar.a = i2;
            cameramanConditionV3 = cameramanConditionV4;
        }
        cameramanConditionV3.j1(cameramanConditionV2.getFacilityStatusValue());
        cameramanConditionV3.n1(cameramanConditionV2.getFacilityStatusMessage());
        cameramanConditionV3.Oh(cameramanConditionV2.getFacilityPhotoStatusValue());
        cameramanConditionV3.f7(cameramanConditionV2.getFacilityPhotoStatusMessage());
        if (i2 == i3) {
            cameramanConditionV3.m1(null);
            return cameramanConditionV3;
        }
        W<CameramanOperatingV2> operatings = cameramanConditionV2.getOperatings();
        W<CameramanOperatingV2> w = new W<>();
        cameramanConditionV3.m1(w);
        int i4 = i2 + 1;
        int size = operatings.size();
        for (int i9 = 0; i9 < size; i9++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.jn(operatings.get(i9), i4, i3, map));
        }
        return cameramanConditionV3;
    }

    private static OsObjectSchemaInfo in() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "CameramanConditionV2", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "facilityStatusValue", realmFieldType, false, false, false);
        bVar.b("", "facilityStatusMessage", realmFieldType, false, false, false);
        bVar.b("", "facilityPhotoStatusValue", realmFieldType, false, false, false);
        bVar.b("", "facilityPhotoStatusMessage", realmFieldType, false, false, false);
        bVar.a("", "operatings", RealmFieldType.LIST, "CameramanOperatingV2");
        return bVar.d();
    }

    public static OsObjectSchemaInfo jn() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, CameramanConditionV2 cameramanConditionV2, Map<Z, Long> map) {
        if ((cameramanConditionV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(cameramanConditionV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) cameramanConditionV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(CameramanConditionV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CameramanConditionV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(cameramanConditionV2, Long.valueOf(jCreateRow));
        String facilityStatusValue = cameramanConditionV2.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityStatusValue, false);
        }
        String facilityStatusMessage = cameramanConditionV2.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityStatusMessage, false);
        }
        String facilityPhotoStatusValue = cameramanConditionV2.getFacilityPhotoStatusValue();
        if (facilityPhotoStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityPhotoStatusValue, false);
        }
        String facilityPhotoStatusMessage = cameramanConditionV2.getFacilityPhotoStatusMessage();
        if (facilityPhotoStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, facilityPhotoStatusMessage, false);
        }
        W<CameramanOperatingV2> operatings = cameramanConditionV2.getOperatings();
        if (operatings != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.i);
            for (CameramanOperatingV2 cameramanOperatingV2 : operatings) {
                Long lValueOf = map.get(cameramanOperatingV2);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.mn(m, cameramanOperatingV2, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(CameramanConditionV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CameramanConditionV2.class);
        while (it.hasNext()) {
            CameramanConditionV2 cameramanConditionV2 = (CameramanConditionV2) it.next();
            if (!map.containsKey(cameramanConditionV2)) {
                if ((cameramanConditionV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(cameramanConditionV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) cameramanConditionV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(cameramanConditionV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(cameramanConditionV2, Long.valueOf(jCreateRow));
                String facilityStatusValue = cameramanConditionV2.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityStatusValue, false);
                }
                String facilityStatusMessage = cameramanConditionV2.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityStatusMessage, false);
                }
                String facilityPhotoStatusValue = cameramanConditionV2.getFacilityPhotoStatusValue();
                if (facilityPhotoStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityPhotoStatusValue, false);
                }
                String facilityPhotoStatusMessage = cameramanConditionV2.getFacilityPhotoStatusMessage();
                if (facilityPhotoStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, facilityPhotoStatusMessage, false);
                }
                W<CameramanOperatingV2> operatings = cameramanConditionV2.getOperatings();
                if (operatings != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.i);
                    for (CameramanOperatingV2 cameramanOperatingV2 : operatings) {
                        Long lValueOf = map.get(cameramanOperatingV2);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.mn(m, cameramanOperatingV2, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, CameramanConditionV2 cameramanConditionV2, Map<Z, Long> map) {
        if ((cameramanConditionV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(cameramanConditionV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) cameramanConditionV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(CameramanConditionV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CameramanConditionV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(cameramanConditionV2, Long.valueOf(jCreateRow));
        String facilityStatusValue = cameramanConditionV2.getFacilityStatusValue();
        if (facilityStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String facilityStatusMessage = cameramanConditionV2.getFacilityStatusMessage();
        if (facilityStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String facilityPhotoStatusValue = cameramanConditionV2.getFacilityPhotoStatusValue();
        if (facilityPhotoStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityPhotoStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String facilityPhotoStatusMessage = cameramanConditionV2.getFacilityPhotoStatusMessage();
        if (facilityPhotoStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, facilityPhotoStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.i);
        W<CameramanOperatingV2> operatings = cameramanConditionV2.getOperatings();
        if (operatings == null || operatings.size() != osList.Y()) {
            osList.K();
            if (operatings != null) {
                for (CameramanOperatingV2 cameramanOperatingV2 : operatings) {
                    Long lValueOf = map.get(cameramanOperatingV2);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.on(m, cameramanOperatingV2, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = operatings.size();
            for (int i2 = 0; i2 < size; i2++) {
                CameramanOperatingV2 cameramanOperatingV3 = operatings.get(i2);
                Long lValueOf2 = map.get(cameramanOperatingV3);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.on(m, cameramanOperatingV3, map));
                }
                osList.V(i2, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(CameramanConditionV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CameramanConditionV2.class);
        while (it.hasNext()) {
            CameramanConditionV2 cameramanConditionV2 = (CameramanConditionV2) it.next();
            if (!map.containsKey(cameramanConditionV2)) {
                if ((cameramanConditionV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(cameramanConditionV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) cameramanConditionV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(cameramanConditionV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(cameramanConditionV2, Long.valueOf(jCreateRow));
                String facilityStatusValue = cameramanConditionV2.getFacilityStatusValue();
                if (facilityStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String facilityStatusMessage = cameramanConditionV2.getFacilityStatusMessage();
                if (facilityStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String facilityPhotoStatusValue = cameramanConditionV2.getFacilityPhotoStatusValue();
                if (facilityPhotoStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityPhotoStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String facilityPhotoStatusMessage = cameramanConditionV2.getFacilityPhotoStatusMessage();
                if (facilityPhotoStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, facilityPhotoStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.i);
                W<CameramanOperatingV2> operatings = cameramanConditionV2.getOperatings();
                if (operatings == null || operatings.size() != osList.Y()) {
                    osList.K();
                    if (operatings != null) {
                        for (CameramanOperatingV2 cameramanOperatingV2 : operatings) {
                            Long lValueOf = map.get(cameramanOperatingV2);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.on(m, cameramanOperatingV2, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = operatings.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        CameramanOperatingV2 cameramanOperatingV3 = operatings.get(i2);
                        Long lValueOf2 = map.get(cameramanOperatingV3);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy.on(m, cameramanOperatingV3, map));
                        }
                        osList.V(i2, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy on(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(CameramanConditionV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_cameramanconditionv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_CameramanConditionV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_cameramanconditionv2realmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<CameramanConditionV2> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2, io.realm.C1
    public void Oh(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2, io.realm.C1
    /* JADX INFO: renamed from: Z0 */
    public String getFacilityStatusMessage() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2, io.realm.C1
    /* JADX INFO: renamed from: a1 */
    public String getFacilityStatusValue() {
        this.g.e().i();
        return this.g.f().O(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2, io.realm.C1
    public void f7(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2, io.realm.C1
    public void j1(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.e);
                return;
            } else {
                this.g.f().a(this.f.e, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2, io.realm.C1
    /* JADX INFO: renamed from: jc */
    public String getFacilityPhotoStatusValue() {
        this.g.e().i();
        return this.g.f().O(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2, io.realm.C1
    /* JADX INFO: renamed from: k1 */
    public W<CameramanOperatingV2> getOperatings() {
        this.g.e().i();
        W<CameramanOperatingV2> w = this.h;
        if (w != null) {
            return w;
        }
        W<CameramanOperatingV2> w2 = new W<>(CameramanOperatingV2.class, this.g.f().G(this.f.i), this.g.e());
        this.h = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2, io.realm.C1
    public void m1(W<CameramanOperatingV2> w) {
        int i2 = 0;
        if (this.g.g()) {
            if (!this.g.c() || this.g.d().contains("operatings")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.g.e();
                W<CameramanOperatingV2> w2 = new W<>();
                for (CameramanOperatingV2 cameramanOperatingV2 : w) {
                    if (cameramanOperatingV2 == null || AbstractC1490c0.Wm(cameramanOperatingV2)) {
                        w2.add(cameramanOperatingV2);
                    } else {
                        w2.add((CameramanOperatingV2) m.Z0(cameramanOperatingV2, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.g.e().i();
        OsList osListG = this.g.f().G(this.f.i);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i2 < size) {
                Z z = (CameramanOperatingV2) w.get(i2);
                this.g.b(z);
                osListG.V(i2, ((io.realm.internal.o) z).wd().f().T());
                i2++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i2 < size2) {
            Z z2 = (CameramanOperatingV2) w.get(i2);
            this.g.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i2++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2, io.realm.C1
    public void n1(String str) {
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

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2, io.realm.C1
    /* JADX INFO: renamed from: zk */
    public String getFacilityPhotoStatusMessage() {
        this.g.e().i();
        return this.g.f().O(this.f.h);
    }
}
