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
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy extends ShopConditionOperatingV5 implements io.realm.internal.o, Q3 {
    private static final OsObjectSchemaInfo i = ln();
    private a g;
    private J<ShopConditionOperatingV5> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ShopConditionOperatingV5");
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

    jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy() {
        this.h.k();
    }

    public static ShopConditionOperatingV5 hn(M m, a aVar, ShopConditionOperatingV5 shopConditionOperatingV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(shopConditionOperatingV5);
        if (oVar != null) {
            return (ShopConditionOperatingV5) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ShopConditionOperatingV5.class), set);
        osObjectBuilder.d1(aVar.e, shopConditionOperatingV5.getStartAt());
        osObjectBuilder.d1(aVar.f, shopConditionOperatingV5.getEndAt());
        osObjectBuilder.n1(aVar.g, shopConditionOperatingV5.getOperatingStatusV2Value());
        osObjectBuilder.n1(aVar.h, shopConditionOperatingV5.getOperatingStatusMessage());
        osObjectBuilder.b1(aVar.i, Boolean.valueOf(shopConditionOperatingV5.getIsSunset()));
        osObjectBuilder.n1(aVar.j, shopConditionOperatingV5.getPassAcceptanceTypeValue());
        jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_shopconditionoperatingv5realmproxyRn = rn(m, osObjectBuilder.o1());
        map.put(shopConditionOperatingV5, jp_tokyodisneyresort_portalapp_domain_data_shopconditionoperatingv5realmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_shopconditionoperatingv5realmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ShopConditionOperatingV5 in(M m, a aVar, ShopConditionOperatingV5 shopConditionOperatingV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((shopConditionOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopConditionOperatingV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) shopConditionOperatingV5;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return shopConditionOperatingV5;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(shopConditionOperatingV5);
        return z2 != null ? (ShopConditionOperatingV5) z2 : hn(m, aVar, shopConditionOperatingV5, z, map, set);
    }

    public static a jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ShopConditionOperatingV5 kn(ShopConditionOperatingV5 shopConditionOperatingV5, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        ShopConditionOperatingV5 shopConditionOperatingV6;
        if (i2 > i3 || shopConditionOperatingV5 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(shopConditionOperatingV5);
        if (aVar == null) {
            shopConditionOperatingV6 = new ShopConditionOperatingV5();
            map.put(shopConditionOperatingV5, new io.realm.internal.o.a<>(i2, shopConditionOperatingV6));
        } else {
            if (i2 >= aVar.a) {
                return (ShopConditionOperatingV5) aVar.b;
            }
            ShopConditionOperatingV5 shopConditionOperatingV7 = (ShopConditionOperatingV5) aVar.b;
            aVar.a = i2;
            shopConditionOperatingV6 = shopConditionOperatingV7;
        }
        shopConditionOperatingV6.B(shopConditionOperatingV5.getStartAt());
        shopConditionOperatingV6.E(shopConditionOperatingV5.getEndAt());
        shopConditionOperatingV6.Y0(shopConditionOperatingV5.getOperatingStatusV2Value());
        shopConditionOperatingV6.e1(shopConditionOperatingV5.getOperatingStatusMessage());
        shopConditionOperatingV6.W0(shopConditionOperatingV5.getIsSunset());
        shopConditionOperatingV6.W1(shopConditionOperatingV5.getPassAcceptanceTypeValue());
        return shopConditionOperatingV6;
    }

    private static OsObjectSchemaInfo ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ShopConditionOperatingV5", false, 6, 0);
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
    public static long nn(M m, ShopConditionOperatingV5 shopConditionOperatingV5, Map<Z, Long> map) {
        if ((shopConditionOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopConditionOperatingV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) shopConditionOperatingV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ShopConditionOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShopConditionOperatingV5.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(shopConditionOperatingV5, Long.valueOf(jCreateRow));
        Date startAt = shopConditionOperatingV5.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = shopConditionOperatingV5.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
        }
        String operatingStatusV2Value = shopConditionOperatingV5.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, operatingStatusV2Value, false);
        }
        String operatingStatusMessage = shopConditionOperatingV5.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusMessage, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, shopConditionOperatingV5.getIsSunset(), false);
        String passAcceptanceTypeValue = shopConditionOperatingV5.getPassAcceptanceTypeValue();
        if (passAcceptanceTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, passAcceptanceTypeValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ShopConditionOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShopConditionOperatingV5.class);
        while (it.hasNext()) {
            ShopConditionOperatingV5 shopConditionOperatingV5 = (ShopConditionOperatingV5) it.next();
            if (!map.containsKey(shopConditionOperatingV5)) {
                if ((shopConditionOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopConditionOperatingV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) shopConditionOperatingV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(shopConditionOperatingV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(shopConditionOperatingV5, Long.valueOf(jCreateRow));
                Date startAt = shopConditionOperatingV5.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = shopConditionOperatingV5.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                }
                String operatingStatusV2Value = shopConditionOperatingV5.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, operatingStatusV2Value, false);
                }
                String operatingStatusMessage = shopConditionOperatingV5.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusMessage, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, shopConditionOperatingV5.getIsSunset(), false);
                String passAcceptanceTypeValue = shopConditionOperatingV5.getPassAcceptanceTypeValue();
                if (passAcceptanceTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, passAcceptanceTypeValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, ShopConditionOperatingV5 shopConditionOperatingV5, Map<Z, Long> map) {
        if ((shopConditionOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopConditionOperatingV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) shopConditionOperatingV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ShopConditionOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShopConditionOperatingV5.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(shopConditionOperatingV5, Long.valueOf(jCreateRow));
        Date startAt = shopConditionOperatingV5.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date endAt = shopConditionOperatingV5.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String operatingStatusV2Value = shopConditionOperatingV5.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, operatingStatusV2Value, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String operatingStatusMessage = shopConditionOperatingV5.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusMessage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, shopConditionOperatingV5.getIsSunset(), false);
        String passAcceptanceTypeValue = shopConditionOperatingV5.getPassAcceptanceTypeValue();
        if (passAcceptanceTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, passAcceptanceTypeValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ShopConditionOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ShopConditionOperatingV5.class);
        while (it.hasNext()) {
            ShopConditionOperatingV5 shopConditionOperatingV5 = (ShopConditionOperatingV5) it.next();
            if (!map.containsKey(shopConditionOperatingV5)) {
                if ((shopConditionOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(shopConditionOperatingV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) shopConditionOperatingV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(shopConditionOperatingV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(shopConditionOperatingV5, Long.valueOf(jCreateRow));
                Date startAt = shopConditionOperatingV5.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date endAt = shopConditionOperatingV5.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String operatingStatusV2Value = shopConditionOperatingV5.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, operatingStatusV2Value, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String operatingStatusMessage = shopConditionOperatingV5.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.i, jCreateRow, shopConditionOperatingV5.getIsSunset(), false);
                String passAcceptanceTypeValue = shopConditionOperatingV5.getPassAcceptanceTypeValue();
                if (passAcceptanceTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, passAcceptanceTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy rn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ShopConditionOperatingV5.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_shopconditionoperatingv5realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ShopConditionOperatingV5RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_shopconditionoperatingv5realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5, io.realm.Q3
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5, io.realm.Q3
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5, io.realm.Q3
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
        J<ShopConditionOperatingV5> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5, io.realm.Q3
    public void W0(boolean z) {
        if (!this.h.g()) {
            this.h.e().i();
            this.h.f().x(this.g.i, z);
        } else if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            qVarF.b().I(this.g.i, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5, io.realm.Q3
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5, io.realm.Q3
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5, io.realm.Q3
    /* JADX INFO: renamed from: c0 */
    public boolean getIsSunset() {
        this.h.e().i();
        return this.h.f().D(this.g.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5, io.realm.Q3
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5, io.realm.Q3
    /* JADX INFO: renamed from: f1 */
    public String getOperatingStatusV2Value() {
        this.h.e().i();
        return this.h.f().O(this.g.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5, io.realm.Q3
    /* JADX INFO: renamed from: f2 */
    public String getPassAcceptanceTypeValue() {
        this.h.e().i();
        return this.h.f().O(this.g.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5, io.realm.Q3
    /* JADX INFO: renamed from: h1 */
    public String getOperatingStatusMessage() {
        this.h.e().i();
        return this.h.f().O(this.g.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5, io.realm.Q3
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
