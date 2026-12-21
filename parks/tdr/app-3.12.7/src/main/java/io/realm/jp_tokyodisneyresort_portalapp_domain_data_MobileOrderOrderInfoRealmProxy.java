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
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy extends MobileOrderOrderInfo implements io.realm.internal.o, K2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36223j = Nn();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f36224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private J<MobileOrderOrderInfo> f36225i;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36226e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f36227f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f36228g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f36229h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f36230i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f36231j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f36232k;

        a(OsSchemaInfo osSchemaInfo) {
            super(7);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("MobileOrderOrderInfo");
            this.f36226e = a("orderId", "orderId", osObjectSchemaInfoB);
            this.f36227f = a("startAt", "startAt", osObjectSchemaInfoB);
            this.f36228g = a("endAt", "endAt", osObjectSchemaInfoB);
            this.f36229h = a("isEnded", "isEnded", osObjectSchemaInfoB);
            this.f36230i = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.f36231j = a("owner", "owner", osObjectSchemaInfoB);
            this.f36232k = a("url", "url", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f36226e = aVar.f36226e;
            aVar2.f36227f = aVar.f36227f;
            aVar2.f36228g = aVar.f36228g;
            aVar2.f36229h = aVar.f36229h;
            aVar2.f36230i = aVar.f36230i;
            aVar2.f36231j = aVar.f36231j;
            aVar2.f36232k = aVar.f36232k;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy() {
        this.f36225i.k();
    }

    public static MobileOrderOrderInfo Jn(M m10, a aVar, MobileOrderOrderInfo mobileOrderOrderInfo, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(mobileOrderOrderInfo);
        if (oVar != null) {
            return (MobileOrderOrderInfo) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(MobileOrderOrderInfo.class), set);
        osObjectBuilder.n1(aVar.f36226e, mobileOrderOrderInfo.getOrderId());
        osObjectBuilder.d1(aVar.f36227f, mobileOrderOrderInfo.getStartAt());
        osObjectBuilder.d1(aVar.f36228g, mobileOrderOrderInfo.getEndAt());
        osObjectBuilder.b1(aVar.f36229h, Boolean.valueOf(mobileOrderOrderInfo.getIsEnded()));
        osObjectBuilder.n1(aVar.f36230i, mobileOrderOrderInfo.getFacilityCode());
        osObjectBuilder.b1(aVar.f36231j, Boolean.valueOf(mobileOrderOrderInfo.getOwner()));
        osObjectBuilder.n1(aVar.f36232k, mobileOrderOrderInfo.getUrl());
        jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_mobileorderorderinforealmproxyTn = Tn(m10, osObjectBuilder.o1());
        map.put(mobileOrderOrderInfo, jp_tokyodisneyresort_portalapp_domain_data_mobileorderorderinforealmproxyTn);
        return jp_tokyodisneyresort_portalapp_domain_data_mobileorderorderinforealmproxyTn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MobileOrderOrderInfo Kn(M m10, a aVar, MobileOrderOrderInfo mobileOrderOrderInfo, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((mobileOrderOrderInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mobileOrderOrderInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderOrderInfo;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return mobileOrderOrderInfo;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(mobileOrderOrderInfo);
        return z11 != null ? (MobileOrderOrderInfo) z11 : Jn(m10, aVar, mobileOrderOrderInfo, z10, map, set);
    }

    public static a Ln(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MobileOrderOrderInfo Mn(MobileOrderOrderInfo mobileOrderOrderInfo, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        MobileOrderOrderInfo mobileOrderOrderInfo2;
        if (i10 > i11 || mobileOrderOrderInfo == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(mobileOrderOrderInfo);
        if (aVar == null) {
            mobileOrderOrderInfo2 = new MobileOrderOrderInfo();
            map.put(mobileOrderOrderInfo, new io.realm.internal.o.a<>(i10, mobileOrderOrderInfo2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (MobileOrderOrderInfo) aVar.f34853b;
            }
            MobileOrderOrderInfo mobileOrderOrderInfo3 = (MobileOrderOrderInfo) aVar.f34853b;
            aVar.f34852a = i10;
            mobileOrderOrderInfo2 = mobileOrderOrderInfo3;
        }
        mobileOrderOrderInfo2.Ij(mobileOrderOrderInfo.getOrderId());
        mobileOrderOrderInfo2.B(mobileOrderOrderInfo.getStartAt());
        mobileOrderOrderInfo2.E(mobileOrderOrderInfo.getEndAt());
        mobileOrderOrderInfo2.Zj(mobileOrderOrderInfo.getIsEnded());
        mobileOrderOrderInfo2.g(mobileOrderOrderInfo.getFacilityCode());
        mobileOrderOrderInfo2.I(mobileOrderOrderInfo.getOwner());
        mobileOrderOrderInfo2.u(mobileOrderOrderInfo.getUrl());
        return mobileOrderOrderInfo2;
    }

    private static OsObjectSchemaInfo Nn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "MobileOrderOrderInfo", false, 7, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "orderId", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.DATE;
        bVar.b("", "startAt", realmFieldType2, false, false, true);
        bVar.b("", "endAt", realmFieldType2, false, false, true);
        RealmFieldType realmFieldType3 = RealmFieldType.BOOLEAN;
        bVar.b("", "isEnded", realmFieldType3, false, false, true);
        bVar.b("", "facilityCode", realmFieldType, false, false, true);
        bVar.b("", "owner", realmFieldType3, false, false, true);
        bVar.b("", "url", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo On() {
        return f36223j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, MobileOrderOrderInfo mobileOrderOrderInfo, Map<Z, Long> map) {
        if ((mobileOrderOrderInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mobileOrderOrderInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderOrderInfo;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(MobileOrderOrderInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MobileOrderOrderInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mobileOrderOrderInfo, Long.valueOf(jCreateRow));
        String orderId = mobileOrderOrderInfo.getOrderId();
        if (orderId != null) {
            Table.nativeSetString(nativePtr, aVar.f36226e, jCreateRow, orderId, false);
        }
        Date startAt = mobileOrderOrderInfo.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f36227f, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = mobileOrderOrderInfo.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f36228g, jCreateRow, endAt.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f36229h, jCreateRow, mobileOrderOrderInfo.getIsEnded(), false);
        String facilityCode = mobileOrderOrderInfo.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f36230i, jCreateRow, facilityCode, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f36231j, jCreateRow, mobileOrderOrderInfo.getOwner(), false);
        String url = mobileOrderOrderInfo.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.f36232k, jCreateRow, url, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(MobileOrderOrderInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MobileOrderOrderInfo.class);
        while (it.hasNext()) {
            MobileOrderOrderInfo mobileOrderOrderInfo = (MobileOrderOrderInfo) it.next();
            if (!map.containsKey(mobileOrderOrderInfo)) {
                if ((mobileOrderOrderInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mobileOrderOrderInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderOrderInfo;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(mobileOrderOrderInfo, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mobileOrderOrderInfo, Long.valueOf(jCreateRow));
                String orderId = mobileOrderOrderInfo.getOrderId();
                if (orderId != null) {
                    Table.nativeSetString(nativePtr, aVar.f36226e, jCreateRow, orderId, false);
                }
                Date startAt = mobileOrderOrderInfo.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f36227f, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = mobileOrderOrderInfo.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f36228g, jCreateRow, endAt.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f36229h, jCreateRow, mobileOrderOrderInfo.getIsEnded(), false);
                String facilityCode = mobileOrderOrderInfo.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f36230i, jCreateRow, facilityCode, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f36231j, jCreateRow, mobileOrderOrderInfo.getOwner(), false);
                String url = mobileOrderOrderInfo.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.f36232k, jCreateRow, url, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Rn(M m10, MobileOrderOrderInfo mobileOrderOrderInfo, Map<Z, Long> map) {
        if ((mobileOrderOrderInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mobileOrderOrderInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderOrderInfo;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(MobileOrderOrderInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MobileOrderOrderInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mobileOrderOrderInfo, Long.valueOf(jCreateRow));
        String orderId = mobileOrderOrderInfo.getOrderId();
        if (orderId != null) {
            Table.nativeSetString(nativePtr, aVar.f36226e, jCreateRow, orderId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36226e, jCreateRow, false);
        }
        Date startAt = mobileOrderOrderInfo.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f36227f, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36227f, jCreateRow, false);
        }
        Date endAt = mobileOrderOrderInfo.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f36228g, jCreateRow, endAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36228g, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f36229h, jCreateRow, mobileOrderOrderInfo.getIsEnded(), false);
        String facilityCode = mobileOrderOrderInfo.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f36230i, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36230i, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f36231j, jCreateRow, mobileOrderOrderInfo.getOwner(), false);
        String url = mobileOrderOrderInfo.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.f36232k, jCreateRow, url, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f36232k, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Sn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(MobileOrderOrderInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MobileOrderOrderInfo.class);
        while (it.hasNext()) {
            MobileOrderOrderInfo mobileOrderOrderInfo = (MobileOrderOrderInfo) it.next();
            if (!map.containsKey(mobileOrderOrderInfo)) {
                if ((mobileOrderOrderInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mobileOrderOrderInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderOrderInfo;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(mobileOrderOrderInfo, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mobileOrderOrderInfo, Long.valueOf(jCreateRow));
                String orderId = mobileOrderOrderInfo.getOrderId();
                if (orderId != null) {
                    Table.nativeSetString(nativePtr, aVar.f36226e, jCreateRow, orderId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36226e, jCreateRow, false);
                }
                Date startAt = mobileOrderOrderInfo.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f36227f, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36227f, jCreateRow, false);
                }
                Date endAt = mobileOrderOrderInfo.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f36228g, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36228g, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f36229h, jCreateRow, mobileOrderOrderInfo.getIsEnded(), false);
                String facilityCode = mobileOrderOrderInfo.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f36230i, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36230i, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f36231j, jCreateRow, mobileOrderOrderInfo.getOwner(), false);
                String url = mobileOrderOrderInfo.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.f36232k, jCreateRow, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36232k, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy Tn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(MobileOrderOrderInfo.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_mobileorderorderinforealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_mobileorderorderinforealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.f36225i.e().i();
        return this.f36225i.f().O(this.f36224h.f36232k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    public void B(Date date) {
        if (!this.f36225i.g()) {
            this.f36225i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.f36225i.f().t(this.f36224h.f36227f, date);
            return;
        }
        if (this.f36225i.c()) {
            io.realm.internal.q qVarF = this.f36225i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.f36224h.f36227f, qVarF.S(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    public void E(Date date) {
        if (!this.f36225i.g()) {
            this.f36225i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            this.f36225i.f().t(this.f36224h.f36228g, date);
            return;
        }
        if (this.f36225i.c()) {
            io.realm.internal.q qVarF = this.f36225i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            qVarF.b().J(this.f36224h.f36228g, qVarF.S(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.f36225i.e().i();
        return this.f36225i.f().H(this.f36224h.f36228g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    public void I(boolean z10) {
        if (!this.f36225i.g()) {
            this.f36225i.e().i();
            this.f36225i.f().x(this.f36224h.f36231j, z10);
        } else if (this.f36225i.c()) {
            io.realm.internal.q qVarF = this.f36225i.f();
            qVarF.b().I(this.f36224h.f36231j, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    public void Ij(String str) {
        if (!this.f36225i.g()) {
            this.f36225i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'orderId' to null.");
            }
            this.f36225i.f().a(this.f36224h.f36226e, str);
            return;
        }
        if (this.f36225i.c()) {
            io.realm.internal.q qVarF = this.f36225i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'orderId' to null.");
            }
            qVarF.b().O(this.f36224h.f36226e, qVarF.S(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36225i;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    /* JADX INFO: renamed from: L */
    public boolean getOwner() {
        this.f36225i.e().i();
        return this.f36225i.f().D(this.f36224h.f36231j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    /* JADX INFO: renamed from: O6 */
    public boolean getIsEnded() {
        this.f36225i.e().i();
        return this.f36225i.f().D(this.f36224h.f36229h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    public void Zj(boolean z10) {
        if (!this.f36225i.g()) {
            this.f36225i.e().i();
            this.f36225i.f().x(this.f36224h.f36229h, z10);
        } else if (this.f36225i.c()) {
            io.realm.internal.q qVarF = this.f36225i.f();
            qVarF.b().I(this.f36224h.f36229h, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.f36225i.e().i();
        return this.f36225i.f().O(this.f36224h.f36230i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    public void g(String str) {
        if (!this.f36225i.g()) {
            this.f36225i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.f36225i.f().a(this.f36224h.f36230i, str);
            return;
        }
        if (this.f36225i.c()) {
            io.realm.internal.q qVarF = this.f36225i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.f36224h.f36230i, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    /* JADX INFO: renamed from: jf */
    public String getOrderId() {
        this.f36225i.e().i();
        return this.f36225i.f().O(this.f36224h.f36226e);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36225i != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36224h = (a) dVar.c();
        J<MobileOrderOrderInfo> j10 = new J<>(this);
        this.f36225i = j10;
        j10.m(dVar.e());
        this.f36225i.n(dVar.f());
        this.f36225i.j(dVar.b());
        this.f36225i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    public void u(String str) {
        if (!this.f36225i.g()) {
            this.f36225i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            this.f36225i.f().a(this.f36224h.f36232k, str);
            return;
        }
        if (this.f36225i.c()) {
            io.realm.internal.q qVarF = this.f36225i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            qVarF.b().O(this.f36224h.f36232k, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.K2
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.f36225i.e().i();
        return this.f36225i.f().H(this.f36224h.f36227f);
    }
}
