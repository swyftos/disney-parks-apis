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
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy extends SbpAttractionSelectionTime implements io.realm.internal.o, L3 {
    private static final OsObjectSchemaInfo i = nn();
    private a g;
    private J<SbpAttractionSelectionTime> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("SbpAttractionSelectionTime");
            this.e = a("tdlCanIssue", "tdlCanIssue", osObjectSchemaInfoB);
            this.f = a("tdsCanIssue", "tdsCanIssue", osObjectSchemaInfoB);
            this.g = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.h = a("nextSelectionTime", "nextSelectionTime", osObjectSchemaInfoB);
            this.i = a("tdlNotIssueReasonText", "tdlNotIssueReasonText", osObjectSchemaInfoB);
            this.j = a("tdsNotIssueReasonText", "tdsNotIssueReasonText", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy() {
        this.h.k();
    }

    public static SbpAttractionSelectionTime jn(M m, a aVar, SbpAttractionSelectionTime sbpAttractionSelectionTime, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(sbpAttractionSelectionTime);
        if (oVar != null) {
            return (SbpAttractionSelectionTime) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SbpAttractionSelectionTime.class), set);
        osObjectBuilder.b1(aVar.e, Boolean.valueOf(sbpAttractionSelectionTime.getTdlCanIssue()));
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(sbpAttractionSelectionTime.getTdsCanIssue()));
        osObjectBuilder.n1(aVar.g, sbpAttractionSelectionTime.getTicketNo());
        osObjectBuilder.d1(aVar.h, sbpAttractionSelectionTime.getNextSelectionTime());
        osObjectBuilder.n1(aVar.i, sbpAttractionSelectionTime.getTdlNotIssueReasonText());
        osObjectBuilder.n1(aVar.j, sbpAttractionSelectionTime.getTdsNotIssueReasonText());
        jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_sbpattractionselectiontimerealmproxyTn = tn(m, osObjectBuilder.o1());
        map.put(sbpAttractionSelectionTime, jp_tokyodisneyresort_portalapp_domain_data_sbpattractionselectiontimerealmproxyTn);
        return jp_tokyodisneyresort_portalapp_domain_data_sbpattractionselectiontimerealmproxyTn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SbpAttractionSelectionTime kn(M m, a aVar, SbpAttractionSelectionTime sbpAttractionSelectionTime, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((sbpAttractionSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionSelectionTime)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionSelectionTime;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return sbpAttractionSelectionTime;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(sbpAttractionSelectionTime);
        return z2 != null ? (SbpAttractionSelectionTime) z2 : jn(m, aVar, sbpAttractionSelectionTime, z, map, set);
    }

    public static a ln(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SbpAttractionSelectionTime mn(SbpAttractionSelectionTime sbpAttractionSelectionTime, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        SbpAttractionSelectionTime sbpAttractionSelectionTime2;
        if (i2 > i3 || sbpAttractionSelectionTime == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(sbpAttractionSelectionTime);
        if (aVar == null) {
            sbpAttractionSelectionTime2 = new SbpAttractionSelectionTime();
            map.put(sbpAttractionSelectionTime, new io.realm.internal.o.a<>(i2, sbpAttractionSelectionTime2));
        } else {
            if (i2 >= aVar.a) {
                return (SbpAttractionSelectionTime) aVar.b;
            }
            SbpAttractionSelectionTime sbpAttractionSelectionTime3 = (SbpAttractionSelectionTime) aVar.b;
            aVar.a = i2;
            sbpAttractionSelectionTime2 = sbpAttractionSelectionTime3;
        }
        sbpAttractionSelectionTime2.Y9(sbpAttractionSelectionTime.getTdlCanIssue());
        sbpAttractionSelectionTime2.rk(sbpAttractionSelectionTime.getTdsCanIssue());
        sbpAttractionSelectionTime2.H(sbpAttractionSelectionTime.getTicketNo());
        sbpAttractionSelectionTime2.P2(sbpAttractionSelectionTime.getNextSelectionTime());
        sbpAttractionSelectionTime2.Sj(sbpAttractionSelectionTime.getTdlNotIssueReasonText());
        sbpAttractionSelectionTime2.g9(sbpAttractionSelectionTime.getTdsNotIssueReasonText());
        return sbpAttractionSelectionTime2;
    }

    private static OsObjectSchemaInfo nn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SbpAttractionSelectionTime", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.BOOLEAN;
        bVar.b("", "tdlCanIssue", realmFieldType, false, false, true);
        bVar.b("", "tdsCanIssue", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "ticketNo", realmFieldType2, false, false, true);
        bVar.b("", "nextSelectionTime", RealmFieldType.DATE, false, false, true);
        bVar.b("", "tdlNotIssueReasonText", realmFieldType2, false, false, false);
        bVar.b("", "tdsNotIssueReasonText", realmFieldType2, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo on() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, SbpAttractionSelectionTime sbpAttractionSelectionTime, Map<Z, Long> map) {
        if ((sbpAttractionSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionSelectionTime)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionSelectionTime;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SbpAttractionSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionSelectionTime.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(sbpAttractionSelectionTime, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, sbpAttractionSelectionTime.getTdlCanIssue(), false);
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, sbpAttractionSelectionTime.getTdsCanIssue(), false);
        String ticketNo = sbpAttractionSelectionTime.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketNo, false);
        }
        Date nextSelectionTime = sbpAttractionSelectionTime.getNextSelectionTime();
        if (nextSelectionTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, nextSelectionTime.getTime(), false);
        }
        String tdlNotIssueReasonText = sbpAttractionSelectionTime.getTdlNotIssueReasonText();
        if (tdlNotIssueReasonText != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, tdlNotIssueReasonText, false);
        }
        String tdsNotIssueReasonText = sbpAttractionSelectionTime.getTdsNotIssueReasonText();
        if (tdsNotIssueReasonText != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, tdsNotIssueReasonText, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SbpAttractionSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionSelectionTime.class);
        while (it.hasNext()) {
            SbpAttractionSelectionTime sbpAttractionSelectionTime = (SbpAttractionSelectionTime) it.next();
            if (!map.containsKey(sbpAttractionSelectionTime)) {
                if ((sbpAttractionSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionSelectionTime)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionSelectionTime;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(sbpAttractionSelectionTime, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(sbpAttractionSelectionTime, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, sbpAttractionSelectionTime.getTdlCanIssue(), false);
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, sbpAttractionSelectionTime.getTdsCanIssue(), false);
                String ticketNo = sbpAttractionSelectionTime.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketNo, false);
                }
                Date nextSelectionTime = sbpAttractionSelectionTime.getNextSelectionTime();
                if (nextSelectionTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, nextSelectionTime.getTime(), false);
                }
                String tdlNotIssueReasonText = sbpAttractionSelectionTime.getTdlNotIssueReasonText();
                if (tdlNotIssueReasonText != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, tdlNotIssueReasonText, false);
                }
                String tdsNotIssueReasonText = sbpAttractionSelectionTime.getTdsNotIssueReasonText();
                if (tdsNotIssueReasonText != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, tdsNotIssueReasonText, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long rn(M m, SbpAttractionSelectionTime sbpAttractionSelectionTime, Map<Z, Long> map) {
        if ((sbpAttractionSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionSelectionTime)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionSelectionTime;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SbpAttractionSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionSelectionTime.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(sbpAttractionSelectionTime, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, sbpAttractionSelectionTime.getTdlCanIssue(), false);
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, sbpAttractionSelectionTime.getTdsCanIssue(), false);
        String ticketNo = sbpAttractionSelectionTime.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Date nextSelectionTime = sbpAttractionSelectionTime.getNextSelectionTime();
        if (nextSelectionTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, nextSelectionTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String tdlNotIssueReasonText = sbpAttractionSelectionTime.getTdlNotIssueReasonText();
        if (tdlNotIssueReasonText != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, tdlNotIssueReasonText, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String tdsNotIssueReasonText = sbpAttractionSelectionTime.getTdsNotIssueReasonText();
        if (tdsNotIssueReasonText != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, tdsNotIssueReasonText, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void sn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SbpAttractionSelectionTime.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionSelectionTime.class);
        while (it.hasNext()) {
            SbpAttractionSelectionTime sbpAttractionSelectionTime = (SbpAttractionSelectionTime) it.next();
            if (!map.containsKey(sbpAttractionSelectionTime)) {
                if ((sbpAttractionSelectionTime instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionSelectionTime)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionSelectionTime;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(sbpAttractionSelectionTime, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(sbpAttractionSelectionTime, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, sbpAttractionSelectionTime.getTdlCanIssue(), false);
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, sbpAttractionSelectionTime.getTdsCanIssue(), false);
                String ticketNo = sbpAttractionSelectionTime.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Date nextSelectionTime = sbpAttractionSelectionTime.getNextSelectionTime();
                if (nextSelectionTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, nextSelectionTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String tdlNotIssueReasonText = sbpAttractionSelectionTime.getTdlNotIssueReasonText();
                if (tdlNotIssueReasonText != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, tdlNotIssueReasonText, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String tdsNotIssueReasonText = sbpAttractionSelectionTime.getTdsNotIssueReasonText();
                if (tdsNotIssueReasonText != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, tdsNotIssueReasonText, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy tn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SbpAttractionSelectionTime.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_sbpattractionselectiontimerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionSelectionTimeRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_sbpattractionselectiontimerealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime, io.realm.L3
    /* JADX INFO: renamed from: Ab */
    public boolean getTdlCanIssue() {
        this.h.e().i();
        return this.h.f().D(this.g.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime, io.realm.L3
    public void H(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.h.f().a(this.g.g, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.g.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime, io.realm.L3
    /* JADX INFO: renamed from: Hg */
    public boolean getTdsCanIssue() {
        this.h.e().i();
        return this.h.f().D(this.g.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime, io.realm.L3
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.h.e().i();
        return this.h.f().O(this.g.g);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<SbpAttractionSelectionTime> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime, io.realm.L3
    public void P2(Date date) {
        if (!this.h.g()) {
            this.h.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nextSelectionTime' to null.");
            }
            this.h.f().t(this.g.h, date);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nextSelectionTime' to null.");
            }
            qVarF.b().J(this.g.h, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime, io.realm.L3
    public void Sj(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.i);
                return;
            } else {
                this.h.f().a(this.g.i, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime, io.realm.L3
    /* JADX INFO: renamed from: U6 */
    public String getTdsNotIssueReasonText() {
        this.h.e().i();
        return this.h.f().O(this.g.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime, io.realm.L3
    public void Y9(boolean z) {
        if (!this.h.g()) {
            this.h.e().i();
            this.h.f().x(this.g.e, z);
        } else if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            qVarF.b().I(this.g.e, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime, io.realm.L3
    public void g9(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.j);
                return;
            } else {
                this.h.f().a(this.g.j, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime, io.realm.L3
    public void rk(boolean z) {
        if (!this.h.g()) {
            this.h.e().i();
            this.h.f().x(this.g.f, z);
        } else if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            qVarF.b().I(this.g.f, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime, io.realm.L3
    /* JADX INFO: renamed from: sf */
    public String getTdlNotIssueReasonText() {
        this.h.e().i();
        return this.h.f().O(this.g.i);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime, io.realm.L3
    /* JADX INFO: renamed from: x2 */
    public Date getNextSelectionTime() {
        this.h.e().i();
        return this.h.f().H(this.g.h);
    }
}
