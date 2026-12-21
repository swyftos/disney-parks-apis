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
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy extends MobileOrderAvailableInfo implements io.realm.internal.o, J2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36217f = On();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f36218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private J<MobileOrderAvailableInfo> f36219e;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36220e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f36221f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f36222g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("MobileOrderAvailableInfo");
            this.f36220e = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.f36221f = a("orderableFlag", "orderableFlag", osObjectSchemaInfoB);
            this.f36222g = a("reasonForNotOrdering", "reasonForNotOrdering", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f36220e = aVar.f36220e;
            aVar2.f36221f = aVar.f36221f;
            aVar2.f36222g = aVar.f36222g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy() {
        this.f36219e.k();
    }

    public static MobileOrderAvailableInfo Kn(M m10, a aVar, MobileOrderAvailableInfo mobileOrderAvailableInfo, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(mobileOrderAvailableInfo);
        if (oVar != null) {
            return (MobileOrderAvailableInfo) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(MobileOrderAvailableInfo.class), set);
        osObjectBuilder.n1(aVar.f36220e, mobileOrderAvailableInfo.getTicketNo());
        osObjectBuilder.b1(aVar.f36221f, Boolean.valueOf(mobileOrderAvailableInfo.getOrderableFlag()));
        osObjectBuilder.n1(aVar.f36222g, mobileOrderAvailableInfo.getReasonForNotOrdering());
        jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_mobileorderavailableinforealmproxyUn = Un(m10, osObjectBuilder.o1());
        map.put(mobileOrderAvailableInfo, jp_tokyodisneyresort_portalapp_domain_data_mobileorderavailableinforealmproxyUn);
        return jp_tokyodisneyresort_portalapp_domain_data_mobileorderavailableinforealmproxyUn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MobileOrderAvailableInfo Ln(M m10, a aVar, MobileOrderAvailableInfo mobileOrderAvailableInfo, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((mobileOrderAvailableInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mobileOrderAvailableInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableInfo;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return mobileOrderAvailableInfo;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(mobileOrderAvailableInfo);
        return z11 != null ? (MobileOrderAvailableInfo) z11 : Kn(m10, aVar, mobileOrderAvailableInfo, z10, map, set);
    }

    public static a Mn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MobileOrderAvailableInfo Nn(MobileOrderAvailableInfo mobileOrderAvailableInfo, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        MobileOrderAvailableInfo mobileOrderAvailableInfo2;
        if (i10 > i11 || mobileOrderAvailableInfo == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(mobileOrderAvailableInfo);
        if (aVar == null) {
            mobileOrderAvailableInfo2 = new MobileOrderAvailableInfo();
            map.put(mobileOrderAvailableInfo, new io.realm.internal.o.a<>(i10, mobileOrderAvailableInfo2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (MobileOrderAvailableInfo) aVar.f34853b;
            }
            MobileOrderAvailableInfo mobileOrderAvailableInfo3 = (MobileOrderAvailableInfo) aVar.f34853b;
            aVar.f34852a = i10;
            mobileOrderAvailableInfo2 = mobileOrderAvailableInfo3;
        }
        mobileOrderAvailableInfo2.H(mobileOrderAvailableInfo.getTicketNo());
        mobileOrderAvailableInfo2.gc(mobileOrderAvailableInfo.getOrderableFlag());
        mobileOrderAvailableInfo2.pc(mobileOrderAvailableInfo.getReasonForNotOrdering());
        return mobileOrderAvailableInfo2;
    }

    private static OsObjectSchemaInfo On() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "MobileOrderAvailableInfo", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "ticketNo", realmFieldType, false, false, true);
        bVar.b("", "orderableFlag", RealmFieldType.BOOLEAN, false, false, true);
        bVar.b("", "reasonForNotOrdering", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Pn() {
        return f36217f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Qn(M m10, MobileOrderAvailableInfo mobileOrderAvailableInfo, Map<Z, Long> map) {
        if ((mobileOrderAvailableInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mobileOrderAvailableInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableInfo;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(MobileOrderAvailableInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MobileOrderAvailableInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mobileOrderAvailableInfo, Long.valueOf(jCreateRow));
        String ticketNo = mobileOrderAvailableInfo.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.f36220e, jCreateRow, ticketNo, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f36221f, jCreateRow, mobileOrderAvailableInfo.getOrderableFlag(), false);
        String reasonForNotOrdering = mobileOrderAvailableInfo.getReasonForNotOrdering();
        if (reasonForNotOrdering != null) {
            Table.nativeSetString(nativePtr, aVar.f36222g, jCreateRow, reasonForNotOrdering, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Rn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(MobileOrderAvailableInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MobileOrderAvailableInfo.class);
        while (it.hasNext()) {
            MobileOrderAvailableInfo mobileOrderAvailableInfo = (MobileOrderAvailableInfo) it.next();
            if (!map.containsKey(mobileOrderAvailableInfo)) {
                if ((mobileOrderAvailableInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mobileOrderAvailableInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableInfo;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(mobileOrderAvailableInfo, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mobileOrderAvailableInfo, Long.valueOf(jCreateRow));
                String ticketNo = mobileOrderAvailableInfo.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.f36220e, jCreateRow, ticketNo, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f36221f, jCreateRow, mobileOrderAvailableInfo.getOrderableFlag(), false);
                String reasonForNotOrdering = mobileOrderAvailableInfo.getReasonForNotOrdering();
                if (reasonForNotOrdering != null) {
                    Table.nativeSetString(nativePtr, aVar.f36222g, jCreateRow, reasonForNotOrdering, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Sn(M m10, MobileOrderAvailableInfo mobileOrderAvailableInfo, Map<Z, Long> map) {
        if ((mobileOrderAvailableInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mobileOrderAvailableInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableInfo;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(MobileOrderAvailableInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MobileOrderAvailableInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mobileOrderAvailableInfo, Long.valueOf(jCreateRow));
        String ticketNo = mobileOrderAvailableInfo.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.f36220e, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36220e, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f36221f, jCreateRow, mobileOrderAvailableInfo.getOrderableFlag(), false);
        String reasonForNotOrdering = mobileOrderAvailableInfo.getReasonForNotOrdering();
        if (reasonForNotOrdering != null) {
            Table.nativeSetString(nativePtr, aVar.f36222g, jCreateRow, reasonForNotOrdering, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f36222g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Tn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(MobileOrderAvailableInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MobileOrderAvailableInfo.class);
        while (it.hasNext()) {
            MobileOrderAvailableInfo mobileOrderAvailableInfo = (MobileOrderAvailableInfo) it.next();
            if (!map.containsKey(mobileOrderAvailableInfo)) {
                if ((mobileOrderAvailableInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mobileOrderAvailableInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableInfo;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(mobileOrderAvailableInfo, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mobileOrderAvailableInfo, Long.valueOf(jCreateRow));
                String ticketNo = mobileOrderAvailableInfo.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.f36220e, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36220e, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f36221f, jCreateRow, mobileOrderAvailableInfo.getOrderableFlag(), false);
                String reasonForNotOrdering = mobileOrderAvailableInfo.getReasonForNotOrdering();
                if (reasonForNotOrdering != null) {
                    Table.nativeSetString(nativePtr, aVar.f36222g, jCreateRow, reasonForNotOrdering, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36222g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy Un(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(MobileOrderAvailableInfo.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_mobileorderavailableinforealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_mobileorderavailableinforealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo, io.realm.J2
    public void H(String str) {
        if (!this.f36219e.g()) {
            this.f36219e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.f36219e.f().a(this.f36218d.f36220e, str);
            return;
        }
        if (this.f36219e.c()) {
            io.realm.internal.q qVarF = this.f36219e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.f36218d.f36220e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo, io.realm.J2
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.f36219e.e().i();
        return this.f36219e.f().O(this.f36218d.f36220e);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36219e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo, io.realm.J2
    public void gc(boolean z10) {
        if (!this.f36219e.g()) {
            this.f36219e.e().i();
            this.f36219e.f().x(this.f36218d.f36221f, z10);
        } else if (this.f36219e.c()) {
            io.realm.internal.q qVarF = this.f36219e.f();
            qVarF.b().I(this.f36218d.f36221f, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo, io.realm.J2
    /* JADX INFO: renamed from: ie */
    public boolean getOrderableFlag() {
        this.f36219e.e().i();
        return this.f36219e.f().D(this.f36218d.f36221f);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36219e != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36218d = (a) dVar.c();
        J<MobileOrderAvailableInfo> j10 = new J<>(this);
        this.f36219e = j10;
        j10.m(dVar.e());
        this.f36219e.n(dVar.f());
        this.f36219e.j(dVar.b());
        this.f36219e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo, io.realm.J2
    public void pc(String str) {
        if (!this.f36219e.g()) {
            this.f36219e.e().i();
            if (str == null) {
                this.f36219e.f().n(this.f36218d.f36222g);
                return;
            } else {
                this.f36219e.f().a(this.f36218d.f36222g, str);
                return;
            }
        }
        if (this.f36219e.c()) {
            io.realm.internal.q qVarF = this.f36219e.f();
            if (str == null) {
                qVarF.b().N(this.f36218d.f36222g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36218d.f36222g, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo, io.realm.J2
    /* JADX INFO: renamed from: vi */
    public String getReasonForNotOrdering() {
        this.f36219e.e().i();
        return this.f36219e.f().O(this.f36218d.f36222g);
    }
}
