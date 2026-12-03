package io.realm;

import io.realm.internal.OsList;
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
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoom;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomOption;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy extends HotelRoom implements io.realm.internal.o, InterfaceC1638z2 {
    private static final OsObjectSchemaInfo h = hn();
    private a e;
    private J<HotelRoom> f;
    private W<HotelRoomOption> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("HotelRoom");
            this.e = a("roomName", "roomName", osObjectSchemaInfoB);
            this.f = a("representativeName", "representativeName", osObjectSchemaInfoB);
            this.g = a("options", "options", osObjectSchemaInfoB);
            this.h = a("checkInDateTime", "checkInDateTime", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy() {
        this.f.k();
    }

    public static HotelRoom dn(M m, a aVar, HotelRoom hotelRoom, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(hotelRoom);
        if (z3 != null) {
            return (HotelRoom) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(HotelRoom.class), set);
        osObjectBuilder.n1(aVar.e, hotelRoom.getRoomName());
        osObjectBuilder.n1(aVar.f, hotelRoom.getRepresentativeName());
        osObjectBuilder.d1(aVar.h, hotelRoom.getCheckInDateTime());
        jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy jp_tokyodisneyresort_portalapp_domain_data_hotelroomrealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(hotelRoom, jp_tokyodisneyresort_portalapp_domain_data_hotelroomrealmproxyNn);
        W<HotelRoomOption> options = hotelRoom.getOptions();
        if (options != null) {
            W<HotelRoomOption> options2 = jp_tokyodisneyresort_portalapp_domain_data_hotelroomrealmproxyNn.getOptions();
            options2.clear();
            int i = 0;
            while (i < options.size()) {
                HotelRoomOption hotelRoomOption = options.get(i);
                HotelRoomOption hotelRoomOption2 = (HotelRoomOption) map.get(hotelRoomOption);
                if (hotelRoomOption2 != null) {
                    options2.add(hotelRoomOption2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    options2.add(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.an(m2, (jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.a) m.Y().h(HotelRoomOption.class), hotelRoomOption, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_hotelroomrealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HotelRoom en(M m, a aVar, HotelRoom hotelRoom, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((hotelRoom instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoom)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoom;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return hotelRoom;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(hotelRoom);
        return z2 != null ? (HotelRoom) z2 : dn(m, aVar, hotelRoom, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HotelRoom gn(HotelRoom hotelRoom, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        HotelRoom hotelRoom2;
        if (i > i2 || hotelRoom == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(hotelRoom);
        if (aVar == null) {
            hotelRoom2 = new HotelRoom();
            map.put(hotelRoom, new io.realm.internal.o.a<>(i, hotelRoom2));
        } else {
            if (i >= aVar.a) {
                return (HotelRoom) aVar.b;
            }
            HotelRoom hotelRoom3 = (HotelRoom) aVar.b;
            aVar.a = i;
            hotelRoom2 = hotelRoom3;
        }
        hotelRoom2.o5(hotelRoom.getRoomName());
        hotelRoom2.S9(hotelRoom.getRepresentativeName());
        if (i == i2) {
            hotelRoom2.W4(null);
        } else {
            W<HotelRoomOption> options = hotelRoom.getOptions();
            W<HotelRoomOption> w = new W<>();
            hotelRoom2.W4(w);
            int i3 = i + 1;
            int size = options.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.cn(options.get(i4), i3, i2, map));
            }
        }
        hotelRoom2.L4(hotelRoom.getCheckInDateTime());
        return hotelRoom2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "HotelRoom", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "roomName", realmFieldType, false, false, false);
        bVar.b("", "representativeName", realmFieldType, false, false, false);
        bVar.a("", "options", RealmFieldType.LIST, "HotelRoomOption");
        bVar.b("", "checkInDateTime", RealmFieldType.DATE, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, HotelRoom hotelRoom, Map<Z, Long> map) {
        if ((hotelRoom instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoom)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoom;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(HotelRoom.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoom.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(hotelRoom, Long.valueOf(jCreateRow));
        String roomName = hotelRoom.getRoomName();
        if (roomName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, roomName, false);
        }
        String representativeName = hotelRoom.getRepresentativeName();
        if (representativeName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, representativeName, false);
        }
        W<HotelRoomOption> options = hotelRoom.getOptions();
        if (options != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
            for (HotelRoomOption hotelRoomOption : options) {
                Long lValueOf = map.get(hotelRoomOption);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.fn(m, hotelRoomOption, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        Date checkInDateTime = hotelRoom.getCheckInDateTime();
        if (checkInDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, checkInDateTime.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(HotelRoom.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoom.class);
        while (it.hasNext()) {
            HotelRoom hotelRoom = (HotelRoom) it.next();
            if (!map.containsKey(hotelRoom)) {
                if ((hotelRoom instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoom)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) hotelRoom;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(hotelRoom, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(hotelRoom, Long.valueOf(jCreateRow));
                String roomName = hotelRoom.getRoomName();
                if (roomName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, roomName, false);
                }
                String representativeName = hotelRoom.getRepresentativeName();
                if (representativeName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, representativeName, false);
                }
                W<HotelRoomOption> options = hotelRoom.getOptions();
                if (options != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
                    for (HotelRoomOption hotelRoomOption : options) {
                        Long lValueOf = map.get(hotelRoomOption);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.fn(m, hotelRoomOption, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                Date checkInDateTime = hotelRoom.getCheckInDateTime();
                if (checkInDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, checkInDateTime.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, HotelRoom hotelRoom, Map<Z, Long> map) {
        if ((hotelRoom instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoom)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoom;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(HotelRoom.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoom.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(hotelRoom, Long.valueOf(jCreateRow));
        String roomName = hotelRoom.getRoomName();
        if (roomName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, roomName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String representativeName = hotelRoom.getRepresentativeName();
        if (representativeName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, representativeName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
        W<HotelRoomOption> options = hotelRoom.getOptions();
        if (options == null || options.size() != osList.Y()) {
            osList.K();
            if (options != null) {
                for (HotelRoomOption hotelRoomOption : options) {
                    Long lValueOf = map.get(hotelRoomOption);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.hn(m, hotelRoomOption, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = options.size();
            for (int i = 0; i < size; i++) {
                HotelRoomOption hotelRoomOption2 = options.get(i);
                Long lValueOf2 = map.get(hotelRoomOption2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.hn(m, hotelRoomOption2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        Date checkInDateTime = hotelRoom.getCheckInDateTime();
        if (checkInDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, checkInDateTime.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        Table tableN1 = m.n1(HotelRoom.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoom.class);
        while (it.hasNext()) {
            HotelRoom hotelRoom = (HotelRoom) it.next();
            if (!map.containsKey(hotelRoom)) {
                if ((hotelRoom instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoom)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) hotelRoom;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(hotelRoom, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(hotelRoom, Long.valueOf(jCreateRow));
                String roomName = hotelRoom.getRoomName();
                if (roomName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, roomName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String representativeName = hotelRoom.getRepresentativeName();
                if (representativeName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, representativeName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
                W<HotelRoomOption> options = hotelRoom.getOptions();
                if (options == null || options.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                    osList.K();
                    if (options != null) {
                        for (HotelRoomOption hotelRoomOption : options) {
                            Long lValueOf = map.get(hotelRoomOption);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.hn(m, hotelRoomOption, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = options.size();
                    int i = 0;
                    while (i < size) {
                        HotelRoomOption hotelRoomOption2 = options.get(i);
                        Long lValueOf2 = map.get(hotelRoomOption2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy.hn(m, hotelRoomOption2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        options = options;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        jCreateRow = jCreateRow;
                    }
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                }
                Date checkInDateTime = hotelRoom.getCheckInDateTime();
                if (checkInDateTime != null) {
                    nativePtr = j;
                    Table.nativeSetTimestamp(nativePtr, aVar.h, j2, checkInDateTime.getTime(), false);
                } else {
                    nativePtr = j;
                    Table.nativeSetNull(nativePtr, aVar.h, j2, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(HotelRoom.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy jp_tokyodisneyresort_portalapp_domain_data_hotelroomrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_HotelRoomRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_hotelroomrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoom, io.realm.InterfaceC1638z2
    /* JADX INFO: renamed from: I6 */
    public Date getCheckInDateTime() {
        this.f.e().i();
        if (this.f.f().k(this.e.h)) {
            return null;
        }
        return this.f.f().H(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoom, io.realm.InterfaceC1638z2
    /* JADX INFO: renamed from: K5 */
    public W<HotelRoomOption> getOptions() {
        this.f.e().i();
        W<HotelRoomOption> w = this.g;
        if (w != null) {
            return w;
        }
        W<HotelRoomOption> w2 = new W<>(HotelRoomOption.class, this.f.f().G(this.e.g), this.f.e());
        this.g = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoom, io.realm.InterfaceC1638z2
    /* JADX INFO: renamed from: Ke */
    public String getRepresentativeName() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<HotelRoom> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoom, io.realm.InterfaceC1638z2
    public void L4(Date date) {
        if (!this.f.g()) {
            this.f.e().i();
            if (date == null) {
                this.f.f().n(this.e.h);
                return;
            } else {
                this.f.f().t(this.e.h, date);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (date == null) {
                qVarF.b().N(this.e.h, qVarF.T(), true);
            } else {
                qVarF.b().J(this.e.h, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoom, io.realm.InterfaceC1638z2
    public void S9(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.f);
                return;
            } else {
                this.f.f().a(this.e.f, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoom, io.realm.InterfaceC1638z2
    public void W4(W<HotelRoomOption> w) {
        int i = 0;
        if (this.f.g()) {
            if (!this.f.c() || this.f.d().contains("options")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.f.e();
                W<HotelRoomOption> w2 = new W<>();
                for (HotelRoomOption hotelRoomOption : w) {
                    if (hotelRoomOption == null || AbstractC1490c0.Wm(hotelRoomOption)) {
                        w2.add(hotelRoomOption);
                    } else {
                        w2.add((HotelRoomOption) m.Z0(hotelRoomOption, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.f.e().i();
        OsList osListG = this.f.f().G(this.e.g);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (HotelRoomOption) w.get(i);
                this.f.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (HotelRoomOption) w.get(i);
            this.f.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoom, io.realm.InterfaceC1638z2
    /* JADX INFO: renamed from: g5 */
    public String getRoomName() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoom, io.realm.InterfaceC1638z2
    public void o5(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.e);
                return;
            } else {
                this.f.f().a(this.e.e, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
