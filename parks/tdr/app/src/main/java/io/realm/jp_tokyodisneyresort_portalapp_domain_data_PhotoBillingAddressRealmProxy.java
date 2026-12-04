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
import jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy extends PhotoBillingAddress implements io.realm.internal.o, V2 {
    private static final OsObjectSchemaInfo l = mn();
    private a j;
    private J<PhotoBillingAddress> k;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;
        long m;

        a(OsSchemaInfo osSchemaInfo) {
            super(9);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoBillingAddress");
            this.e = a("lastName", "lastName", osObjectSchemaInfoB);
            this.f = a("firstName", "firstName", osObjectSchemaInfoB);
            this.g = a("kana", "kana", osObjectSchemaInfoB);
            this.h = a("postalCode", "postalCode", osObjectSchemaInfoB);
            this.i = a("state", "state", osObjectSchemaInfoB);
            this.j = a("city", "city", osObjectSchemaInfoB);
            this.k = a("addressLine", "addressLine", osObjectSchemaInfoB);
            this.l = a("phoneNumber", "phoneNumber", osObjectSchemaInfoB);
            this.m = a("emailAddress", "emailAddress", osObjectSchemaInfoB);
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
            aVar2.m = aVar.m;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy() {
        this.k.k();
    }

    public static PhotoBillingAddress in(M m, a aVar, PhotoBillingAddress photoBillingAddress, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoBillingAddress);
        if (oVar != null) {
            return (PhotoBillingAddress) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoBillingAddress.class), set);
        osObjectBuilder.n1(aVar.e, photoBillingAddress.getLastName());
        osObjectBuilder.n1(aVar.f, photoBillingAddress.getFirstName());
        osObjectBuilder.n1(aVar.g, photoBillingAddress.getKana());
        osObjectBuilder.n1(aVar.h, photoBillingAddress.getPostalCode());
        osObjectBuilder.n1(aVar.i, photoBillingAddress.getState());
        osObjectBuilder.n1(aVar.j, photoBillingAddress.getCity());
        osObjectBuilder.n1(aVar.k, photoBillingAddress.getAddressLine());
        osObjectBuilder.n1(aVar.l, photoBillingAddress.getPhoneNumber());
        osObjectBuilder.n1(aVar.m, photoBillingAddress.getEmailAddress());
        jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photobillingaddressrealmproxySn = sn(m, osObjectBuilder.o1());
        map.put(photoBillingAddress, jp_tokyodisneyresort_portalapp_domain_data_photobillingaddressrealmproxySn);
        return jp_tokyodisneyresort_portalapp_domain_data_photobillingaddressrealmproxySn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoBillingAddress jn(M m, a aVar, PhotoBillingAddress photoBillingAddress, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoBillingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoBillingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoBillingAddress;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoBillingAddress;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoBillingAddress);
        return z2 != null ? (PhotoBillingAddress) z2 : in(m, aVar, photoBillingAddress, z, map, set);
    }

    public static a kn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoBillingAddress ln(PhotoBillingAddress photoBillingAddress, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoBillingAddress photoBillingAddress2;
        if (i > i2 || photoBillingAddress == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoBillingAddress);
        if (aVar == null) {
            photoBillingAddress2 = new PhotoBillingAddress();
            map.put(photoBillingAddress, new io.realm.internal.o.a<>(i, photoBillingAddress2));
        } else {
            if (i >= aVar.a) {
                return (PhotoBillingAddress) aVar.b;
            }
            PhotoBillingAddress photoBillingAddress3 = (PhotoBillingAddress) aVar.b;
            aVar.a = i;
            photoBillingAddress2 = photoBillingAddress3;
        }
        photoBillingAddress2.j0(photoBillingAddress.getLastName());
        photoBillingAddress2.Y(photoBillingAddress.getFirstName());
        photoBillingAddress2.Q2(photoBillingAddress.getKana());
        photoBillingAddress2.c2(photoBillingAddress.getPostalCode());
        photoBillingAddress2.T1(photoBillingAddress.getState());
        photoBillingAddress2.i2(photoBillingAddress.getCity());
        photoBillingAddress2.A2(photoBillingAddress.getAddressLine());
        photoBillingAddress2.o2(photoBillingAddress.getPhoneNumber());
        photoBillingAddress2.q5(photoBillingAddress.getEmailAddress());
        return photoBillingAddress2;
    }

    private static OsObjectSchemaInfo mn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoBillingAddress", false, 9, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "lastName", realmFieldType, false, false, true);
        bVar.b("", "firstName", realmFieldType, false, false, true);
        bVar.b("", "kana", realmFieldType, false, false, false);
        bVar.b("", "postalCode", realmFieldType, false, false, false);
        bVar.b("", "state", realmFieldType, false, false, false);
        bVar.b("", "city", realmFieldType, false, false, false);
        bVar.b("", "addressLine", realmFieldType, false, false, false);
        bVar.b("", "phoneNumber", realmFieldType, false, false, false);
        bVar.b("", "emailAddress", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo nn() {
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, PhotoBillingAddress photoBillingAddress, Map<Z, Long> map) {
        if ((photoBillingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoBillingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoBillingAddress;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoBillingAddress.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoBillingAddress, Long.valueOf(jCreateRow));
        String lastName = photoBillingAddress.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
        }
        String firstName = photoBillingAddress.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
        }
        String kana = photoBillingAddress.getKana();
        if (kana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
        }
        String postalCode = photoBillingAddress.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
        }
        String state = photoBillingAddress.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
        }
        String city = photoBillingAddress.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
        }
        String addressLine = photoBillingAddress.getAddressLine();
        if (addressLine != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
        }
        String phoneNumber = photoBillingAddress.getPhoneNumber();
        if (phoneNumber != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
        }
        String emailAddress = photoBillingAddress.getEmailAddress();
        if (emailAddress != null) {
            Table.nativeSetString(nativePtr, aVar.m, jCreateRow, emailAddress, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoBillingAddress.class);
        while (it.hasNext()) {
            PhotoBillingAddress photoBillingAddress = (PhotoBillingAddress) it.next();
            if (!map.containsKey(photoBillingAddress)) {
                if ((photoBillingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoBillingAddress)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoBillingAddress;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoBillingAddress, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoBillingAddress, Long.valueOf(jCreateRow));
                String lastName = photoBillingAddress.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
                }
                String firstName = photoBillingAddress.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
                }
                String kana = photoBillingAddress.getKana();
                if (kana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
                }
                String postalCode = photoBillingAddress.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
                }
                String state = photoBillingAddress.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
                }
                String city = photoBillingAddress.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
                }
                String addressLine = photoBillingAddress.getAddressLine();
                if (addressLine != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
                }
                String phoneNumber = photoBillingAddress.getPhoneNumber();
                if (phoneNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
                }
                String emailAddress = photoBillingAddress.getEmailAddress();
                if (emailAddress != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jCreateRow, emailAddress, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long qn(M m, PhotoBillingAddress photoBillingAddress, Map<Z, Long> map) {
        if ((photoBillingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoBillingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoBillingAddress;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoBillingAddress.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoBillingAddress, Long.valueOf(jCreateRow));
        String lastName = photoBillingAddress.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String firstName = photoBillingAddress.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String kana = photoBillingAddress.getKana();
        if (kana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String postalCode = photoBillingAddress.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String state = photoBillingAddress.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String city = photoBillingAddress.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String addressLine = photoBillingAddress.getAddressLine();
        if (addressLine != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String phoneNumber = photoBillingAddress.getPhoneNumber();
        if (phoneNumber != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        }
        String emailAddress = photoBillingAddress.getEmailAddress();
        if (emailAddress != null) {
            Table.nativeSetString(nativePtr, aVar.m, jCreateRow, emailAddress, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void rn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoBillingAddress.class);
        while (it.hasNext()) {
            PhotoBillingAddress photoBillingAddress = (PhotoBillingAddress) it.next();
            if (!map.containsKey(photoBillingAddress)) {
                if ((photoBillingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoBillingAddress)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoBillingAddress;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoBillingAddress, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoBillingAddress, Long.valueOf(jCreateRow));
                String lastName = photoBillingAddress.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String firstName = photoBillingAddress.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String kana = photoBillingAddress.getKana();
                if (kana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String postalCode = photoBillingAddress.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String state = photoBillingAddress.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String city = photoBillingAddress.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String addressLine = photoBillingAddress.getAddressLine();
                if (addressLine != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                String phoneNumber = photoBillingAddress.getPhoneNumber();
                if (phoneNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
                String emailAddress = photoBillingAddress.getEmailAddress();
                if (emailAddress != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jCreateRow, emailAddress, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy sn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoBillingAddress.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photobillingaddressrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photobillingaddressrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    public void A2(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.k);
                return;
            } else {
                this.k.f().a(this.j.k, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.k != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.j = (a) dVar.c();
        J<PhotoBillingAddress> j = new J<>(this);
        this.k = j;
        j.m(dVar.e());
        this.k.n(dVar.f());
        this.k.j(dVar.b());
        this.k.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    /* JADX INFO: renamed from: M2 */
    public String getPhoneNumber() {
        this.k.e().i();
        return this.k.f().O(this.j.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    public void Q2(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.g);
                return;
            } else {
                this.k.f().a(this.j.g, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    public void T1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.i);
                return;
            } else {
                this.k.f().a(this.j.i, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    /* JADX INFO: renamed from: U1 */
    public String getState() {
        this.k.e().i();
        return this.k.f().O(this.j.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    /* JADX INFO: renamed from: U2 */
    public String getAddressLine() {
        this.k.e().i();
        return this.k.f().O(this.j.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.k.e().i();
        return this.k.f().O(this.j.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    public void Y(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'firstName' to null.");
            }
            this.k.f().a(this.j.f, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'firstName' to null.");
            }
            qVarF.b().O(this.j.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    /* JADX INFO: renamed from: Z4 */
    public String getEmailAddress() {
        this.k.e().i();
        return this.k.f().O(this.j.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    /* JADX INFO: renamed from: b2 */
    public String getCity() {
        this.k.e().i();
        return this.k.f().O(this.j.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    public void c2(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.h);
                return;
            } else {
                this.k.f().a(this.j.h, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    /* JADX INFO: renamed from: h2 */
    public String getPostalCode() {
        this.k.e().i();
        return this.k.f().O(this.j.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    public void i2(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.j);
                return;
            } else {
                this.k.f().a(this.j.j, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    public void j0(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'lastName' to null.");
            }
            this.k.f().a(this.j.e, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'lastName' to null.");
            }
            qVarF.b().O(this.j.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    public void o2(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.l);
                return;
            } else {
                this.k.f().a(this.j.l, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.k.e().i();
        return this.k.f().O(this.j.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    public void q5(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'emailAddress' to null.");
            }
            this.k.f().a(this.j.m, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'emailAddress' to null.");
            }
            qVarF.b().O(this.j.m, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.V2
    /* JADX INFO: renamed from: v2 */
    public String getKana() {
        this.k.e().i();
        return this.k.f().O(this.j.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.k;
    }
}
