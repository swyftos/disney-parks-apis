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
import jp.tokyodisneyresort.portalapp.domain.realm.LatestLatLng;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy extends LatestLatLng implements io.realm.internal.o, E4 {
    private static final OsObjectSchemaInfo f = hn();
    private a d;
    private J<LatestLatLng> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("LatestLatLng");
            this.e = a("latitude", "latitude", osObjectSchemaInfoB);
            this.f = a("longitude", "longitude", osObjectSchemaInfoB);
            this.g = a("date", "date", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy() {
        this.e.k();
    }

    public static LatestLatLng dn(M m, a aVar, LatestLatLng latestLatLng, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(latestLatLng);
        if (oVar != null) {
            return (LatestLatLng) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(LatestLatLng.class), set);
        osObjectBuilder.f1(aVar.e, Double.valueOf(latestLatLng.getLatitude()));
        osObjectBuilder.f1(aVar.f, Double.valueOf(latestLatLng.getLongitude()));
        osObjectBuilder.d1(aVar.g, latestLatLng.getDate());
        jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_latestlatlngrealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(latestLatLng, jp_tokyodisneyresort_portalapp_domain_realm_latestlatlngrealmproxyNn);
        return jp_tokyodisneyresort_portalapp_domain_realm_latestlatlngrealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static LatestLatLng en(M m, a aVar, LatestLatLng latestLatLng, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((latestLatLng instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(latestLatLng)) {
            io.realm.internal.o oVar = (io.realm.internal.o) latestLatLng;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return latestLatLng;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(latestLatLng);
        return z2 != null ? (LatestLatLng) z2 : dn(m, aVar, latestLatLng, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static LatestLatLng gn(LatestLatLng latestLatLng, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        LatestLatLng latestLatLng2;
        if (i > i2 || latestLatLng == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(latestLatLng);
        if (aVar == null) {
            latestLatLng2 = new LatestLatLng();
            map.put(latestLatLng, new io.realm.internal.o.a<>(i, latestLatLng2));
        } else {
            if (i >= aVar.a) {
                return (LatestLatLng) aVar.b;
            }
            LatestLatLng latestLatLng3 = (LatestLatLng) aVar.b;
            aVar.a = i;
            latestLatLng2 = latestLatLng3;
        }
        latestLatLng2.Im(latestLatLng.getLatitude());
        latestLatLng2.Hl(latestLatLng.getLongitude());
        latestLatLng2.d2(latestLatLng.getDate());
        return latestLatLng2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "LatestLatLng", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.DOUBLE;
        bVar.b("", "latitude", realmFieldType, false, false, true);
        bVar.b("", "longitude", realmFieldType, false, false, true);
        bVar.b("", "date", RealmFieldType.DATE, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, LatestLatLng latestLatLng, Map<Z, Long> map) {
        if ((latestLatLng instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(latestLatLng)) {
            io.realm.internal.o oVar = (io.realm.internal.o) latestLatLng;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(LatestLatLng.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(LatestLatLng.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(latestLatLng, Long.valueOf(jCreateRow));
        Table.nativeSetDouble(nativePtr, aVar.e, jCreateRow, latestLatLng.getLatitude(), false);
        Table.nativeSetDouble(nativePtr, aVar.f, jCreateRow, latestLatLng.getLongitude(), false);
        Date date = latestLatLng.getDate();
        if (date != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, date.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(LatestLatLng.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(LatestLatLng.class);
        while (it.hasNext()) {
            LatestLatLng latestLatLng = (LatestLatLng) it.next();
            if (!map.containsKey(latestLatLng)) {
                if ((latestLatLng instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(latestLatLng)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) latestLatLng;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(latestLatLng, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(latestLatLng, Long.valueOf(jCreateRow));
                Table.nativeSetDouble(nativePtr, aVar.e, jCreateRow, latestLatLng.getLatitude(), false);
                Table.nativeSetDouble(nativePtr, aVar.f, jCreateRow, latestLatLng.getLongitude(), false);
                Date date = latestLatLng.getDate();
                if (date != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, date.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, LatestLatLng latestLatLng, Map<Z, Long> map) {
        if ((latestLatLng instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(latestLatLng)) {
            io.realm.internal.o oVar = (io.realm.internal.o) latestLatLng;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(LatestLatLng.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(LatestLatLng.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(latestLatLng, Long.valueOf(jCreateRow));
        Table.nativeSetDouble(nativePtr, aVar.e, jCreateRow, latestLatLng.getLatitude(), false);
        Table.nativeSetDouble(nativePtr, aVar.f, jCreateRow, latestLatLng.getLongitude(), false);
        Date date = latestLatLng.getDate();
        if (date != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, date.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(LatestLatLng.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(LatestLatLng.class);
        while (it.hasNext()) {
            LatestLatLng latestLatLng = (LatestLatLng) it.next();
            if (!map.containsKey(latestLatLng)) {
                if ((latestLatLng instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(latestLatLng)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) latestLatLng;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(latestLatLng, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(latestLatLng, Long.valueOf(jCreateRow));
                Table.nativeSetDouble(nativePtr, aVar.e, jCreateRow, latestLatLng.getLatitude(), false);
                Table.nativeSetDouble(nativePtr, aVar.f, jCreateRow, latestLatLng.getLongitude(), false);
                Date date = latestLatLng.getDate();
                if (date != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.g, jCreateRow, date.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(LatestLatLng.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_latestlatlngrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_LatestLatLngRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_latestlatlngrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.LatestLatLng, io.realm.E4
    public void Hl(double d) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().R(this.d.f, d);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().K(this.d.f, qVarF.T(), d, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.LatestLatLng, io.realm.E4
    public void Im(double d) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().R(this.d.e, d);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().K(this.d.e, qVarF.T(), d, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<LatestLatLng> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.LatestLatLng, io.realm.E4
    /* JADX INFO: renamed from: R1 */
    public Date getDate() {
        this.e.e().i();
        return this.e.f().H(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.LatestLatLng, io.realm.E4
    public void d2(Date date) {
        if (!this.e.g()) {
            this.e.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'date' to null.");
            }
            this.e.f().t(this.d.g, date);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'date' to null.");
            }
            qVarF.b().J(this.d.g, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.LatestLatLng, io.realm.E4
    /* JADX INFO: renamed from: m */
    public double getLatitude() {
        this.e.e().i();
        return this.e.f().p(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.LatestLatLng, io.realm.E4
    /* JADX INFO: renamed from: n */
    public double getLongitude() {
        this.e.e().i();
        return this.e.f().p(this.d.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
