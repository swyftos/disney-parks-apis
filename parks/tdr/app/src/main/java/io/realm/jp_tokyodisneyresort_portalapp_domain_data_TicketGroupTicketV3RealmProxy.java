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
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy extends TicketGroupTicketV3 implements io.realm.internal.o, InterfaceC1585o4 {
    private static final OsObjectSchemaInfo g = in();
    private a e;
    private J<TicketGroupTicketV3> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("TicketGroupTicketV3");
            this.e = a("encryptTicketNo", "encryptTicketNo", osObjectSchemaInfoB);
            this.f = a("ticketOwnershipTypeValue", "ticketOwnershipTypeValue", osObjectSchemaInfoB);
            this.g = a("owner", "owner", osObjectSchemaInfoB);
            this.h = a("ticketInfo", "ticketInfo", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy() {
        this.f.k();
    }

    public static TicketGroupTicketV3 en(M m, a aVar, TicketGroupTicketV3 ticketGroupTicketV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(ticketGroupTicketV3);
        if (oVar != null) {
            return (TicketGroupTicketV3) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(TicketGroupTicketV3.class), set);
        osObjectBuilder.n1(aVar.e, ticketGroupTicketV3.getEncryptTicketNo());
        osObjectBuilder.n1(aVar.f, ticketGroupTicketV3.getTicketOwnershipTypeValue());
        osObjectBuilder.b1(aVar.g, Boolean.valueOf(ticketGroupTicketV3.getOwner()));
        jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketgroupticketv3realmproxyOn = on(m, osObjectBuilder.o1());
        map.put(ticketGroupTicketV3, jp_tokyodisneyresort_portalapp_domain_data_ticketgroupticketv3realmproxyOn);
        TicketInfoV7 ticketInfo = ticketGroupTicketV3.getTicketInfo();
        if (ticketInfo == null) {
            jp_tokyodisneyresort_portalapp_domain_data_ticketgroupticketv3realmproxyOn.gj(null);
            return jp_tokyodisneyresort_portalapp_domain_data_ticketgroupticketv3realmproxyOn;
        }
        TicketInfoV7 ticketInfoV7 = (TicketInfoV7) map.get(ticketInfo);
        if (ticketInfoV7 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_ticketgroupticketv3realmproxyOn.gj(ticketInfoV7);
            return jp_tokyodisneyresort_portalapp_domain_data_ticketgroupticketv3realmproxyOn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_ticketgroupticketv3realmproxyOn.gj(jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.to(m, (jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.a) m.Y().h(TicketInfoV7.class), ticketInfo, z, map, set));
        return jp_tokyodisneyresort_portalapp_domain_data_ticketgroupticketv3realmproxyOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketGroupTicketV3 fn(M m, a aVar, TicketGroupTicketV3 ticketGroupTicketV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((ticketGroupTicketV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupTicketV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupTicketV3;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return ticketGroupTicketV3;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(ticketGroupTicketV3);
        return z2 != null ? (TicketGroupTicketV3) z2 : en(m, aVar, ticketGroupTicketV3, z, map, set);
    }

    public static a gn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketGroupTicketV3 hn(TicketGroupTicketV3 ticketGroupTicketV3, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        TicketGroupTicketV3 ticketGroupTicketV4;
        if (i > i2 || ticketGroupTicketV3 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(ticketGroupTicketV3);
        if (aVar == null) {
            ticketGroupTicketV4 = new TicketGroupTicketV3();
            map.put(ticketGroupTicketV3, new io.realm.internal.o.a<>(i, ticketGroupTicketV4));
        } else {
            if (i >= aVar.a) {
                return (TicketGroupTicketV3) aVar.b;
            }
            TicketGroupTicketV3 ticketGroupTicketV5 = (TicketGroupTicketV3) aVar.b;
            aVar.a = i;
            ticketGroupTicketV4 = ticketGroupTicketV5;
        }
        ticketGroupTicketV4.c1(ticketGroupTicketV3.getEncryptTicketNo());
        ticketGroupTicketV4.g7(ticketGroupTicketV3.getTicketOwnershipTypeValue());
        ticketGroupTicketV4.I(ticketGroupTicketV3.getOwner());
        ticketGroupTicketV4.gj(jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.vo(ticketGroupTicketV3.getTicketInfo(), i + 1, i2, map));
        return ticketGroupTicketV4;
    }

    private static OsObjectSchemaInfo in() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "TicketGroupTicketV3", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "encryptTicketNo", realmFieldType, false, false, true);
        bVar.b("", "ticketOwnershipTypeValue", realmFieldType, false, false, true);
        bVar.b("", "owner", RealmFieldType.BOOLEAN, false, false, true);
        bVar.a("", "ticketInfo", RealmFieldType.OBJECT, "TicketInfoV7");
        return bVar.d();
    }

    public static OsObjectSchemaInfo jn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, TicketGroupTicketV3 ticketGroupTicketV3, Map<Z, Long> map) {
        if ((ticketGroupTicketV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupTicketV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupTicketV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketGroupTicketV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketGroupTicketV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketGroupTicketV3, Long.valueOf(jCreateRow));
        String encryptTicketNo = ticketGroupTicketV3.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
        }
        String ticketOwnershipTypeValue = ticketGroupTicketV3.getTicketOwnershipTypeValue();
        if (ticketOwnershipTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketOwnershipTypeValue, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, ticketGroupTicketV3.getOwner(), false);
        TicketInfoV7 ticketInfo = ticketGroupTicketV3.getTicketInfo();
        if (ticketInfo != null) {
            Long lValueOf = map.get(ticketInfo);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.yo(m, ticketInfo, map));
            }
            Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf.longValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketGroupTicketV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketGroupTicketV3.class);
        while (it.hasNext()) {
            TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) it.next();
            if (!map.containsKey(ticketGroupTicketV3)) {
                if ((ticketGroupTicketV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupTicketV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupTicketV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketGroupTicketV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketGroupTicketV3, Long.valueOf(jCreateRow));
                String encryptTicketNo = ticketGroupTicketV3.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
                }
                String ticketOwnershipTypeValue = ticketGroupTicketV3.getTicketOwnershipTypeValue();
                if (ticketOwnershipTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketOwnershipTypeValue, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, ticketGroupTicketV3.getOwner(), false);
                TicketInfoV7 ticketInfo = ticketGroupTicketV3.getTicketInfo();
                if (ticketInfo != null) {
                    Long lValueOf = map.get(ticketInfo);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.yo(m, ticketInfo, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf.longValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, TicketGroupTicketV3 ticketGroupTicketV3, Map<Z, Long> map) {
        if ((ticketGroupTicketV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupTicketV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupTicketV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketGroupTicketV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketGroupTicketV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketGroupTicketV3, Long.valueOf(jCreateRow));
        String encryptTicketNo = ticketGroupTicketV3.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String ticketOwnershipTypeValue = ticketGroupTicketV3.getTicketOwnershipTypeValue();
        if (ticketOwnershipTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketOwnershipTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, ticketGroupTicketV3.getOwner(), false);
        TicketInfoV7 ticketInfo = ticketGroupTicketV3.getTicketInfo();
        if (ticketInfo == null) {
            Table.nativeNullifyLink(nativePtr, aVar.h, jCreateRow);
            return jCreateRow;
        }
        Long lValueOf = map.get(ticketInfo);
        if (lValueOf == null) {
            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.Ao(m, ticketInfo, map));
        }
        Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf.longValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketGroupTicketV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketGroupTicketV3.class);
        while (it.hasNext()) {
            TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) it.next();
            if (!map.containsKey(ticketGroupTicketV3)) {
                if ((ticketGroupTicketV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketGroupTicketV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketGroupTicketV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketGroupTicketV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketGroupTicketV3, Long.valueOf(jCreateRow));
                String encryptTicketNo = ticketGroupTicketV3.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String ticketOwnershipTypeValue = ticketGroupTicketV3.getTicketOwnershipTypeValue();
                if (ticketOwnershipTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketOwnershipTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, ticketGroupTicketV3.getOwner(), false);
                TicketInfoV7 ticketInfo = ticketGroupTicketV3.getTicketInfo();
                if (ticketInfo != null) {
                    Long lValueOf = map.get(ticketInfo);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy.Ao(m, ticketInfo, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.h, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.h, jCreateRow);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy on(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(TicketGroupTicketV3.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketgroupticketv3realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_TicketGroupTicketV3RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_ticketgroupticketv3realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3, io.realm.InterfaceC1585o4
    /* JADX INFO: renamed from: F9 */
    public String getTicketOwnershipTypeValue() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3, io.realm.InterfaceC1585o4
    public void I(boolean z) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().x(this.e.g, z);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().I(this.e.g, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<TicketGroupTicketV3> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3, io.realm.InterfaceC1585o4
    /* JADX INFO: renamed from: L */
    public boolean getOwner() {
        this.f.e().i();
        return this.f.f().D(this.e.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3, io.realm.InterfaceC1585o4
    /* JADX INFO: renamed from: Xf */
    public TicketInfoV7 getTicketInfo() {
        this.f.e().i();
        if (this.f.f().N(this.e.h)) {
            return null;
        }
        return (TicketInfoV7) this.f.e().Q(TicketInfoV7.class, this.f.f().q(this.e.h), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3, io.realm.InterfaceC1585o4
    public void c1(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            this.f.f().a(this.e.e, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            qVarF.b().O(this.e.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3, io.realm.InterfaceC1585o4
    public void g7(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketOwnershipTypeValue' to null.");
            }
            this.f.f().a(this.e.f, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketOwnershipTypeValue' to null.");
            }
            qVarF.b().O(this.e.f, qVarF.T(), str, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3, io.realm.InterfaceC1585o4
    public void gj(TicketInfoV7 ticketInfoV7) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.f.e();
        if (!this.f.g()) {
            this.f.e().i();
            if (ticketInfoV7 == 0) {
                this.f.f().J(this.e.h);
                return;
            } else {
                this.f.b(ticketInfoV7);
                this.f.f().i(this.e.h, ((io.realm.internal.o) ticketInfoV7).wd().f().T());
                return;
            }
        }
        if (this.f.c()) {
            if (this.f.d().contains("ticketInfo")) {
                abstractC1490c0 = ticketInfoV7;
                return;
            }
            if (ticketInfoV7 != 0) {
                boolean zWm = AbstractC1490c0.Wm(ticketInfoV7);
                abstractC1490c0 = ticketInfoV7;
                if (!zWm) {
                    abstractC1490c0 = (TicketInfoV7) m.Z0(ticketInfoV7, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.f.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.e.h);
            } else {
                this.f.b(abstractC1490c0);
                qVarF.b().L(this.e.h, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3, io.realm.InterfaceC1585o4
    /* JADX INFO: renamed from: l1 */
    public String getEncryptTicketNo() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
