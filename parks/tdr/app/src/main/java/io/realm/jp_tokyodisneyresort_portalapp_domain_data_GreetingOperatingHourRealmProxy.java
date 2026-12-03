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
import jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy extends GreetingOperatingHour implements io.realm.internal.o, InterfaceC1589p2 {
    private static final OsObjectSchemaInfo h = in();
    private a f;
    private J<GreetingOperatingHour> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("GreetingOperatingHour");
            this.e = a("from", "from", osObjectSchemaInfoB);
            this.f = a("to", "to", osObjectSchemaInfoB);
            this.g = a("startAt", "startAt", osObjectSchemaInfoB);
            this.h = a("endAt", "endAt", osObjectSchemaInfoB);
            this.i = a("isSunset", "isSunset", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy() {
        this.g.k();
    }

    public static GreetingOperatingHour en(M m, a aVar, GreetingOperatingHour greetingOperatingHour, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(greetingOperatingHour);
        if (oVar != null) {
            return (GreetingOperatingHour) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(GreetingOperatingHour.class), set);
        osObjectBuilder.n1(aVar.e, greetingOperatingHour.getFrom());
        osObjectBuilder.n1(aVar.f, greetingOperatingHour.getTo());
        osObjectBuilder.d1(aVar.g, greetingOperatingHour.getStartAt());
        osObjectBuilder.d1(aVar.h, greetingOperatingHour.getEndAt());
        osObjectBuilder.b1(aVar.i, Boolean.valueOf(greetingOperatingHour.getIsSunset()));
        jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingoperatinghourrealmproxyOn = on(m, osObjectBuilder.o1());
        map.put(greetingOperatingHour, jp_tokyodisneyresort_portalapp_domain_data_greetingoperatinghourrealmproxyOn);
        return jp_tokyodisneyresort_portalapp_domain_data_greetingoperatinghourrealmproxyOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GreetingOperatingHour fn(M m, a aVar, GreetingOperatingHour greetingOperatingHour, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((greetingOperatingHour instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingOperatingHour)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingHour;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return greetingOperatingHour;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(greetingOperatingHour);
        return z2 != null ? (GreetingOperatingHour) z2 : en(m, aVar, greetingOperatingHour, z, map, set);
    }

    public static a gn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GreetingOperatingHour hn(GreetingOperatingHour greetingOperatingHour, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        GreetingOperatingHour greetingOperatingHour2;
        if (i > i2 || greetingOperatingHour == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(greetingOperatingHour);
        if (aVar == null) {
            greetingOperatingHour2 = new GreetingOperatingHour();
            map.put(greetingOperatingHour, new io.realm.internal.o.a<>(i, greetingOperatingHour2));
        } else {
            if (i >= aVar.a) {
                return (GreetingOperatingHour) aVar.b;
            }
            GreetingOperatingHour greetingOperatingHour3 = (GreetingOperatingHour) aVar.b;
            aVar.a = i;
            greetingOperatingHour2 = greetingOperatingHour3;
        }
        greetingOperatingHour2.Z5(greetingOperatingHour.getFrom());
        greetingOperatingHour2.e5(greetingOperatingHour.getTo());
        greetingOperatingHour2.B(greetingOperatingHour.getStartAt());
        greetingOperatingHour2.E(greetingOperatingHour.getEndAt());
        greetingOperatingHour2.W0(greetingOperatingHour.getIsSunset());
        return greetingOperatingHour2;
    }

    private static OsObjectSchemaInfo in() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "GreetingOperatingHour", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "from", realmFieldType, false, false, false);
        bVar.b("", "to", realmFieldType, false, false, false);
        RealmFieldType realmFieldType2 = RealmFieldType.DATE;
        bVar.b("", "startAt", realmFieldType2, false, false, false);
        bVar.b("", "endAt", realmFieldType2, false, false, false);
        bVar.b("", "isSunset", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo jn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, GreetingOperatingHour greetingOperatingHour, Map<Z, Long> map) {
        if ((greetingOperatingHour instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingOperatingHour)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingHour;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(GreetingOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GreetingOperatingHour.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(greetingOperatingHour, Long.valueOf(jCreateRow));
        String from = greetingOperatingHour.getFrom();
        if (from != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, from, false);
        }
        String to = greetingOperatingHour.getTo();
        if (to != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, to, false);
        }
        Date startAt = greetingOperatingHour.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = greetingOperatingHour.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, endAt.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, greetingOperatingHour.getIsSunset(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(GreetingOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GreetingOperatingHour.class);
        while (it.hasNext()) {
            GreetingOperatingHour greetingOperatingHour = (GreetingOperatingHour) it.next();
            if (!map.containsKey(greetingOperatingHour)) {
                if ((greetingOperatingHour instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingOperatingHour)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingHour;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(greetingOperatingHour, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(greetingOperatingHour, Long.valueOf(jCreateRow));
                String from = greetingOperatingHour.getFrom();
                if (from != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, from, false);
                }
                String to = greetingOperatingHour.getTo();
                if (to != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, to, false);
                }
                Date startAt = greetingOperatingHour.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = greetingOperatingHour.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, endAt.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, greetingOperatingHour.getIsSunset(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, GreetingOperatingHour greetingOperatingHour, Map<Z, Long> map) {
        if ((greetingOperatingHour instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingOperatingHour)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingHour;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(GreetingOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GreetingOperatingHour.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(greetingOperatingHour, Long.valueOf(jCreateRow));
        String from = greetingOperatingHour.getFrom();
        if (from != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, from, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String to = greetingOperatingHour.getTo();
        if (to != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, to, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Date startAt = greetingOperatingHour.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Date endAt = greetingOperatingHour.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, endAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, greetingOperatingHour.getIsSunset(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(GreetingOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GreetingOperatingHour.class);
        while (it.hasNext()) {
            GreetingOperatingHour greetingOperatingHour = (GreetingOperatingHour) it.next();
            if (!map.containsKey(greetingOperatingHour)) {
                if ((greetingOperatingHour instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingOperatingHour)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingHour;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(greetingOperatingHour, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(greetingOperatingHour, Long.valueOf(jCreateRow));
                String from = greetingOperatingHour.getFrom();
                if (from != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, from, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String to = greetingOperatingHour.getTo();
                if (to != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, to, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Date startAt = greetingOperatingHour.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Date endAt = greetingOperatingHour.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, greetingOperatingHour.getIsSunset(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy on(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(GreetingOperatingHour.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingoperatinghourrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_greetingoperatinghourrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC1589p2
    public void B(Date date) {
        if (!this.g.g()) {
            this.g.e().i();
            if (date == null) {
                this.g.f().n(this.f.g);
                return;
            } else {
                this.g.f().t(this.f.g, date);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (date == null) {
                qVarF.b().N(this.f.g, qVarF.T(), true);
            } else {
                qVarF.b().J(this.f.g, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC1589p2
    /* JADX INFO: renamed from: B5 */
    public String getTo() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC1589p2
    public void E(Date date) {
        if (!this.g.g()) {
            this.g.e().i();
            if (date == null) {
                this.g.f().n(this.f.h);
                return;
            } else {
                this.g.f().t(this.f.h, date);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (date == null) {
                qVarF.b().N(this.f.h, qVarF.T(), true);
            } else {
                qVarF.b().J(this.f.h, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC1589p2
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.g.e().i();
        if (this.g.f().k(this.f.h)) {
            return null;
        }
        return this.g.f().H(this.f.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC1589p2
    /* JADX INFO: renamed from: F6 */
    public String getFrom() {
        this.g.e().i();
        return this.g.f().O(this.f.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<GreetingOperatingHour> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC1589p2
    public void W0(boolean z) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().x(this.f.i, z);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().I(this.f.i, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC1589p2
    public void Z5(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.e);
                return;
            } else {
                this.g.f().a(this.f.e, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC1589p2
    /* JADX INFO: renamed from: c0 */
    public boolean getIsSunset() {
        this.g.e().i();
        return this.g.f().D(this.f.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC1589p2
    public void e5(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.f);
                return;
            } else {
                this.g.f().a(this.f.f, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC1589p2
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.g.e().i();
        if (this.g.f().k(this.f.g)) {
            return null;
        }
        return this.g.f().H(this.f.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }
}
