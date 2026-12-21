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
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomOption;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy extends HotelRoomOption implements io.realm.internal.o, B2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36132e = Jn();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f36133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private J<HotelRoomOption> f36134d;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36135e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f36136f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("HotelRoomOption");
            this.f36135e = a("name", "name", osObjectSchemaInfoB);
            this.f36136f = a("weight", "weight", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f36135e = aVar.f36135e;
            aVar2.f36136f = aVar.f36136f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy() {
        this.f36134d.k();
    }

    public static HotelRoomOption Fn(M m10, a aVar, HotelRoomOption hotelRoomOption, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(hotelRoomOption);
        if (oVar != null) {
            return (HotelRoomOption) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(HotelRoomOption.class), set);
        osObjectBuilder.n1(aVar.f36135e, hotelRoomOption.getName());
        osObjectBuilder.i1(aVar.f36136f, Long.valueOf(hotelRoomOption.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_hotelroomoptionrealmproxyPn = Pn(m10, osObjectBuilder.o1());
        map.put(hotelRoomOption, jp_tokyodisneyresort_portalapp_domain_data_hotelroomoptionrealmproxyPn);
        return jp_tokyodisneyresort_portalapp_domain_data_hotelroomoptionrealmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HotelRoomOption Gn(M m10, a aVar, HotelRoomOption hotelRoomOption, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((hotelRoomOption instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(hotelRoomOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomOption;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return hotelRoomOption;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(hotelRoomOption);
        return z11 != null ? (HotelRoomOption) z11 : Fn(m10, aVar, hotelRoomOption, z10, map, set);
    }

    public static a Hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HotelRoomOption In(HotelRoomOption hotelRoomOption, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        HotelRoomOption hotelRoomOption2;
        if (i10 > i11 || hotelRoomOption == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(hotelRoomOption);
        if (aVar == null) {
            hotelRoomOption2 = new HotelRoomOption();
            map.put(hotelRoomOption, new io.realm.internal.o.a<>(i10, hotelRoomOption2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (HotelRoomOption) aVar.f34853b;
            }
            HotelRoomOption hotelRoomOption3 = (HotelRoomOption) aVar.f34853b;
            aVar.f34852a = i10;
            hotelRoomOption2 = hotelRoomOption3;
        }
        hotelRoomOption2.b(hotelRoomOption.getName());
        hotelRoomOption2.j(hotelRoomOption.getWeight());
        return hotelRoomOption2;
    }

    private static OsObjectSchemaInfo Jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "HotelRoomOption", false, 2, 0);
        bVar.b("", "name", RealmFieldType.STRING, false, false, true);
        bVar.b("", "weight", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Kn() {
        return f36132e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Ln(M m10, HotelRoomOption hotelRoomOption, Map<Z, Long> map) {
        if ((hotelRoomOption instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(hotelRoomOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomOption;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(HotelRoomOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(HotelRoomOption.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(hotelRoomOption, Long.valueOf(jCreateRow));
        String name = hotelRoomOption.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f36135e, jCreateRow, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f36136f, jCreateRow, hotelRoomOption.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Mn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(HotelRoomOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(HotelRoomOption.class);
        while (it.hasNext()) {
            HotelRoomOption hotelRoomOption = (HotelRoomOption) it.next();
            if (!map.containsKey(hotelRoomOption)) {
                if ((hotelRoomOption instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(hotelRoomOption)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomOption;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(hotelRoomOption, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(hotelRoomOption, Long.valueOf(jCreateRow));
                String name = hotelRoomOption.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f36135e, jCreateRow, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f36136f, jCreateRow, hotelRoomOption.getWeight(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Nn(M m10, HotelRoomOption hotelRoomOption, Map<Z, Long> map) {
        if ((hotelRoomOption instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(hotelRoomOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomOption;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(HotelRoomOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(HotelRoomOption.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(hotelRoomOption, Long.valueOf(jCreateRow));
        String name = hotelRoomOption.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f36135e, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36135e, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f36136f, jCreateRow, hotelRoomOption.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void On(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(HotelRoomOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(HotelRoomOption.class);
        while (it.hasNext()) {
            HotelRoomOption hotelRoomOption = (HotelRoomOption) it.next();
            if (!map.containsKey(hotelRoomOption)) {
                if ((hotelRoomOption instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(hotelRoomOption)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomOption;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(hotelRoomOption, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(hotelRoomOption, Long.valueOf(jCreateRow));
                String name = hotelRoomOption.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f36135e, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36135e, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f36136f, jCreateRow, hotelRoomOption.getWeight(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy Pn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(HotelRoomOption.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_hotelroomoptionrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_hotelroomoptionrealmproxy;
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36134d;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomOption, io.realm.B2
    public void b(String str) {
        if (!this.f36134d.g()) {
            this.f36134d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.f36134d.f().a(this.f36133c.f36135e, str);
            return;
        }
        if (this.f36134d.c()) {
            io.realm.internal.q qVarF = this.f36134d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.f36133c.f36135e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomOption, io.realm.B2
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.f36134d.e().i();
        return this.f36134d.f().O(this.f36133c.f36135e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomOption, io.realm.B2
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.f36134d.e().i();
        return this.f36134d.f().F(this.f36133c.f36136f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomOption, io.realm.B2
    public void j(long j10) {
        if (!this.f36134d.g()) {
            this.f36134d.e().i();
            this.f36134d.f().j(this.f36133c.f36136f, j10);
        } else if (this.f36134d.c()) {
            io.realm.internal.q qVarF = this.f36134d.f();
            qVarF.b().M(this.f36133c.f36136f, qVarF.S(), j10, true);
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36134d != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36133c = (a) dVar.c();
        J<HotelRoomOption> j10 = new J<>(this);
        this.f36134d = j10;
        j10.m(dVar.e());
        this.f36134d.n(dVar.f());
        this.f36134d.j(dVar.b());
        this.f36134d.l(dVar.d());
    }
}
