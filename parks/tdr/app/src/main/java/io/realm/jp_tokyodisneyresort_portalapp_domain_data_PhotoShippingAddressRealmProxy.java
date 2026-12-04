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
import jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy extends PhotoShippingAddress implements io.realm.internal.o, InterfaceC1529i3 {
    private static final OsObjectSchemaInfo k = ln();
    private a i;
    private J<PhotoShippingAddress> j;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;

        a(OsSchemaInfo osSchemaInfo) {
            super(8);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoShippingAddress");
            this.e = a("lastName", "lastName", osObjectSchemaInfoB);
            this.f = a("firstName", "firstName", osObjectSchemaInfoB);
            this.g = a("kana", "kana", osObjectSchemaInfoB);
            this.h = a("postalCode", "postalCode", osObjectSchemaInfoB);
            this.i = a("state", "state", osObjectSchemaInfoB);
            this.j = a("city", "city", osObjectSchemaInfoB);
            this.k = a("addressLine", "addressLine", osObjectSchemaInfoB);
            this.l = a("phoneNumber", "phoneNumber", osObjectSchemaInfoB);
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
            aVar2.l = aVar.l;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy() {
        this.j.k();
    }

    public static PhotoShippingAddress hn(M m, a aVar, PhotoShippingAddress photoShippingAddress, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoShippingAddress);
        if (oVar != null) {
            return (PhotoShippingAddress) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoShippingAddress.class), set);
        osObjectBuilder.n1(aVar.e, photoShippingAddress.getLastName());
        osObjectBuilder.n1(aVar.f, photoShippingAddress.getFirstName());
        osObjectBuilder.n1(aVar.g, photoShippingAddress.getKana());
        osObjectBuilder.n1(aVar.h, photoShippingAddress.getPostalCode());
        osObjectBuilder.n1(aVar.i, photoShippingAddress.getState());
        osObjectBuilder.n1(aVar.j, photoShippingAddress.getCity());
        osObjectBuilder.n1(aVar.k, photoShippingAddress.getAddressLine());
        osObjectBuilder.n1(aVar.l, photoShippingAddress.getPhoneNumber());
        jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photoshippingaddressrealmproxyRn = rn(m, osObjectBuilder.o1());
        map.put(photoShippingAddress, jp_tokyodisneyresort_portalapp_domain_data_photoshippingaddressrealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_photoshippingaddressrealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoShippingAddress in(M m, a aVar, PhotoShippingAddress photoShippingAddress, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoShippingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoShippingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoShippingAddress;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoShippingAddress;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoShippingAddress);
        return z2 != null ? (PhotoShippingAddress) z2 : hn(m, aVar, photoShippingAddress, z, map, set);
    }

    public static a jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoShippingAddress kn(PhotoShippingAddress photoShippingAddress, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoShippingAddress photoShippingAddress2;
        if (i > i2 || photoShippingAddress == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoShippingAddress);
        if (aVar == null) {
            photoShippingAddress2 = new PhotoShippingAddress();
            map.put(photoShippingAddress, new io.realm.internal.o.a<>(i, photoShippingAddress2));
        } else {
            if (i >= aVar.a) {
                return (PhotoShippingAddress) aVar.b;
            }
            PhotoShippingAddress photoShippingAddress3 = (PhotoShippingAddress) aVar.b;
            aVar.a = i;
            photoShippingAddress2 = photoShippingAddress3;
        }
        photoShippingAddress2.j0(photoShippingAddress.getLastName());
        photoShippingAddress2.Y(photoShippingAddress.getFirstName());
        photoShippingAddress2.Q2(photoShippingAddress.getKana());
        photoShippingAddress2.c2(photoShippingAddress.getPostalCode());
        photoShippingAddress2.T1(photoShippingAddress.getState());
        photoShippingAddress2.i2(photoShippingAddress.getCity());
        photoShippingAddress2.A2(photoShippingAddress.getAddressLine());
        photoShippingAddress2.o2(photoShippingAddress.getPhoneNumber());
        return photoShippingAddress2;
    }

    private static OsObjectSchemaInfo ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoShippingAddress", false, 8, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "lastName", realmFieldType, false, false, true);
        bVar.b("", "firstName", realmFieldType, false, false, true);
        bVar.b("", "kana", realmFieldType, false, false, true);
        bVar.b("", "postalCode", realmFieldType, false, false, true);
        bVar.b("", "state", realmFieldType, false, false, true);
        bVar.b("", "city", realmFieldType, false, false, true);
        bVar.b("", "addressLine", realmFieldType, false, false, true);
        bVar.b("", "phoneNumber", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo mn() {
        return k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, PhotoShippingAddress photoShippingAddress, Map<Z, Long> map) {
        if ((photoShippingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoShippingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoShippingAddress;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoShippingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoShippingAddress.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoShippingAddress, Long.valueOf(jCreateRow));
        String lastName = photoShippingAddress.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
        }
        String firstName = photoShippingAddress.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
        }
        String kana = photoShippingAddress.getKana();
        if (kana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
        }
        String postalCode = photoShippingAddress.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
        }
        String state = photoShippingAddress.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
        }
        String city = photoShippingAddress.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
        }
        String addressLine = photoShippingAddress.getAddressLine();
        if (addressLine != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
        }
        String phoneNumber = photoShippingAddress.getPhoneNumber();
        if (phoneNumber != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoShippingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoShippingAddress.class);
        while (it.hasNext()) {
            PhotoShippingAddress photoShippingAddress = (PhotoShippingAddress) it.next();
            if (!map.containsKey(photoShippingAddress)) {
                if ((photoShippingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoShippingAddress)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoShippingAddress;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoShippingAddress, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoShippingAddress, Long.valueOf(jCreateRow));
                String lastName = photoShippingAddress.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
                }
                String firstName = photoShippingAddress.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
                }
                String kana = photoShippingAddress.getKana();
                if (kana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
                }
                String postalCode = photoShippingAddress.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
                }
                String state = photoShippingAddress.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
                }
                String city = photoShippingAddress.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
                }
                String addressLine = photoShippingAddress.getAddressLine();
                if (addressLine != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
                }
                String phoneNumber = photoShippingAddress.getPhoneNumber();
                if (phoneNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, PhotoShippingAddress photoShippingAddress, Map<Z, Long> map) {
        if ((photoShippingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoShippingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoShippingAddress;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoShippingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoShippingAddress.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoShippingAddress, Long.valueOf(jCreateRow));
        String lastName = photoShippingAddress.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String firstName = photoShippingAddress.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String kana = photoShippingAddress.getKana();
        if (kana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String postalCode = photoShippingAddress.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String state = photoShippingAddress.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String city = photoShippingAddress.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String addressLine = photoShippingAddress.getAddressLine();
        if (addressLine != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String phoneNumber = photoShippingAddress.getPhoneNumber();
        if (phoneNumber != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoShippingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoShippingAddress.class);
        while (it.hasNext()) {
            PhotoShippingAddress photoShippingAddress = (PhotoShippingAddress) it.next();
            if (!map.containsKey(photoShippingAddress)) {
                if ((photoShippingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoShippingAddress)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoShippingAddress;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoShippingAddress, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoShippingAddress, Long.valueOf(jCreateRow));
                String lastName = photoShippingAddress.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String firstName = photoShippingAddress.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String kana = photoShippingAddress.getKana();
                if (kana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String postalCode = photoShippingAddress.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String state = photoShippingAddress.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String city = photoShippingAddress.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String addressLine = photoShippingAddress.getAddressLine();
                if (addressLine != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                String phoneNumber = photoShippingAddress.getPhoneNumber();
                if (phoneNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy rn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoShippingAddress.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photoshippingaddressrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoShippingAddressRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photoshippingaddressrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    public void A2(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'addressLine' to null.");
            }
            this.j.f().a(this.i.k, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'addressLine' to null.");
            }
            qVarF.b().O(this.i.k, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.j != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.i = (a) dVar.c();
        J<PhotoShippingAddress> j = new J<>(this);
        this.j = j;
        j.m(dVar.e());
        this.j.n(dVar.f());
        this.j.j(dVar.b());
        this.j.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    /* JADX INFO: renamed from: M2 */
    public String getPhoneNumber() {
        this.j.e().i();
        return this.j.f().O(this.i.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    public void Q2(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'kana' to null.");
            }
            this.j.f().a(this.i.g, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'kana' to null.");
            }
            qVarF.b().O(this.i.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    public void T1(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'state' to null.");
            }
            this.j.f().a(this.i.i, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'state' to null.");
            }
            qVarF.b().O(this.i.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    /* JADX INFO: renamed from: U1 */
    public String getState() {
        this.j.e().i();
        return this.j.f().O(this.i.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    /* JADX INFO: renamed from: U2 */
    public String getAddressLine() {
        this.j.e().i();
        return this.j.f().O(this.i.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.j.e().i();
        return this.j.f().O(this.i.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    public void Y(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'firstName' to null.");
            }
            this.j.f().a(this.i.f, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'firstName' to null.");
            }
            qVarF.b().O(this.i.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    /* JADX INFO: renamed from: b2 */
    public String getCity() {
        this.j.e().i();
        return this.j.f().O(this.i.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    public void c2(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'postalCode' to null.");
            }
            this.j.f().a(this.i.h, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'postalCode' to null.");
            }
            qVarF.b().O(this.i.h, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    /* JADX INFO: renamed from: h2 */
    public String getPostalCode() {
        this.j.e().i();
        return this.j.f().O(this.i.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    public void i2(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'city' to null.");
            }
            this.j.f().a(this.i.j, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'city' to null.");
            }
            qVarF.b().O(this.i.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    public void j0(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'lastName' to null.");
            }
            this.j.f().a(this.i.e, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'lastName' to null.");
            }
            qVarF.b().O(this.i.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    public void o2(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'phoneNumber' to null.");
            }
            this.j.f().a(this.i.l, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'phoneNumber' to null.");
            }
            qVarF.b().O(this.i.l, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.j.e().i();
        return this.j.f().O(this.i.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress, io.realm.InterfaceC1529i3
    /* JADX INFO: renamed from: v2 */
    public String getKana() {
        this.j.e().i();
        return this.j.f().O(this.i.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.j;
    }
}
