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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy extends CameramanOperatingV2 implements io.realm.internal.o, E1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35486j = Qn();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f35487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private J<CameramanOperatingV2> f35488i;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35489e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35490f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35491g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35492h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f35493i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f35494j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f35495k;

        a(OsSchemaInfo osSchemaInfo) {
            super(7);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("CameramanOperatingV2");
            this.f35489e = a("startAt", "startAt", osObjectSchemaInfoB);
            this.f35490f = a("endAt", "endAt", osObjectSchemaInfoB);
            this.f35491g = a("isSunset", "isSunset", osObjectSchemaInfoB);
            this.f35492h = a("operatingStatusV2Value", "operatingStatusV2Value", osObjectSchemaInfoB);
            this.f35493i = a("operatingStatusMessage", "operatingStatusMessage", osObjectSchemaInfoB);
            this.f35494j = a("operatingPhotoStatusValue", "operatingPhotoStatusValue", osObjectSchemaInfoB);
            this.f35495k = a("operatingPhotoStatusMessage", "operatingPhotoStatusMessage", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35489e = aVar.f35489e;
            aVar2.f35490f = aVar.f35490f;
            aVar2.f35491g = aVar.f35491g;
            aVar2.f35492h = aVar.f35492h;
            aVar2.f35493i = aVar.f35493i;
            aVar2.f35494j = aVar.f35494j;
            aVar2.f35495k = aVar.f35495k;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy() {
        this.f35488i.k();
    }

    public static CameramanOperatingV2 Mn(M m10, a aVar, CameramanOperatingV2 cameramanOperatingV2, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(cameramanOperatingV2);
        if (oVar != null) {
            return (CameramanOperatingV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(CameramanOperatingV2.class), set);
        osObjectBuilder.d1(aVar.f35489e, cameramanOperatingV2.getStartAt());
        osObjectBuilder.d1(aVar.f35490f, cameramanOperatingV2.getEndAt());
        osObjectBuilder.b1(aVar.f35491g, Boolean.valueOf(cameramanOperatingV2.getIsSunset()));
        osObjectBuilder.n1(aVar.f35492h, cameramanOperatingV2.getOperatingStatusV2Value());
        osObjectBuilder.n1(aVar.f35493i, cameramanOperatingV2.getOperatingStatusMessage());
        osObjectBuilder.n1(aVar.f35494j, cameramanOperatingV2.getOperatingPhotoStatusValue());
        osObjectBuilder.n1(aVar.f35495k, cameramanOperatingV2.getOperatingPhotoStatusMessage());
        jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_cameramanoperatingv2realmproxyWn = Wn(m10, osObjectBuilder.o1());
        map.put(cameramanOperatingV2, jp_tokyodisneyresort_portalapp_domain_data_cameramanoperatingv2realmproxyWn);
        return jp_tokyodisneyresort_portalapp_domain_data_cameramanoperatingv2realmproxyWn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CameramanOperatingV2 Nn(M m10, a aVar, CameramanOperatingV2 cameramanOperatingV2, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((cameramanOperatingV2 instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(cameramanOperatingV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) cameramanOperatingV2;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return cameramanOperatingV2;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(cameramanOperatingV2);
        return z11 != null ? (CameramanOperatingV2) z11 : Mn(m10, aVar, cameramanOperatingV2, z10, map, set);
    }

    public static a On(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CameramanOperatingV2 Pn(CameramanOperatingV2 cameramanOperatingV2, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        CameramanOperatingV2 cameramanOperatingV3;
        if (i10 > i11 || cameramanOperatingV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(cameramanOperatingV2);
        if (aVar == null) {
            cameramanOperatingV3 = new CameramanOperatingV2();
            map.put(cameramanOperatingV2, new io.realm.internal.o.a<>(i10, cameramanOperatingV3));
        } else {
            if (i10 >= aVar.f34852a) {
                return (CameramanOperatingV2) aVar.f34853b;
            }
            CameramanOperatingV2 cameramanOperatingV4 = (CameramanOperatingV2) aVar.f34853b;
            aVar.f34852a = i10;
            cameramanOperatingV3 = cameramanOperatingV4;
        }
        cameramanOperatingV3.B(cameramanOperatingV2.getStartAt());
        cameramanOperatingV3.E(cameramanOperatingV2.getEndAt());
        cameramanOperatingV3.W0(cameramanOperatingV2.getIsSunset());
        cameramanOperatingV3.Y0(cameramanOperatingV2.getOperatingStatusV2Value());
        cameramanOperatingV3.e1(cameramanOperatingV2.getOperatingStatusMessage());
        cameramanOperatingV3.bj(cameramanOperatingV2.getOperatingPhotoStatusValue());
        cameramanOperatingV3.rd(cameramanOperatingV2.getOperatingPhotoStatusMessage());
        return cameramanOperatingV3;
    }

    private static OsObjectSchemaInfo Qn() {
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

    public static OsObjectSchemaInfo Rn() {
        return f35486j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Sn(M m10, CameramanOperatingV2 cameramanOperatingV2, Map<Z, Long> map) {
        if ((cameramanOperatingV2 instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(cameramanOperatingV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) cameramanOperatingV2;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(CameramanOperatingV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(CameramanOperatingV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(cameramanOperatingV2, Long.valueOf(jCreateRow));
        Date startAt = cameramanOperatingV2.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35489e, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = cameramanOperatingV2.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35490f, jCreateRow, endAt.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f35491g, jCreateRow, cameramanOperatingV2.getIsSunset(), false);
        String operatingStatusV2Value = cameramanOperatingV2.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.f35492h, jCreateRow, operatingStatusV2Value, false);
        }
        String operatingStatusMessage = cameramanOperatingV2.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.f35493i, jCreateRow, operatingStatusMessage, false);
        }
        String operatingPhotoStatusValue = cameramanOperatingV2.getOperatingPhotoStatusValue();
        if (operatingPhotoStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.f35494j, jCreateRow, operatingPhotoStatusValue, false);
        }
        String operatingPhotoStatusMessage = cameramanOperatingV2.getOperatingPhotoStatusMessage();
        if (operatingPhotoStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.f35495k, jCreateRow, operatingPhotoStatusMessage, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Tn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(CameramanOperatingV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(CameramanOperatingV2.class);
        while (it.hasNext()) {
            CameramanOperatingV2 cameramanOperatingV2 = (CameramanOperatingV2) it.next();
            if (!map.containsKey(cameramanOperatingV2)) {
                if ((cameramanOperatingV2 instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(cameramanOperatingV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) cameramanOperatingV2;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(cameramanOperatingV2, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(cameramanOperatingV2, Long.valueOf(jCreateRow));
                Date startAt = cameramanOperatingV2.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35489e, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = cameramanOperatingV2.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35490f, jCreateRow, endAt.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f35491g, jCreateRow, cameramanOperatingV2.getIsSunset(), false);
                String operatingStatusV2Value = cameramanOperatingV2.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.f35492h, jCreateRow, operatingStatusV2Value, false);
                }
                String operatingStatusMessage = cameramanOperatingV2.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.f35493i, jCreateRow, operatingStatusMessage, false);
                }
                String operatingPhotoStatusValue = cameramanOperatingV2.getOperatingPhotoStatusValue();
                if (operatingPhotoStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f35494j, jCreateRow, operatingPhotoStatusValue, false);
                }
                String operatingPhotoStatusMessage = cameramanOperatingV2.getOperatingPhotoStatusMessage();
                if (operatingPhotoStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.f35495k, jCreateRow, operatingPhotoStatusMessage, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Un(M m10, CameramanOperatingV2 cameramanOperatingV2, Map<Z, Long> map) {
        if ((cameramanOperatingV2 instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(cameramanOperatingV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) cameramanOperatingV2;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(CameramanOperatingV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(CameramanOperatingV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(cameramanOperatingV2, Long.valueOf(jCreateRow));
        Date startAt = cameramanOperatingV2.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35489e, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35489e, jCreateRow, false);
        }
        Date endAt = cameramanOperatingV2.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35490f, jCreateRow, endAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35490f, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f35491g, jCreateRow, cameramanOperatingV2.getIsSunset(), false);
        String operatingStatusV2Value = cameramanOperatingV2.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.f35492h, jCreateRow, operatingStatusV2Value, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35492h, jCreateRow, false);
        }
        String operatingStatusMessage = cameramanOperatingV2.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.f35493i, jCreateRow, operatingStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35493i, jCreateRow, false);
        }
        String operatingPhotoStatusValue = cameramanOperatingV2.getOperatingPhotoStatusValue();
        if (operatingPhotoStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.f35494j, jCreateRow, operatingPhotoStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35494j, jCreateRow, false);
        }
        String operatingPhotoStatusMessage = cameramanOperatingV2.getOperatingPhotoStatusMessage();
        if (operatingPhotoStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.f35495k, jCreateRow, operatingPhotoStatusMessage, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35495k, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Vn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(CameramanOperatingV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(CameramanOperatingV2.class);
        while (it.hasNext()) {
            CameramanOperatingV2 cameramanOperatingV2 = (CameramanOperatingV2) it.next();
            if (!map.containsKey(cameramanOperatingV2)) {
                if ((cameramanOperatingV2 instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(cameramanOperatingV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) cameramanOperatingV2;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(cameramanOperatingV2, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(cameramanOperatingV2, Long.valueOf(jCreateRow));
                Date startAt = cameramanOperatingV2.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35489e, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35489e, jCreateRow, false);
                }
                Date endAt = cameramanOperatingV2.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35490f, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35490f, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f35491g, jCreateRow, cameramanOperatingV2.getIsSunset(), false);
                String operatingStatusV2Value = cameramanOperatingV2.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.f35492h, jCreateRow, operatingStatusV2Value, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35492h, jCreateRow, false);
                }
                String operatingStatusMessage = cameramanOperatingV2.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.f35493i, jCreateRow, operatingStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35493i, jCreateRow, false);
                }
                String operatingPhotoStatusValue = cameramanOperatingV2.getOperatingPhotoStatusValue();
                if (operatingPhotoStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f35494j, jCreateRow, operatingPhotoStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35494j, jCreateRow, false);
                }
                String operatingPhotoStatusMessage = cameramanOperatingV2.getOperatingPhotoStatusMessage();
                if (operatingPhotoStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.f35495k, jCreateRow, operatingPhotoStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35495k, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy Wn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(CameramanOperatingV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_cameramanoperatingv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_CameramanOperatingV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_cameramanoperatingv2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    public void B(Date date) {
        if (!this.f35488i.g()) {
            this.f35488i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.f35488i.f().t(this.f35487h.f35489e, date);
            return;
        }
        if (this.f35488i.c()) {
            io.realm.internal.q qVarF = this.f35488i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.f35487h.f35489e, qVarF.S(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    public void E(Date date) {
        if (!this.f35488i.g()) {
            this.f35488i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            this.f35488i.f().t(this.f35487h.f35490f, date);
            return;
        }
        if (this.f35488i.c()) {
            io.realm.internal.q qVarF = this.f35488i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            qVarF.b().J(this.f35487h.f35490f, qVarF.S(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.f35488i.e().i();
        return this.f35488i.f().H(this.f35487h.f35490f);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35488i;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    public void W0(boolean z10) {
        if (!this.f35488i.g()) {
            this.f35488i.e().i();
            this.f35488i.f().x(this.f35487h.f35491g, z10);
        } else if (this.f35488i.c()) {
            io.realm.internal.q qVarF = this.f35488i.f();
            qVarF.b().I(this.f35487h.f35491g, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    public void Y0(String str) {
        if (!this.f35488i.g()) {
            this.f35488i.e().i();
            if (str == null) {
                this.f35488i.f().n(this.f35487h.f35492h);
                return;
            } else {
                this.f35488i.f().a(this.f35487h.f35492h, str);
                return;
            }
        }
        if (this.f35488i.c()) {
            io.realm.internal.q qVarF = this.f35488i.f();
            if (str == null) {
                qVarF.b().N(this.f35487h.f35492h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35487h.f35492h, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    /* JADX INFO: renamed from: Zc */
    public String getOperatingPhotoStatusValue() {
        this.f35488i.e().i();
        return this.f35488i.f().O(this.f35487h.f35494j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    public void bj(String str) {
        if (!this.f35488i.g()) {
            this.f35488i.e().i();
            if (str == null) {
                this.f35488i.f().n(this.f35487h.f35494j);
                return;
            } else {
                this.f35488i.f().a(this.f35487h.f35494j, str);
                return;
            }
        }
        if (this.f35488i.c()) {
            io.realm.internal.q qVarF = this.f35488i.f();
            if (str == null) {
                qVarF.b().N(this.f35487h.f35494j, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35487h.f35494j, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    /* JADX INFO: renamed from: c0 */
    public boolean getIsSunset() {
        this.f35488i.e().i();
        return this.f35488i.f().D(this.f35487h.f35491g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    public void e1(String str) {
        if (!this.f35488i.g()) {
            this.f35488i.e().i();
            if (str == null) {
                this.f35488i.f().n(this.f35487h.f35493i);
                return;
            } else {
                this.f35488i.f().a(this.f35487h.f35493i, str);
                return;
            }
        }
        if (this.f35488i.c()) {
            io.realm.internal.q qVarF = this.f35488i.f();
            if (str == null) {
                qVarF.b().N(this.f35487h.f35493i, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35487h.f35493i, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    /* JADX INFO: renamed from: f1 */
    public String getOperatingStatusV2Value() {
        this.f35488i.e().i();
        return this.f35488i.f().O(this.f35487h.f35492h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    /* JADX INFO: renamed from: gk */
    public String getOperatingPhotoStatusMessage() {
        this.f35488i.e().i();
        return this.f35488i.f().O(this.f35487h.f35495k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    /* JADX INFO: renamed from: h1 */
    public String getOperatingStatusMessage() {
        this.f35488i.e().i();
        return this.f35488i.f().O(this.f35487h.f35493i);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35488i != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35487h = (a) dVar.c();
        J<CameramanOperatingV2> j10 = new J<>(this);
        this.f35488i = j10;
        j10.m(dVar.e());
        this.f35488i.n(dVar.f());
        this.f35488i.j(dVar.b());
        this.f35488i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    public void rd(String str) {
        if (!this.f35488i.g()) {
            this.f35488i.e().i();
            if (str == null) {
                this.f35488i.f().n(this.f35487h.f35495k);
                return;
            } else {
                this.f35488i.f().a(this.f35487h.f35495k, str);
                return;
            }
        }
        if (this.f35488i.c()) {
            io.realm.internal.q qVarF = this.f35488i.f();
            if (str == null) {
                qVarF.b().N(this.f35487h.f35495k, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35487h.f35495k, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2, io.realm.E1
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.f35488i.e().i();
        return this.f35488i.f().H(this.f35487h.f35489e);
    }
}
