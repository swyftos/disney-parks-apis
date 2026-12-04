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
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy extends EntertainmentOperatingHour implements io.realm.internal.o, I1 {
    private static final OsObjectSchemaInfo g = hn();
    private a e;
    private J<EntertainmentOperatingHour> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntertainmentOperatingHour");
            this.e = a("from", "from", osObjectSchemaInfoB);
            this.f = a("to", "to", osObjectSchemaInfoB);
            this.g = a("startAt", "startAt", osObjectSchemaInfoB);
            this.h = a("endAt", "endAt", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy() {
        this.f.k();
    }

    public static EntertainmentOperatingHour dn(M m, a aVar, EntertainmentOperatingHour entertainmentOperatingHour, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(entertainmentOperatingHour);
        if (oVar != null) {
            return (EntertainmentOperatingHour) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntertainmentOperatingHour.class), set);
        osObjectBuilder.n1(aVar.e, entertainmentOperatingHour.getFrom());
        osObjectBuilder.n1(aVar.f, entertainmentOperatingHour.getTo());
        osObjectBuilder.d1(aVar.g, entertainmentOperatingHour.getStartAt());
        osObjectBuilder.d1(aVar.h, entertainmentOperatingHour.getEndAt());
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatinghourrealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(entertainmentOperatingHour, jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatinghourrealmproxyNn);
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatinghourrealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntertainmentOperatingHour en(M m, a aVar, EntertainmentOperatingHour entertainmentOperatingHour, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entertainmentOperatingHour instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentOperatingHour)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingHour;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entertainmentOperatingHour;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entertainmentOperatingHour);
        return z2 != null ? (EntertainmentOperatingHour) z2 : dn(m, aVar, entertainmentOperatingHour, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntertainmentOperatingHour gn(EntertainmentOperatingHour entertainmentOperatingHour, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntertainmentOperatingHour entertainmentOperatingHour2;
        if (i > i2 || entertainmentOperatingHour == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entertainmentOperatingHour);
        if (aVar == null) {
            entertainmentOperatingHour2 = new EntertainmentOperatingHour();
            map.put(entertainmentOperatingHour, new io.realm.internal.o.a<>(i, entertainmentOperatingHour2));
        } else {
            if (i >= aVar.a) {
                return (EntertainmentOperatingHour) aVar.b;
            }
            EntertainmentOperatingHour entertainmentOperatingHour3 = (EntertainmentOperatingHour) aVar.b;
            aVar.a = i;
            entertainmentOperatingHour2 = entertainmentOperatingHour3;
        }
        entertainmentOperatingHour2.Z5(entertainmentOperatingHour.getFrom());
        entertainmentOperatingHour2.e5(entertainmentOperatingHour.getTo());
        entertainmentOperatingHour2.B(entertainmentOperatingHour.getStartAt());
        entertainmentOperatingHour2.E(entertainmentOperatingHour.getEndAt());
        return entertainmentOperatingHour2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntertainmentOperatingHour", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "from", realmFieldType, false, false, false);
        bVar.b("", "to", realmFieldType, false, false, false);
        RealmFieldType realmFieldType2 = RealmFieldType.DATE;
        bVar.b("", "startAt", realmFieldType2, false, false, false);
        bVar.b("", "endAt", realmFieldType2, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, EntertainmentOperatingHour entertainmentOperatingHour, Map<Z, Long> map) {
        if ((entertainmentOperatingHour instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentOperatingHour)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingHour;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntertainmentOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentOperatingHour.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entertainmentOperatingHour, Long.valueOf(jCreateRow));
        String from = entertainmentOperatingHour.getFrom();
        if (from != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, from, false);
        }
        String to = entertainmentOperatingHour.getTo();
        if (to != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, to, false);
        }
        Date startAt = entertainmentOperatingHour.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = entertainmentOperatingHour.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, endAt.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntertainmentOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentOperatingHour.class);
        while (it.hasNext()) {
            EntertainmentOperatingHour entertainmentOperatingHour = (EntertainmentOperatingHour) it.next();
            if (!map.containsKey(entertainmentOperatingHour)) {
                if ((entertainmentOperatingHour instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentOperatingHour)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingHour;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entertainmentOperatingHour, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entertainmentOperatingHour, Long.valueOf(jCreateRow));
                String from = entertainmentOperatingHour.getFrom();
                if (from != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, from, false);
                }
                String to = entertainmentOperatingHour.getTo();
                if (to != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, to, false);
                }
                Date startAt = entertainmentOperatingHour.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = entertainmentOperatingHour.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, endAt.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, EntertainmentOperatingHour entertainmentOperatingHour, Map<Z, Long> map) {
        if ((entertainmentOperatingHour instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentOperatingHour)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingHour;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntertainmentOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentOperatingHour.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entertainmentOperatingHour, Long.valueOf(jCreateRow));
        String from = entertainmentOperatingHour.getFrom();
        if (from != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, from, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String to = entertainmentOperatingHour.getTo();
        if (to != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, to, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Date startAt = entertainmentOperatingHour.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Date endAt = entertainmentOperatingHour.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, endAt.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntertainmentOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentOperatingHour.class);
        while (it.hasNext()) {
            EntertainmentOperatingHour entertainmentOperatingHour = (EntertainmentOperatingHour) it.next();
            if (!map.containsKey(entertainmentOperatingHour)) {
                if ((entertainmentOperatingHour instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentOperatingHour)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingHour;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entertainmentOperatingHour, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entertainmentOperatingHour, Long.valueOf(jCreateRow));
                String from = entertainmentOperatingHour.getFrom();
                if (from != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, from, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String to = entertainmentOperatingHour.getTo();
                if (to != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, to, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Date startAt = entertainmentOperatingHour.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Date endAt = entertainmentOperatingHour.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntertainmentOperatingHour.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatinghourrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatinghourrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.I1
    public void B(Date date) {
        if (!this.f.g()) {
            this.f.e().i();
            if (date == null) {
                this.f.f().n(this.e.g);
                return;
            } else {
                this.f.f().t(this.e.g, date);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (date == null) {
                qVarF.b().N(this.e.g, qVarF.T(), true);
            } else {
                qVarF.b().J(this.e.g, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.I1
    /* JADX INFO: renamed from: B5 */
    public String getTo() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.I1
    public void E(Date date) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.I1
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.f.e().i();
        if (this.f.f().k(this.e.h)) {
            return null;
        }
        return this.f.f().H(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.I1
    /* JADX INFO: renamed from: F6 */
    public String getFrom() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<EntertainmentOperatingHour> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.I1
    public void Z5(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.I1
    public void e5(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.I1
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.f.e().i();
        if (this.f.f().k(this.e.g)) {
            return null;
        }
        return this.f.f().H(this.e.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
