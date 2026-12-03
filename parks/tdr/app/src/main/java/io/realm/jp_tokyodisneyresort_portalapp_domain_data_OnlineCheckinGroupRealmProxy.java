package io.realm;

import io.realm.exceptions.RealmException;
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
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy extends OnlineCheckinGroup implements io.realm.internal.o, L2 {
    private static final OsObjectSchemaInfo i = in();
    private a f;
    private J<OnlineCheckinGroup> g;
    private W<OnlineCheckinAssignedMember> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("OnlineCheckinGroup");
            this.e = a("reservationNumber", "reservationNumber", osObjectSchemaInfoB);
            this.f = a("roomSequenceNumber", "roomSequenceNumber", osObjectSchemaInfoB);
            this.g = a("maxAssignCount", "maxAssignCount", osObjectSchemaInfoB);
            this.h = a("reserver", "reserver", osObjectSchemaInfoB);
            this.i = a("onlineCheckinAssignedMembers", "onlineCheckinAssignedMembers", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy() {
        this.g.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x007d  */
    /* JADX WARN: Code duplicated, block: B:19:0x008b  */
    /* JADX WARN: Code duplicated, block: B:21:0x009a  */
    /* JADX WARN: Code duplicated, block: B:22:0x009e  */
    public static OnlineCheckinGroup en(M m, a aVar, OnlineCheckinGroup onlineCheckinGroup, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        W<OnlineCheckinAssignedMember> onlineCheckinAssignedMembers;
        W<OnlineCheckinAssignedMember> onlineCheckinAssignedMembers2;
        int i2;
        OnlineCheckinAssignedMember onlineCheckinAssignedMember;
        OnlineCheckinAssignedMember onlineCheckinAssignedMember2;
        io.realm.internal.o oVar = map.get(onlineCheckinGroup);
        if (oVar != null) {
            return (OnlineCheckinGroup) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(OnlineCheckinGroup.class), set);
        osObjectBuilder.n1(aVar.e, onlineCheckinGroup.getReservationNumber());
        osObjectBuilder.h1(aVar.f, Integer.valueOf(onlineCheckinGroup.getRoomSequenceNumber()));
        osObjectBuilder.h1(aVar.g, Integer.valueOf(onlineCheckinGroup.getMaxAssignCount()));
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxyOn = on(m, osObjectBuilder.o1());
        map.put(onlineCheckinGroup, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxyOn);
        OnlineCheckinReserver reserver = onlineCheckinGroup.getReserver();
        if (reserver != null) {
            OnlineCheckinReserver onlineCheckinReserver = (OnlineCheckinReserver) map.get(reserver);
            if (onlineCheckinReserver != null) {
                jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxyOn.Uf(onlineCheckinReserver);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxyOn.Uf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.gn(m2, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.a) m.Y().h(OnlineCheckinReserver.class), reserver, z2, map3, set2));
                map2 = map3;
            }
            onlineCheckinAssignedMembers = onlineCheckinGroup.getOnlineCheckinAssignedMembers();
            if (onlineCheckinAssignedMembers != null) {
                onlineCheckinAssignedMembers2 = jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxyOn.getOnlineCheckinAssignedMembers();
                onlineCheckinAssignedMembers2.clear();
                for (i2 = 0; i2 < onlineCheckinAssignedMembers.size(); i2++) {
                    onlineCheckinAssignedMember = onlineCheckinAssignedMembers.get(i2);
                    onlineCheckinAssignedMember2 = (OnlineCheckinAssignedMember) map2.get(onlineCheckinAssignedMember);
                    if (onlineCheckinAssignedMember2 != null) {
                        onlineCheckinAssignedMembers2.add(onlineCheckinAssignedMember2);
                    } else {
                        onlineCheckinAssignedMembers2.add(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.a) m2.Y().h(OnlineCheckinAssignedMember.class), onlineCheckinAssignedMember, z2, map2, set2));
                    }
                }
            }
            return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxyOn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxyOn.Uf(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        onlineCheckinAssignedMembers = onlineCheckinGroup.getOnlineCheckinAssignedMembers();
        if (onlineCheckinAssignedMembers != null) {
            onlineCheckinAssignedMembers2 = jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxyOn.getOnlineCheckinAssignedMembers();
            onlineCheckinAssignedMembers2.clear();
            while (i2 < onlineCheckinAssignedMembers.size()) {
                onlineCheckinAssignedMember = onlineCheckinAssignedMembers.get(i2);
                onlineCheckinAssignedMember2 = (OnlineCheckinAssignedMember) map2.get(onlineCheckinAssignedMember);
                if (onlineCheckinAssignedMember2 != null) {
                    onlineCheckinAssignedMembers2.add(onlineCheckinAssignedMember2);
                } else {
                    onlineCheckinAssignedMembers2.add(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.a) m2.Y().h(OnlineCheckinAssignedMember.class), onlineCheckinAssignedMember, z2, map2, set2));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxyOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinGroup fn(M m, a aVar, OnlineCheckinGroup onlineCheckinGroup, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((onlineCheckinGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGroup)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGroup;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return onlineCheckinGroup;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(onlineCheckinGroup);
        if (oVar2 != null) {
            return (OnlineCheckinGroup) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(OnlineCheckinGroup.class);
            long jI = tableN1.i(aVar.e, onlineCheckinGroup.getReservationNumber());
            if (jI == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jI), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy();
                    map.put(onlineCheckinGroup, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxy);
                    dVar.a();
                    z2 = z;
                } catch (Throwable th) {
                    dVar.a();
                    throw th;
                }
            }
        } else {
            z2 = z;
        }
        return z2 ? pn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxy, onlineCheckinGroup, map, set) : en(m, aVar, onlineCheckinGroup, z, map, set);
    }

    public static a gn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinGroup hn(OnlineCheckinGroup onlineCheckinGroup, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        OnlineCheckinGroup onlineCheckinGroup2;
        if (i2 > i3 || onlineCheckinGroup == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(onlineCheckinGroup);
        if (aVar == null) {
            onlineCheckinGroup2 = new OnlineCheckinGroup();
            map.put(onlineCheckinGroup, new io.realm.internal.o.a<>(i2, onlineCheckinGroup2));
        } else {
            if (i2 >= aVar.a) {
                return (OnlineCheckinGroup) aVar.b;
            }
            OnlineCheckinGroup onlineCheckinGroup3 = (OnlineCheckinGroup) aVar.b;
            aVar.a = i2;
            onlineCheckinGroup2 = onlineCheckinGroup3;
        }
        onlineCheckinGroup2.Rc(onlineCheckinGroup.getReservationNumber());
        onlineCheckinGroup2.Fc(onlineCheckinGroup.getRoomSequenceNumber());
        onlineCheckinGroup2.r8(onlineCheckinGroup.getMaxAssignCount());
        int i4 = i2 + 1;
        onlineCheckinGroup2.Uf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.in(onlineCheckinGroup.getReserver(), i4, i3, map));
        if (i2 == i3) {
            onlineCheckinGroup2.aa(null);
            return onlineCheckinGroup2;
        }
        W<OnlineCheckinAssignedMember> onlineCheckinAssignedMembers = onlineCheckinGroup.getOnlineCheckinAssignedMembers();
        W<OnlineCheckinAssignedMember> w = new W<>();
        onlineCheckinGroup2.aa(w);
        int size = onlineCheckinAssignedMembers.size();
        for (int i9 = 0; i9 < size; i9++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.kn(onlineCheckinAssignedMembers.get(i9), i4, i3, map));
        }
        return onlineCheckinGroup2;
    }

    private static OsObjectSchemaInfo in() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "OnlineCheckinGroup", false, 5, 0);
        bVar.b("", "reservationNumber", RealmFieldType.STRING, true, false, true);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "roomSequenceNumber", realmFieldType, false, false, true);
        bVar.b("", "maxAssignCount", realmFieldType, false, false, true);
        bVar.a("", "reserver", RealmFieldType.OBJECT, "OnlineCheckinReserver");
        bVar.a("", "onlineCheckinAssignedMembers", RealmFieldType.LIST, "OnlineCheckinAssignedMember");
        return bVar.d();
    }

    public static OsObjectSchemaInfo jn() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, OnlineCheckinGroup onlineCheckinGroup, Map<Z, Long> map) {
        if ((onlineCheckinGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGroup)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGroup;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinGroup.class);
        long j = aVar.e;
        String reservationNumber = onlineCheckinGroup.getReservationNumber();
        long jNativeFindFirstString = reservationNumber != null ? Table.nativeFindFirstString(nativePtr, j, reservationNumber) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, reservationNumber);
        } else {
            Table.Q(reservationNumber);
        }
        long j2 = jNativeFindFirstString;
        map.put(onlineCheckinGroup, Long.valueOf(j2));
        Table.nativeSetLong(nativePtr, aVar.f, j2, onlineCheckinGroup.getRoomSequenceNumber(), false);
        Table.nativeSetLong(nativePtr, aVar.g, j2, onlineCheckinGroup.getMaxAssignCount(), false);
        OnlineCheckinReserver reserver = onlineCheckinGroup.getReserver();
        if (reserver != null) {
            Long lValueOf = map.get(reserver);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.ln(m, reserver, map));
            }
            Table.nativeSetLink(nativePtr, aVar.h, j2, lValueOf.longValue(), false);
        }
        W<OnlineCheckinAssignedMember> onlineCheckinAssignedMembers = onlineCheckinGroup.getOnlineCheckinAssignedMembers();
        if (onlineCheckinAssignedMembers != null) {
            OsList osList = new OsList(tableN1.v(j2), aVar.i);
            for (OnlineCheckinAssignedMember onlineCheckinAssignedMember : onlineCheckinAssignedMembers) {
                Long lValueOf2 = map.get(onlineCheckinAssignedMember);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.nn(m, onlineCheckinAssignedMember, map));
                }
                osList.k(lValueOf2.longValue());
            }
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckinGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinGroup.class);
        long j = aVar.e;
        while (it.hasNext()) {
            OnlineCheckinGroup onlineCheckinGroup = (OnlineCheckinGroup) it.next();
            if (!map.containsKey(onlineCheckinGroup)) {
                if ((onlineCheckinGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGroup)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGroup;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinGroup, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String reservationNumber = onlineCheckinGroup.getReservationNumber();
                long jNativeFindFirstString = reservationNumber != null ? Table.nativeFindFirstString(nativePtr, j, reservationNumber) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, reservationNumber);
                } else {
                    Table.Q(reservationNumber);
                }
                long j2 = jNativeFindFirstString;
                map.put(onlineCheckinGroup, Long.valueOf(j2));
                Table.nativeSetLong(nativePtr, aVar.f, j2, onlineCheckinGroup.getRoomSequenceNumber(), false);
                Table.nativeSetLong(nativePtr, aVar.g, j2, onlineCheckinGroup.getMaxAssignCount(), false);
                OnlineCheckinReserver reserver = onlineCheckinGroup.getReserver();
                if (reserver != null) {
                    Long lValueOf = map.get(reserver);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.ln(m, reserver, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.h, j2, lValueOf.longValue(), false);
                }
                W<OnlineCheckinAssignedMember> onlineCheckinAssignedMembers = onlineCheckinGroup.getOnlineCheckinAssignedMembers();
                if (onlineCheckinAssignedMembers != null) {
                    OsList osList = new OsList(tableN1.v(j2), aVar.i);
                    for (OnlineCheckinAssignedMember onlineCheckinAssignedMember : onlineCheckinAssignedMembers) {
                        Long lValueOf2 = map.get(onlineCheckinAssignedMember);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.nn(m, onlineCheckinAssignedMember, map));
                        }
                        osList.k(lValueOf2.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, OnlineCheckinGroup onlineCheckinGroup, Map<Z, Long> map) {
        if ((onlineCheckinGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGroup)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGroup;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinGroup.class);
        long j = aVar.e;
        String reservationNumber = onlineCheckinGroup.getReservationNumber();
        long jNativeFindFirstString = reservationNumber != null ? Table.nativeFindFirstString(nativePtr, j, reservationNumber) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, reservationNumber);
        }
        long j2 = jNativeFindFirstString;
        map.put(onlineCheckinGroup, Long.valueOf(j2));
        Table.nativeSetLong(nativePtr, aVar.f, j2, onlineCheckinGroup.getRoomSequenceNumber(), false);
        Table.nativeSetLong(nativePtr, aVar.g, j2, onlineCheckinGroup.getMaxAssignCount(), false);
        OnlineCheckinReserver reserver = onlineCheckinGroup.getReserver();
        if (reserver != null) {
            Long lValueOf = map.get(reserver);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.nn(m, reserver, map));
            }
            Table.nativeSetLink(nativePtr, aVar.h, j2, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.h, j2);
        }
        OsList osList = new OsList(tableN1.v(j2), aVar.i);
        W<OnlineCheckinAssignedMember> onlineCheckinAssignedMembers = onlineCheckinGroup.getOnlineCheckinAssignedMembers();
        if (onlineCheckinAssignedMembers == null || onlineCheckinAssignedMembers.size() != osList.Y()) {
            osList.K();
            if (onlineCheckinAssignedMembers != null) {
                for (OnlineCheckinAssignedMember onlineCheckinAssignedMember : onlineCheckinAssignedMembers) {
                    Long lValueOf2 = map.get(onlineCheckinAssignedMember);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.pn(m, onlineCheckinAssignedMember, map));
                    }
                    osList.k(lValueOf2.longValue());
                }
            }
        } else {
            int size = onlineCheckinAssignedMembers.size();
            for (int i2 = 0; i2 < size; i2++) {
                OnlineCheckinAssignedMember onlineCheckinAssignedMember2 = onlineCheckinAssignedMembers.get(i2);
                Long lValueOf3 = map.get(onlineCheckinAssignedMember2);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.pn(m, onlineCheckinAssignedMember2, map));
                }
                osList.V(i2, lValueOf3.longValue());
            }
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        a aVar;
        Table table;
        long j;
        Table tableN1 = m.n1(OnlineCheckinGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar2 = (a) m.Y().h(OnlineCheckinGroup.class);
        long j2 = aVar2.e;
        while (it.hasNext()) {
            OnlineCheckinGroup onlineCheckinGroup = (OnlineCheckinGroup) it.next();
            if (!map.containsKey(onlineCheckinGroup)) {
                if ((onlineCheckinGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGroup)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGroup;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinGroup, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String reservationNumber = onlineCheckinGroup.getReservationNumber();
                long jNativeFindFirstString = reservationNumber != null ? Table.nativeFindFirstString(nativePtr, j2, reservationNumber) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j2, reservationNumber);
                }
                long j3 = jNativeFindFirstString;
                map.put(onlineCheckinGroup, Long.valueOf(j3));
                Table.nativeSetLong(nativePtr, aVar2.f, j3, onlineCheckinGroup.getRoomSequenceNumber(), false);
                Table.nativeSetLong(nativePtr, aVar2.g, j3, onlineCheckinGroup.getMaxAssignCount(), false);
                OnlineCheckinReserver reserver = onlineCheckinGroup.getReserver();
                if (reserver != null) {
                    Long lValueOf = map.get(reserver);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.nn(m, reserver, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar2.h, j3, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar2.h, j3);
                }
                OsList osList = new OsList(tableN1.v(j3), aVar2.i);
                W<OnlineCheckinAssignedMember> onlineCheckinAssignedMembers = onlineCheckinGroup.getOnlineCheckinAssignedMembers();
                if (onlineCheckinAssignedMembers == null || onlineCheckinAssignedMembers.size() != osList.Y()) {
                    aVar = aVar2;
                    table = tableN1;
                    j = nativePtr;
                    osList.K();
                    if (onlineCheckinAssignedMembers != null) {
                        for (OnlineCheckinAssignedMember onlineCheckinAssignedMember : onlineCheckinAssignedMembers) {
                            Long lValueOf2 = map.get(onlineCheckinAssignedMember);
                            if (lValueOf2 == null) {
                                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.pn(m, onlineCheckinAssignedMember, map));
                            }
                            osList.k(lValueOf2.longValue());
                        }
                    }
                } else {
                    int size = onlineCheckinAssignedMembers.size();
                    int i2 = 0;
                    while (i2 < size) {
                        OnlineCheckinAssignedMember onlineCheckinAssignedMember2 = onlineCheckinAssignedMembers.get(i2);
                        Long lValueOf3 = map.get(onlineCheckinAssignedMember2);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.pn(m, onlineCheckinAssignedMember2, map));
                        }
                        osList.V(i2, lValueOf3.longValue());
                        i2++;
                        tableN1 = tableN1;
                        aVar2 = aVar2;
                        nativePtr = nativePtr;
                    }
                    aVar = aVar2;
                    table = tableN1;
                    j = nativePtr;
                }
                tableN1 = table;
                aVar2 = aVar;
                nativePtr = j;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy on(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(OnlineCheckinGroup.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckingrouprealmproxy;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006b  */
    /* JADX WARN: Code duplicated, block: B:15:0x0077  */
    /* JADX WARN: Code duplicated, block: B:17:0x0086  */
    /* JADX WARN: Code duplicated, block: B:18:0x008a  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a8  */
    static OnlineCheckinGroup pn(M m, a aVar, OnlineCheckinGroup onlineCheckinGroup, OnlineCheckinGroup onlineCheckinGroup2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        W<OnlineCheckinAssignedMember> onlineCheckinAssignedMembers;
        W w;
        int i2;
        OnlineCheckinAssignedMember onlineCheckinAssignedMember;
        OnlineCheckinAssignedMember onlineCheckinAssignedMember2;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(OnlineCheckinGroup.class), set);
        osObjectBuilder.n1(aVar.e, onlineCheckinGroup2.getReservationNumber());
        osObjectBuilder.h1(aVar.f, Integer.valueOf(onlineCheckinGroup2.getRoomSequenceNumber()));
        osObjectBuilder.h1(aVar.g, Integer.valueOf(onlineCheckinGroup2.getMaxAssignCount()));
        OnlineCheckinReserver reserver = onlineCheckinGroup2.getReserver();
        if (reserver != null) {
            OnlineCheckinReserver onlineCheckinReserver = (OnlineCheckinReserver) map.get(reserver);
            if (onlineCheckinReserver != null) {
                osObjectBuilder.l1(aVar.h, onlineCheckinReserver);
            } else {
                m2 = m;
                map2 = map;
                set2 = set;
                osObjectBuilder.l1(aVar.h, jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.gn(m2, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy.a) m.Y().h(OnlineCheckinReserver.class), reserver, true, map2, set2));
            }
            onlineCheckinAssignedMembers = onlineCheckinGroup2.getOnlineCheckinAssignedMembers();
            if (onlineCheckinAssignedMembers != null) {
                w = new W();
                for (i2 = 0; i2 < onlineCheckinAssignedMembers.size(); i2++) {
                    onlineCheckinAssignedMember = onlineCheckinAssignedMembers.get(i2);
                    onlineCheckinAssignedMember2 = (OnlineCheckinAssignedMember) map2.get(onlineCheckinAssignedMember);
                    if (onlineCheckinAssignedMember2 != null) {
                        w.add(onlineCheckinAssignedMember2);
                    } else {
                        w.add(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.a) m2.Y().h(OnlineCheckinAssignedMember.class), onlineCheckinAssignedMember, true, map2, set2));
                    }
                }
                osObjectBuilder.m1(aVar.i, w);
            } else {
                osObjectBuilder.m1(aVar.i, new W());
            }
            osObjectBuilder.p1();
            return onlineCheckinGroup;
        }
        osObjectBuilder.k1(aVar.h);
        m2 = m;
        map2 = map;
        set2 = set;
        onlineCheckinAssignedMembers = onlineCheckinGroup2.getOnlineCheckinAssignedMembers();
        if (onlineCheckinAssignedMembers != null) {
            w = new W();
            while (i2 < onlineCheckinAssignedMembers.size()) {
                onlineCheckinAssignedMember = onlineCheckinAssignedMembers.get(i2);
                onlineCheckinAssignedMember2 = (OnlineCheckinAssignedMember) map2.get(onlineCheckinAssignedMember);
                if (onlineCheckinAssignedMember2 != null) {
                    w.add(onlineCheckinAssignedMember2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy.a) m2.Y().h(OnlineCheckinAssignedMember.class), onlineCheckinAssignedMember, true, map2, set2));
                }
            }
            osObjectBuilder.m1(aVar.i, w);
        } else {
            osObjectBuilder.m1(aVar.i, new W());
        }
        osObjectBuilder.p1();
        return onlineCheckinGroup;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup, io.realm.L2
    public void Fc(int i2) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().j(this.f.f, i2);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().M(this.f.f, qVarF.T(), i2, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup, io.realm.L2
    /* JADX INFO: renamed from: J8 */
    public W<OnlineCheckinAssignedMember> getOnlineCheckinAssignedMembers() {
        this.g.e().i();
        W<OnlineCheckinAssignedMember> w = this.h;
        if (w != null) {
            return w;
        }
        W<OnlineCheckinAssignedMember> w2 = new W<>(OnlineCheckinAssignedMember.class, this.g.f().G(this.f.i), this.g.e());
        this.h = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<OnlineCheckinGroup> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup, io.realm.L2
    /* JADX INFO: renamed from: Mg */
    public int getRoomSequenceNumber() {
        this.g.e().i();
        return (int) this.g.f().E(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup, io.realm.L2
    public void Rc(String str) {
        if (this.g.g()) {
            return;
        }
        this.g.e().i();
        throw new RealmException("Primary key field 'reservationNumber' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup, io.realm.L2
    /* JADX INFO: renamed from: T6 */
    public int getMaxAssignCount() {
        this.g.e().i();
        return (int) this.g.f().E(this.f.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup, io.realm.L2
    public void Uf(OnlineCheckinReserver onlineCheckinReserver) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.g.e();
        if (!this.g.g()) {
            this.g.e().i();
            if (onlineCheckinReserver == 0) {
                this.g.f().J(this.f.h);
                return;
            } else {
                this.g.b(onlineCheckinReserver);
                this.g.f().i(this.f.h, ((io.realm.internal.o) onlineCheckinReserver).wd().f().T());
                return;
            }
        }
        if (this.g.c()) {
            if (this.g.d().contains("reserver")) {
                abstractC1490c0 = onlineCheckinReserver;
                return;
            }
            if (onlineCheckinReserver != 0) {
                boolean zWm = AbstractC1490c0.Wm(onlineCheckinReserver);
                abstractC1490c0 = onlineCheckinReserver;
                if (!zWm) {
                    abstractC1490c0 = (OnlineCheckinReserver) m.Z0(onlineCheckinReserver, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.g.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.f.h);
            } else {
                this.g.b(abstractC1490c0);
                qVarF.b().L(this.f.h, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup, io.realm.L2
    /* JADX INFO: renamed from: Xi */
    public OnlineCheckinReserver getReserver() {
        this.g.e().i();
        if (this.g.f().N(this.f.h)) {
            return null;
        }
        return (OnlineCheckinReserver) this.g.e().Q(OnlineCheckinReserver.class, this.g.f().q(this.f.h), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup, io.realm.L2
    public void aa(W<OnlineCheckinAssignedMember> w) {
        int i2 = 0;
        if (this.g.g()) {
            if (!this.g.c() || this.g.d().contains("onlineCheckinAssignedMembers")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.g.e();
                W<OnlineCheckinAssignedMember> w2 = new W<>();
                for (OnlineCheckinAssignedMember onlineCheckinAssignedMember : w) {
                    if (onlineCheckinAssignedMember == null || AbstractC1490c0.Wm(onlineCheckinAssignedMember)) {
                        w2.add(onlineCheckinAssignedMember);
                    } else {
                        w2.add((OnlineCheckinAssignedMember) m.Z0(onlineCheckinAssignedMember, new EnumC1610u[0]));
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
                Z z = (OnlineCheckinAssignedMember) w.get(i2);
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
            Z z2 = (OnlineCheckinAssignedMember) w.get(i2);
            this.g.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i2++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup, io.realm.L2
    public void r8(int i2) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().j(this.f.g, i2);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().M(this.f.g, qVarF.T(), i2, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup, io.realm.L2
    /* JADX INFO: renamed from: xh */
    public String getReservationNumber() {
        this.g.e().i();
        return this.g.f().O(this.f.e);
    }
}
