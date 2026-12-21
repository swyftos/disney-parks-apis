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
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy extends EntertainmentOperatingHour implements io.realm.internal.o, J1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35524g = Nn();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f35525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private J<EntertainmentOperatingHour> f35526f;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35527e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35528f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35529g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35530h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntertainmentOperatingHour");
            this.f35527e = a("from", "from", osObjectSchemaInfoB);
            this.f35528f = a("to", "to", osObjectSchemaInfoB);
            this.f35529g = a("startAt", "startAt", osObjectSchemaInfoB);
            this.f35530h = a("endAt", "endAt", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35527e = aVar.f35527e;
            aVar2.f35528f = aVar.f35528f;
            aVar2.f35529g = aVar.f35529g;
            aVar2.f35530h = aVar.f35530h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy() {
        this.f35526f.k();
    }

    public static EntertainmentOperatingHour Jn(M m10, a aVar, EntertainmentOperatingHour entertainmentOperatingHour, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(entertainmentOperatingHour);
        if (oVar != null) {
            return (EntertainmentOperatingHour) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(EntertainmentOperatingHour.class), set);
        osObjectBuilder.n1(aVar.f35527e, entertainmentOperatingHour.getFrom());
        osObjectBuilder.n1(aVar.f35528f, entertainmentOperatingHour.getTo());
        osObjectBuilder.d1(aVar.f35529g, entertainmentOperatingHour.getStartAt());
        osObjectBuilder.d1(aVar.f35530h, entertainmentOperatingHour.getEndAt());
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatinghourrealmproxyTn = Tn(m10, osObjectBuilder.o1());
        map.put(entertainmentOperatingHour, jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatinghourrealmproxyTn);
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatinghourrealmproxyTn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntertainmentOperatingHour Kn(M m10, a aVar, EntertainmentOperatingHour entertainmentOperatingHour, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((entertainmentOperatingHour instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entertainmentOperatingHour)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingHour;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return entertainmentOperatingHour;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(entertainmentOperatingHour);
        return z11 != null ? (EntertainmentOperatingHour) z11 : Jn(m10, aVar, entertainmentOperatingHour, z10, map, set);
    }

    public static a Ln(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntertainmentOperatingHour Mn(EntertainmentOperatingHour entertainmentOperatingHour, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntertainmentOperatingHour entertainmentOperatingHour2;
        if (i10 > i11 || entertainmentOperatingHour == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entertainmentOperatingHour);
        if (aVar == null) {
            entertainmentOperatingHour2 = new EntertainmentOperatingHour();
            map.put(entertainmentOperatingHour, new io.realm.internal.o.a<>(i10, entertainmentOperatingHour2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (EntertainmentOperatingHour) aVar.f34853b;
            }
            EntertainmentOperatingHour entertainmentOperatingHour3 = (EntertainmentOperatingHour) aVar.f34853b;
            aVar.f34852a = i10;
            entertainmentOperatingHour2 = entertainmentOperatingHour3;
        }
        entertainmentOperatingHour2.Z5(entertainmentOperatingHour.getFrom());
        entertainmentOperatingHour2.e5(entertainmentOperatingHour.getTo());
        entertainmentOperatingHour2.B(entertainmentOperatingHour.getStartAt());
        entertainmentOperatingHour2.E(entertainmentOperatingHour.getEndAt());
        return entertainmentOperatingHour2;
    }

    private static OsObjectSchemaInfo Nn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntertainmentOperatingHour", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "from", realmFieldType, false, false, false);
        bVar.b("", "to", realmFieldType, false, false, false);
        RealmFieldType realmFieldType2 = RealmFieldType.DATE;
        bVar.b("", "startAt", realmFieldType2, false, false, false);
        bVar.b("", "endAt", realmFieldType2, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo On() {
        return f35524g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, EntertainmentOperatingHour entertainmentOperatingHour, Map<Z, Long> map) {
        if ((entertainmentOperatingHour instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entertainmentOperatingHour)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingHour;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(EntertainmentOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntertainmentOperatingHour.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entertainmentOperatingHour, Long.valueOf(jCreateRow));
        String from = entertainmentOperatingHour.getFrom();
        if (from != null) {
            Table.nativeSetString(nativePtr, aVar.f35527e, jCreateRow, from, false);
        }
        String to = entertainmentOperatingHour.getTo();
        if (to != null) {
            Table.nativeSetString(nativePtr, aVar.f35528f, jCreateRow, to, false);
        }
        Date startAt = entertainmentOperatingHour.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35529g, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = entertainmentOperatingHour.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35530h, jCreateRow, endAt.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(EntertainmentOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntertainmentOperatingHour.class);
        while (it.hasNext()) {
            EntertainmentOperatingHour entertainmentOperatingHour = (EntertainmentOperatingHour) it.next();
            if (!map.containsKey(entertainmentOperatingHour)) {
                if ((entertainmentOperatingHour instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entertainmentOperatingHour)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingHour;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(entertainmentOperatingHour, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entertainmentOperatingHour, Long.valueOf(jCreateRow));
                String from = entertainmentOperatingHour.getFrom();
                if (from != null) {
                    Table.nativeSetString(nativePtr, aVar.f35527e, jCreateRow, from, false);
                }
                String to = entertainmentOperatingHour.getTo();
                if (to != null) {
                    Table.nativeSetString(nativePtr, aVar.f35528f, jCreateRow, to, false);
                }
                Date startAt = entertainmentOperatingHour.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35529g, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = entertainmentOperatingHour.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35530h, jCreateRow, endAt.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Rn(M m10, EntertainmentOperatingHour entertainmentOperatingHour, Map<Z, Long> map) {
        if ((entertainmentOperatingHour instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entertainmentOperatingHour)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingHour;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(EntertainmentOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntertainmentOperatingHour.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entertainmentOperatingHour, Long.valueOf(jCreateRow));
        String from = entertainmentOperatingHour.getFrom();
        if (from != null) {
            Table.nativeSetString(nativePtr, aVar.f35527e, jCreateRow, from, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35527e, jCreateRow, false);
        }
        String to = entertainmentOperatingHour.getTo();
        if (to != null) {
            Table.nativeSetString(nativePtr, aVar.f35528f, jCreateRow, to, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35528f, jCreateRow, false);
        }
        Date startAt = entertainmentOperatingHour.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35529g, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35529g, jCreateRow, false);
        }
        Date endAt = entertainmentOperatingHour.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35530h, jCreateRow, endAt.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35530h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Sn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(EntertainmentOperatingHour.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntertainmentOperatingHour.class);
        while (it.hasNext()) {
            EntertainmentOperatingHour entertainmentOperatingHour = (EntertainmentOperatingHour) it.next();
            if (!map.containsKey(entertainmentOperatingHour)) {
                if ((entertainmentOperatingHour instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entertainmentOperatingHour)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainmentOperatingHour;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(entertainmentOperatingHour, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entertainmentOperatingHour, Long.valueOf(jCreateRow));
                String from = entertainmentOperatingHour.getFrom();
                if (from != null) {
                    Table.nativeSetString(nativePtr, aVar.f35527e, jCreateRow, from, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35527e, jCreateRow, false);
                }
                String to = entertainmentOperatingHour.getTo();
                if (to != null) {
                    Table.nativeSetString(nativePtr, aVar.f35528f, jCreateRow, to, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35528f, jCreateRow, false);
                }
                Date startAt = entertainmentOperatingHour.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35529g, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35529g, jCreateRow, false);
                }
                Date endAt = entertainmentOperatingHour.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35530h, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35530h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy Tn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(EntertainmentOperatingHour.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatinghourrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentOperatingHourRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmentoperatinghourrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.J1
    public void B(Date date) {
        if (!this.f35526f.g()) {
            this.f35526f.e().i();
            if (date == null) {
                this.f35526f.f().n(this.f35525e.f35529g);
                return;
            } else {
                this.f35526f.f().t(this.f35525e.f35529g, date);
                return;
            }
        }
        if (this.f35526f.c()) {
            io.realm.internal.q qVarF = this.f35526f.f();
            if (date == null) {
                qVarF.b().N(this.f35525e.f35529g, qVarF.S(), true);
            } else {
                qVarF.b().J(this.f35525e.f35529g, qVarF.S(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.J1
    /* JADX INFO: renamed from: B5 */
    public String getTo() {
        this.f35526f.e().i();
        return this.f35526f.f().O(this.f35525e.f35528f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.J1
    public void E(Date date) {
        if (!this.f35526f.g()) {
            this.f35526f.e().i();
            if (date == null) {
                this.f35526f.f().n(this.f35525e.f35530h);
                return;
            } else {
                this.f35526f.f().t(this.f35525e.f35530h, date);
                return;
            }
        }
        if (this.f35526f.c()) {
            io.realm.internal.q qVarF = this.f35526f.f();
            if (date == null) {
                qVarF.b().N(this.f35525e.f35530h, qVarF.S(), true);
            } else {
                qVarF.b().J(this.f35525e.f35530h, qVarF.S(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.J1
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.f35526f.e().i();
        if (this.f35526f.f().k(this.f35525e.f35530h)) {
            return null;
        }
        return this.f35526f.f().H(this.f35525e.f35530h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.J1
    /* JADX INFO: renamed from: F6 */
    public String getFrom() {
        this.f35526f.e().i();
        return this.f35526f.f().O(this.f35525e.f35527e);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35526f;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.J1
    public void Z5(String str) {
        if (!this.f35526f.g()) {
            this.f35526f.e().i();
            if (str == null) {
                this.f35526f.f().n(this.f35525e.f35527e);
                return;
            } else {
                this.f35526f.f().a(this.f35525e.f35527e, str);
                return;
            }
        }
        if (this.f35526f.c()) {
            io.realm.internal.q qVarF = this.f35526f.f();
            if (str == null) {
                qVarF.b().N(this.f35525e.f35527e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35525e.f35527e, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.J1
    public void e5(String str) {
        if (!this.f35526f.g()) {
            this.f35526f.e().i();
            if (str == null) {
                this.f35526f.f().n(this.f35525e.f35528f);
                return;
            } else {
                this.f35526f.f().a(this.f35525e.f35528f, str);
                return;
            }
        }
        if (this.f35526f.c()) {
            io.realm.internal.q qVarF = this.f35526f.f();
            if (str == null) {
                qVarF.b().N(this.f35525e.f35528f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35525e.f35528f, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35526f != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35525e = (a) dVar.c();
        J<EntertainmentOperatingHour> j10 = new J<>(this);
        this.f35526f = j10;
        j10.m(dVar.e());
        this.f35526f.n(dVar.f());
        this.f35526f.j(dVar.b());
        this.f35526f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour, io.realm.J1
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.f35526f.e().i();
        if (this.f35526f.f().k(this.f35525e.f35529g)) {
            return null;
        }
        return this.f35526f.f().H(this.f35525e.f35529g);
    }
}
