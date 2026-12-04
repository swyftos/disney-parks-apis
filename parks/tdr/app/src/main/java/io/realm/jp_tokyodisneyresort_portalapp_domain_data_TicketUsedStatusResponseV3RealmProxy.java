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
import jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy extends TicketUsedStatusResponseV3 implements io.realm.internal.o, u4 {
    private static final OsObjectSchemaInfo h = kn();
    private a f;
    private J<TicketUsedStatusResponseV3> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("TicketUsedStatusResponseV3");
            this.e = a("tdlUseDate", "tdlUseDate", osObjectSchemaInfoB);
            this.f = a("ticketTdlAdmissionStatusValue", "ticketTdlAdmissionStatusValue", osObjectSchemaInfoB);
            this.g = a("tdsUseDate", "tdsUseDate", osObjectSchemaInfoB);
            this.h = a("ticketTdsAdmissionStatusValue", "ticketTdsAdmissionStatusValue", osObjectSchemaInfoB);
            this.i = a("assumed", "assumed", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy() {
        this.g.k();
    }

    public static TicketUsedStatusResponseV3 gn(M m, a aVar, TicketUsedStatusResponseV3 ticketUsedStatusResponseV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(ticketUsedStatusResponseV3);
        if (oVar != null) {
            return (TicketUsedStatusResponseV3) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(TicketUsedStatusResponseV3.class), set);
        osObjectBuilder.d1(aVar.e, ticketUsedStatusResponseV3.getTdlUseDate());
        osObjectBuilder.n1(aVar.f, ticketUsedStatusResponseV3.getTicketTdlAdmissionStatusValue());
        osObjectBuilder.d1(aVar.g, ticketUsedStatusResponseV3.getTdsUseDate());
        osObjectBuilder.n1(aVar.h, ticketUsedStatusResponseV3.getTicketTdsAdmissionStatusValue());
        osObjectBuilder.b1(aVar.i, Boolean.valueOf(ticketUsedStatusResponseV3.getAssumed()));
        jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketusedstatusresponsev3realmproxyQn = qn(m, osObjectBuilder.o1());
        map.put(ticketUsedStatusResponseV3, jp_tokyodisneyresort_portalapp_domain_data_ticketusedstatusresponsev3realmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_data_ticketusedstatusresponsev3realmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketUsedStatusResponseV3 hn(M m, a aVar, TicketUsedStatusResponseV3 ticketUsedStatusResponseV3, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((ticketUsedStatusResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketUsedStatusResponseV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketUsedStatusResponseV3;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return ticketUsedStatusResponseV3;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(ticketUsedStatusResponseV3);
        return z2 != null ? (TicketUsedStatusResponseV3) z2 : gn(m, aVar, ticketUsedStatusResponseV3, z, map, set);
    }

    public static a in(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketUsedStatusResponseV3 jn(TicketUsedStatusResponseV3 ticketUsedStatusResponseV3, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV4;
        if (i > i2 || ticketUsedStatusResponseV3 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(ticketUsedStatusResponseV3);
        if (aVar == null) {
            ticketUsedStatusResponseV4 = new TicketUsedStatusResponseV3();
            map.put(ticketUsedStatusResponseV3, new io.realm.internal.o.a<>(i, ticketUsedStatusResponseV4));
        } else {
            if (i >= aVar.a) {
                return (TicketUsedStatusResponseV3) aVar.b;
            }
            TicketUsedStatusResponseV3 ticketUsedStatusResponseV5 = (TicketUsedStatusResponseV3) aVar.b;
            aVar.a = i;
            ticketUsedStatusResponseV4 = ticketUsedStatusResponseV5;
        }
        ticketUsedStatusResponseV4.Dl(ticketUsedStatusResponseV3.getTdlUseDate());
        ticketUsedStatusResponseV4.E7(ticketUsedStatusResponseV3.getTicketTdlAdmissionStatusValue());
        ticketUsedStatusResponseV4.kf(ticketUsedStatusResponseV3.getTdsUseDate());
        ticketUsedStatusResponseV4.fc(ticketUsedStatusResponseV3.getTicketTdsAdmissionStatusValue());
        ticketUsedStatusResponseV4.fj(ticketUsedStatusResponseV3.getAssumed());
        return ticketUsedStatusResponseV4;
    }

    private static OsObjectSchemaInfo kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "TicketUsedStatusResponseV3", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.DATE;
        bVar.b("", "tdlUseDate", realmFieldType, false, false, false);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "ticketTdlAdmissionStatusValue", realmFieldType2, false, false, false);
        bVar.b("", "tdsUseDate", realmFieldType, false, false, false);
        bVar.b("", "ticketTdsAdmissionStatusValue", realmFieldType2, false, false, false);
        bVar.b("", "assumed", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo ln() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, TicketUsedStatusResponseV3 ticketUsedStatusResponseV3, Map<Z, Long> map) {
        if ((ticketUsedStatusResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketUsedStatusResponseV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketUsedStatusResponseV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketUsedStatusResponseV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketUsedStatusResponseV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketUsedStatusResponseV3, Long.valueOf(jCreateRow));
        Date tdlUseDate = ticketUsedStatusResponseV3.getTdlUseDate();
        if (tdlUseDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, tdlUseDate.getTime(), false);
        }
        String ticketTdlAdmissionStatusValue = ticketUsedStatusResponseV3.getTicketTdlAdmissionStatusValue();
        if (ticketTdlAdmissionStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketTdlAdmissionStatusValue, false);
        }
        Date tdsUseDate = ticketUsedStatusResponseV3.getTdsUseDate();
        if (tdsUseDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, tdsUseDate.getTime(), false);
        }
        String ticketTdsAdmissionStatusValue = ticketUsedStatusResponseV3.getTicketTdsAdmissionStatusValue();
        if (ticketTdsAdmissionStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ticketTdsAdmissionStatusValue, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, ticketUsedStatusResponseV3.getAssumed(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketUsedStatusResponseV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketUsedStatusResponseV3.class);
        while (it.hasNext()) {
            TicketUsedStatusResponseV3 ticketUsedStatusResponseV3 = (TicketUsedStatusResponseV3) it.next();
            if (!map.containsKey(ticketUsedStatusResponseV3)) {
                if ((ticketUsedStatusResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketUsedStatusResponseV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketUsedStatusResponseV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketUsedStatusResponseV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketUsedStatusResponseV3, Long.valueOf(jCreateRow));
                Date tdlUseDate = ticketUsedStatusResponseV3.getTdlUseDate();
                if (tdlUseDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, tdlUseDate.getTime(), false);
                }
                String ticketTdlAdmissionStatusValue = ticketUsedStatusResponseV3.getTicketTdlAdmissionStatusValue();
                if (ticketTdlAdmissionStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketTdlAdmissionStatusValue, false);
                }
                Date tdsUseDate = ticketUsedStatusResponseV3.getTdsUseDate();
                if (tdsUseDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, tdsUseDate.getTime(), false);
                }
                String ticketTdsAdmissionStatusValue = ticketUsedStatusResponseV3.getTicketTdsAdmissionStatusValue();
                if (ticketTdsAdmissionStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ticketTdsAdmissionStatusValue, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, ticketUsedStatusResponseV3.getAssumed(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, TicketUsedStatusResponseV3 ticketUsedStatusResponseV3, Map<Z, Long> map) {
        if ((ticketUsedStatusResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketUsedStatusResponseV3)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketUsedStatusResponseV3;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketUsedStatusResponseV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketUsedStatusResponseV3.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketUsedStatusResponseV3, Long.valueOf(jCreateRow));
        Date tdlUseDate = ticketUsedStatusResponseV3.getTdlUseDate();
        if (tdlUseDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, tdlUseDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String ticketTdlAdmissionStatusValue = ticketUsedStatusResponseV3.getTicketTdlAdmissionStatusValue();
        if (ticketTdlAdmissionStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketTdlAdmissionStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Date tdsUseDate = ticketUsedStatusResponseV3.getTdsUseDate();
        if (tdsUseDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, tdsUseDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String ticketTdsAdmissionStatusValue = ticketUsedStatusResponseV3.getTicketTdsAdmissionStatusValue();
        if (ticketTdsAdmissionStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ticketTdsAdmissionStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, ticketUsedStatusResponseV3.getAssumed(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketUsedStatusResponseV3.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketUsedStatusResponseV3.class);
        while (it.hasNext()) {
            TicketUsedStatusResponseV3 ticketUsedStatusResponseV3 = (TicketUsedStatusResponseV3) it.next();
            if (!map.containsKey(ticketUsedStatusResponseV3)) {
                if ((ticketUsedStatusResponseV3 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketUsedStatusResponseV3)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketUsedStatusResponseV3;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketUsedStatusResponseV3, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketUsedStatusResponseV3, Long.valueOf(jCreateRow));
                Date tdlUseDate = ticketUsedStatusResponseV3.getTdlUseDate();
                if (tdlUseDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, tdlUseDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String ticketTdlAdmissionStatusValue = ticketUsedStatusResponseV3.getTicketTdlAdmissionStatusValue();
                if (ticketTdlAdmissionStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketTdlAdmissionStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Date tdsUseDate = ticketUsedStatusResponseV3.getTdsUseDate();
                if (tdsUseDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, tdsUseDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String ticketTdsAdmissionStatusValue = ticketUsedStatusResponseV3.getTicketTdsAdmissionStatusValue();
                if (ticketTdsAdmissionStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ticketTdsAdmissionStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, ticketUsedStatusResponseV3.getAssumed(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy qn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(TicketUsedStatusResponseV3.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketusedstatusresponsev3realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_ticketusedstatusresponsev3realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3, io.realm.u4
    public void Dl(Date date) {
        if (!this.g.g()) {
            this.g.e().i();
            if (date == null) {
                this.g.f().n(this.f.e);
                return;
            } else {
                this.g.f().t(this.f.e, date);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (date == null) {
                qVarF.b().N(this.f.e, qVarF.T(), true);
            } else {
                qVarF.b().J(this.f.e, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3, io.realm.u4
    public void E7(String str) {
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

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<TicketUsedStatusResponseV3> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3, io.realm.u4
    /* JADX INFO: renamed from: Mm */
    public Date getTdsUseDate() {
        this.g.e().i();
        if (this.g.f().k(this.f.g)) {
            return null;
        }
        return this.g.f().H(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3, io.realm.u4
    /* JADX INFO: renamed from: Nb */
    public String getTicketTdsAdmissionStatusValue() {
        this.g.e().i();
        return this.g.f().O(this.f.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3, io.realm.u4
    /* JADX INFO: renamed from: Zc */
    public String getTicketTdlAdmissionStatusValue() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3, io.realm.u4
    /* JADX INFO: renamed from: bl */
    public Date getTdlUseDate() {
        this.g.e().i();
        if (this.g.f().k(this.f.e)) {
            return null;
        }
        return this.g.f().H(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3, io.realm.u4
    public void fc(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.h);
                return;
            } else {
                this.g.f().a(this.f.h, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3, io.realm.u4
    public void fj(boolean z) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().x(this.f.i, z);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().I(this.f.i, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3, io.realm.u4
    public void kf(Date date) {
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

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3, io.realm.u4
    /* JADX INFO: renamed from: z7 */
    public boolean getAssumed() {
        this.g.e().i();
        return this.g.f().D(this.f.i);
    }
}
