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
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy extends EntertainmentOperatingV7 implements io.realm.internal.o, J1 {
    private static final OsObjectSchemaInfo l = on();
    private a j;
    private J<EntertainmentOperatingV7> k;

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
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntertainmentOperatingV7");
            this.e = a("startAt", "startAt", osObjectSchemaInfoB);
            this.f = a("endAt", "endAt", osObjectSchemaInfoB);
            this.g = a("isSunset", "isSunset", osObjectSchemaInfoB);
            this.h = a("operatingStatusV2Value", "operatingStatusV2Value", osObjectSchemaInfoB);
            this.i = a("operatingStatusMessage", "operatingStatusMessage", osObjectSchemaInfoB);
            this.j = a("entryRequest", "entryRequest", osObjectSchemaInfoB);
            this.k = a("showLineCutStatusTypeValue", "showLineCutStatusTypeValue", osObjectSchemaInfoB);
            this.l = a("showLineCutStatusMessage", "showLineCutStatusMessage", osObjectSchemaInfoB);
            this.m = a("passAcceptanceTypeValue", "passAcceptanceTypeValue", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy() {
        this.k.k();
    }

    public static EntertainmentOperatingV7 kn(M m, a aVar, EntertainmentOperatingV7 entertainmentOperatingV7, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(entertainmentOperatingV7);
        if (oVar != null) {
            return (EntertainmentOperatingV7) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntertainmentOperatingV7.class), set);
        osObjectBuilder.d1(aVar.e, entertainmentOperatingV7.getStartAt());
        osObjectBuilder.d1(aVar.f, entertainmentOperatingV7.getEndAt());
        osObjectBuilder.b1(aVar.g, Boolean.valueOf(entertainmentOperatingV7.getIsSunset()));
        osObjectBuilder.n1(aVar.h, entertainmentOperatingV7.getOperatingStatusV2Value());
        osObjectBuilder.n1(aVar.i, entertainmentOperatingV7.getOperatingStatusMessage());
        osObjectBuilder.b1(aVar.j, Boolean.valueOf(entertainmentOperatingV7.getEntryRequest()));
        osObjectBuilder.n1(aVar.k, entertainmentOperatingV7.getShowLineCutStatusTypeValue());
        osObjectBuilder.n1(aVar.l, entertainmentOperatingV7.getShowLineCutStatusMessage());
        osObjectBuilder.n1(aVar.m, entertainmentOperatingV7.getPassAcceptanceTypeValue());
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatingv7realmproxyUn = un(m, osObjectBuilder.o1());
        map.put(entertainmentOperatingV7, jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatingv7realmproxyUn);
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatingv7realmproxyUn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntertainmentOperatingV7 ln(M m, a aVar, EntertainmentOperatingV7 entertainmentOperatingV7, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entertainmentOperatingV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentOperatingV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingV7;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entertainmentOperatingV7;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entertainmentOperatingV7);
        return z2 != null ? (EntertainmentOperatingV7) z2 : kn(m, aVar, entertainmentOperatingV7, z, map, set);
    }

    public static a mn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntertainmentOperatingV7 nn(EntertainmentOperatingV7 entertainmentOperatingV7, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntertainmentOperatingV7 entertainmentOperatingV8;
        if (i > i2 || entertainmentOperatingV7 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entertainmentOperatingV7);
        if (aVar == null) {
            entertainmentOperatingV8 = new EntertainmentOperatingV7();
            map.put(entertainmentOperatingV7, new io.realm.internal.o.a<>(i, entertainmentOperatingV8));
        } else {
            if (i >= aVar.a) {
                return (EntertainmentOperatingV7) aVar.b;
            }
            EntertainmentOperatingV7 entertainmentOperatingV9 = (EntertainmentOperatingV7) aVar.b;
            aVar.a = i;
            entertainmentOperatingV8 = entertainmentOperatingV9;
        }
        entertainmentOperatingV8.B(entertainmentOperatingV7.getStartAt());
        entertainmentOperatingV8.E(entertainmentOperatingV7.getEndAt());
        entertainmentOperatingV8.W0(entertainmentOperatingV7.getIsSunset());
        entertainmentOperatingV8.Y0(entertainmentOperatingV7.getOperatingStatusV2Value());
        entertainmentOperatingV8.e1(entertainmentOperatingV7.getOperatingStatusMessage());
        entertainmentOperatingV8.b0(entertainmentOperatingV7.getEntryRequest());
        entertainmentOperatingV8.Kc(entertainmentOperatingV7.getShowLineCutStatusTypeValue());
        entertainmentOperatingV8.Rd(entertainmentOperatingV7.getShowLineCutStatusMessage());
        entertainmentOperatingV8.W1(entertainmentOperatingV7.getPassAcceptanceTypeValue());
        return entertainmentOperatingV8;
    }

    private static OsObjectSchemaInfo on() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntertainmentOperatingV7", false, 9, 0);
        RealmFieldType realmFieldType = RealmFieldType.DATE;
        bVar.b("", "startAt", realmFieldType, false, false, true);
        bVar.b("", "endAt", realmFieldType, false, false, false);
        RealmFieldType realmFieldType2 = RealmFieldType.BOOLEAN;
        bVar.b("", "isSunset", realmFieldType2, false, false, true);
        RealmFieldType realmFieldType3 = RealmFieldType.STRING;
        bVar.b("", "operatingStatusV2Value", realmFieldType3, false, false, false);
        bVar.b("", "operatingStatusMessage", realmFieldType3, false, false, false);
        bVar.b("", "entryRequest", realmFieldType2, false, false, true);
        bVar.b("", "showLineCutStatusTypeValue", realmFieldType3, false, false, false);
        bVar.b("", "showLineCutStatusMessage", realmFieldType3, false, false, false);
        bVar.b("", "passAcceptanceTypeValue", realmFieldType3, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo pn() {
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long qn(M m, EntertainmentOperatingV7 entertainmentOperatingV7, Map<Z, Long> map) {
        if ((entertainmentOperatingV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentOperatingV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingV7;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntertainmentOperatingV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentOperatingV7.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entertainmentOperatingV7, Long.valueOf(jCreateRow));
        Date startAt = entertainmentOperatingV7.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = entertainmentOperatingV7.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, entertainmentOperatingV7.getIsSunset(), false);
        String operatingStatusV2Value = entertainmentOperatingV7.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
        }
        String operatingStatusMessage = entertainmentOperatingV7.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.j, jCreateRow, entertainmentOperatingV7.getEntryRequest(), false);
        String showLineCutStatusTypeValue = entertainmentOperatingV7.getShowLineCutStatusTypeValue();
        if (showLineCutStatusTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, showLineCutStatusTypeValue, false);
        }
        String showLineCutStatusMessage = entertainmentOperatingV7.getShowLineCutStatusMessage();
        if (showLineCutStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, showLineCutStatusMessage, false);
        }
        String passAcceptanceTypeValue = entertainmentOperatingV7.getPassAcceptanceTypeValue();
        if (passAcceptanceTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.m, jCreateRow, passAcceptanceTypeValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void rn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntertainmentOperatingV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentOperatingV7.class);
        while (it.hasNext()) {
            EntertainmentOperatingV7 entertainmentOperatingV7 = (EntertainmentOperatingV7) it.next();
            if (!map.containsKey(entertainmentOperatingV7)) {
                if ((entertainmentOperatingV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentOperatingV7)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingV7;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entertainmentOperatingV7, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entertainmentOperatingV7, Long.valueOf(jCreateRow));
                Date startAt = entertainmentOperatingV7.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = entertainmentOperatingV7.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, entertainmentOperatingV7.getIsSunset(), false);
                String operatingStatusV2Value = entertainmentOperatingV7.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
                }
                String operatingStatusMessage = entertainmentOperatingV7.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.j, jCreateRow, entertainmentOperatingV7.getEntryRequest(), false);
                String showLineCutStatusTypeValue = entertainmentOperatingV7.getShowLineCutStatusTypeValue();
                if (showLineCutStatusTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, showLineCutStatusTypeValue, false);
                }
                String showLineCutStatusMessage = entertainmentOperatingV7.getShowLineCutStatusMessage();
                if (showLineCutStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, showLineCutStatusMessage, false);
                }
                String passAcceptanceTypeValue = entertainmentOperatingV7.getPassAcceptanceTypeValue();
                if (passAcceptanceTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jCreateRow, passAcceptanceTypeValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long sn(M m, EntertainmentOperatingV7 entertainmentOperatingV7, Map<Z, Long> map) {
        if ((entertainmentOperatingV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentOperatingV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingV7;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntertainmentOperatingV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentOperatingV7.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entertainmentOperatingV7, Long.valueOf(jCreateRow));
        Date startAt = entertainmentOperatingV7.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date endAt = entertainmentOperatingV7.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, entertainmentOperatingV7.getIsSunset(), false);
        String operatingStatusV2Value = entertainmentOperatingV7.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String operatingStatusMessage = entertainmentOperatingV7.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.j, jCreateRow, entertainmentOperatingV7.getEntryRequest(), false);
        String showLineCutStatusTypeValue = entertainmentOperatingV7.getShowLineCutStatusTypeValue();
        if (showLineCutStatusTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, showLineCutStatusTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String showLineCutStatusMessage = entertainmentOperatingV7.getShowLineCutStatusMessage();
        if (showLineCutStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, showLineCutStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        }
        String passAcceptanceTypeValue = entertainmentOperatingV7.getPassAcceptanceTypeValue();
        if (passAcceptanceTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.m, jCreateRow, passAcceptanceTypeValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void tn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntertainmentOperatingV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentOperatingV7.class);
        while (it.hasNext()) {
            EntertainmentOperatingV7 entertainmentOperatingV7 = (EntertainmentOperatingV7) it.next();
            if (!map.containsKey(entertainmentOperatingV7)) {
                if ((entertainmentOperatingV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentOperatingV7)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingV7;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entertainmentOperatingV7, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entertainmentOperatingV7, Long.valueOf(jCreateRow));
                Date startAt = entertainmentOperatingV7.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date endAt = entertainmentOperatingV7.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, entertainmentOperatingV7.getIsSunset(), false);
                String operatingStatusV2Value = entertainmentOperatingV7.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String operatingStatusMessage = entertainmentOperatingV7.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.j, jCreateRow, entertainmentOperatingV7.getEntryRequest(), false);
                String showLineCutStatusTypeValue = entertainmentOperatingV7.getShowLineCutStatusTypeValue();
                if (showLineCutStatusTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, showLineCutStatusTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                String showLineCutStatusMessage = entertainmentOperatingV7.getShowLineCutStatusMessage();
                if (showLineCutStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, showLineCutStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
                String passAcceptanceTypeValue = entertainmentOperatingV7.getPassAcceptanceTypeValue();
                if (passAcceptanceTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jCreateRow, passAcceptanceTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy un(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntertainmentOperatingV7.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatingv7realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingV7RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatingv7realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    public void B(Date date) {
        if (!this.k.g()) {
            this.k.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.k.f().t(this.j.e, date);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.j.e, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    public void E(Date date) {
        if (!this.k.g()) {
            this.k.e().i();
            if (date == null) {
                this.k.f().n(this.j.f);
                return;
            } else {
                this.k.f().t(this.j.f, date);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (date == null) {
                qVarF.b().N(this.j.f, qVarF.T(), true);
            } else {
                qVarF.b().J(this.j.f, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.k.e().i();
        if (this.k.f().k(this.j.f)) {
            return null;
        }
        return this.k.f().H(this.j.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    public void Kc(String str) {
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
    public void Ki() {
        if (this.k != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.j = (a) dVar.c();
        J<EntertainmentOperatingV7> j = new J<>(this);
        this.k = j;
        j.m(dVar.e());
        this.k.n(dVar.f());
        this.k.j(dVar.b());
        this.k.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    public void Rd(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    /* JADX INFO: renamed from: T */
    public boolean getEntryRequest() {
        this.k.e().i();
        return this.k.f().D(this.j.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    /* JADX INFO: renamed from: Vc */
    public String getShowLineCutStatusMessage() {
        this.k.e().i();
        return this.k.f().O(this.j.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    public void W0(boolean z) {
        if (!this.k.g()) {
            this.k.e().i();
            this.k.f().x(this.j.g, z);
        } else if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            qVarF.b().I(this.j.g, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    public void W1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.m);
                return;
            } else {
                this.k.f().a(this.j.m, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    /* JADX INFO: renamed from: Xh */
    public String getShowLineCutStatusTypeValue() {
        this.k.e().i();
        return this.k.f().O(this.j.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    public void Y0(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.h);
                return;
            } else {
                this.k.f().a(this.j.h, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    public void b0(boolean z) {
        if (!this.k.g()) {
            this.k.e().i();
            this.k.f().x(this.j.j, z);
        } else if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            qVarF.b().I(this.j.j, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    /* JADX INFO: renamed from: c0 */
    public boolean getIsSunset() {
        this.k.e().i();
        return this.k.f().D(this.j.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    public void e1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.i);
                return;
            } else {
                this.k.f().a(this.j.i, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    /* JADX INFO: renamed from: f1 */
    public String getOperatingStatusV2Value() {
        this.k.e().i();
        return this.k.f().O(this.j.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    /* JADX INFO: renamed from: f2 */
    public String getPassAcceptanceTypeValue() {
        this.k.e().i();
        return this.k.f().O(this.j.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    /* JADX INFO: renamed from: h1 */
    public String getOperatingStatusMessage() {
        this.k.e().i();
        return this.k.f().O(this.j.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7, io.realm.J1
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.k.e().i();
        return this.k.f().H(this.j.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.k;
    }
}
