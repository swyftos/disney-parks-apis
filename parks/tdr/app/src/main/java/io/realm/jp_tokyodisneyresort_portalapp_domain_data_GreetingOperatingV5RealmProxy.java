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
import jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy extends GreetingOperatingV5 implements io.realm.internal.o, InterfaceC1594q2 {
    private static final OsObjectSchemaInfo i = ln();
    private a g;
    private J<GreetingOperatingV5> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("GreetingOperatingV5");
            this.e = a("startAt", "startAt", osObjectSchemaInfoB);
            this.f = a("endAt", "endAt", osObjectSchemaInfoB);
            this.g = a("isSunset", "isSunset", osObjectSchemaInfoB);
            this.h = a("operatingStatusV2Value", "operatingStatusV2Value", osObjectSchemaInfoB);
            this.i = a("operatingStatusMessage", "operatingStatusMessage", osObjectSchemaInfoB);
            this.j = a("passAcceptanceTypeValue", "passAcceptanceTypeValue", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy() {
        this.h.k();
    }

    public static GreetingOperatingV5 hn(M m, a aVar, GreetingOperatingV5 greetingOperatingV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(greetingOperatingV5);
        if (oVar != null) {
            return (GreetingOperatingV5) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(GreetingOperatingV5.class), set);
        osObjectBuilder.d1(aVar.e, greetingOperatingV5.getStartAt());
        osObjectBuilder.d1(aVar.f, greetingOperatingV5.getEndAt());
        osObjectBuilder.b1(aVar.g, Boolean.valueOf(greetingOperatingV5.getIsSunset()));
        osObjectBuilder.n1(aVar.h, greetingOperatingV5.getOperatingStatusV2Value());
        osObjectBuilder.n1(aVar.i, greetingOperatingV5.getOperatingStatusMessage());
        osObjectBuilder.n1(aVar.j, greetingOperatingV5.getPassAcceptanceTypeValue());
        jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingoperatingv5realmproxyRn = rn(m, osObjectBuilder.o1());
        map.put(greetingOperatingV5, jp_tokyodisneyresort_portalapp_domain_data_greetingoperatingv5realmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_greetingoperatingv5realmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GreetingOperatingV5 in(M m, a aVar, GreetingOperatingV5 greetingOperatingV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((greetingOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingOperatingV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingV5;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return greetingOperatingV5;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(greetingOperatingV5);
        return z2 != null ? (GreetingOperatingV5) z2 : hn(m, aVar, greetingOperatingV5, z, map, set);
    }

    public static a jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GreetingOperatingV5 kn(GreetingOperatingV5 greetingOperatingV5, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        GreetingOperatingV5 greetingOperatingV6;
        if (i2 > i3 || greetingOperatingV5 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(greetingOperatingV5);
        if (aVar == null) {
            greetingOperatingV6 = new GreetingOperatingV5();
            map.put(greetingOperatingV5, new io.realm.internal.o.a<>(i2, greetingOperatingV6));
        } else {
            if (i2 >= aVar.a) {
                return (GreetingOperatingV5) aVar.b;
            }
            GreetingOperatingV5 greetingOperatingV7 = (GreetingOperatingV5) aVar.b;
            aVar.a = i2;
            greetingOperatingV6 = greetingOperatingV7;
        }
        greetingOperatingV6.B(greetingOperatingV5.getStartAt());
        greetingOperatingV6.E(greetingOperatingV5.getEndAt());
        greetingOperatingV6.W0(greetingOperatingV5.getIsSunset());
        greetingOperatingV6.Y0(greetingOperatingV5.getOperatingStatusV2Value());
        greetingOperatingV6.e1(greetingOperatingV5.getOperatingStatusMessage());
        greetingOperatingV6.W1(greetingOperatingV5.getPassAcceptanceTypeValue());
        return greetingOperatingV6;
    }

    private static OsObjectSchemaInfo ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "GreetingOperatingV5", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.DATE;
        bVar.b("", "startAt", realmFieldType, false, false, true);
        bVar.b("", "endAt", realmFieldType, false, false, true);
        bVar.b("", "isSunset", RealmFieldType.BOOLEAN, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "operatingStatusV2Value", realmFieldType2, false, false, false);
        bVar.b("", "operatingStatusMessage", realmFieldType2, false, false, false);
        bVar.b("", "passAcceptanceTypeValue", realmFieldType2, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo mn() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, GreetingOperatingV5 greetingOperatingV5, Map<Z, Long> map) {
        if ((greetingOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingOperatingV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(GreetingOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GreetingOperatingV5.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(greetingOperatingV5, Long.valueOf(jCreateRow));
        Date startAt = greetingOperatingV5.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = greetingOperatingV5.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, greetingOperatingV5.getIsSunset(), false);
        String operatingStatusV2Value = greetingOperatingV5.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
        }
        String operatingStatusMessage = greetingOperatingV5.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
        }
        String passAcceptanceTypeValue = greetingOperatingV5.getPassAcceptanceTypeValue();
        if (passAcceptanceTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, passAcceptanceTypeValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(GreetingOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GreetingOperatingV5.class);
        while (it.hasNext()) {
            GreetingOperatingV5 greetingOperatingV5 = (GreetingOperatingV5) it.next();
            if (!map.containsKey(greetingOperatingV5)) {
                if ((greetingOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingOperatingV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(greetingOperatingV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(greetingOperatingV5, Long.valueOf(jCreateRow));
                Date startAt = greetingOperatingV5.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = greetingOperatingV5.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, greetingOperatingV5.getIsSunset(), false);
                String operatingStatusV2Value = greetingOperatingV5.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
                }
                String operatingStatusMessage = greetingOperatingV5.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
                }
                String passAcceptanceTypeValue = greetingOperatingV5.getPassAcceptanceTypeValue();
                if (passAcceptanceTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, passAcceptanceTypeValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, GreetingOperatingV5 greetingOperatingV5, Map<Z, Long> map) {
        if ((greetingOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingOperatingV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(GreetingOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GreetingOperatingV5.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(greetingOperatingV5, Long.valueOf(jCreateRow));
        Date startAt = greetingOperatingV5.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date endAt = greetingOperatingV5.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, greetingOperatingV5.getIsSunset(), false);
        String operatingStatusV2Value = greetingOperatingV5.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String operatingStatusMessage = greetingOperatingV5.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String passAcceptanceTypeValue = greetingOperatingV5.getPassAcceptanceTypeValue();
        if (passAcceptanceTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, passAcceptanceTypeValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(GreetingOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(GreetingOperatingV5.class);
        while (it.hasNext()) {
            GreetingOperatingV5 greetingOperatingV5 = (GreetingOperatingV5) it.next();
            if (!map.containsKey(greetingOperatingV5)) {
                if ((greetingOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(greetingOperatingV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(greetingOperatingV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(greetingOperatingV5, Long.valueOf(jCreateRow));
                Date startAt = greetingOperatingV5.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date endAt = greetingOperatingV5.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, greetingOperatingV5.getIsSunset(), false);
                String operatingStatusV2Value = greetingOperatingV5.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String operatingStatusMessage = greetingOperatingV5.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String passAcceptanceTypeValue = greetingOperatingV5.getPassAcceptanceTypeValue();
                if (passAcceptanceTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, passAcceptanceTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy rn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(GreetingOperatingV5.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingoperatingv5realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingV5RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_greetingoperatingv5realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5, io.realm.InterfaceC1594q2
    public void B(Date date) {
        if (!this.h.g()) {
            this.h.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.h.f().t(this.g.e, date);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.g.e, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5, io.realm.InterfaceC1594q2
    public void E(Date date) {
        if (!this.h.g()) {
            this.h.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            this.h.f().t(this.g.f, date);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            qVarF.b().J(this.g.f, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5, io.realm.InterfaceC1594q2
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.h.e().i();
        return this.h.f().H(this.g.f);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<GreetingOperatingV5> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5, io.realm.InterfaceC1594q2
    public void W0(boolean z) {
        if (!this.h.g()) {
            this.h.e().i();
            this.h.f().x(this.g.g, z);
        } else if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            qVarF.b().I(this.g.g, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5, io.realm.InterfaceC1594q2
    public void W1(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5, io.realm.InterfaceC1594q2
    public void Y0(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.h);
                return;
            } else {
                this.h.f().a(this.g.h, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5, io.realm.InterfaceC1594q2
    /* JADX INFO: renamed from: c0 */
    public boolean getIsSunset() {
        this.h.e().i();
        return this.h.f().D(this.g.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5, io.realm.InterfaceC1594q2
    public void e1(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5, io.realm.InterfaceC1594q2
    /* JADX INFO: renamed from: f1 */
    public String getOperatingStatusV2Value() {
        this.h.e().i();
        return this.h.f().O(this.g.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5, io.realm.InterfaceC1594q2
    /* JADX INFO: renamed from: f2 */
    public String getPassAcceptanceTypeValue() {
        this.h.e().i();
        return this.h.f().O(this.g.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5, io.realm.InterfaceC1594q2
    /* JADX INFO: renamed from: h1 */
    public String getOperatingStatusMessage() {
        this.h.e().i();
        return this.h.f().O(this.g.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5, io.realm.InterfaceC1594q2
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.h.e().i();
        return this.h.f().H(this.g.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }
}
