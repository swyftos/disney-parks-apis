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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy extends GreetingOperatingHour implements io.realm.internal.o, InterfaceC3581s2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35948h = On();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f35949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private J<GreetingOperatingHour> f35950g;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35951e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35952f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35953g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35954h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f35955i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("GreetingOperatingHour");
            this.f35951e = a("from", "from", osObjectSchemaInfoB);
            this.f35952f = a("to", "to", osObjectSchemaInfoB);
            this.f35953g = a("startAt", "startAt", osObjectSchemaInfoB);
            this.f35954h = a("endAt", "endAt", osObjectSchemaInfoB);
            this.f35955i = a("isSunset", "isSunset", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35951e = aVar.f35951e;
            aVar2.f35952f = aVar.f35952f;
            aVar2.f35953g = aVar.f35953g;
            aVar2.f35954h = aVar.f35954h;
            aVar2.f35955i = aVar.f35955i;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy() {
        this.f35950g.k();
    }

    public static GreetingOperatingHour Kn(M m10, a aVar, GreetingOperatingHour greetingOperatingHour, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(greetingOperatingHour);
        if (oVar != null) {
            return (GreetingOperatingHour) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(GreetingOperatingHour.class), set);
        osObjectBuilder.n1(aVar.f35951e, greetingOperatingHour.getFrom());
        osObjectBuilder.n1(aVar.f35952f, greetingOperatingHour.getTo());
        osObjectBuilder.d1(aVar.f35953g, greetingOperatingHour.getStartAt());
        osObjectBuilder.d1(aVar.f35954h, greetingOperatingHour.getEndAt());
        osObjectBuilder.b1(aVar.f35955i, Boolean.valueOf(greetingOperatingHour.getIsSunset()));
        jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingoperatinghourrealmproxyUn = Un(m10, osObjectBuilder.o1());
        map.put(greetingOperatingHour, jp_tokyodisneyresort_portalapp_domain_data_greetingoperatinghourrealmproxyUn);
        return jp_tokyodisneyresort_portalapp_domain_data_greetingoperatinghourrealmproxyUn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GreetingOperatingHour Ln(M m10, a aVar, GreetingOperatingHour greetingOperatingHour, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((greetingOperatingHour instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(greetingOperatingHour)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingHour;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return greetingOperatingHour;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(greetingOperatingHour);
        return z11 != null ? (GreetingOperatingHour) z11 : Kn(m10, aVar, greetingOperatingHour, z10, map, set);
    }

    public static a Mn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GreetingOperatingHour Nn(GreetingOperatingHour greetingOperatingHour, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        GreetingOperatingHour greetingOperatingHour2;
        if (i10 > i11 || greetingOperatingHour == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(greetingOperatingHour);
        if (aVar == null) {
            greetingOperatingHour2 = new GreetingOperatingHour();
            map.put(greetingOperatingHour, new io.realm.internal.o.a<>(i10, greetingOperatingHour2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (GreetingOperatingHour) aVar.f34853b;
            }
            GreetingOperatingHour greetingOperatingHour3 = (GreetingOperatingHour) aVar.f34853b;
            aVar.f34852a = i10;
            greetingOperatingHour2 = greetingOperatingHour3;
        }
        greetingOperatingHour2.Z5(greetingOperatingHour.getFrom());
        greetingOperatingHour2.e5(greetingOperatingHour.getTo());
        greetingOperatingHour2.B(greetingOperatingHour.getStartAt());
        greetingOperatingHour2.E(greetingOperatingHour.getEndAt());
        greetingOperatingHour2.W0(greetingOperatingHour.getIsSunset());
        return greetingOperatingHour2;
    }

    private static OsObjectSchemaInfo On() {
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

    public static OsObjectSchemaInfo Pn() {
        return f35948h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Qn(M m10, GreetingOperatingHour greetingOperatingHour, Map<Z, Long> map) {
        if ((greetingOperatingHour instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(greetingOperatingHour)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingHour;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(GreetingOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(GreetingOperatingHour.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(greetingOperatingHour, Long.valueOf(jCreateRow));
        String from = greetingOperatingHour.getFrom();
        if (from != null) {
            Table.nativeSetString(nativePtr, aVar.f35951e, jCreateRow, from, false);
        }
        String to = greetingOperatingHour.getTo();
        if (to != null) {
            Table.nativeSetString(nativePtr, aVar.f35952f, jCreateRow, to, false);
        }
        Date startAt = greetingOperatingHour.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35953g, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = greetingOperatingHour.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35954h, jCreateRow, endAt.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f35955i, jCreateRow, greetingOperatingHour.getIsSunset(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Rn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(GreetingOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(GreetingOperatingHour.class);
        while (it.hasNext()) {
            GreetingOperatingHour greetingOperatingHour = (GreetingOperatingHour) it.next();
            if (!map.containsKey(greetingOperatingHour)) {
                if ((greetingOperatingHour instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(greetingOperatingHour)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingHour;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(greetingOperatingHour, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(greetingOperatingHour, Long.valueOf(jCreateRow));
                String from = greetingOperatingHour.getFrom();
                if (from != null) {
                    Table.nativeSetString(nativePtr, aVar.f35951e, jCreateRow, from, false);
                }
                String to = greetingOperatingHour.getTo();
                if (to != null) {
                    Table.nativeSetString(nativePtr, aVar.f35952f, jCreateRow, to, false);
                }
                Date startAt = greetingOperatingHour.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35953g, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = greetingOperatingHour.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35954h, jCreateRow, endAt.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f35955i, jCreateRow, greetingOperatingHour.getIsSunset(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Sn(M m10, GreetingOperatingHour greetingOperatingHour, Map<Z, Long> map) {
        if ((greetingOperatingHour instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(greetingOperatingHour)) {
            io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingHour;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(GreetingOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(GreetingOperatingHour.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(greetingOperatingHour, Long.valueOf(jCreateRow));
        String from = greetingOperatingHour.getFrom();
        if (from != null) {
            Table.nativeSetString(nativePtr, aVar.f35951e, jCreateRow, from, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35951e, jCreateRow, false);
        }
        String to = greetingOperatingHour.getTo();
        if (to != null) {
            Table.nativeSetString(nativePtr, aVar.f35952f, jCreateRow, to, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35952f, jCreateRow, false);
        }
        Date startAt = greetingOperatingHour.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35953g, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35953g, jCreateRow, false);
        }
        Date endAt = greetingOperatingHour.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35954h, jCreateRow, endAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35954h, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f35955i, jCreateRow, greetingOperatingHour.getIsSunset(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Tn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(GreetingOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(GreetingOperatingHour.class);
        while (it.hasNext()) {
            GreetingOperatingHour greetingOperatingHour = (GreetingOperatingHour) it.next();
            if (!map.containsKey(greetingOperatingHour)) {
                if ((greetingOperatingHour instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(greetingOperatingHour)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) greetingOperatingHour;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(greetingOperatingHour, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(greetingOperatingHour, Long.valueOf(jCreateRow));
                String from = greetingOperatingHour.getFrom();
                if (from != null) {
                    Table.nativeSetString(nativePtr, aVar.f35951e, jCreateRow, from, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35951e, jCreateRow, false);
                }
                String to = greetingOperatingHour.getTo();
                if (to != null) {
                    Table.nativeSetString(nativePtr, aVar.f35952f, jCreateRow, to, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35952f, jCreateRow, false);
                }
                Date startAt = greetingOperatingHour.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35953g, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35953g, jCreateRow, false);
                }
                Date endAt = greetingOperatingHour.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35954h, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35954h, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f35955i, jCreateRow, greetingOperatingHour.getIsSunset(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy Un(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(GreetingOperatingHour.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy jp_tokyodisneyresort_portalapp_domain_data_greetingoperatinghourrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_GreetingOperatingHourRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_greetingoperatinghourrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC3581s2
    public void B(Date date) {
        if (!this.f35950g.g()) {
            this.f35950g.e().i();
            if (date == null) {
                this.f35950g.f().n(this.f35949f.f35953g);
                return;
            } else {
                this.f35950g.f().t(this.f35949f.f35953g, date);
                return;
            }
        }
        if (this.f35950g.c()) {
            io.realm.internal.q qVarF = this.f35950g.f();
            if (date == null) {
                qVarF.b().N(this.f35949f.f35953g, qVarF.S(), true);
            } else {
                qVarF.b().J(this.f35949f.f35953g, qVarF.S(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC3581s2
    /* JADX INFO: renamed from: B5 */
    public String getTo() {
        this.f35950g.e().i();
        return this.f35950g.f().O(this.f35949f.f35952f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC3581s2
    public void E(Date date) {
        if (!this.f35950g.g()) {
            this.f35950g.e().i();
            if (date == null) {
                this.f35950g.f().n(this.f35949f.f35954h);
                return;
            } else {
                this.f35950g.f().t(this.f35949f.f35954h, date);
                return;
            }
        }
        if (this.f35950g.c()) {
            io.realm.internal.q qVarF = this.f35950g.f();
            if (date == null) {
                qVarF.b().N(this.f35949f.f35954h, qVarF.S(), true);
            } else {
                qVarF.b().J(this.f35949f.f35954h, qVarF.S(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC3581s2
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.f35950g.e().i();
        if (this.f35950g.f().k(this.f35949f.f35954h)) {
            return null;
        }
        return this.f35950g.f().H(this.f35949f.f35954h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC3581s2
    /* JADX INFO: renamed from: F6 */
    public String getFrom() {
        this.f35950g.e().i();
        return this.f35950g.f().O(this.f35949f.f35951e);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35950g;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC3581s2
    public void W0(boolean z10) {
        if (!this.f35950g.g()) {
            this.f35950g.e().i();
            this.f35950g.f().x(this.f35949f.f35955i, z10);
        } else if (this.f35950g.c()) {
            io.realm.internal.q qVarF = this.f35950g.f();
            qVarF.b().I(this.f35949f.f35955i, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC3581s2
    public void Z5(String str) {
        if (!this.f35950g.g()) {
            this.f35950g.e().i();
            if (str == null) {
                this.f35950g.f().n(this.f35949f.f35951e);
                return;
            } else {
                this.f35950g.f().a(this.f35949f.f35951e, str);
                return;
            }
        }
        if (this.f35950g.c()) {
            io.realm.internal.q qVarF = this.f35950g.f();
            if (str == null) {
                qVarF.b().N(this.f35949f.f35951e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35949f.f35951e, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC3581s2
    /* JADX INFO: renamed from: c0 */
    public boolean getIsSunset() {
        this.f35950g.e().i();
        return this.f35950g.f().D(this.f35949f.f35955i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC3581s2
    public void e5(String str) {
        if (!this.f35950g.g()) {
            this.f35950g.e().i();
            if (str == null) {
                this.f35950g.f().n(this.f35949f.f35952f);
                return;
            } else {
                this.f35950g.f().a(this.f35949f.f35952f, str);
                return;
            }
        }
        if (this.f35950g.c()) {
            io.realm.internal.q qVarF = this.f35950g.f();
            if (str == null) {
                qVarF.b().N(this.f35949f.f35952f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35949f.f35952f, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35950g != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35949f = (a) dVar.c();
        J<GreetingOperatingHour> j10 = new J<>(this);
        this.f35950g = j10;
        j10.m(dVar.e());
        this.f35950g.n(dVar.f());
        this.f35950g.j(dVar.b());
        this.f35950g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour, io.realm.InterfaceC3581s2
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.f35950g.e().i();
        if (this.f35950g.f().k(this.f35949f.f35953g)) {
            return null;
        }
        return this.f35950g.f().H(this.f35949f.f35953g);
    }
}
