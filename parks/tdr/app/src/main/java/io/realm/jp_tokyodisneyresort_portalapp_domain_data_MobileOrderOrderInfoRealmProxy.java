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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy extends MobileOrderOrderInfo implements io.realm.internal.o, G2 {
    private static final OsObjectSchemaInfo j = hn();
    private a h;
    private J<MobileOrderOrderInfo> i;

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
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("MobileOrderOrderInfo");
            this.e = a("orderId", "orderId", osObjectSchemaInfoB);
            this.f = a("startAt", "startAt", osObjectSchemaInfoB);
            this.g = a("endAt", "endAt", osObjectSchemaInfoB);
            this.h = a("isEnded", "isEnded", osObjectSchemaInfoB);
            this.i = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.j = a("owner", "owner", osObjectSchemaInfoB);
            this.k = a("url", "url", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy() {
        this.i.k();
    }

    public static MobileOrderOrderInfo dn(M m, a aVar, MobileOrderOrderInfo mobileOrderOrderInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(mobileOrderOrderInfo);
        if (oVar != null) {
            return (MobileOrderOrderInfo) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(MobileOrderOrderInfo.class), set);
        osObjectBuilder.n1(aVar.e, mobileOrderOrderInfo.getOrderId());
        osObjectBuilder.d1(aVar.f, mobileOrderOrderInfo.getStartAt());
        osObjectBuilder.d1(aVar.g, mobileOrderOrderInfo.getEndAt());
        osObjectBuilder.b1(aVar.h, Boolean.valueOf(mobileOrderOrderInfo.getIsEnded()));
        osObjectBuilder.n1(aVar.i, mobileOrderOrderInfo.getFacilityCode());
        osObjectBuilder.b1(aVar.j, Boolean.valueOf(mobileOrderOrderInfo.getOwner()));
        osObjectBuilder.n1(aVar.k, mobileOrderOrderInfo.getUrl());
        jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_mobileorderorderinforealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(mobileOrderOrderInfo, jp_tokyodisneyresort_portalapp_domain_data_mobileorderorderinforealmproxyNn);
        return jp_tokyodisneyresort_portalapp_domain_data_mobileorderorderinforealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MobileOrderOrderInfo en(M m, a aVar, MobileOrderOrderInfo mobileOrderOrderInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((mobileOrderOrderInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderOrderInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderOrderInfo;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return mobileOrderOrderInfo;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(mobileOrderOrderInfo);
        return z2 != null ? (MobileOrderOrderInfo) z2 : dn(m, aVar, mobileOrderOrderInfo, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MobileOrderOrderInfo gn(MobileOrderOrderInfo mobileOrderOrderInfo, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        MobileOrderOrderInfo mobileOrderOrderInfo2;
        if (i > i2 || mobileOrderOrderInfo == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(mobileOrderOrderInfo);
        if (aVar == null) {
            mobileOrderOrderInfo2 = new MobileOrderOrderInfo();
            map.put(mobileOrderOrderInfo, new io.realm.internal.o.a<>(i, mobileOrderOrderInfo2));
        } else {
            if (i >= aVar.a) {
                return (MobileOrderOrderInfo) aVar.b;
            }
            MobileOrderOrderInfo mobileOrderOrderInfo3 = (MobileOrderOrderInfo) aVar.b;
            aVar.a = i;
            mobileOrderOrderInfo2 = mobileOrderOrderInfo3;
        }
        mobileOrderOrderInfo2.ij(mobileOrderOrderInfo.getOrderId());
        mobileOrderOrderInfo2.B(mobileOrderOrderInfo.getStartAt());
        mobileOrderOrderInfo2.E(mobileOrderOrderInfo.getEndAt());
        mobileOrderOrderInfo2.zj(mobileOrderOrderInfo.getIsEnded());
        mobileOrderOrderInfo2.g(mobileOrderOrderInfo.getFacilityCode());
        mobileOrderOrderInfo2.I(mobileOrderOrderInfo.getOwner());
        mobileOrderOrderInfo2.u(mobileOrderOrderInfo.getUrl());
        return mobileOrderOrderInfo2;
    }

    private static OsObjectSchemaInfo hn() {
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

    public static OsObjectSchemaInfo in() {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, MobileOrderOrderInfo mobileOrderOrderInfo, Map<Z, Long> map) {
        if ((mobileOrderOrderInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderOrderInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderOrderInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MobileOrderOrderInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderOrderInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mobileOrderOrderInfo, Long.valueOf(jCreateRow));
        String orderId = mobileOrderOrderInfo.getOrderId();
        if (orderId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderId, false);
        }
        Date startAt = mobileOrderOrderInfo.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = mobileOrderOrderInfo.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, endAt.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, mobileOrderOrderInfo.getIsEnded(), false);
        String facilityCode = mobileOrderOrderInfo.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, facilityCode, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.j, jCreateRow, mobileOrderOrderInfo.getOwner(), false);
        String url = mobileOrderOrderInfo.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, url, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MobileOrderOrderInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderOrderInfo.class);
        while (it.hasNext()) {
            MobileOrderOrderInfo mobileOrderOrderInfo = (MobileOrderOrderInfo) it.next();
            if (!map.containsKey(mobileOrderOrderInfo)) {
                if ((mobileOrderOrderInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderOrderInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderOrderInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(mobileOrderOrderInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mobileOrderOrderInfo, Long.valueOf(jCreateRow));
                String orderId = mobileOrderOrderInfo.getOrderId();
                if (orderId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderId, false);
                }
                Date startAt = mobileOrderOrderInfo.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = mobileOrderOrderInfo.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, endAt.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, mobileOrderOrderInfo.getIsEnded(), false);
                String facilityCode = mobileOrderOrderInfo.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, facilityCode, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.j, jCreateRow, mobileOrderOrderInfo.getOwner(), false);
                String url = mobileOrderOrderInfo.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, url, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, MobileOrderOrderInfo mobileOrderOrderInfo, Map<Z, Long> map) {
        if ((mobileOrderOrderInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderOrderInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderOrderInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MobileOrderOrderInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderOrderInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mobileOrderOrderInfo, Long.valueOf(jCreateRow));
        String orderId = mobileOrderOrderInfo.getOrderId();
        if (orderId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date startAt = mobileOrderOrderInfo.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Date endAt = mobileOrderOrderInfo.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, endAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, mobileOrderOrderInfo.getIsEnded(), false);
        String facilityCode = mobileOrderOrderInfo.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.j, jCreateRow, mobileOrderOrderInfo.getOwner(), false);
        String url = mobileOrderOrderInfo.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, url, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MobileOrderOrderInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderOrderInfo.class);
        while (it.hasNext()) {
            MobileOrderOrderInfo mobileOrderOrderInfo = (MobileOrderOrderInfo) it.next();
            if (!map.containsKey(mobileOrderOrderInfo)) {
                if ((mobileOrderOrderInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderOrderInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderOrderInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(mobileOrderOrderInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mobileOrderOrderInfo, Long.valueOf(jCreateRow));
                String orderId = mobileOrderOrderInfo.getOrderId();
                if (orderId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, orderId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date startAt = mobileOrderOrderInfo.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Date endAt = mobileOrderOrderInfo.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, mobileOrderOrderInfo.getIsEnded(), false);
                String facilityCode = mobileOrderOrderInfo.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.j, jCreateRow, mobileOrderOrderInfo.getOwner(), false);
                String url = mobileOrderOrderInfo.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(MobileOrderOrderInfo.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_mobileorderorderinforealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_MobileOrderOrderInfoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_mobileorderorderinforealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.i.e().i();
        return this.i.f().O(this.h.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    public void B(Date date) {
        if (!this.i.g()) {
            this.i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.i.f().t(this.h.f, date);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.h.f, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    public void E(Date date) {
        if (!this.i.g()) {
            this.i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            this.i.f().t(this.h.g, date);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            qVarF.b().J(this.h.g, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.i.e().i();
        return this.i.f().H(this.h.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    public void I(boolean z) {
        if (!this.i.g()) {
            this.i.e().i();
            this.i.f().x(this.h.j, z);
        } else if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            qVarF.b().I(this.h.j, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.i != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.h = (a) dVar.c();
        J<MobileOrderOrderInfo> j2 = new J<>(this);
        this.i = j2;
        j2.m(dVar.e());
        this.i.n(dVar.f());
        this.i.j(dVar.b());
        this.i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    /* JADX INFO: renamed from: L */
    public boolean getOwner() {
        this.i.e().i();
        return this.i.f().D(this.h.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    /* JADX INFO: renamed from: O6 */
    public boolean getIsEnded() {
        this.i.e().i();
        return this.i.f().D(this.h.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    /* JADX INFO: renamed from: Te */
    public String getOrderId() {
        this.i.e().i();
        return this.i.f().O(this.h.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.i.e().i();
        return this.i.f().O(this.h.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    public void g(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.i.f().a(this.h.i, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.h.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    public void ij(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'orderId' to null.");
            }
            this.i.f().a(this.h.e, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'orderId' to null.");
            }
            qVarF.b().O(this.h.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    public void u(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            this.i.f().a(this.h.k, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            qVarF.b().O(this.h.k, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.i.e().i();
        return this.i.f().H(this.h.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.i;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo, io.realm.G2
    public void zj(boolean z) {
        if (!this.i.g()) {
            this.i.e().i();
            this.i.f().x(this.h.h, z);
        } else if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            qVarF.b().I(this.h.h, qVarF.T(), z, true);
        }
    }
}
