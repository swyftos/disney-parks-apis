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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy extends NehopsHotelRoom implements io.realm.internal.o, M2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36260f = Mn();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f36261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private J<NehopsHotelRoom> f36262e;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36263e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f36264f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f36265g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("NehopsHotelRoom");
            this.f36263e = a("roomName", "roomName", osObjectSchemaInfoB);
            this.f36264f = a("roomRepresentativeName", "roomRepresentativeName", osObjectSchemaInfoB);
            this.f36265g = a("checkInDateTime", "checkInDateTime", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f36263e = aVar.f36263e;
            aVar2.f36264f = aVar.f36264f;
            aVar2.f36265g = aVar.f36265g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy() {
        this.f36262e.k();
    }

    public static NehopsHotelRoom In(M m10, a aVar, NehopsHotelRoom nehopsHotelRoom, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(nehopsHotelRoom);
        if (oVar != null) {
            return (NehopsHotelRoom) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(NehopsHotelRoom.class), set);
        osObjectBuilder.n1(aVar.f36263e, nehopsHotelRoom.getRoomName());
        osObjectBuilder.n1(aVar.f36264f, nehopsHotelRoom.getRoomRepresentativeName());
        osObjectBuilder.d1(aVar.f36265g, nehopsHotelRoom.getCheckInDateTime());
        jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy jp_tokyodisneyresort_portalapp_domain_data_nehopshotelroomrealmproxySn = Sn(m10, osObjectBuilder.o1());
        map.put(nehopsHotelRoom, jp_tokyodisneyresort_portalapp_domain_data_nehopshotelroomrealmproxySn);
        return jp_tokyodisneyresort_portalapp_domain_data_nehopshotelroomrealmproxySn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static NehopsHotelRoom Jn(M m10, a aVar, NehopsHotelRoom nehopsHotelRoom, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((nehopsHotelRoom instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(nehopsHotelRoom)) {
            io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelRoom;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return nehopsHotelRoom;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(nehopsHotelRoom);
        return z11 != null ? (NehopsHotelRoom) z11 : In(m10, aVar, nehopsHotelRoom, z10, map, set);
    }

    public static a Kn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static NehopsHotelRoom Ln(NehopsHotelRoom nehopsHotelRoom, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        NehopsHotelRoom nehopsHotelRoom2;
        if (i10 > i11 || nehopsHotelRoom == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(nehopsHotelRoom);
        if (aVar == null) {
            nehopsHotelRoom2 = new NehopsHotelRoom();
            map.put(nehopsHotelRoom, new io.realm.internal.o.a<>(i10, nehopsHotelRoom2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (NehopsHotelRoom) aVar.f34853b;
            }
            NehopsHotelRoom nehopsHotelRoom3 = (NehopsHotelRoom) aVar.f34853b;
            aVar.f34852a = i10;
            nehopsHotelRoom2 = nehopsHotelRoom3;
        }
        nehopsHotelRoom2.o5(nehopsHotelRoom.getRoomName());
        nehopsHotelRoom2.j9(nehopsHotelRoom.getRoomRepresentativeName());
        nehopsHotelRoom2.L4(nehopsHotelRoom.getCheckInDateTime());
        return nehopsHotelRoom2;
    }

    private static OsObjectSchemaInfo Mn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "NehopsHotelRoom", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "roomName", realmFieldType, false, false, false);
        bVar.b("", "roomRepresentativeName", realmFieldType, false, false, true);
        bVar.b("", "checkInDateTime", RealmFieldType.DATE, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Nn() {
        return f36260f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, NehopsHotelRoom nehopsHotelRoom, Map<Z, Long> map) {
        if ((nehopsHotelRoom instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(nehopsHotelRoom)) {
            io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelRoom;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(NehopsHotelRoom.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(NehopsHotelRoom.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(nehopsHotelRoom, Long.valueOf(jCreateRow));
        String roomName = nehopsHotelRoom.getRoomName();
        if (roomName != null) {
            Table.nativeSetString(nativePtr, aVar.f36263e, jCreateRow, roomName, false);
        }
        String roomRepresentativeName = nehopsHotelRoom.getRoomRepresentativeName();
        if (roomRepresentativeName != null) {
            Table.nativeSetString(nativePtr, aVar.f36264f, jCreateRow, roomRepresentativeName, false);
        }
        Date checkInDateTime = nehopsHotelRoom.getCheckInDateTime();
        if (checkInDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f36265g, jCreateRow, checkInDateTime.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(NehopsHotelRoom.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(NehopsHotelRoom.class);
        while (it.hasNext()) {
            NehopsHotelRoom nehopsHotelRoom = (NehopsHotelRoom) it.next();
            if (!map.containsKey(nehopsHotelRoom)) {
                if ((nehopsHotelRoom instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(nehopsHotelRoom)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelRoom;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(nehopsHotelRoom, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(nehopsHotelRoom, Long.valueOf(jCreateRow));
                String roomName = nehopsHotelRoom.getRoomName();
                if (roomName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36263e, jCreateRow, roomName, false);
                }
                String roomRepresentativeName = nehopsHotelRoom.getRoomRepresentativeName();
                if (roomRepresentativeName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36264f, jCreateRow, roomRepresentativeName, false);
                }
                Date checkInDateTime = nehopsHotelRoom.getCheckInDateTime();
                if (checkInDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f36265g, jCreateRow, checkInDateTime.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Qn(M m10, NehopsHotelRoom nehopsHotelRoom, Map<Z, Long> map) {
        if ((nehopsHotelRoom instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(nehopsHotelRoom)) {
            io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelRoom;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(NehopsHotelRoom.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(NehopsHotelRoom.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(nehopsHotelRoom, Long.valueOf(jCreateRow));
        String roomName = nehopsHotelRoom.getRoomName();
        if (roomName != null) {
            Table.nativeSetString(nativePtr, aVar.f36263e, jCreateRow, roomName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36263e, jCreateRow, false);
        }
        String roomRepresentativeName = nehopsHotelRoom.getRoomRepresentativeName();
        if (roomRepresentativeName != null) {
            Table.nativeSetString(nativePtr, aVar.f36264f, jCreateRow, roomRepresentativeName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36264f, jCreateRow, false);
        }
        Date checkInDateTime = nehopsHotelRoom.getCheckInDateTime();
        if (checkInDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f36265g, jCreateRow, checkInDateTime.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f36265g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Rn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(NehopsHotelRoom.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(NehopsHotelRoom.class);
        while (it.hasNext()) {
            NehopsHotelRoom nehopsHotelRoom = (NehopsHotelRoom) it.next();
            if (!map.containsKey(nehopsHotelRoom)) {
                if ((nehopsHotelRoom instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(nehopsHotelRoom)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) nehopsHotelRoom;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(nehopsHotelRoom, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(nehopsHotelRoom, Long.valueOf(jCreateRow));
                String roomName = nehopsHotelRoom.getRoomName();
                if (roomName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36263e, jCreateRow, roomName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36263e, jCreateRow, false);
                }
                String roomRepresentativeName = nehopsHotelRoom.getRoomRepresentativeName();
                if (roomRepresentativeName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36264f, jCreateRow, roomRepresentativeName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36264f, jCreateRow, false);
                }
                Date checkInDateTime = nehopsHotelRoom.getCheckInDateTime();
                if (checkInDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f36265g, jCreateRow, checkInDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36265g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy Sn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(NehopsHotelRoom.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy jp_tokyodisneyresort_portalapp_domain_data_nehopshotelroomrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelRoomRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_nehopshotelroomrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom, io.realm.M2
    /* JADX INFO: renamed from: I6 */
    public Date getCheckInDateTime() {
        this.f36262e.e().i();
        if (this.f36262e.f().k(this.f36261d.f36265g)) {
            return null;
        }
        return this.f36262e.f().H(this.f36261d.f36265g);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36262e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom, io.realm.M2
    public void L4(Date date) {
        if (!this.f36262e.g()) {
            this.f36262e.e().i();
            if (date == null) {
                this.f36262e.f().n(this.f36261d.f36265g);
                return;
            } else {
                this.f36262e.f().t(this.f36261d.f36265g, date);
                return;
            }
        }
        if (this.f36262e.c()) {
            io.realm.internal.q qVarF = this.f36262e.f();
            if (date == null) {
                qVarF.b().N(this.f36261d.f36265g, qVarF.S(), true);
            } else {
                qVarF.b().J(this.f36261d.f36265g, qVarF.S(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom, io.realm.M2
    /* JADX INFO: renamed from: Ml */
    public String getRoomRepresentativeName() {
        this.f36262e.e().i();
        return this.f36262e.f().O(this.f36261d.f36264f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom, io.realm.M2
    /* JADX INFO: renamed from: g5 */
    public String getRoomName() {
        this.f36262e.e().i();
        return this.f36262e.f().O(this.f36261d.f36263e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom, io.realm.M2
    public void j9(String str) {
        if (!this.f36262e.g()) {
            this.f36262e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'roomRepresentativeName' to null.");
            }
            this.f36262e.f().a(this.f36261d.f36264f, str);
            return;
        }
        if (this.f36262e.c()) {
            io.realm.internal.q qVarF = this.f36262e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'roomRepresentativeName' to null.");
            }
            qVarF.b().O(this.f36261d.f36264f, qVarF.S(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36262e != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36261d = (a) dVar.c();
        J<NehopsHotelRoom> j10 = new J<>(this);
        this.f36262e = j10;
        j10.m(dVar.e());
        this.f36262e.n(dVar.f());
        this.f36262e.j(dVar.b());
        this.f36262e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom, io.realm.M2
    public void o5(String str) {
        if (!this.f36262e.g()) {
            this.f36262e.e().i();
            if (str == null) {
                this.f36262e.f().n(this.f36261d.f36263e);
                return;
            } else {
                this.f36262e.f().a(this.f36261d.f36263e, str);
                return;
            }
        }
        if (this.f36262e.c()) {
            io.realm.internal.q qVarF = this.f36262e.f();
            if (str == null) {
                qVarF.b().N(this.f36261d.f36263e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36261d.f36263e, qVarF.S(), str, true);
            }
        }
    }
}
