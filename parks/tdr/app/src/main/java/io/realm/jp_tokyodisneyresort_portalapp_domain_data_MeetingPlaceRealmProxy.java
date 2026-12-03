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
import jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy extends MeetingPlace implements io.realm.internal.o, E2 {
    private static final OsObjectSchemaInfo f = dn();
    private a d;
    private J<MeetingPlace> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("MeetingPlace");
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

    jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy() {
        this.e.k();
    }

    public static MeetingPlace Zm(M m, a aVar, MeetingPlace meetingPlace, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(meetingPlace);
        if (oVar != null) {
            return (MeetingPlace) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(MeetingPlace.class), set);
        osObjectBuilder.n1(aVar.e, meetingPlace.getName());
        osObjectBuilder.n1(aVar.f, meetingPlace.getLatitude());
        osObjectBuilder.n1(aVar.g, meetingPlace.getLongitude());
        jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy jp_tokyodisneyresort_portalapp_domain_data_meetingplacerealmproxyJn = jn(m, osObjectBuilder.o1());
        map.put(meetingPlace, jp_tokyodisneyresort_portalapp_domain_data_meetingplacerealmproxyJn);
        return jp_tokyodisneyresort_portalapp_domain_data_meetingplacerealmproxyJn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MeetingPlace an(M m, a aVar, MeetingPlace meetingPlace, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((meetingPlace instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(meetingPlace)) {
            io.realm.internal.o oVar = (io.realm.internal.o) meetingPlace;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return meetingPlace;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(meetingPlace);
        return z2 != null ? (MeetingPlace) z2 : Zm(m, aVar, meetingPlace, z, map, set);
    }

    public static a bn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MeetingPlace cn(MeetingPlace meetingPlace, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        MeetingPlace meetingPlace2;
        if (i > i2 || meetingPlace == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(meetingPlace);
        if (aVar == null) {
            meetingPlace2 = new MeetingPlace();
            map.put(meetingPlace, new io.realm.internal.o.a<>(i, meetingPlace2));
        } else {
            if (i >= aVar.a) {
                return (MeetingPlace) aVar.b;
            }
            MeetingPlace meetingPlace3 = (MeetingPlace) aVar.b;
            aVar.a = i;
            meetingPlace2 = meetingPlace3;
        }
        meetingPlace2.b(meetingPlace.getName());
        meetingPlace2.p(meetingPlace.getLatitude());
        meetingPlace2.o(meetingPlace.getLongitude());
        return meetingPlace2;
    }

    private static OsObjectSchemaInfo dn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "MeetingPlace", false, 3, 0);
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
    public static long fn(M m, MeetingPlace meetingPlace, Map<Z, Long> map) {
        if ((meetingPlace instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(meetingPlace)) {
            io.realm.internal.o oVar = (io.realm.internal.o) meetingPlace;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MeetingPlace.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MeetingPlace.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(meetingPlace, Long.valueOf(jCreateRow));
        String name = meetingPlace.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
        }
        String latitude = meetingPlace.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, latitude, false);
        }
        String longitude = meetingPlace.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, longitude, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void gn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MeetingPlace.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MeetingPlace.class);
        while (it.hasNext()) {
            MeetingPlace meetingPlace = (MeetingPlace) it.next();
            if (!map.containsKey(meetingPlace)) {
                if ((meetingPlace instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(meetingPlace)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) meetingPlace;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(meetingPlace, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(meetingPlace, Long.valueOf(jCreateRow));
                String name = meetingPlace.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
                }
                String latitude = meetingPlace.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, latitude, false);
                }
                String longitude = meetingPlace.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, longitude, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, MeetingPlace meetingPlace, Map<Z, Long> map) {
        if ((meetingPlace instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(meetingPlace)) {
            io.realm.internal.o oVar = (io.realm.internal.o) meetingPlace;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(MeetingPlace.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MeetingPlace.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(meetingPlace, Long.valueOf(jCreateRow));
        String name = meetingPlace.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String latitude = meetingPlace.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, latitude, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String longitude = meetingPlace.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, longitude, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(MeetingPlace.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(MeetingPlace.class);
        while (it.hasNext()) {
            MeetingPlace meetingPlace = (MeetingPlace) it.next();
            if (!map.containsKey(meetingPlace)) {
                if ((meetingPlace instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(meetingPlace)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) meetingPlace;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(meetingPlace, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(meetingPlace, Long.valueOf(jCreateRow));
                String name = meetingPlace.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String latitude = meetingPlace.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, latitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String longitude = meetingPlace.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, longitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy jn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(MeetingPlace.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy jp_tokyodisneyresort_portalapp_domain_data_meetingplacerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_meetingplacerealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<MeetingPlace> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace, io.realm.E2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace, io.realm.E2
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace, io.realm.E2
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace, io.realm.E2
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace, io.realm.E2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace, io.realm.E2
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
