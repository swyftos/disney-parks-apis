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
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy extends ParkOperationCalendar implements io.realm.internal.o, Q2 {
    private static final OsObjectSchemaInfo l = mn();
    private a j;
    private J<ParkOperationCalendar> k;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;
        long m;

        a(OsSchemaInfo osSchemaInfo) {
            super(9);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ParkOperationCalendar");
            this.e = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
            this.f = a("date", "date", osObjectSchemaInfoB);
            this.g = a("openTime", "openTime", osObjectSchemaInfoB);
            this.h = a("closeTime", "closeTime", osObjectSchemaInfoB);
            this.i = a("closedDay", "closedDay", osObjectSchemaInfoB);
            this.j = a("spOpenTime", "spOpenTime", osObjectSchemaInfoB);
            this.k = a("spCloseTime", "spCloseTime", osObjectSchemaInfoB);
            this.l = a("spWord", "spWord", osObjectSchemaInfoB);
            this.m = a("undecided", "undecided", osObjectSchemaInfoB);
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
            aVar2.l = aVar.l;
            aVar2.m = aVar.m;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy() {
        this.k.k();
    }

    public static ParkOperationCalendar in(M m, a aVar, ParkOperationCalendar parkOperationCalendar, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(parkOperationCalendar);
        if (oVar != null) {
            return (ParkOperationCalendar) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ParkOperationCalendar.class), set);
        osObjectBuilder.n1(aVar.e, parkOperationCalendar.getParkTypeValue());
        osObjectBuilder.d1(aVar.f, parkOperationCalendar.getDate());
        osObjectBuilder.n1(aVar.g, parkOperationCalendar.getOpenTime());
        osObjectBuilder.n1(aVar.h, parkOperationCalendar.getCloseTime());
        osObjectBuilder.b1(aVar.i, Boolean.valueOf(parkOperationCalendar.getClosedDay()));
        osObjectBuilder.n1(aVar.j, parkOperationCalendar.getSpOpenTime());
        osObjectBuilder.n1(aVar.k, parkOperationCalendar.getSpCloseTime());
        osObjectBuilder.n1(aVar.l, parkOperationCalendar.getSpWord());
        osObjectBuilder.b1(aVar.m, Boolean.valueOf(parkOperationCalendar.getUndecided()));
        jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy jp_tokyodisneyresort_portalapp_domain_data_parkoperationcalendarrealmproxySn = sn(m, osObjectBuilder.o1());
        map.put(parkOperationCalendar, jp_tokyodisneyresort_portalapp_domain_data_parkoperationcalendarrealmproxySn);
        return jp_tokyodisneyresort_portalapp_domain_data_parkoperationcalendarrealmproxySn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ParkOperationCalendar jn(M m, a aVar, ParkOperationCalendar parkOperationCalendar, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((parkOperationCalendar instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkOperationCalendar)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkOperationCalendar;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return parkOperationCalendar;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(parkOperationCalendar);
        return z2 != null ? (ParkOperationCalendar) z2 : in(m, aVar, parkOperationCalendar, z, map, set);
    }

    public static a kn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ParkOperationCalendar ln(ParkOperationCalendar parkOperationCalendar, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ParkOperationCalendar parkOperationCalendar2;
        if (i > i2 || parkOperationCalendar == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(parkOperationCalendar);
        if (aVar == null) {
            parkOperationCalendar2 = new ParkOperationCalendar();
            map.put(parkOperationCalendar, new io.realm.internal.o.a<>(i, parkOperationCalendar2));
        } else {
            if (i >= aVar.a) {
                return (ParkOperationCalendar) aVar.b;
            }
            ParkOperationCalendar parkOperationCalendar3 = (ParkOperationCalendar) aVar.b;
            aVar.a = i;
            parkOperationCalendar2 = parkOperationCalendar3;
        }
        parkOperationCalendar2.l(parkOperationCalendar.getParkTypeValue());
        parkOperationCalendar2.d2(parkOperationCalendar.getDate());
        parkOperationCalendar2.ic(parkOperationCalendar.getOpenTime());
        parkOperationCalendar2.qh(parkOperationCalendar.getCloseTime());
        parkOperationCalendar2.Ah(parkOperationCalendar.getClosedDay());
        parkOperationCalendar2.u7(parkOperationCalendar.getSpOpenTime());
        parkOperationCalendar2.uj(parkOperationCalendar.getSpCloseTime());
        parkOperationCalendar2.C8(parkOperationCalendar.getSpWord());
        parkOperationCalendar2.Xg(parkOperationCalendar.getUndecided());
        return parkOperationCalendar2;
    }

    private static OsObjectSchemaInfo mn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ParkOperationCalendar", false, 9, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "parkTypeValue", realmFieldType, false, false, true);
        bVar.b("", "date", RealmFieldType.DATE, false, false, true);
        bVar.b("", "openTime", realmFieldType, false, false, true);
        bVar.b("", "closeTime", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.BOOLEAN;
        bVar.b("", "closedDay", realmFieldType2, false, false, true);
        bVar.b("", "spOpenTime", realmFieldType, false, false, false);
        bVar.b("", "spCloseTime", realmFieldType, false, false, false);
        bVar.b("", "spWord", realmFieldType, false, false, false);
        bVar.b("", "undecided", realmFieldType2, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo nn() {
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, ParkOperationCalendar parkOperationCalendar, Map<Z, Long> map) {
        if ((parkOperationCalendar instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkOperationCalendar)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkOperationCalendar;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ParkOperationCalendar.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkOperationCalendar.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(parkOperationCalendar, Long.valueOf(jCreateRow));
        String parkTypeValue = parkOperationCalendar.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
        }
        Date date = parkOperationCalendar.getDate();
        if (date != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, date.getTime(), false);
        }
        String openTime = parkOperationCalendar.getOpenTime();
        if (openTime != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, openTime, false);
        }
        String closeTime = parkOperationCalendar.getCloseTime();
        if (closeTime != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, closeTime, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, parkOperationCalendar.getClosedDay(), false);
        String spOpenTime = parkOperationCalendar.getSpOpenTime();
        if (spOpenTime != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, spOpenTime, false);
        }
        String spCloseTime = parkOperationCalendar.getSpCloseTime();
        if (spCloseTime != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, spCloseTime, false);
        }
        String spWord = parkOperationCalendar.getSpWord();
        if (spWord != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, spWord, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, parkOperationCalendar.getUndecided(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ParkOperationCalendar.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkOperationCalendar.class);
        while (it.hasNext()) {
            ParkOperationCalendar parkOperationCalendar = (ParkOperationCalendar) it.next();
            if (!map.containsKey(parkOperationCalendar)) {
                if ((parkOperationCalendar instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkOperationCalendar)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) parkOperationCalendar;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(parkOperationCalendar, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(parkOperationCalendar, Long.valueOf(jCreateRow));
                String parkTypeValue = parkOperationCalendar.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
                }
                Date date = parkOperationCalendar.getDate();
                if (date != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, date.getTime(), false);
                }
                String openTime = parkOperationCalendar.getOpenTime();
                if (openTime != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, openTime, false);
                }
                String closeTime = parkOperationCalendar.getCloseTime();
                if (closeTime != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, closeTime, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, parkOperationCalendar.getClosedDay(), false);
                String spOpenTime = parkOperationCalendar.getSpOpenTime();
                if (spOpenTime != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, spOpenTime, false);
                }
                String spCloseTime = parkOperationCalendar.getSpCloseTime();
                if (spCloseTime != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, spCloseTime, false);
                }
                String spWord = parkOperationCalendar.getSpWord();
                if (spWord != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, spWord, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, parkOperationCalendar.getUndecided(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long qn(M m, ParkOperationCalendar parkOperationCalendar, Map<Z, Long> map) {
        if ((parkOperationCalendar instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkOperationCalendar)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkOperationCalendar;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ParkOperationCalendar.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkOperationCalendar.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(parkOperationCalendar, Long.valueOf(jCreateRow));
        String parkTypeValue = parkOperationCalendar.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date date = parkOperationCalendar.getDate();
        if (date != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, date.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String openTime = parkOperationCalendar.getOpenTime();
        if (openTime != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, openTime, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String closeTime = parkOperationCalendar.getCloseTime();
        if (closeTime != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, closeTime, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, parkOperationCalendar.getClosedDay(), false);
        String spOpenTime = parkOperationCalendar.getSpOpenTime();
        if (spOpenTime != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, spOpenTime, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String spCloseTime = parkOperationCalendar.getSpCloseTime();
        if (spCloseTime != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, spCloseTime, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String spWord = parkOperationCalendar.getSpWord();
        if (spWord != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, spWord, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, parkOperationCalendar.getUndecided(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void rn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ParkOperationCalendar.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkOperationCalendar.class);
        while (it.hasNext()) {
            ParkOperationCalendar parkOperationCalendar = (ParkOperationCalendar) it.next();
            if (!map.containsKey(parkOperationCalendar)) {
                if ((parkOperationCalendar instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkOperationCalendar)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) parkOperationCalendar;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(parkOperationCalendar, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(parkOperationCalendar, Long.valueOf(jCreateRow));
                String parkTypeValue = parkOperationCalendar.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date date = parkOperationCalendar.getDate();
                if (date != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, date.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String openTime = parkOperationCalendar.getOpenTime();
                if (openTime != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, openTime, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String closeTime = parkOperationCalendar.getCloseTime();
                if (closeTime != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, closeTime, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, parkOperationCalendar.getClosedDay(), false);
                String spOpenTime = parkOperationCalendar.getSpOpenTime();
                if (spOpenTime != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, spOpenTime, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String spCloseTime = parkOperationCalendar.getSpCloseTime();
                if (spCloseTime != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, spCloseTime, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                String spWord = parkOperationCalendar.getSpWord();
                if (spWord != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, spWord, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, parkOperationCalendar.getUndecided(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy sn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ParkOperationCalendar.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy jp_tokyodisneyresort_portalapp_domain_data_parkoperationcalendarrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ParkOperationCalendarRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_parkoperationcalendarrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    public void Ah(boolean z) {
        if (!this.k.g()) {
            this.k.e().i();
            this.k.f().x(this.j.i, z);
        } else if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            qVarF.b().I(this.j.i, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    public void C8(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.l);
                return;
            } else {
                this.k.f().a(this.j.l, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    /* JADX INFO: renamed from: Gm */
    public String getSpWord() {
        this.k.e().i();
        return this.k.f().O(this.j.l);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.k != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.j = (a) dVar.c();
        J<ParkOperationCalendar> j = new J<>(this);
        this.k = j;
        j.m(dVar.e());
        this.k.n(dVar.f());
        this.k.j(dVar.b());
        this.k.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    /* JADX INFO: renamed from: R1 */
    public Date getDate() {
        this.k.e().i();
        return this.k.f().H(this.j.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    /* JADX INFO: renamed from: Vj */
    public String getCloseTime() {
        this.k.e().i();
        return this.k.f().O(this.j.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    public void Xg(boolean z) {
        if (!this.k.g()) {
            this.k.e().i();
            this.k.f().x(this.j.m, z);
        } else if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            qVarF.b().I(this.j.m, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    /* JADX INFO: renamed from: ai */
    public boolean getUndecided() {
        this.k.e().i();
        return this.k.f().D(this.j.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    public void d2(Date date) {
        if (!this.k.g()) {
            this.k.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'date' to null.");
            }
            this.k.f().t(this.j.f, date);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'date' to null.");
            }
            qVarF.b().J(this.j.f, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    /* JADX INFO: renamed from: gg */
    public String getOpenTime() {
        this.k.e().i();
        return this.k.f().O(this.j.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    public void ic(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'openTime' to null.");
            }
            this.k.f().a(this.j.g, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'openTime' to null.");
            }
            qVarF.b().O(this.j.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.k.e().i();
        return this.k.f().O(this.j.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    public void l(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.k.f().a(this.j.e, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.j.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    /* JADX INFO: renamed from: m8 */
    public String getSpCloseTime() {
        this.k.e().i();
        return this.k.f().O(this.j.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    public void qh(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'closeTime' to null.");
            }
            this.k.f().a(this.j.h, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'closeTime' to null.");
            }
            qVarF.b().O(this.j.h, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    public void u7(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.j);
                return;
            } else {
                this.k.f().a(this.j.j, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    /* JADX INFO: renamed from: uh */
    public boolean getClosedDay() {
        this.k.e().i();
        return this.k.f().D(this.j.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    public void uj(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.k);
                return;
            } else {
                this.k.f().a(this.j.k, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.k;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar, io.realm.Q2
    /* JADX INFO: renamed from: x8 */
    public String getSpOpenTime() {
        this.k.e().i();
        return this.k.f().O(this.j.j);
    }
}
