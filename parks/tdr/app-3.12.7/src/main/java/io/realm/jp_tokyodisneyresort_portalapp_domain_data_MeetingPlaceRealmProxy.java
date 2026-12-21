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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy extends MeetingPlace implements io.realm.internal.o, I2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36211f = Jn();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f36212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private J<MeetingPlace> f36213e;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36214e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f36215f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f36216g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("MeetingPlace");
            this.f36214e = a("name", "name", osObjectSchemaInfoB);
            this.f36215f = a("latitude", "latitude", osObjectSchemaInfoB);
            this.f36216g = a("longitude", "longitude", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f36214e = aVar.f36214e;
            aVar2.f36215f = aVar.f36215f;
            aVar2.f36216g = aVar.f36216g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy() {
        this.f36213e.k();
    }

    public static MeetingPlace Fn(M m10, a aVar, MeetingPlace meetingPlace, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(meetingPlace);
        if (oVar != null) {
            return (MeetingPlace) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(MeetingPlace.class), set);
        osObjectBuilder.n1(aVar.f36214e, meetingPlace.getName());
        osObjectBuilder.n1(aVar.f36215f, meetingPlace.getLatitude());
        osObjectBuilder.n1(aVar.f36216g, meetingPlace.getLongitude());
        jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy jp_tokyodisneyresort_portalapp_domain_data_meetingplacerealmproxyPn = Pn(m10, osObjectBuilder.o1());
        map.put(meetingPlace, jp_tokyodisneyresort_portalapp_domain_data_meetingplacerealmproxyPn);
        return jp_tokyodisneyresort_portalapp_domain_data_meetingplacerealmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MeetingPlace Gn(M m10, a aVar, MeetingPlace meetingPlace, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((meetingPlace instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(meetingPlace)) {
            io.realm.internal.o oVar = (io.realm.internal.o) meetingPlace;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return meetingPlace;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(meetingPlace);
        return z11 != null ? (MeetingPlace) z11 : Fn(m10, aVar, meetingPlace, z10, map, set);
    }

    public static a Hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MeetingPlace In(MeetingPlace meetingPlace, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        MeetingPlace meetingPlace2;
        if (i10 > i11 || meetingPlace == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(meetingPlace);
        if (aVar == null) {
            meetingPlace2 = new MeetingPlace();
            map.put(meetingPlace, new io.realm.internal.o.a<>(i10, meetingPlace2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (MeetingPlace) aVar.f34853b;
            }
            MeetingPlace meetingPlace3 = (MeetingPlace) aVar.f34853b;
            aVar.f34852a = i10;
            meetingPlace2 = meetingPlace3;
        }
        meetingPlace2.b(meetingPlace.getName());
        meetingPlace2.p(meetingPlace.getLatitude());
        meetingPlace2.o(meetingPlace.getLongitude());
        return meetingPlace2;
    }

    private static OsObjectSchemaInfo Jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "MeetingPlace", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType, false, false, false);
        bVar.b("", "latitude", realmFieldType, false, false, false);
        bVar.b("", "longitude", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Kn() {
        return f36211f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Ln(M m10, MeetingPlace meetingPlace, Map<Z, Long> map) {
        if ((meetingPlace instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(meetingPlace)) {
            io.realm.internal.o oVar = (io.realm.internal.o) meetingPlace;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(MeetingPlace.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MeetingPlace.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(meetingPlace, Long.valueOf(jCreateRow));
        String name = meetingPlace.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f36214e, jCreateRow, name, false);
        }
        String latitude = meetingPlace.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.f36215f, jCreateRow, latitude, false);
        }
        String longitude = meetingPlace.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.f36216g, jCreateRow, longitude, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Mn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(MeetingPlace.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MeetingPlace.class);
        while (it.hasNext()) {
            MeetingPlace meetingPlace = (MeetingPlace) it.next();
            if (!map.containsKey(meetingPlace)) {
                if ((meetingPlace instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(meetingPlace)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) meetingPlace;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(meetingPlace, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(meetingPlace, Long.valueOf(jCreateRow));
                String name = meetingPlace.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f36214e, jCreateRow, name, false);
                }
                String latitude = meetingPlace.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.f36215f, jCreateRow, latitude, false);
                }
                String longitude = meetingPlace.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.f36216g, jCreateRow, longitude, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Nn(M m10, MeetingPlace meetingPlace, Map<Z, Long> map) {
        if ((meetingPlace instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(meetingPlace)) {
            io.realm.internal.o oVar = (io.realm.internal.o) meetingPlace;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(MeetingPlace.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MeetingPlace.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(meetingPlace, Long.valueOf(jCreateRow));
        String name = meetingPlace.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f36214e, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36214e, jCreateRow, false);
        }
        String latitude = meetingPlace.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.f36215f, jCreateRow, latitude, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36215f, jCreateRow, false);
        }
        String longitude = meetingPlace.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.f36216g, jCreateRow, longitude, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f36216g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void On(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(MeetingPlace.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(MeetingPlace.class);
        while (it.hasNext()) {
            MeetingPlace meetingPlace = (MeetingPlace) it.next();
            if (!map.containsKey(meetingPlace)) {
                if ((meetingPlace instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(meetingPlace)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) meetingPlace;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(meetingPlace, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(meetingPlace, Long.valueOf(jCreateRow));
                String name = meetingPlace.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f36214e, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36214e, jCreateRow, false);
                }
                String latitude = meetingPlace.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.f36215f, jCreateRow, latitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36215f, jCreateRow, false);
                }
                String longitude = meetingPlace.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.f36216g, jCreateRow, longitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36216g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy Pn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(MeetingPlace.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy jp_tokyodisneyresort_portalapp_domain_data_meetingplacerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_MeetingPlaceRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_meetingplacerealmproxy;
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36213e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace, io.realm.I2
    public void b(String str) {
        if (!this.f36213e.g()) {
            this.f36213e.e().i();
            if (str == null) {
                this.f36213e.f().n(this.f36212d.f36214e);
                return;
            } else {
                this.f36213e.f().a(this.f36212d.f36214e, str);
                return;
            }
        }
        if (this.f36213e.c()) {
            io.realm.internal.q qVarF = this.f36213e.f();
            if (str == null) {
                qVarF.b().N(this.f36212d.f36214e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36212d.f36214e, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace, io.realm.I2
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.f36213e.e().i();
        return this.f36213e.f().O(this.f36212d.f36214e);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36213e != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36212d = (a) dVar.c();
        J<MeetingPlace> j10 = new J<>(this);
        this.f36213e = j10;
        j10.m(dVar.e());
        this.f36213e.n(dVar.f());
        this.f36213e.j(dVar.b());
        this.f36213e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace, io.realm.I2
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.f36213e.e().i();
        return this.f36213e.f().O(this.f36212d.f36215f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace, io.realm.I2
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.f36213e.e().i();
        return this.f36213e.f().O(this.f36212d.f36216g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace, io.realm.I2
    public void o(String str) {
        if (!this.f36213e.g()) {
            this.f36213e.e().i();
            if (str == null) {
                this.f36213e.f().n(this.f36212d.f36216g);
                return;
            } else {
                this.f36213e.f().a(this.f36212d.f36216g, str);
                return;
            }
        }
        if (this.f36213e.c()) {
            io.realm.internal.q qVarF = this.f36213e.f();
            if (str == null) {
                qVarF.b().N(this.f36212d.f36216g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36212d.f36216g, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace, io.realm.I2
    public void p(String str) {
        if (!this.f36213e.g()) {
            this.f36213e.e().i();
            if (str == null) {
                this.f36213e.f().n(this.f36212d.f36215f);
                return;
            } else {
                this.f36213e.f().a(this.f36212d.f36215f, str);
                return;
            }
        }
        if (this.f36213e.c()) {
            io.realm.internal.q qVarF = this.f36213e.f();
            if (str == null) {
                qVarF.b().N(this.f36212d.f36215f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36212d.f36215f, qVarF.S(), str, true);
            }
        }
    }
}
