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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy extends HotelRoomOption implements io.realm.internal.o, InterfaceC1633y2 {
    private static final OsObjectSchemaInfo e = dn();
    private a c;
    private J<HotelRoomOption> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("HotelRoomOption");
            this.e = a("name", "name", osObjectSchemaInfoB);
            this.f = a("weight", "weight", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy() {
        this.d.k();
    }

    public static HotelRoomOption Zm(M m, a aVar, HotelRoomOption hotelRoomOption, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(hotelRoomOption);
        if (oVar != null) {
            return (HotelRoomOption) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(HotelRoomOption.class), set);
        osObjectBuilder.n1(aVar.e, hotelRoomOption.getName());
        osObjectBuilder.i1(aVar.f, Long.valueOf(hotelRoomOption.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_hotelroomoptionrealmproxyJn = jn(m, osObjectBuilder.o1());
        map.put(hotelRoomOption, jp_tokyodisneyresort_portalapp_domain_data_hotelroomoptionrealmproxyJn);
        return jp_tokyodisneyresort_portalapp_domain_data_hotelroomoptionrealmproxyJn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HotelRoomOption an(M m, a aVar, HotelRoomOption hotelRoomOption, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((hotelRoomOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomOption;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return hotelRoomOption;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(hotelRoomOption);
        return z2 != null ? (HotelRoomOption) z2 : Zm(m, aVar, hotelRoomOption, z, map, set);
    }

    public static a bn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HotelRoomOption cn(HotelRoomOption hotelRoomOption, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        HotelRoomOption hotelRoomOption2;
        if (i > i2 || hotelRoomOption == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(hotelRoomOption);
        if (aVar == null) {
            hotelRoomOption2 = new HotelRoomOption();
            map.put(hotelRoomOption, new io.realm.internal.o.a<>(i, hotelRoomOption2));
        } else {
            if (i >= aVar.a) {
                return (HotelRoomOption) aVar.b;
            }
            HotelRoomOption hotelRoomOption3 = (HotelRoomOption) aVar.b;
            aVar.a = i;
            hotelRoomOption2 = hotelRoomOption3;
        }
        hotelRoomOption2.b(hotelRoomOption.getName());
        hotelRoomOption2.h(hotelRoomOption.getWeight());
        return hotelRoomOption2;
    }

    private static OsObjectSchemaInfo dn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "HotelRoomOption", false, 2, 0);
        bVar.b("", "name", RealmFieldType.STRING, false, false, true);
        bVar.b("", "weight", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo en() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long fn(M m, HotelRoomOption hotelRoomOption, Map<Z, Long> map) {
        if ((hotelRoomOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomOption;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(HotelRoomOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoomOption.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(hotelRoomOption, Long.valueOf(jCreateRow));
        String name = hotelRoomOption.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, hotelRoomOption.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void gn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(HotelRoomOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoomOption.class);
        while (it.hasNext()) {
            HotelRoomOption hotelRoomOption = (HotelRoomOption) it.next();
            if (!map.containsKey(hotelRoomOption)) {
                if ((hotelRoomOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomOption)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomOption;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(hotelRoomOption, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(hotelRoomOption, Long.valueOf(jCreateRow));
                String name = hotelRoomOption.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, hotelRoomOption.getWeight(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, HotelRoomOption hotelRoomOption, Map<Z, Long> map) {
        if ((hotelRoomOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomOption)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomOption;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(HotelRoomOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoomOption.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(hotelRoomOption, Long.valueOf(jCreateRow));
        String name = hotelRoomOption.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, hotelRoomOption.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(HotelRoomOption.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoomOption.class);
        while (it.hasNext()) {
            HotelRoomOption hotelRoomOption = (HotelRoomOption) it.next();
            if (!map.containsKey(hotelRoomOption)) {
                if ((hotelRoomOption instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomOption)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomOption;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(hotelRoomOption, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(hotelRoomOption, Long.valueOf(jCreateRow));
                String name = hotelRoomOption.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, hotelRoomOption.getWeight(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy jn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(HotelRoomOption.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_hotelroomoptionrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_HotelRoomOptionRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_hotelroomoptionrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<HotelRoomOption> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomOption, io.realm.InterfaceC1633y2
    public void b(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomOption, io.realm.InterfaceC1633y2
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomOption, io.realm.InterfaceC1633y2
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.d.e().i();
        return this.d.f().E(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomOption, io.realm.InterfaceC1633y2
    public void h(long j) {
        if (!this.d.g()) {
            this.d.e().i();
            this.d.f().j(this.c.f, j);
        } else if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            qVarF.b().M(this.c.f, qVarF.T(), j, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
