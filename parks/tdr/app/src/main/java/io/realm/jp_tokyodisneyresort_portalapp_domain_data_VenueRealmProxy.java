package io.realm;

import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.Venue;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy extends Venue implements io.realm.internal.o, y4 {
    private static final OsObjectSchemaInfo f = dn();
    private a d;
    private J<Venue> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Venue");
            this.e = a("name", "name", osObjectSchemaInfoB);
            this.f = a("latitude", "latitude", osObjectSchemaInfoB);
            this.g = a("longitude", "longitude", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy() {
        this.e.k();
    }

    public static Venue Zm(M m, a aVar, Venue venue, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(venue);
        if (oVar != null) {
            return (Venue) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Venue.class), set);
        osObjectBuilder.n1(aVar.e, venue.getName());
        osObjectBuilder.n1(aVar.f, venue.getLatitude());
        osObjectBuilder.n1(aVar.g, venue.getLongitude());
        jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy jp_tokyodisneyresort_portalapp_domain_data_venuerealmproxyJn = jn(m, osObjectBuilder.o1());
        map.put(venue, jp_tokyodisneyresort_portalapp_domain_data_venuerealmproxyJn);
        return jp_tokyodisneyresort_portalapp_domain_data_venuerealmproxyJn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Venue an(M m, a aVar, Venue venue, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((venue instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(venue)) {
            io.realm.internal.o oVar = (io.realm.internal.o) venue;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return venue;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(venue);
        return z2 != null ? (Venue) z2 : Zm(m, aVar, venue, z, map, set);
    }

    public static a bn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Venue cn(Venue venue, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Venue venue2;
        if (i > i2 || venue == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(venue);
        if (aVar == null) {
            venue2 = new Venue();
            map.put(venue, new io.realm.internal.o.a<>(i, venue2));
        } else {
            if (i >= aVar.a) {
                return (Venue) aVar.b;
            }
            Venue venue3 = (Venue) aVar.b;
            aVar.a = i;
            venue2 = venue3;
        }
        venue2.b(venue.getName());
        venue2.p(venue.getLatitude());
        venue2.o(venue.getLongitude());
        return venue2;
    }

    private static OsObjectSchemaInfo dn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Venue", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType, false, false, false);
        bVar.b("", "latitude", realmFieldType, false, false, false);
        bVar.b("", "longitude", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo en() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long fn(M m, Venue venue, Map<Z, Long> map) {
        if ((venue instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(venue)) {
            io.realm.internal.o oVar = (io.realm.internal.o) venue;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Venue.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Venue.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(venue, Long.valueOf(jCreateRow));
        String name = venue.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
        }
        String latitude = venue.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, latitude, false);
        }
        String longitude = venue.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, longitude, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void gn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Venue.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Venue.class);
        while (it.hasNext()) {
            Venue venue = (Venue) it.next();
            if (!map.containsKey(venue)) {
                if ((venue instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(venue)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) venue;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(venue, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(venue, Long.valueOf(jCreateRow));
                String name = venue.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
                }
                String latitude = venue.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, latitude, false);
                }
                String longitude = venue.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, longitude, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, Venue venue, Map<Z, Long> map) {
        if ((venue instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(venue)) {
            io.realm.internal.o oVar = (io.realm.internal.o) venue;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Venue.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Venue.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(venue, Long.valueOf(jCreateRow));
        String name = venue.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String latitude = venue.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, latitude, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String longitude = venue.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, longitude, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Venue.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Venue.class);
        while (it.hasNext()) {
            Venue venue = (Venue) it.next();
            if (!map.containsKey(venue)) {
                if ((venue instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(venue)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) venue;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(venue, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(venue, Long.valueOf(jCreateRow));
                String name = venue.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String latitude = venue.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, latitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String longitude = venue.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, longitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy jn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Venue.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy jp_tokyodisneyresort_portalapp_domain_data_venuerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_VenueRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_venuerealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<Venue> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Venue, io.realm.y4
    public void b(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.e);
                return;
            } else {
                this.e.f().a(this.d.e, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Venue, io.realm.y4
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Venue, io.realm.y4
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Venue, io.realm.y4
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Venue, io.realm.y4
    public void o(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.g);
                return;
            } else {
                this.e.f().a(this.d.g, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Venue, io.realm.y4
    public void p(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.f);
                return;
            } else {
                this.e.f().a(this.d.f, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
