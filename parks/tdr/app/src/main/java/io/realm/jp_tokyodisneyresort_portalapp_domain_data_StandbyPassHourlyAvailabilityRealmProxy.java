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
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassHourlyAvailability;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy extends StandbyPassHourlyAvailability implements io.realm.internal.o, InterfaceC1524h4 {
    private static final OsObjectSchemaInfo e = fn();
    private a c;
    private J<StandbyPassHourlyAvailability> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("StandbyPassHourlyAvailability");
            this.e = a("hour", "hour", osObjectSchemaInfoB);
            this.f = a("available", "available", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy() {
        this.d.k();
    }

    public static StandbyPassHourlyAvailability bn(M m, a aVar, StandbyPassHourlyAvailability standbyPassHourlyAvailability, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(standbyPassHourlyAvailability);
        if (oVar != null) {
            return (StandbyPassHourlyAvailability) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(StandbyPassHourlyAvailability.class), set);
        osObjectBuilder.d1(aVar.e, standbyPassHourlyAvailability.getHour());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(standbyPassHourlyAvailability.getAvailable()));
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypasshourlyavailabilityrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(standbyPassHourlyAvailability, jp_tokyodisneyresort_portalapp_domain_data_standbypasshourlyavailabilityrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_standbypasshourlyavailabilityrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassHourlyAvailability cn(M m, a aVar, StandbyPassHourlyAvailability standbyPassHourlyAvailability, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((standbyPassHourlyAvailability instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassHourlyAvailability)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassHourlyAvailability;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return standbyPassHourlyAvailability;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(standbyPassHourlyAvailability);
        return z2 != null ? (StandbyPassHourlyAvailability) z2 : bn(m, aVar, standbyPassHourlyAvailability, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StandbyPassHourlyAvailability en(StandbyPassHourlyAvailability standbyPassHourlyAvailability, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        StandbyPassHourlyAvailability standbyPassHourlyAvailability2;
        if (i > i2 || standbyPassHourlyAvailability == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(standbyPassHourlyAvailability);
        if (aVar == null) {
            standbyPassHourlyAvailability2 = new StandbyPassHourlyAvailability();
            map.put(standbyPassHourlyAvailability, new io.realm.internal.o.a<>(i, standbyPassHourlyAvailability2));
        } else {
            if (i >= aVar.a) {
                return (StandbyPassHourlyAvailability) aVar.b;
            }
            StandbyPassHourlyAvailability standbyPassHourlyAvailability3 = (StandbyPassHourlyAvailability) aVar.b;
            aVar.a = i;
            standbyPassHourlyAvailability2 = standbyPassHourlyAvailability3;
        }
        standbyPassHourlyAvailability2.tg(standbyPassHourlyAvailability.getHour());
        standbyPassHourlyAvailability2.A4(standbyPassHourlyAvailability.getAvailable());
        return standbyPassHourlyAvailability2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "StandbyPassHourlyAvailability", false, 2, 0);
        bVar.b("", "hour", RealmFieldType.DATE, false, false, true);
        bVar.b("", "available", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, StandbyPassHourlyAvailability standbyPassHourlyAvailability, Map<Z, Long> map) {
        if ((standbyPassHourlyAvailability instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassHourlyAvailability)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassHourlyAvailability;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassHourlyAvailability.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassHourlyAvailability.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassHourlyAvailability, Long.valueOf(jCreateRow));
        Date hour = standbyPassHourlyAvailability.getHour();
        if (hour != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, hour.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, standbyPassHourlyAvailability.getAvailable(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassHourlyAvailability.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassHourlyAvailability.class);
        while (it.hasNext()) {
            StandbyPassHourlyAvailability standbyPassHourlyAvailability = (StandbyPassHourlyAvailability) it.next();
            if (!map.containsKey(standbyPassHourlyAvailability)) {
                if ((standbyPassHourlyAvailability instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassHourlyAvailability)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassHourlyAvailability;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassHourlyAvailability, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassHourlyAvailability, Long.valueOf(jCreateRow));
                Date hour = standbyPassHourlyAvailability.getHour();
                if (hour != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, hour.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, standbyPassHourlyAvailability.getAvailable(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, StandbyPassHourlyAvailability standbyPassHourlyAvailability, Map<Z, Long> map) {
        if ((standbyPassHourlyAvailability instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassHourlyAvailability)) {
            io.realm.internal.o oVar = (io.realm.internal.o) standbyPassHourlyAvailability;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(StandbyPassHourlyAvailability.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassHourlyAvailability.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(standbyPassHourlyAvailability, Long.valueOf(jCreateRow));
        Date hour = standbyPassHourlyAvailability.getHour();
        if (hour != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, hour.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, standbyPassHourlyAvailability.getAvailable(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(StandbyPassHourlyAvailability.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(StandbyPassHourlyAvailability.class);
        while (it.hasNext()) {
            StandbyPassHourlyAvailability standbyPassHourlyAvailability = (StandbyPassHourlyAvailability) it.next();
            if (!map.containsKey(standbyPassHourlyAvailability)) {
                if ((standbyPassHourlyAvailability instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(standbyPassHourlyAvailability)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) standbyPassHourlyAvailability;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(standbyPassHourlyAvailability, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(standbyPassHourlyAvailability, Long.valueOf(jCreateRow));
                Date hour = standbyPassHourlyAvailability.getHour();
                if (hour != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, hour.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, standbyPassHourlyAvailability.getAvailable(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(StandbyPassHourlyAvailability.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_standbypasshourlyavailabilityrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_StandbyPassHourlyAvailabilityRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_standbypasshourlyavailabilityrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassHourlyAvailability, io.realm.InterfaceC1524h4
    public void A4(boolean z) {
        if (!this.d.g()) {
            this.d.e().i();
            this.d.f().x(this.c.f, z);
        } else if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            qVarF.b().I(this.c.f, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<StandbyPassHourlyAvailability> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassHourlyAvailability, io.realm.InterfaceC1524h4
    /* JADX INFO: renamed from: R4 */
    public boolean getAvailable() {
        this.d.e().i();
        return this.d.f().D(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassHourlyAvailability, io.realm.InterfaceC1524h4
    /* JADX INFO: renamed from: h7 */
    public Date getHour() {
        this.d.e().i();
        return this.d.f().H(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.StandbyPassHourlyAvailability, io.realm.InterfaceC1524h4
    public void tg(Date date) {
        if (!this.d.g()) {
            this.d.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'hour' to null.");
            }
            this.d.f().t(this.c.e, date);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'hour' to null.");
            }
            qVarF.b().J(this.c.e, qVarF.T(), date, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
