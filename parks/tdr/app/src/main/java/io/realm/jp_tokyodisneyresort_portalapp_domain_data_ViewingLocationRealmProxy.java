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
import jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy extends ViewingLocation implements io.realm.internal.o, z4 {
    private static final OsObjectSchemaInfo g = dn();
    private a e;
    private J<ViewingLocation> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ViewingLocation");
            this.e = a("name", "name", osObjectSchemaInfoB);
            this.f = a("latitude", "latitude", osObjectSchemaInfoB);
            this.g = a("longitude", "longitude", osObjectSchemaInfoB);
            this.h = a("weight", "weight", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy() {
        this.f.k();
    }

    public static ViewingLocation Zm(M m, a aVar, ViewingLocation viewingLocation, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(viewingLocation);
        if (oVar != null) {
            return (ViewingLocation) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ViewingLocation.class), set);
        osObjectBuilder.n1(aVar.e, viewingLocation.getName());
        osObjectBuilder.n1(aVar.f, viewingLocation.getLatitude());
        osObjectBuilder.n1(aVar.g, viewingLocation.getLongitude());
        osObjectBuilder.i1(aVar.h, Long.valueOf(viewingLocation.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy jp_tokyodisneyresort_portalapp_domain_data_viewinglocationrealmproxyJn = jn(m, osObjectBuilder.o1());
        map.put(viewingLocation, jp_tokyodisneyresort_portalapp_domain_data_viewinglocationrealmproxyJn);
        return jp_tokyodisneyresort_portalapp_domain_data_viewinglocationrealmproxyJn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ViewingLocation an(M m, a aVar, ViewingLocation viewingLocation, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((viewingLocation instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(viewingLocation)) {
            io.realm.internal.o oVar = (io.realm.internal.o) viewingLocation;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return viewingLocation;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(viewingLocation);
        return z2 != null ? (ViewingLocation) z2 : Zm(m, aVar, viewingLocation, z, map, set);
    }

    public static a bn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ViewingLocation cn(ViewingLocation viewingLocation, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ViewingLocation viewingLocation2;
        if (i > i2 || viewingLocation == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(viewingLocation);
        if (aVar == null) {
            viewingLocation2 = new ViewingLocation();
            map.put(viewingLocation, new io.realm.internal.o.a<>(i, viewingLocation2));
        } else {
            if (i >= aVar.a) {
                return (ViewingLocation) aVar.b;
            }
            ViewingLocation viewingLocation3 = (ViewingLocation) aVar.b;
            aVar.a = i;
            viewingLocation2 = viewingLocation3;
        }
        viewingLocation2.b(viewingLocation.getName());
        viewingLocation2.p(viewingLocation.getLatitude());
        viewingLocation2.o(viewingLocation.getLongitude());
        viewingLocation2.h(viewingLocation.getWeight());
        return viewingLocation2;
    }

    private static OsObjectSchemaInfo dn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ViewingLocation", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType, false, false, false);
        bVar.b("", "latitude", realmFieldType, false, false, true);
        bVar.b("", "longitude", realmFieldType, false, false, true);
        bVar.b("", "weight", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo en() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long fn(M m, ViewingLocation viewingLocation, Map<Z, Long> map) {
        if ((viewingLocation instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(viewingLocation)) {
            io.realm.internal.o oVar = (io.realm.internal.o) viewingLocation;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ViewingLocation.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ViewingLocation.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(viewingLocation, Long.valueOf(jCreateRow));
        String name = viewingLocation.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
        }
        String latitude = viewingLocation.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, latitude, false);
        }
        String longitude = viewingLocation.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, longitude, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, viewingLocation.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void gn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ViewingLocation.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ViewingLocation.class);
        while (it.hasNext()) {
            ViewingLocation viewingLocation = (ViewingLocation) it.next();
            if (!map.containsKey(viewingLocation)) {
                if ((viewingLocation instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(viewingLocation)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) viewingLocation;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(viewingLocation, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(viewingLocation, Long.valueOf(jCreateRow));
                String name = viewingLocation.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
                }
                String latitude = viewingLocation.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, latitude, false);
                }
                String longitude = viewingLocation.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, longitude, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, viewingLocation.getWeight(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, ViewingLocation viewingLocation, Map<Z, Long> map) {
        if ((viewingLocation instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(viewingLocation)) {
            io.realm.internal.o oVar = (io.realm.internal.o) viewingLocation;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ViewingLocation.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ViewingLocation.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(viewingLocation, Long.valueOf(jCreateRow));
        String name = viewingLocation.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String latitude = viewingLocation.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, latitude, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String longitude = viewingLocation.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, longitude, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, viewingLocation.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ViewingLocation.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ViewingLocation.class);
        while (it.hasNext()) {
            ViewingLocation viewingLocation = (ViewingLocation) it.next();
            if (!map.containsKey(viewingLocation)) {
                if ((viewingLocation instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(viewingLocation)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) viewingLocation;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(viewingLocation, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(viewingLocation, Long.valueOf(jCreateRow));
                String name = viewingLocation.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String latitude = viewingLocation.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, latitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String longitude = viewingLocation.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, longitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, viewingLocation.getWeight(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy jn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ViewingLocation.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy jp_tokyodisneyresort_portalapp_domain_data_viewinglocationrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ViewingLocationRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_viewinglocationrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<ViewingLocation> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation, io.realm.z4
    public void b(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.e);
                return;
            } else {
                this.f.f().a(this.e.e, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation, io.realm.z4
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation, io.realm.z4
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.f.e().i();
        return this.f.f().E(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation, io.realm.z4
    public void h(long j) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().j(this.e.h, j);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().M(this.e.h, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation, io.realm.z4
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation, io.realm.z4
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation, io.realm.z4
    public void o(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'longitude' to null.");
            }
            this.f.f().a(this.e.g, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'longitude' to null.");
            }
            qVarF.b().O(this.e.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation, io.realm.z4
    public void p(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'latitude' to null.");
            }
            this.f.f().a(this.e.f, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'latitude' to null.");
            }
            qVarF.b().O(this.e.f, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
