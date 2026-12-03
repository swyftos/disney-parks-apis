package io.realm;

import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy extends CameramanOperatingV2 implements io.realm.internal.o, D1 {
    private static final OsObjectSchemaInfo j = kn();
    private a h;
    private J<CameramanOperatingV2> i;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;

        a(OsSchemaInfo osSchemaInfo) {
            super(7);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("CameramanOperatingV2");
            this.e = a("startAt", "startAt", osObjectSchemaInfoB);
            this.f = a("endAt", "endAt", osObjectSchemaInfoB);
            this.g = a("isSunset", "isSunset", osObjectSchemaInfoB);
            this.h = a("operatingStatusV2Value", "operatingStatusV2Value", osObjectSchemaInfoB);
            this.i = a("operatingStatusMessage", "operatingStatusMessage", osObjectSchemaInfoB);
            this.j = a("operatingPhotoStatusValue", "operatingPhotoStatusValue", osObjectSchemaInfoB);
            this.k = a("operatingPhotoStatusMessage", "operatingPhotoStatusMessage", osObjectSchemaInfoB);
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
            aVar2.j = aVar.j;
            aVar2.k = aVar.k;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy() {
        this.i.k();
    }

    public static CameramanOperatingV2 gn(M m, a aVar, CameramanOperatingV2 cameramanOperatingV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(cameramanOperatingV2);
        if (oVar != null) {
            return (CameramanOperatingV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(CameramanOperatingV2.class), set);
        osObjectBuilder.d1(aVar.e, cameramanOperatingV2.getStartAt());
        osObjectBuilder.d1(aVar.f, cameramanOperatingV2.getEndAt());
        osObjectBuilder.b1(aVar.g, Boolean.valueOf(cameramanOperatingV2.getIsSunset()));
        osObjectBuilder.n1(aVar.h, cameramanOperatingV2.getOperatingStatusV2Value());
        osObjectBuilder.n1(aVar.i, cameramanOperatingV2.getOperatingStatusMessage());
        osObjectBuilder.n1(aVar.j, cameramanOperatingV2.getOperatingPhotoStatusValue());
        osObjectBuilder.n1(aVar.k, cameramanOperatingV2.getOperatingPhotoStatusMessage());
        jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_cameramanoperatingv2realmproxyQn = qn(m, osObjectBuilder.o1());
        map.put(cameramanOperatingV2, jp_tokyodisneyresort_portalapp_domain_data_cameramanoperatingv2realmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_data_cameramanoperatingv2realmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CameramanOperatingV2 hn(M m, a aVar, CameramanOperatingV2 cameramanOperatingV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((cameramanOperatingV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(cameramanOperatingV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) cameramanOperatingV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return cameramanOperatingV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(cameramanOperatingV2);
        return z2 != null ? (CameramanOperatingV2) z2 : gn(m, aVar, cameramanOperatingV2, z, map, set);
    }

    public static a in(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CameramanOperatingV2 jn(CameramanOperatingV2 cameramanOperatingV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        CameramanOperatingV2 cameramanOperatingV3;
        if (i > i2 || cameramanOperatingV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(cameramanOperatingV2);
        if (aVar == null) {
            cameramanOperatingV3 = new CameramanOperatingV2();
            map.put(cameramanOperatingV2, new io.realm.internal.o.a<>(i, cameramanOperatingV3));
        } else {
            if (i >= aVar.a) {
                return (CameramanOperatingV2) aVar.b;
            }
            CameramanOperatingV2 cameramanOperatingV4 = (CameramanOperatingV2) aVar.b;
            aVar.a = i;
            cameramanOperatingV3 = cameramanOperatingV4;
        }
        cameramanOperatingV3.B(cameramanOperatingV2.getStartAt());
        cameramanOperatingV3.E(cameramanOperatingV2.getEndAt());
        cameramanOperatingV3.W0(cameramanOperatingV2.getIsSunset());
        cameramanOperatingV3.Y0(cameramanOperatingV2.getOperatingStatusV2Value());
        cameramanOperatingV3.e1(cameramanOperatingV2.getOperatingStatusMessage());
        cameramanOperatingV3.Di(cameramanOperatingV2.getOperatingPhotoStatusValue());
        cameramanOperatingV3.dd(cameramanOperatingV2.getOperatingPhotoStatusMessage());
        return cameramanOperatingV3;
    }

    private static OsObjectSchemaInfo kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "CameramanOperatingV2", false, 7, 0);
        RealmFieldType realmFieldType = RealmFieldType.DATE;
        bVar.b("", "startAt", realmFieldType, false, false, true);
        bVar.b("", "endAt", realmFieldType, false, false, true);
        bVar.b("", "isSunset", RealmFieldType.BOOLEAN, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "operatingStatusV2Value", realmFieldType2, false, false, false);
        bVar.b("", "operatingStatusMessage", realmFieldType2, false, false, false);
        bVar.b("", "operatingPhotoStatusValue", realmFieldType2, false, false, false);
        bVar.b("", "operatingPhotoStatusMessage", realmFieldType2, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo ln() {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, CameramanOperatingV2 cameramanOperatingV2, Map<Z, Long> map) {
        if ((cameramanOperatingV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(cameramanOperatingV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) cameramanOperatingV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(CameramanOperatingV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CameramanOperatingV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(cameramanOperatingV2, Long.valueOf(jCreateRow));
        Date startAt = cameramanOperatingV2.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = cameramanOperatingV2.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, cameramanOperatingV2.getIsSunset(), false);
        String operatingStatusV2Value = cameramanOperatingV2.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
        }
        String operatingStatusMessage = cameramanOperatingV2.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
        }
        String operatingPhotoStatusValue = cameramanOperatingV2.getOperatingPhotoStatusValue();
        if (operatingPhotoStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, operatingPhotoStatusValue, false);
        }
        String operatingPhotoStatusMessage = cameramanOperatingV2.getOperatingPhotoStatusMessage();
        if (operatingPhotoStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, operatingPhotoStatusMessage, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(CameramanOperatingV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CameramanOperatingV2.class);
        while (it.hasNext()) {
            CameramanOperatingV2 cameramanOperatingV2 = (CameramanOperatingV2) it.next();
            if (!map.containsKey(cameramanOperatingV2)) {
                if ((cameramanOperatingV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(cameramanOperatingV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) cameramanOperatingV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(cameramanOperatingV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(cameramanOperatingV2, Long.valueOf(jCreateRow));
                Date startAt = cameramanOperatingV2.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = cameramanOperatingV2.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, cameramanOperatingV2.getIsSunset(), false);
                String operatingStatusV2Value = cameramanOperatingV2.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
                }
                String operatingStatusMessage = cameramanOperatingV2.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
                }
                String operatingPhotoStatusValue = cameramanOperatingV2.getOperatingPhotoStatusValue();
                if (operatingPhotoStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, operatingPhotoStatusValue, false);
                }
                String operatingPhotoStatusMessage = cameramanOperatingV2.getOperatingPhotoStatusMessage();
                if (operatingPhotoStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, operatingPhotoStatusMessage, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, CameramanOperatingV2 cameramanOperatingV2, Map<Z, Long> map) {
        if ((cameramanOperatingV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(cameramanOperatingV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) cameramanOperatingV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(CameramanOperatingV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CameramanOperatingV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(cameramanOperatingV2, Long.valueOf(jCreateRow));
        Date startAt = cameramanOperatingV2.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date endAt = cameramanOperatingV2.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, cameramanOperatingV2.getIsSunset(), false);
        String operatingStatusV2Value = cameramanOperatingV2.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String operatingStatusMessage = cameramanOperatingV2.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String operatingPhotoStatusValue = cameramanOperatingV2.getOperatingPhotoStatusValue();
        if (operatingPhotoStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, operatingPhotoStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String operatingPhotoStatusMessage = cameramanOperatingV2.getOperatingPhotoStatusMessage();
        if (operatingPhotoStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, operatingPhotoStatusMessage, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(CameramanOperatingV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CameramanOperatingV2.class);
        while (it.hasNext()) {
            CameramanOperatingV2 cameramanOperatingV2 = (CameramanOperatingV2) it.next();
            if (!map.containsKey(cameramanOperatingV2)) {
                if ((cameramanOperatingV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(cameramanOperatingV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) cameramanOperatingV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(cameramanOperatingV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(cameramanOperatingV2, Long.valueOf(jCreateRow));
                Date startAt = cameramanOperatingV2.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date endAt = cameramanOperatingV2.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, cameramanOperatingV2.getIsSunset(), false);
                String operatingStatusV2Value = cameramanOperatingV2.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String operatingStatusMessage = cameramanOperatingV2.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String operatingPhotoStatusValue = cameramanOperatingV2.getOperatingPhotoStatusValue();
                if (operatingPhotoStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, operatingPhotoStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String operatingPhotoStatusMessage = cameramanOperatingV2.getOperatingPhotoStatusMessage();
                if (operatingPhotoStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, operatingPhotoStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy qn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(CameramanOperatingV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_cameramanoperatingv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_cameramanoperatingv2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    public void B(Date date) {
        if (!this.i.g()) {
            this.i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.i.f().t(this.h.e, date);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.h.e, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    public void Di(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.j);
                return;
            } else {
                this.i.f().a(this.h.j, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    public void E(Date date) {
        if (!this.i.g()) {
            this.i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            this.i.f().t(this.h.f, date);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            qVarF.b().J(this.h.f, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.i.e().i();
        return this.i.f().H(this.h.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    /* JADX INFO: renamed from: Gj */
    public String getOperatingPhotoStatusMessage() {
        this.i.e().i();
        return this.i.f().O(this.h.k);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.i != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.h = (a) dVar.c();
        J<CameramanOperatingV2> j2 = new J<>(this);
        this.i = j2;
        j2.m(dVar.e());
        this.i.n(dVar.f());
        this.i.j(dVar.b());
        this.i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    /* JADX INFO: renamed from: Mc */
    public String getOperatingPhotoStatusValue() {
        this.i.e().i();
        return this.i.f().O(this.h.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    public void W0(boolean z) {
        if (!this.i.g()) {
            this.i.e().i();
            this.i.f().x(this.h.g, z);
        } else if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            qVarF.b().I(this.h.g, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    public void Y0(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.h);
                return;
            } else {
                this.i.f().a(this.h.h, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    /* JADX INFO: renamed from: c0 */
    public boolean getIsSunset() {
        this.i.e().i();
        return this.i.f().D(this.h.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    public void dd(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.k);
                return;
            } else {
                this.i.f().a(this.h.k, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    public void e1(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.i);
                return;
            } else {
                this.i.f().a(this.h.i, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    /* JADX INFO: renamed from: f1 */
    public String getOperatingStatusV2Value() {
        this.i.e().i();
        return this.i.f().O(this.h.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    /* JADX INFO: renamed from: h1 */
    public String getOperatingStatusMessage() {
        this.i.e().i();
        return this.i.f().O(this.h.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.D1
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.i.e().i();
        return this.i.f().H(this.h.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.i;
    }
}
