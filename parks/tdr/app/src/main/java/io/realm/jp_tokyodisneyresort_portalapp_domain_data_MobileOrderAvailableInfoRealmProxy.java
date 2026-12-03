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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy extends MobileOrderAvailableInfo implements io.realm.internal.o, F2 {
    private static final OsObjectSchemaInfo f = in();
    private a d;
    private J<MobileOrderAvailableInfo> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("MobileOrderAvailableInfo");
            this.e = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.f = a("orderableFlag", "orderableFlag", osObjectSchemaInfoB);
            this.g = a("reasonForNotOrdering", "reasonForNotOrdering", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy() {
        this.e.k();
    }

    public static MobileOrderAvailableInfo en(M m, a aVar, MobileOrderAvailableInfo mobileOrderAvailableInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(mobileOrderAvailableInfo);
        if (oVar != null) {
            return (MobileOrderAvailableInfo) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(MobileOrderAvailableInfo.class), set);
        osObjectBuilder.n1(aVar.e, mobileOrderAvailableInfo.getTicketNo());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(mobileOrderAvailableInfo.getOrderableFlag()));
        osObjectBuilder.n1(aVar.g, mobileOrderAvailableInfo.getReasonForNotOrdering());
        jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_mobileorderavailableinforealmproxyOn = on(m, osObjectBuilder.o1());
        map.put(mobileOrderAvailableInfo, jp_tokyodisneyresort_portalapp_domain_data_mobileorderavailableinforealmproxyOn);
        return jp_tokyodisneyresort_portalapp_domain_data_mobileorderavailableinforealmproxyOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MobileOrderAvailableInfo fn(M m, a aVar, MobileOrderAvailableInfo mobileOrderAvailableInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((mobileOrderAvailableInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderAvailableInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableInfo;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return mobileOrderAvailableInfo;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(mobileOrderAvailableInfo);
        return z2 != null ? (MobileOrderAvailableInfo) z2 : en(m, aVar, mobileOrderAvailableInfo, z, map, set);
    }

    public static a gn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MobileOrderAvailableInfo hn(MobileOrderAvailableInfo mobileOrderAvailableInfo, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        MobileOrderAvailableInfo mobileOrderAvailableInfo2;
        if (i > i2 || mobileOrderAvailableInfo == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(mobileOrderAvailableInfo);
        if (aVar == null) {
            mobileOrderAvailableInfo2 = new MobileOrderAvailableInfo();
            map.put(mobileOrderAvailableInfo, new io.realm.internal.o.a<>(i, mobileOrderAvailableInfo2));
        } else {
            if (i >= aVar.a) {
                return (MobileOrderAvailableInfo) aVar.b;
            }
            MobileOrderAvailableInfo mobileOrderAvailableInfo3 = (MobileOrderAvailableInfo) aVar.b;
            aVar.a = i;
            mobileOrderAvailableInfo2 = mobileOrderAvailableInfo3;
        }
        mobileOrderAvailableInfo2.H(mobileOrderAvailableInfo.getTicketNo());
        mobileOrderAvailableInfo2.Vb(mobileOrderAvailableInfo.getOrderableFlag());
        mobileOrderAvailableInfo2.dc(mobileOrderAvailableInfo.getReasonForNotOrdering());
        return mobileOrderAvailableInfo2;
    }

    private static OsObjectSchemaInfo in() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "MobileOrderAvailableInfo", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "ticketNo", realmFieldType, false, false, true);
        bVar.b("", "orderableFlag", RealmFieldType.BOOLEAN, false, false, true);
        bVar.b("", "reasonForNotOrdering", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo jn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, MobileOrderAvailableInfo mobileOrderAvailableInfo, Map<Z, Long> map) {
        if ((mobileOrderAvailableInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderAvailableInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MobileOrderAvailableInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderAvailableInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mobileOrderAvailableInfo, Long.valueOf(jCreateRow));
        String ticketNo = mobileOrderAvailableInfo.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, mobileOrderAvailableInfo.getOrderableFlag(), false);
        String reasonForNotOrdering = mobileOrderAvailableInfo.getReasonForNotOrdering();
        if (reasonForNotOrdering != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, reasonForNotOrdering, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MobileOrderAvailableInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderAvailableInfo.class);
        while (it.hasNext()) {
            MobileOrderAvailableInfo mobileOrderAvailableInfo = (MobileOrderAvailableInfo) it.next();
            if (!map.containsKey(mobileOrderAvailableInfo)) {
                if ((mobileOrderAvailableInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderAvailableInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(mobileOrderAvailableInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mobileOrderAvailableInfo, Long.valueOf(jCreateRow));
                String ticketNo = mobileOrderAvailableInfo.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, mobileOrderAvailableInfo.getOrderableFlag(), false);
                String reasonForNotOrdering = mobileOrderAvailableInfo.getReasonForNotOrdering();
                if (reasonForNotOrdering != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, reasonForNotOrdering, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, MobileOrderAvailableInfo mobileOrderAvailableInfo, Map<Z, Long> map) {
        if ((mobileOrderAvailableInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderAvailableInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MobileOrderAvailableInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderAvailableInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mobileOrderAvailableInfo, Long.valueOf(jCreateRow));
        String ticketNo = mobileOrderAvailableInfo.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, mobileOrderAvailableInfo.getOrderableFlag(), false);
        String reasonForNotOrdering = mobileOrderAvailableInfo.getReasonForNotOrdering();
        if (reasonForNotOrdering != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, reasonForNotOrdering, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MobileOrderAvailableInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MobileOrderAvailableInfo.class);
        while (it.hasNext()) {
            MobileOrderAvailableInfo mobileOrderAvailableInfo = (MobileOrderAvailableInfo) it.next();
            if (!map.containsKey(mobileOrderAvailableInfo)) {
                if ((mobileOrderAvailableInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(mobileOrderAvailableInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mobileOrderAvailableInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(mobileOrderAvailableInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mobileOrderAvailableInfo, Long.valueOf(jCreateRow));
                String ticketNo = mobileOrderAvailableInfo.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, mobileOrderAvailableInfo.getOrderableFlag(), false);
                String reasonForNotOrdering = mobileOrderAvailableInfo.getReasonForNotOrdering();
                if (reasonForNotOrdering != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, reasonForNotOrdering, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy on(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(MobileOrderAvailableInfo.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_mobileorderavailableinforealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_MobileOrderAvailableInfoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_mobileorderavailableinforealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo, io.realm.F2
    public void H(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.e.f().a(this.d.e, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.d.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo, io.realm.F2
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<MobileOrderAvailableInfo> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo, io.realm.F2
    /* JADX INFO: renamed from: Ud */
    public boolean getOrderableFlag() {
        this.e.e().i();
        return this.e.f().D(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo, io.realm.F2
    public void Vb(boolean z) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().x(this.d.f, z);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().I(this.d.f, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo, io.realm.F2
    /* JADX INFO: renamed from: Zh */
    public String getReasonForNotOrdering() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo, io.realm.F2
    public void dc(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.g);
                return;
            } else {
                this.e.f().a(this.d.g, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
