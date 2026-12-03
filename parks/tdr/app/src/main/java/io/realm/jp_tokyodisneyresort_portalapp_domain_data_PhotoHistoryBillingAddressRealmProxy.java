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
import jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy extends PhotoHistoryBillingAddress implements io.realm.internal.o, Z2 {
    private static final OsObjectSchemaInfo l = mn();
    private a j;
    private J<PhotoHistoryBillingAddress> k;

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
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoHistoryBillingAddress");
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

    jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy() {
        this.k.k();
    }

    public static PhotoHistoryBillingAddress in(M m, a aVar, PhotoHistoryBillingAddress photoHistoryBillingAddress, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoHistoryBillingAddress);
        if (oVar != null) {
            return (PhotoHistoryBillingAddress) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoHistoryBillingAddress.class), set);
        osObjectBuilder.n1(aVar.e, photoHistoryBillingAddress.getLastName());
        osObjectBuilder.n1(aVar.f, photoHistoryBillingAddress.getFirstName());
        osObjectBuilder.n1(aVar.g, photoHistoryBillingAddress.getKana());
        osObjectBuilder.n1(aVar.h, photoHistoryBillingAddress.getPostalCode());
        osObjectBuilder.n1(aVar.i, photoHistoryBillingAddress.getState());
        osObjectBuilder.n1(aVar.j, photoHistoryBillingAddress.getCity());
        osObjectBuilder.n1(aVar.k, photoHistoryBillingAddress.getAddressLine());
        osObjectBuilder.n1(aVar.l, photoHistoryBillingAddress.getPhoneNumber());
        osObjectBuilder.n1(aVar.m, photoHistoryBillingAddress.getEmailAddress());
        jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photohistorybillingaddressrealmproxySn = sn(m, osObjectBuilder.o1());
        map.put(photoHistoryBillingAddress, jp_tokyodisneyresort_portalapp_domain_data_photohistorybillingaddressrealmproxySn);
        return jp_tokyodisneyresort_portalapp_domain_data_photohistorybillingaddressrealmproxySn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoHistoryBillingAddress jn(M m, a aVar, PhotoHistoryBillingAddress photoHistoryBillingAddress, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoHistoryBillingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoHistoryBillingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryBillingAddress;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoHistoryBillingAddress;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoHistoryBillingAddress);
        return z2 != null ? (PhotoHistoryBillingAddress) z2 : in(m, aVar, photoHistoryBillingAddress, z, map, set);
    }

    public static a kn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoHistoryBillingAddress ln(PhotoHistoryBillingAddress photoHistoryBillingAddress, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoHistoryBillingAddress photoHistoryBillingAddress2;
        if (i > i2 || photoHistoryBillingAddress == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoHistoryBillingAddress);
        if (aVar == null) {
            photoHistoryBillingAddress2 = new PhotoHistoryBillingAddress();
            map.put(photoHistoryBillingAddress, new io.realm.internal.o.a<>(i, photoHistoryBillingAddress2));
        } else {
            if (i >= aVar.a) {
                return (PhotoHistoryBillingAddress) aVar.b;
            }
            PhotoHistoryBillingAddress photoHistoryBillingAddress3 = (PhotoHistoryBillingAddress) aVar.b;
            aVar.a = i;
            photoHistoryBillingAddress2 = photoHistoryBillingAddress3;
        }
        photoHistoryBillingAddress2.j0(photoHistoryBillingAddress.getLastName());
        photoHistoryBillingAddress2.Y(photoHistoryBillingAddress.getFirstName());
        photoHistoryBillingAddress2.Q2(photoHistoryBillingAddress.getKana());
        photoHistoryBillingAddress2.c2(photoHistoryBillingAddress.getPostalCode());
        photoHistoryBillingAddress2.T1(photoHistoryBillingAddress.getState());
        photoHistoryBillingAddress2.i2(photoHistoryBillingAddress.getCity());
        photoHistoryBillingAddress2.A2(photoHistoryBillingAddress.getAddressLine());
        photoHistoryBillingAddress2.o2(photoHistoryBillingAddress.getPhoneNumber());
        photoHistoryBillingAddress2.q5(photoHistoryBillingAddress.getEmailAddress());
        return photoHistoryBillingAddress2;
    }

    private static OsObjectSchemaInfo mn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoHistoryBillingAddress", false, 9, 0);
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
    public static long on(M m, PhotoHistoryBillingAddress photoHistoryBillingAddress, Map<Z, Long> map) {
        if ((photoHistoryBillingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoHistoryBillingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryBillingAddress;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoHistoryBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoHistoryBillingAddress.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoHistoryBillingAddress, Long.valueOf(jCreateRow));
        String lastName = photoHistoryBillingAddress.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
        }
        String firstName = photoHistoryBillingAddress.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
        }
        String kana = photoHistoryBillingAddress.getKana();
        if (kana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
        }
        String postalCode = photoHistoryBillingAddress.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
        }
        String state = photoHistoryBillingAddress.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
        }
        String city = photoHistoryBillingAddress.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
        }
        String addressLine = photoHistoryBillingAddress.getAddressLine();
        if (addressLine != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
        }
        String phoneNumber = photoHistoryBillingAddress.getPhoneNumber();
        if (phoneNumber != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
        }
        String emailAddress = photoHistoryBillingAddress.getEmailAddress();
        if (emailAddress != null) {
            Table.nativeSetString(nativePtr, aVar.m, jCreateRow, emailAddress, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoHistoryBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoHistoryBillingAddress.class);
        while (it.hasNext()) {
            PhotoHistoryBillingAddress photoHistoryBillingAddress = (PhotoHistoryBillingAddress) it.next();
            if (!map.containsKey(photoHistoryBillingAddress)) {
                if ((photoHistoryBillingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoHistoryBillingAddress)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryBillingAddress;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoHistoryBillingAddress, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoHistoryBillingAddress, Long.valueOf(jCreateRow));
                String lastName = photoHistoryBillingAddress.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
                }
                String firstName = photoHistoryBillingAddress.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
                }
                String kana = photoHistoryBillingAddress.getKana();
                if (kana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
                }
                String postalCode = photoHistoryBillingAddress.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
                }
                String state = photoHistoryBillingAddress.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
                }
                String city = photoHistoryBillingAddress.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
                }
                String addressLine = photoHistoryBillingAddress.getAddressLine();
                if (addressLine != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
                }
                String phoneNumber = photoHistoryBillingAddress.getPhoneNumber();
                if (phoneNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
                }
                String emailAddress = photoHistoryBillingAddress.getEmailAddress();
                if (emailAddress != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jCreateRow, emailAddress, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long qn(M m, PhotoHistoryBillingAddress photoHistoryBillingAddress, Map<Z, Long> map) {
        if ((photoHistoryBillingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoHistoryBillingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryBillingAddress;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoHistoryBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoHistoryBillingAddress.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoHistoryBillingAddress, Long.valueOf(jCreateRow));
        String lastName = photoHistoryBillingAddress.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String firstName = photoHistoryBillingAddress.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String kana = photoHistoryBillingAddress.getKana();
        if (kana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String postalCode = photoHistoryBillingAddress.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String state = photoHistoryBillingAddress.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String city = photoHistoryBillingAddress.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String addressLine = photoHistoryBillingAddress.getAddressLine();
        if (addressLine != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String phoneNumber = photoHistoryBillingAddress.getPhoneNumber();
        if (phoneNumber != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        }
        String emailAddress = photoHistoryBillingAddress.getEmailAddress();
        if (emailAddress != null) {
            Table.nativeSetString(nativePtr, aVar.m, jCreateRow, emailAddress, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void rn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoHistoryBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoHistoryBillingAddress.class);
        while (it.hasNext()) {
            PhotoHistoryBillingAddress photoHistoryBillingAddress = (PhotoHistoryBillingAddress) it.next();
            if (!map.containsKey(photoHistoryBillingAddress)) {
                if ((photoHistoryBillingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoHistoryBillingAddress)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryBillingAddress;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoHistoryBillingAddress, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoHistoryBillingAddress, Long.valueOf(jCreateRow));
                String lastName = photoHistoryBillingAddress.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String firstName = photoHistoryBillingAddress.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String kana = photoHistoryBillingAddress.getKana();
                if (kana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String postalCode = photoHistoryBillingAddress.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String state = photoHistoryBillingAddress.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String city = photoHistoryBillingAddress.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String addressLine = photoHistoryBillingAddress.getAddressLine();
                if (addressLine != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                String phoneNumber = photoHistoryBillingAddress.getPhoneNumber();
                if (phoneNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
                String emailAddress = photoHistoryBillingAddress.getEmailAddress();
                if (emailAddress != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jCreateRow, emailAddress, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy sn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoHistoryBillingAddress.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photohistorybillingaddressrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photohistorybillingaddressrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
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
        J<PhotoHistoryBillingAddress> j = new J<>(this);
        this.k = j;
        j.m(dVar.e());
        this.k.n(dVar.f());
        this.k.j(dVar.b());
        this.k.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: M2 */
    public String getPhoneNumber() {
        this.k.e().i();
        return this.k.f().O(this.j.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: U1 */
    public String getState() {
        this.k.e().i();
        return this.k.f().O(this.j.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: U2 */
    public String getAddressLine() {
        this.k.e().i();
        return this.k.f().O(this.j.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.k.e().i();
        return this.k.f().O(this.j.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: Z4 */
    public String getEmailAddress() {
        this.k.e().i();
        return this.k.f().O(this.j.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: b2 */
    public String getCity() {
        this.k.e().i();
        return this.k.f().O(this.j.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: h2 */
    public String getPostalCode() {
        this.k.e().i();
        return this.k.f().O(this.j.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.k.e().i();
        return this.k.f().O(this.j.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.Z2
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
