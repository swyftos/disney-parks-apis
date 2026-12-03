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
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy extends NehopsHotelRoom implements io.realm.internal.o, I2 {
    private static final OsObjectSchemaInfo f = gn();
    private a d;
    private J<NehopsHotelRoom> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("NehopsHotelRoom");
            this.e = a("roomName", "roomName", osObjectSchemaInfoB);
            this.f = a("roomRepresentativeName", "roomRepresentativeName", osObjectSchemaInfoB);
            this.g = a("checkInDateTime", "checkInDateTime", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy() {
        this.e.k();
    }

    public static NehopsHotelRoom cn(M m, a aVar, NehopsHotelRoom nehopsHotelRoom, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(nehopsHotelRoom);
        if (oVar != null) {
            return (NehopsHotelRoom) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(NehopsHotelRoom.class), set);
        osObjectBuilder.n1(aVar.e, nehopsHotelRoom.getRoomName());
        osObjectBuilder.n1(aVar.f, nehopsHotelRoom.getRoomRepresentativeName());
        osObjectBuilder.d1(aVar.g, nehopsHotelRoom.getCheckInDateTime());
        jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy jp_tokyodisneyresort_portalapp_domain_data_nehopshotelroomrealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(nehopsHotelRoom, jp_tokyodisneyresort_portalapp_domain_data_nehopshotelroomrealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_nehopshotelroomrealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static NehopsHotelRoom dn(M m, a aVar, NehopsHotelRoom nehopsHotelRoom, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((nehopsHotelRoom instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(nehopsHotelRoom)) {
            io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelRoom;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return nehopsHotelRoom;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(nehopsHotelRoom);
        return z2 != null ? (NehopsHotelRoom) z2 : cn(m, aVar, nehopsHotelRoom, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static NehopsHotelRoom fn(NehopsHotelRoom nehopsHotelRoom, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        NehopsHotelRoom nehopsHotelRoom2;
        if (i > i2 || nehopsHotelRoom == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(nehopsHotelRoom);
        if (aVar == null) {
            nehopsHotelRoom2 = new NehopsHotelRoom();
            map.put(nehopsHotelRoom, new io.realm.internal.o.a<>(i, nehopsHotelRoom2));
        } else {
            if (i >= aVar.a) {
                return (NehopsHotelRoom) aVar.b;
            }
            NehopsHotelRoom nehopsHotelRoom3 = (NehopsHotelRoom) aVar.b;
            aVar.a = i;
            nehopsHotelRoom2 = nehopsHotelRoom3;
        }
        nehopsHotelRoom2.o5(nehopsHotelRoom.getRoomName());
        nehopsHotelRoom2.f9(nehopsHotelRoom.getRoomRepresentativeName());
        nehopsHotelRoom2.L4(nehopsHotelRoom.getCheckInDateTime());
        return nehopsHotelRoom2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "NehopsHotelRoom", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "roomName", realmFieldType, false, false, false);
        bVar.b("", "roomRepresentativeName", realmFieldType, false, false, true);
        bVar.b("", "checkInDateTime", RealmFieldType.DATE, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, NehopsHotelRoom nehopsHotelRoom, Map<Z, Long> map) {
        if ((nehopsHotelRoom instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(nehopsHotelRoom)) {
            io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelRoom;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(NehopsHotelRoom.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(NehopsHotelRoom.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(nehopsHotelRoom, Long.valueOf(jCreateRow));
        String roomName = nehopsHotelRoom.getRoomName();
        if (roomName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, roomName, false);
        }
        String roomRepresentativeName = nehopsHotelRoom.getRoomRepresentativeName();
        if (roomRepresentativeName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, roomRepresentativeName, false);
        }
        Date checkInDateTime = nehopsHotelRoom.getCheckInDateTime();
        if (checkInDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, checkInDateTime.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(NehopsHotelRoom.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(NehopsHotelRoom.class);
        while (it.hasNext()) {
            NehopsHotelRoom nehopsHotelRoom = (NehopsHotelRoom) it.next();
            if (!map.containsKey(nehopsHotelRoom)) {
                if ((nehopsHotelRoom instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(nehopsHotelRoom)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelRoom;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(nehopsHotelRoom, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(nehopsHotelRoom, Long.valueOf(jCreateRow));
                String roomName = nehopsHotelRoom.getRoomName();
                if (roomName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, roomName, false);
                }
                String roomRepresentativeName = nehopsHotelRoom.getRoomRepresentativeName();
                if (roomRepresentativeName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, roomRepresentativeName, false);
                }
                Date checkInDateTime = nehopsHotelRoom.getCheckInDateTime();
                if (checkInDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, checkInDateTime.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, NehopsHotelRoom nehopsHotelRoom, Map<Z, Long> map) {
        if ((nehopsHotelRoom instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(nehopsHotelRoom)) {
            io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelRoom;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(NehopsHotelRoom.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(NehopsHotelRoom.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(nehopsHotelRoom, Long.valueOf(jCreateRow));
        String roomName = nehopsHotelRoom.getRoomName();
        if (roomName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, roomName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String roomRepresentativeName = nehopsHotelRoom.getRoomRepresentativeName();
        if (roomRepresentativeName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, roomRepresentativeName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Date checkInDateTime = nehopsHotelRoom.getCheckInDateTime();
        if (checkInDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, checkInDateTime.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(NehopsHotelRoom.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(NehopsHotelRoom.class);
        while (it.hasNext()) {
            NehopsHotelRoom nehopsHotelRoom = (NehopsHotelRoom) it.next();
            if (!map.containsKey(nehopsHotelRoom)) {
                if ((nehopsHotelRoom instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(nehopsHotelRoom)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelRoom;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(nehopsHotelRoom, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(nehopsHotelRoom, Long.valueOf(jCreateRow));
                String roomName = nehopsHotelRoom.getRoomName();
                if (roomName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, roomName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String roomRepresentativeName = nehopsHotelRoom.getRoomRepresentativeName();
                if (roomRepresentativeName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, roomRepresentativeName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Date checkInDateTime = nehopsHotelRoom.getCheckInDateTime();
                if (checkInDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, checkInDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(NehopsHotelRoom.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy jp_tokyodisneyresort_portalapp_domain_data_nehopshotelroomrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_nehopshotelroomrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom, io.realm.I2
    /* JADX INFO: renamed from: I6 */
    public Date getCheckInDateTime() {
        this.e.e().i();
        if (this.e.f().k(this.d.g)) {
            return null;
        }
        return this.e.f().H(this.d.g);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<NehopsHotelRoom> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom, io.realm.I2
    public void L4(Date date) {
        if (!this.e.g()) {
            this.e.e().i();
            if (date == null) {
                this.e.f().n(this.d.g);
                return;
            } else {
                this.e.f().t(this.d.g, date);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (date == null) {
                qVarF.b().N(this.d.g, qVarF.T(), true);
            } else {
                qVarF.b().J(this.d.g, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom, io.realm.I2
    public void f9(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'roomRepresentativeName' to null.");
            }
            this.e.f().a(this.d.f, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'roomRepresentativeName' to null.");
            }
            qVarF.b().O(this.d.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom, io.realm.I2
    /* JADX INFO: renamed from: g5 */
    public String getRoomName() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom, io.realm.I2
    /* JADX INFO: renamed from: kl */
    public String getRoomRepresentativeName() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom, io.realm.I2
    public void o5(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.e);
                return;
            } else {
                this.e.f().a(this.d.e, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
