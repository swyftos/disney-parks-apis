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
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy extends AttractionConditionOperatingV5 implements io.realm.internal.o, InterfaceC1612u1 {
    private static final OsObjectSchemaInfo i = ln();
    private a g;
    private J<AttractionConditionOperatingV5> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("AttractionConditionOperatingV5");
            this.e = a("startAt", "startAt", osObjectSchemaInfoB);
            this.f = a("endAt", "endAt", osObjectSchemaInfoB);
            this.g = a("operatingStatusV2Value", "operatingStatusV2Value", osObjectSchemaInfoB);
            this.h = a("operatingStatusMessage", "operatingStatusMessage", osObjectSchemaInfoB);
            this.i = a("isSunset", "isSunset", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy() {
        this.h.k();
    }

    public static AttractionConditionOperatingV5 hn(M m, a aVar, AttractionConditionOperatingV5 attractionConditionOperatingV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(attractionConditionOperatingV5);
        if (oVar != null) {
            return (AttractionConditionOperatingV5) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(AttractionConditionOperatingV5.class), set);
        osObjectBuilder.d1(aVar.e, attractionConditionOperatingV5.getStartAt());
        osObjectBuilder.d1(aVar.f, attractionConditionOperatingV5.getEndAt());
        osObjectBuilder.n1(aVar.g, attractionConditionOperatingV5.getOperatingStatusV2Value());
        osObjectBuilder.n1(aVar.h, attractionConditionOperatingV5.getOperatingStatusMessage());
        osObjectBuilder.b1(aVar.i, Boolean.valueOf(attractionConditionOperatingV5.getIsSunset()));
        osObjectBuilder.n1(aVar.j, attractionConditionOperatingV5.getPassAcceptanceTypeValue());
        jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractionconditionoperatingv5realmproxyRn = rn(m, osObjectBuilder.o1());
        map.put(attractionConditionOperatingV5, jp_tokyodisneyresort_portalapp_domain_data_attractionconditionoperatingv5realmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_attractionconditionoperatingv5realmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AttractionConditionOperatingV5 in(M m, a aVar, AttractionConditionOperatingV5 attractionConditionOperatingV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((attractionConditionOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionConditionOperatingV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionConditionOperatingV5;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return attractionConditionOperatingV5;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(attractionConditionOperatingV5);
        return z2 != null ? (AttractionConditionOperatingV5) z2 : hn(m, aVar, attractionConditionOperatingV5, z, map, set);
    }

    public static a jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AttractionConditionOperatingV5 kn(AttractionConditionOperatingV5 attractionConditionOperatingV5, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        AttractionConditionOperatingV5 attractionConditionOperatingV6;
        if (i2 > i3 || attractionConditionOperatingV5 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(attractionConditionOperatingV5);
        if (aVar == null) {
            attractionConditionOperatingV6 = new AttractionConditionOperatingV5();
            map.put(attractionConditionOperatingV5, new io.realm.internal.o.a<>(i2, attractionConditionOperatingV6));
        } else {
            if (i2 >= aVar.a) {
                return (AttractionConditionOperatingV5) aVar.b;
            }
            AttractionConditionOperatingV5 attractionConditionOperatingV7 = (AttractionConditionOperatingV5) aVar.b;
            aVar.a = i2;
            attractionConditionOperatingV6 = attractionConditionOperatingV7;
        }
        attractionConditionOperatingV6.B(attractionConditionOperatingV5.getStartAt());
        attractionConditionOperatingV6.E(attractionConditionOperatingV5.getEndAt());
        attractionConditionOperatingV6.Y0(attractionConditionOperatingV5.getOperatingStatusV2Value());
        attractionConditionOperatingV6.e1(attractionConditionOperatingV5.getOperatingStatusMessage());
        attractionConditionOperatingV6.W0(attractionConditionOperatingV5.getIsSunset());
        attractionConditionOperatingV6.W1(attractionConditionOperatingV5.getPassAcceptanceTypeValue());
        return attractionConditionOperatingV6;
    }

    private static OsObjectSchemaInfo ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "AttractionConditionOperatingV5", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.DATE;
        bVar.b("", "startAt", realmFieldType, false, false, true);
        bVar.b("", "endAt", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "operatingStatusV2Value", realmFieldType2, false, false, false);
        bVar.b("", "operatingStatusMessage", realmFieldType2, false, false, false);
        bVar.b("", "isSunset", RealmFieldType.BOOLEAN, false, false, true);
        bVar.b("", "passAcceptanceTypeValue", realmFieldType2, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo mn() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, AttractionConditionOperatingV5 attractionConditionOperatingV5, Map<Z, Long> map) {
        if ((attractionConditionOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionConditionOperatingV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionConditionOperatingV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AttractionConditionOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionConditionOperatingV5.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(attractionConditionOperatingV5, Long.valueOf(jCreateRow));
        Date startAt = attractionConditionOperatingV5.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = attractionConditionOperatingV5.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
        }
        String operatingStatusV2Value = attractionConditionOperatingV5.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, operatingStatusV2Value, false);
        }
        String operatingStatusMessage = attractionConditionOperatingV5.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusMessage, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, attractionConditionOperatingV5.getIsSunset(), false);
        String passAcceptanceTypeValue = attractionConditionOperatingV5.getPassAcceptanceTypeValue();
        if (passAcceptanceTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, passAcceptanceTypeValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AttractionConditionOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionConditionOperatingV5.class);
        while (it.hasNext()) {
            AttractionConditionOperatingV5 attractionConditionOperatingV5 = (AttractionConditionOperatingV5) it.next();
            if (!map.containsKey(attractionConditionOperatingV5)) {
                if ((attractionConditionOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionConditionOperatingV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) attractionConditionOperatingV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(attractionConditionOperatingV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(attractionConditionOperatingV5, Long.valueOf(jCreateRow));
                Date startAt = attractionConditionOperatingV5.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = attractionConditionOperatingV5.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                }
                String operatingStatusV2Value = attractionConditionOperatingV5.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, operatingStatusV2Value, false);
                }
                String operatingStatusMessage = attractionConditionOperatingV5.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusMessage, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, attractionConditionOperatingV5.getIsSunset(), false);
                String passAcceptanceTypeValue = attractionConditionOperatingV5.getPassAcceptanceTypeValue();
                if (passAcceptanceTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, passAcceptanceTypeValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, AttractionConditionOperatingV5 attractionConditionOperatingV5, Map<Z, Long> map) {
        if ((attractionConditionOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionConditionOperatingV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionConditionOperatingV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AttractionConditionOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionConditionOperatingV5.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(attractionConditionOperatingV5, Long.valueOf(jCreateRow));
        Date startAt = attractionConditionOperatingV5.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date endAt = attractionConditionOperatingV5.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String operatingStatusV2Value = attractionConditionOperatingV5.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, operatingStatusV2Value, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String operatingStatusMessage = attractionConditionOperatingV5.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, attractionConditionOperatingV5.getIsSunset(), false);
        String passAcceptanceTypeValue = attractionConditionOperatingV5.getPassAcceptanceTypeValue();
        if (passAcceptanceTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, passAcceptanceTypeValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AttractionConditionOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionConditionOperatingV5.class);
        while (it.hasNext()) {
            AttractionConditionOperatingV5 attractionConditionOperatingV5 = (AttractionConditionOperatingV5) it.next();
            if (!map.containsKey(attractionConditionOperatingV5)) {
                if ((attractionConditionOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionConditionOperatingV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) attractionConditionOperatingV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(attractionConditionOperatingV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(attractionConditionOperatingV5, Long.valueOf(jCreateRow));
                Date startAt = attractionConditionOperatingV5.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date endAt = attractionConditionOperatingV5.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String operatingStatusV2Value = attractionConditionOperatingV5.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, operatingStatusV2Value, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String operatingStatusMessage = attractionConditionOperatingV5.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, attractionConditionOperatingV5.getIsSunset(), false);
                String passAcceptanceTypeValue = attractionConditionOperatingV5.getPassAcceptanceTypeValue();
                if (passAcceptanceTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, passAcceptanceTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy rn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(AttractionConditionOperatingV5.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractionconditionoperatingv5realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionOperatingV5RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_attractionconditionoperatingv5realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5, io.realm.InterfaceC1612u1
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5, io.realm.InterfaceC1612u1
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5, io.realm.InterfaceC1612u1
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
        J<AttractionConditionOperatingV5> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5, io.realm.InterfaceC1612u1
    public void W0(boolean z) {
        if (!this.h.g()) {
            this.h.e().i();
            this.h.f().x(this.g.i, z);
        } else if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            qVarF.b().I(this.g.i, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5, io.realm.InterfaceC1612u1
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5, io.realm.InterfaceC1612u1
    public void Y0(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.g);
                return;
            } else {
                this.h.f().a(this.g.g, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5, io.realm.InterfaceC1612u1
    /* JADX INFO: renamed from: c0 */
    public boolean getIsSunset() {
        this.h.e().i();
        return this.h.f().D(this.g.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5, io.realm.InterfaceC1612u1
    public void e1(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5, io.realm.InterfaceC1612u1
    /* JADX INFO: renamed from: f1 */
    public String getOperatingStatusV2Value() {
        this.h.e().i();
        return this.h.f().O(this.g.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5, io.realm.InterfaceC1612u1
    /* JADX INFO: renamed from: f2 */
    public String getPassAcceptanceTypeValue() {
        this.h.e().i();
        return this.h.f().O(this.g.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5, io.realm.InterfaceC1612u1
    /* JADX INFO: renamed from: h1 */
    public String getOperatingStatusMessage() {
        this.h.e().i();
        return this.h.f().O(this.g.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5, io.realm.InterfaceC1612u1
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
