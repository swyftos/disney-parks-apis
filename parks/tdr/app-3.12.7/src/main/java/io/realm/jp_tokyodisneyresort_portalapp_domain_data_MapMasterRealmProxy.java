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
import jp.tokyodisneyresort.portalapp.domain.data.MapMaster;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_MapMasterRealmProxy extends MapMaster implements io.realm.internal.o, F2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36194e = Ln();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f36195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private J<MapMaster> f36196d;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36197e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f36198f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("MapMaster");
            this.f36197e = a("daytimeZone", "daytimeZone", osObjectSchemaInfoB);
            this.f36198f = a("imageVersion", "imageVersion", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f36197e = aVar.f36197e;
            aVar2.f36198f = aVar.f36198f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_MapMasterRealmProxy() {
        this.f36196d.k();
    }

    public static MapMaster Hn(M m10, a aVar, MapMaster mapMaster, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(mapMaster);
        if (oVar != null) {
            return (MapMaster) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(MapMaster.class), set);
        osObjectBuilder.n1(aVar.f36197e, mapMaster.getDaytimeZone());
        osObjectBuilder.n1(aVar.f36198f, mapMaster.getImageVersion());
        jp_tokyodisneyresort_portalapp_domain_data_MapMasterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_mapmasterrealmproxyRn = Rn(m10, osObjectBuilder.o1());
        map.put(mapMaster, jp_tokyodisneyresort_portalapp_domain_data_mapmasterrealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_mapmasterrealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MapMaster In(M m10, a aVar, MapMaster mapMaster, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((mapMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mapMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mapMaster;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return mapMaster;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(mapMaster);
        return z11 != null ? (MapMaster) z11 : Hn(m10, aVar, mapMaster, z10, map, set);
    }

    public static a Jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MapMaster Kn(MapMaster mapMaster, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        MapMaster mapMaster2;
        if (i10 > i11 || mapMaster == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(mapMaster);
        if (aVar == null) {
            mapMaster2 = new MapMaster();
            map.put(mapMaster, new io.realm.internal.o.a<>(i10, mapMaster2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (MapMaster) aVar.f34853b;
            }
            MapMaster mapMaster3 = (MapMaster) aVar.f34853b;
            aVar.f34852a = i10;
            mapMaster2 = mapMaster3;
        }
        mapMaster2.uh(mapMaster.getDaytimeZone());
        mapMaster2.Kf(mapMaster.getImageVersion());
        return mapMaster2;
    }

    private static OsObjectSchemaInfo Ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "MapMaster", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "daytimeZone", realmFieldType, false, false, true);
        bVar.b("", "imageVersion", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Mn() {
        return f36194e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Nn(M m10, MapMaster mapMaster, Map<Z, Long> map) {
        if ((mapMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mapMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mapMaster;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(MapMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MapMaster.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mapMaster, Long.valueOf(jCreateRow));
        String daytimeZone = mapMaster.getDaytimeZone();
        if (daytimeZone != null) {
            Table.nativeSetString(nativePtr, aVar.f36197e, jCreateRow, daytimeZone, false);
        }
        String imageVersion = mapMaster.getImageVersion();
        if (imageVersion != null) {
            Table.nativeSetString(nativePtr, aVar.f36198f, jCreateRow, imageVersion, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void On(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(MapMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MapMaster.class);
        while (it.hasNext()) {
            MapMaster mapMaster = (MapMaster) it.next();
            if (!map.containsKey(mapMaster)) {
                if ((mapMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mapMaster)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mapMaster;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(mapMaster, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mapMaster, Long.valueOf(jCreateRow));
                String daytimeZone = mapMaster.getDaytimeZone();
                if (daytimeZone != null) {
                    Table.nativeSetString(nativePtr, aVar.f36197e, jCreateRow, daytimeZone, false);
                }
                String imageVersion = mapMaster.getImageVersion();
                if (imageVersion != null) {
                    Table.nativeSetString(nativePtr, aVar.f36198f, jCreateRow, imageVersion, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, MapMaster mapMaster, Map<Z, Long> map) {
        if ((mapMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mapMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) mapMaster;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(MapMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MapMaster.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(mapMaster, Long.valueOf(jCreateRow));
        String daytimeZone = mapMaster.getDaytimeZone();
        if (daytimeZone != null) {
            Table.nativeSetString(nativePtr, aVar.f36197e, jCreateRow, daytimeZone, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36197e, jCreateRow, false);
        }
        String imageVersion = mapMaster.getImageVersion();
        if (imageVersion != null) {
            Table.nativeSetString(nativePtr, aVar.f36198f, jCreateRow, imageVersion, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f36198f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(MapMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MapMaster.class);
        while (it.hasNext()) {
            MapMaster mapMaster = (MapMaster) it.next();
            if (!map.containsKey(mapMaster)) {
                if ((mapMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(mapMaster)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) mapMaster;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(mapMaster, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(mapMaster, Long.valueOf(jCreateRow));
                String daytimeZone = mapMaster.getDaytimeZone();
                if (daytimeZone != null) {
                    Table.nativeSetString(nativePtr, aVar.f36197e, jCreateRow, daytimeZone, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36197e, jCreateRow, false);
                }
                String imageVersion = mapMaster.getImageVersion();
                if (imageVersion != null) {
                    Table.nativeSetString(nativePtr, aVar.f36198f, jCreateRow, imageVersion, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36198f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_MapMasterRealmProxy Rn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(MapMaster.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_MapMasterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_mapmasterrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_MapMasterRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_mapmasterrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MapMaster, io.realm.F2
    /* JADX INFO: renamed from: Ib */
    public String getImageVersion() {
        this.f36196d.e().i();
        return this.f36196d.f().O(this.f36195c.f36198f);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36196d;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MapMaster, io.realm.F2
    public void Kf(String str) {
        if (!this.f36196d.g()) {
            this.f36196d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'imageVersion' to null.");
            }
            this.f36196d.f().a(this.f36195c.f36198f, str);
            return;
        }
        if (this.f36196d.c()) {
            io.realm.internal.q qVarF = this.f36196d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'imageVersion' to null.");
            }
            qVarF.b().O(this.f36195c.f36198f, qVarF.S(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36196d != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36195c = (a) dVar.c();
        J<MapMaster> j10 = new J<>(this);
        this.f36196d = j10;
        j10.m(dVar.e());
        this.f36196d.n(dVar.f());
        this.f36196d.j(dVar.b());
        this.f36196d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MapMaster, io.realm.F2
    /* JADX INFO: renamed from: qh */
    public String getDaytimeZone() {
        this.f36196d.e().i();
        return this.f36196d.f().O(this.f36195c.f36197e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MapMaster, io.realm.F2
    public void uh(String str) {
        if (!this.f36196d.g()) {
            this.f36196d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'daytimeZone' to null.");
            }
            this.f36196d.f().a(this.f36195c.f36197e, str);
            return;
        }
        if (this.f36196d.c()) {
            io.realm.internal.q qVarF = this.f36196d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'daytimeZone' to null.");
            }
            qVarF.b().O(this.f36195c.f36197e, qVarF.S(), str, true);
        }
    }
}
