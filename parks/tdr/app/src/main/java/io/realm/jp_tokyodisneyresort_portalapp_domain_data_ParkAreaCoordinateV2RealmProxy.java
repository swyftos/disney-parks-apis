package io.realm;

import io.realm.exceptions.RealmException;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy extends ParkAreaCoordinateV2 implements io.realm.internal.o, P2 {
    private static final OsObjectSchemaInfo j = in();
    private a h;
    private J<ParkAreaCoordinateV2> i;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;

        a(OsSchemaInfo osSchemaInfo) {
            super(7);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ParkAreaCoordinateV2");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("parkAreaCoordinateTypeValue", "parkAreaCoordinateTypeValue", osObjectSchemaInfoB);
            this.g = a("name", "name", osObjectSchemaInfoB);
            this.h = a("northeastLatitude", "northeastLatitude", osObjectSchemaInfoB);
            this.i = a("northeastLongitude", "northeastLongitude", osObjectSchemaInfoB);
            this.j = a("southwestLatitude", "southwestLatitude", osObjectSchemaInfoB);
            this.k = a("southwestLongitude", "southwestLongitude", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy() {
        this.i.k();
    }

    public static ParkAreaCoordinateV2 en(M m, a aVar, ParkAreaCoordinateV2 parkAreaCoordinateV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(parkAreaCoordinateV2);
        if (oVar != null) {
            return (ParkAreaCoordinateV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ParkAreaCoordinateV2.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(parkAreaCoordinateV2.getId()));
        osObjectBuilder.n1(aVar.f, parkAreaCoordinateV2.getParkAreaCoordinateTypeValue());
        osObjectBuilder.n1(aVar.g, parkAreaCoordinateV2.getName());
        osObjectBuilder.n1(aVar.h, parkAreaCoordinateV2.getNortheastLatitude());
        osObjectBuilder.n1(aVar.i, parkAreaCoordinateV2.getNortheastLongitude());
        osObjectBuilder.n1(aVar.j, parkAreaCoordinateV2.getSouthwestLatitude());
        osObjectBuilder.n1(aVar.k, parkAreaCoordinateV2.getSouthwestLongitude());
        jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_parkareacoordinatev2realmproxyOn = on(m, osObjectBuilder.o1());
        map.put(parkAreaCoordinateV2, jp_tokyodisneyresort_portalapp_domain_data_parkareacoordinatev2realmproxyOn);
        return jp_tokyodisneyresort_portalapp_domain_data_parkareacoordinatev2realmproxyOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ParkAreaCoordinateV2 fn(M m, a aVar, ParkAreaCoordinateV2 parkAreaCoordinateV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((parkAreaCoordinateV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkAreaCoordinateV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkAreaCoordinateV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return parkAreaCoordinateV2;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(parkAreaCoordinateV2);
        if (oVar2 != null) {
            return (ParkAreaCoordinateV2) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_parkareacoordinatev2realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(ParkAreaCoordinateV2.class);
            long jG = tableN1.g(aVar.e, parkAreaCoordinateV2.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_parkareacoordinatev2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy();
                    map.put(parkAreaCoordinateV2, jp_tokyodisneyresort_portalapp_domain_data_parkareacoordinatev2realmproxy);
                    dVar.a();
                    z2 = z;
                } catch (Throwable th) {
                    dVar.a();
                    throw th;
                }
            }
        } else {
            z2 = z;
        }
        return z2 ? pn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_parkareacoordinatev2realmproxy, parkAreaCoordinateV2, map, set) : en(m, aVar, parkAreaCoordinateV2, z, map, set);
    }

    public static a gn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ParkAreaCoordinateV2 hn(ParkAreaCoordinateV2 parkAreaCoordinateV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ParkAreaCoordinateV2 parkAreaCoordinateV3;
        if (i > i2 || parkAreaCoordinateV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(parkAreaCoordinateV2);
        if (aVar == null) {
            parkAreaCoordinateV3 = new ParkAreaCoordinateV2();
            map.put(parkAreaCoordinateV2, new io.realm.internal.o.a<>(i, parkAreaCoordinateV3));
        } else {
            if (i >= aVar.a) {
                return (ParkAreaCoordinateV2) aVar.b;
            }
            ParkAreaCoordinateV2 parkAreaCoordinateV4 = (ParkAreaCoordinateV2) aVar.b;
            aVar.a = i;
            parkAreaCoordinateV3 = parkAreaCoordinateV4;
        }
        parkAreaCoordinateV3.d(parkAreaCoordinateV2.getId());
        parkAreaCoordinateV3.Lk(parkAreaCoordinateV2.getParkAreaCoordinateTypeValue());
        parkAreaCoordinateV3.b(parkAreaCoordinateV2.getName());
        parkAreaCoordinateV3.sa(parkAreaCoordinateV2.getNortheastLatitude());
        parkAreaCoordinateV3.Ge(parkAreaCoordinateV2.getNortheastLongitude());
        parkAreaCoordinateV3.k9(parkAreaCoordinateV2.getSouthwestLatitude());
        parkAreaCoordinateV3.Dm(parkAreaCoordinateV2.getSouthwestLongitude());
        return parkAreaCoordinateV3;
    }

    private static OsObjectSchemaInfo in() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ParkAreaCoordinateV2", false, 7, 0);
        bVar.b("", "id", RealmFieldType.INTEGER, true, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "parkAreaCoordinateTypeValue", realmFieldType, false, false, true);
        bVar.b("", "name", realmFieldType, false, false, true);
        bVar.b("", "northeastLatitude", realmFieldType, false, false, true);
        bVar.b("", "northeastLongitude", realmFieldType, false, false, true);
        bVar.b("", "southwestLatitude", realmFieldType, false, false, true);
        bVar.b("", "southwestLongitude", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo jn() {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, ParkAreaCoordinateV2 parkAreaCoordinateV2, Map<Z, Long> map) {
        if ((parkAreaCoordinateV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkAreaCoordinateV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkAreaCoordinateV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ParkAreaCoordinateV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkAreaCoordinateV2.class);
        long j2 = aVar.e;
        Long lValueOf = Long.valueOf(parkAreaCoordinateV2.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j2, parkAreaCoordinateV2.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(parkAreaCoordinateV2.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(parkAreaCoordinateV2, Long.valueOf(jNativeFindFirstInt));
        String parkAreaCoordinateTypeValue = parkAreaCoordinateV2.getParkAreaCoordinateTypeValue();
        if (parkAreaCoordinateTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, parkAreaCoordinateTypeValue, false);
        }
        String name = parkAreaCoordinateV2.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, name, false);
        }
        String northeastLatitude = parkAreaCoordinateV2.getNortheastLatitude();
        if (northeastLatitude != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, northeastLatitude, false);
        }
        String northeastLongitude = parkAreaCoordinateV2.getNortheastLongitude();
        if (northeastLongitude != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, northeastLongitude, false);
        }
        String southwestLatitude = parkAreaCoordinateV2.getSouthwestLatitude();
        if (southwestLatitude != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, southwestLatitude, false);
        }
        String southwestLongitude = parkAreaCoordinateV2.getSouthwestLongitude();
        if (southwestLongitude != null) {
            Table.nativeSetString(nativePtr, aVar.k, jNativeFindFirstInt, southwestLongitude, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ParkAreaCoordinateV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkAreaCoordinateV2.class);
        long j2 = aVar.e;
        while (it.hasNext()) {
            ParkAreaCoordinateV2 parkAreaCoordinateV2 = (ParkAreaCoordinateV2) it.next();
            if (!map.containsKey(parkAreaCoordinateV2)) {
                if ((parkAreaCoordinateV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkAreaCoordinateV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) parkAreaCoordinateV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(parkAreaCoordinateV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(parkAreaCoordinateV2.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j2, parkAreaCoordinateV2.getId());
                long j3 = j2;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j3, Long.valueOf(parkAreaCoordinateV2.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(parkAreaCoordinateV2, Long.valueOf(jNativeFindFirstInt));
                String parkAreaCoordinateTypeValue = parkAreaCoordinateV2.getParkAreaCoordinateTypeValue();
                if (parkAreaCoordinateTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, parkAreaCoordinateTypeValue, false);
                }
                String name = parkAreaCoordinateV2.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, name, false);
                }
                String northeastLatitude = parkAreaCoordinateV2.getNortheastLatitude();
                if (northeastLatitude != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, northeastLatitude, false);
                }
                String northeastLongitude = parkAreaCoordinateV2.getNortheastLongitude();
                if (northeastLongitude != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, northeastLongitude, false);
                }
                String southwestLatitude = parkAreaCoordinateV2.getSouthwestLatitude();
                if (southwestLatitude != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, southwestLatitude, false);
                }
                String southwestLongitude = parkAreaCoordinateV2.getSouthwestLongitude();
                if (southwestLongitude != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jNativeFindFirstInt, southwestLongitude, false);
                }
                j2 = j3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, ParkAreaCoordinateV2 parkAreaCoordinateV2, Map<Z, Long> map) {
        if ((parkAreaCoordinateV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkAreaCoordinateV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) parkAreaCoordinateV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ParkAreaCoordinateV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkAreaCoordinateV2.class);
        long j2 = aVar.e;
        parkAreaCoordinateV2.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j2, parkAreaCoordinateV2.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(parkAreaCoordinateV2.getId()));
        }
        map.put(parkAreaCoordinateV2, Long.valueOf(jNativeFindFirstInt));
        String parkAreaCoordinateTypeValue = parkAreaCoordinateV2.getParkAreaCoordinateTypeValue();
        if (parkAreaCoordinateTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, parkAreaCoordinateTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String name = parkAreaCoordinateV2.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String northeastLatitude = parkAreaCoordinateV2.getNortheastLatitude();
        if (northeastLatitude != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, northeastLatitude, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        String northeastLongitude = parkAreaCoordinateV2.getNortheastLongitude();
        if (northeastLongitude != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, northeastLongitude, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        String southwestLatitude = parkAreaCoordinateV2.getSouthwestLatitude();
        if (southwestLatitude != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, southwestLatitude, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
        }
        String southwestLongitude = parkAreaCoordinateV2.getSouthwestLongitude();
        if (southwestLongitude != null) {
            Table.nativeSetString(nativePtr, aVar.k, jNativeFindFirstInt, southwestLongitude, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(nativePtr, aVar.k, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ParkAreaCoordinateV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ParkAreaCoordinateV2.class);
        long j2 = aVar.e;
        while (it.hasNext()) {
            ParkAreaCoordinateV2 parkAreaCoordinateV2 = (ParkAreaCoordinateV2) it.next();
            if (!map.containsKey(parkAreaCoordinateV2)) {
                if ((parkAreaCoordinateV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(parkAreaCoordinateV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) parkAreaCoordinateV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(parkAreaCoordinateV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                parkAreaCoordinateV2.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j2, parkAreaCoordinateV2.getId());
                long j3 = j2;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j3, Long.valueOf(parkAreaCoordinateV2.getId()));
                }
                map.put(parkAreaCoordinateV2, Long.valueOf(jNativeFindFirstInt));
                String parkAreaCoordinateTypeValue = parkAreaCoordinateV2.getParkAreaCoordinateTypeValue();
                if (parkAreaCoordinateTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, parkAreaCoordinateTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String name = parkAreaCoordinateV2.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String northeastLatitude = parkAreaCoordinateV2.getNortheastLatitude();
                if (northeastLatitude != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, northeastLatitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                String northeastLongitude = parkAreaCoordinateV2.getNortheastLongitude();
                if (northeastLongitude != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, northeastLongitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                String southwestLatitude = parkAreaCoordinateV2.getSouthwestLatitude();
                if (southwestLatitude != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, southwestLatitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
                }
                String southwestLongitude = parkAreaCoordinateV2.getSouthwestLongitude();
                if (southwestLongitude != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jNativeFindFirstInt, southwestLongitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jNativeFindFirstInt, false);
                }
                j2 = j3;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy on(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ParkAreaCoordinateV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_parkareacoordinatev2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ParkAreaCoordinateV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_parkareacoordinatev2realmproxy;
    }

    static ParkAreaCoordinateV2 pn(M m, a aVar, ParkAreaCoordinateV2 parkAreaCoordinateV2, ParkAreaCoordinateV2 parkAreaCoordinateV3, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ParkAreaCoordinateV2.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(parkAreaCoordinateV3.getId()));
        osObjectBuilder.n1(aVar.f, parkAreaCoordinateV3.getParkAreaCoordinateTypeValue());
        osObjectBuilder.n1(aVar.g, parkAreaCoordinateV3.getName());
        osObjectBuilder.n1(aVar.h, parkAreaCoordinateV3.getNortheastLatitude());
        osObjectBuilder.n1(aVar.i, parkAreaCoordinateV3.getNortheastLongitude());
        osObjectBuilder.n1(aVar.j, parkAreaCoordinateV3.getSouthwestLatitude());
        osObjectBuilder.n1(aVar.k, parkAreaCoordinateV3.getSouthwestLongitude());
        osObjectBuilder.p1();
        return parkAreaCoordinateV2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    /* JADX INFO: renamed from: Bc */
    public String getParkAreaCoordinateTypeValue() {
        this.i.e().i();
        return this.i.f().O(this.h.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    /* JADX INFO: renamed from: Ck */
    public String getSouthwestLatitude() {
        this.i.e().i();
        return this.i.f().O(this.h.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    public void Dm(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'southwestLongitude' to null.");
            }
            this.i.f().a(this.h.k, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'southwestLongitude' to null.");
            }
            qVarF.b().O(this.h.k, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    public void Ge(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'northeastLongitude' to null.");
            }
            this.i.f().a(this.h.i, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'northeastLongitude' to null.");
            }
            qVarF.b().O(this.h.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    /* JADX INFO: renamed from: Kd */
    public String getNortheastLatitude() {
        this.i.e().i();
        return this.i.f().O(this.h.h);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.i != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.h = (a) dVar.c();
        J<ParkAreaCoordinateV2> j2 = new J<>(this);
        this.i = j2;
        j2.m(dVar.e());
        this.i.n(dVar.f());
        this.i.j(dVar.b());
        this.i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    public void Lk(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkAreaCoordinateTypeValue' to null.");
            }
            this.i.f().a(this.h.f, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkAreaCoordinateTypeValue' to null.");
            }
            qVarF.b().O(this.h.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.i.e().i();
        return this.i.f().E(this.h.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    /* JADX INFO: renamed from: ag */
    public String getSouthwestLongitude() {
        this.i.e().i();
        return this.i.f().O(this.h.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    public void b(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.i.f().a(this.h.g, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.h.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.i.e().i();
        return this.i.f().O(this.h.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    public void d(long j2) {
        if (this.i.g()) {
            return;
        }
        this.i.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    public void k9(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'southwestLatitude' to null.");
            }
            this.i.f().a(this.h.j, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'southwestLatitude' to null.");
            }
            qVarF.b().O(this.h.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    public void sa(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'northeastLatitude' to null.");
            }
            this.i.f().a(this.h.h, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'northeastLatitude' to null.");
            }
            qVarF.b().O(this.h.h, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.i;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2, io.realm.P2
    /* JADX INFO: renamed from: zh */
    public String getNortheastLongitude() {
        this.i.e().i();
        return this.i.f().O(this.h.i);
    }
}
