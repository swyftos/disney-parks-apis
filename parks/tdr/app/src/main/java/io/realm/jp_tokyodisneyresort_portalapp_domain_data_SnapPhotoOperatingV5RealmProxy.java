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
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy extends SnapPhotoOperatingV5 implements io.realm.internal.o, X3 {
    private static final OsObjectSchemaInfo h = jn();
    private a f;
    private J<SnapPhotoOperatingV5> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("SnapPhotoOperatingV5");
            this.e = a("startAt", "startAt", osObjectSchemaInfoB);
            this.f = a("endAt", "endAt", osObjectSchemaInfoB);
            this.g = a("isSunset", "isSunset", osObjectSchemaInfoB);
            this.h = a("operatingStatusV2Value", "operatingStatusV2Value", osObjectSchemaInfoB);
            this.i = a("operatingStatusMessage", "operatingStatusMessage", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy() {
        this.g.k();
    }

    public static SnapPhotoOperatingV5 fn(M m, a aVar, SnapPhotoOperatingV5 snapPhotoOperatingV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(snapPhotoOperatingV5);
        if (oVar != null) {
            return (SnapPhotoOperatingV5) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SnapPhotoOperatingV5.class), set);
        osObjectBuilder.d1(aVar.e, snapPhotoOperatingV5.getStartAt());
        osObjectBuilder.d1(aVar.f, snapPhotoOperatingV5.getEndAt());
        osObjectBuilder.b1(aVar.g, Boolean.valueOf(snapPhotoOperatingV5.getIsSunset()));
        osObjectBuilder.n1(aVar.h, snapPhotoOperatingV5.getOperatingStatusV2Value());
        osObjectBuilder.n1(aVar.i, snapPhotoOperatingV5.getOperatingStatusMessage());
        jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_snapphotooperatingv5realmproxyPn = pn(m, osObjectBuilder.o1());
        map.put(snapPhotoOperatingV5, jp_tokyodisneyresort_portalapp_domain_data_snapphotooperatingv5realmproxyPn);
        return jp_tokyodisneyresort_portalapp_domain_data_snapphotooperatingv5realmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SnapPhotoOperatingV5 gn(M m, a aVar, SnapPhotoOperatingV5 snapPhotoOperatingV5, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((snapPhotoOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhotoOperatingV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) snapPhotoOperatingV5;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return snapPhotoOperatingV5;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(snapPhotoOperatingV5);
        return z2 != null ? (SnapPhotoOperatingV5) z2 : fn(m, aVar, snapPhotoOperatingV5, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SnapPhotoOperatingV5 in(SnapPhotoOperatingV5 snapPhotoOperatingV5, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SnapPhotoOperatingV5 snapPhotoOperatingV6;
        if (i > i2 || snapPhotoOperatingV5 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(snapPhotoOperatingV5);
        if (aVar == null) {
            snapPhotoOperatingV6 = new SnapPhotoOperatingV5();
            map.put(snapPhotoOperatingV5, new io.realm.internal.o.a<>(i, snapPhotoOperatingV6));
        } else {
            if (i >= aVar.a) {
                return (SnapPhotoOperatingV5) aVar.b;
            }
            SnapPhotoOperatingV5 snapPhotoOperatingV7 = (SnapPhotoOperatingV5) aVar.b;
            aVar.a = i;
            snapPhotoOperatingV6 = snapPhotoOperatingV7;
        }
        snapPhotoOperatingV6.B(snapPhotoOperatingV5.getStartAt());
        snapPhotoOperatingV6.E(snapPhotoOperatingV5.getEndAt());
        snapPhotoOperatingV6.W0(snapPhotoOperatingV5.getIsSunset());
        snapPhotoOperatingV6.Y0(snapPhotoOperatingV5.getOperatingStatusV2Value());
        snapPhotoOperatingV6.e1(snapPhotoOperatingV5.getOperatingStatusMessage());
        return snapPhotoOperatingV6;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SnapPhotoOperatingV5", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.DATE;
        bVar.b("", "startAt", realmFieldType, false, false, true);
        bVar.b("", "endAt", realmFieldType, false, false, true);
        bVar.b("", "isSunset", RealmFieldType.BOOLEAN, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "operatingStatusV2Value", realmFieldType2, false, false, false);
        bVar.b("", "operatingStatusMessage", realmFieldType2, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo kn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, SnapPhotoOperatingV5 snapPhotoOperatingV5, Map<Z, Long> map) {
        if ((snapPhotoOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhotoOperatingV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) snapPhotoOperatingV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SnapPhotoOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SnapPhotoOperatingV5.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(snapPhotoOperatingV5, Long.valueOf(jCreateRow));
        Date startAt = snapPhotoOperatingV5.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = snapPhotoOperatingV5.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, snapPhotoOperatingV5.getIsSunset(), false);
        String operatingStatusV2Value = snapPhotoOperatingV5.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
        }
        String operatingStatusMessage = snapPhotoOperatingV5.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SnapPhotoOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SnapPhotoOperatingV5.class);
        while (it.hasNext()) {
            SnapPhotoOperatingV5 snapPhotoOperatingV5 = (SnapPhotoOperatingV5) it.next();
            if (!map.containsKey(snapPhotoOperatingV5)) {
                if ((snapPhotoOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhotoOperatingV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) snapPhotoOperatingV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(snapPhotoOperatingV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(snapPhotoOperatingV5, Long.valueOf(jCreateRow));
                Date startAt = snapPhotoOperatingV5.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = snapPhotoOperatingV5.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, snapPhotoOperatingV5.getIsSunset(), false);
                String operatingStatusV2Value = snapPhotoOperatingV5.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
                }
                String operatingStatusMessage = snapPhotoOperatingV5.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, SnapPhotoOperatingV5 snapPhotoOperatingV5, Map<Z, Long> map) {
        if ((snapPhotoOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhotoOperatingV5)) {
            io.realm.internal.o oVar = (io.realm.internal.o) snapPhotoOperatingV5;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SnapPhotoOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SnapPhotoOperatingV5.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(snapPhotoOperatingV5, Long.valueOf(jCreateRow));
        Date startAt = snapPhotoOperatingV5.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date endAt = snapPhotoOperatingV5.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, snapPhotoOperatingV5.getIsSunset(), false);
        String operatingStatusV2Value = snapPhotoOperatingV5.getOperatingStatusV2Value();
        if (operatingStatusV2Value != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String operatingStatusMessage = snapPhotoOperatingV5.getOperatingStatusMessage();
        if (operatingStatusMessage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SnapPhotoOperatingV5.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SnapPhotoOperatingV5.class);
        while (it.hasNext()) {
            SnapPhotoOperatingV5 snapPhotoOperatingV5 = (SnapPhotoOperatingV5) it.next();
            if (!map.containsKey(snapPhotoOperatingV5)) {
                if ((snapPhotoOperatingV5 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(snapPhotoOperatingV5)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) snapPhotoOperatingV5;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(snapPhotoOperatingV5, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(snapPhotoOperatingV5, Long.valueOf(jCreateRow));
                Date startAt = snapPhotoOperatingV5.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date endAt = snapPhotoOperatingV5.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, snapPhotoOperatingV5.getIsSunset(), false);
                String operatingStatusV2Value = snapPhotoOperatingV5.getOperatingStatusV2Value();
                if (operatingStatusV2Value != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, operatingStatusV2Value, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String operatingStatusMessage = snapPhotoOperatingV5.getOperatingStatusMessage();
                if (operatingStatusMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, operatingStatusMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SnapPhotoOperatingV5.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy jp_tokyodisneyresort_portalapp_domain_data_snapphotooperatingv5realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoOperatingV5RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_snapphotooperatingv5realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5, io.realm.X3
    public void B(Date date) {
        if (!this.g.g()) {
            this.g.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.g.f().t(this.f.e, date);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.f.e, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5, io.realm.X3
    public void E(Date date) {
        if (!this.g.g()) {
            this.g.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            this.g.f().t(this.f.f, date);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            qVarF.b().J(this.f.f, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5, io.realm.X3
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.g.e().i();
        return this.g.f().H(this.f.f);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<SnapPhotoOperatingV5> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5, io.realm.X3
    public void W0(boolean z) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().x(this.f.g, z);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().I(this.f.g, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5, io.realm.X3
    public void Y0(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5, io.realm.X3
    /* JADX INFO: renamed from: c0 */
    public boolean getIsSunset() {
        this.g.e().i();
        return this.g.f().D(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5, io.realm.X3
    public void e1(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.i);
                return;
            } else {
                this.g.f().a(this.f.i, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5, io.realm.X3
    /* JADX INFO: renamed from: f1 */
    public String getOperatingStatusV2Value() {
        this.g.e().i();
        return this.g.f().O(this.f.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5, io.realm.X3
    /* JADX INFO: renamed from: h1 */
    public String getOperatingStatusMessage() {
        this.g.e().i();
        return this.g.f().O(this.f.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5, io.realm.X3
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.g.e().i();
        return this.g.f().H(this.f.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }
}
