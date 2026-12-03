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
import jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy extends PhotoHistoryShippingAddress implements io.realm.internal.o, InterfaceC1481a3 {
    private static final OsObjectSchemaInfo k = ln();
    private a i;
    private J<PhotoHistoryShippingAddress> j;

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
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoHistoryShippingAddress");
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

    jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy() {
        this.j.k();
    }

    public static PhotoHistoryShippingAddress hn(M m, a aVar, PhotoHistoryShippingAddress photoHistoryShippingAddress, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoHistoryShippingAddress);
        if (oVar != null) {
            return (PhotoHistoryShippingAddress) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoHistoryShippingAddress.class), set);
        osObjectBuilder.n1(aVar.e, photoHistoryShippingAddress.getLastName());
        osObjectBuilder.n1(aVar.f, photoHistoryShippingAddress.getFirstName());
        osObjectBuilder.n1(aVar.g, photoHistoryShippingAddress.getKana());
        osObjectBuilder.n1(aVar.h, photoHistoryShippingAddress.getPostalCode());
        osObjectBuilder.n1(aVar.i, photoHistoryShippingAddress.getState());
        osObjectBuilder.n1(aVar.j, photoHistoryShippingAddress.getCity());
        osObjectBuilder.n1(aVar.k, photoHistoryShippingAddress.getAddressLine());
        osObjectBuilder.n1(aVar.l, photoHistoryShippingAddress.getPhoneNumber());
        jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photohistoryshippingaddressrealmproxyRn = rn(m, osObjectBuilder.o1());
        map.put(photoHistoryShippingAddress, jp_tokyodisneyresort_portalapp_domain_data_photohistoryshippingaddressrealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_photohistoryshippingaddressrealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoHistoryShippingAddress in(M m, a aVar, PhotoHistoryShippingAddress photoHistoryShippingAddress, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoHistoryShippingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoHistoryShippingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryShippingAddress;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoHistoryShippingAddress;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoHistoryShippingAddress);
        return z2 != null ? (PhotoHistoryShippingAddress) z2 : hn(m, aVar, photoHistoryShippingAddress, z, map, set);
    }

    public static a jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoHistoryShippingAddress kn(PhotoHistoryShippingAddress photoHistoryShippingAddress, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoHistoryShippingAddress photoHistoryShippingAddress2;
        if (i > i2 || photoHistoryShippingAddress == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoHistoryShippingAddress);
        if (aVar == null) {
            photoHistoryShippingAddress2 = new PhotoHistoryShippingAddress();
            map.put(photoHistoryShippingAddress, new io.realm.internal.o.a<>(i, photoHistoryShippingAddress2));
        } else {
            if (i >= aVar.a) {
                return (PhotoHistoryShippingAddress) aVar.b;
            }
            PhotoHistoryShippingAddress photoHistoryShippingAddress3 = (PhotoHistoryShippingAddress) aVar.b;
            aVar.a = i;
            photoHistoryShippingAddress2 = photoHistoryShippingAddress3;
        }
        photoHistoryShippingAddress2.j0(photoHistoryShippingAddress.getLastName());
        photoHistoryShippingAddress2.Y(photoHistoryShippingAddress.getFirstName());
        photoHistoryShippingAddress2.Q2(photoHistoryShippingAddress.getKana());
        photoHistoryShippingAddress2.c2(photoHistoryShippingAddress.getPostalCode());
        photoHistoryShippingAddress2.T1(photoHistoryShippingAddress.getState());
        photoHistoryShippingAddress2.i2(photoHistoryShippingAddress.getCity());
        photoHistoryShippingAddress2.A2(photoHistoryShippingAddress.getAddressLine());
        photoHistoryShippingAddress2.o2(photoHistoryShippingAddress.getPhoneNumber());
        return photoHistoryShippingAddress2;
    }

    private static OsObjectSchemaInfo ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoHistoryShippingAddress", false, 8, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "lastName", realmFieldType, false, false, false);
        bVar.b("", "firstName", realmFieldType, false, false, false);
        bVar.b("", "kana", realmFieldType, false, false, false);
        bVar.b("", "postalCode", realmFieldType, false, false, false);
        bVar.b("", "state", realmFieldType, false, false, false);
        bVar.b("", "city", realmFieldType, false, false, false);
        bVar.b("", "addressLine", realmFieldType, false, false, false);
        bVar.b("", "phoneNumber", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo mn() {
        return k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, PhotoHistoryShippingAddress photoHistoryShippingAddress, Map<Z, Long> map) {
        if ((photoHistoryShippingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoHistoryShippingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryShippingAddress;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoHistoryShippingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoHistoryShippingAddress.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoHistoryShippingAddress, Long.valueOf(jCreateRow));
        String lastName = photoHistoryShippingAddress.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
        }
        String firstName = photoHistoryShippingAddress.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
        }
        String kana = photoHistoryShippingAddress.getKana();
        if (kana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
        }
        String postalCode = photoHistoryShippingAddress.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
        }
        String state = photoHistoryShippingAddress.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
        }
        String city = photoHistoryShippingAddress.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
        }
        String addressLine = photoHistoryShippingAddress.getAddressLine();
        if (addressLine != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
        }
        String phoneNumber = photoHistoryShippingAddress.getPhoneNumber();
        if (phoneNumber != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoHistoryShippingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoHistoryShippingAddress.class);
        while (it.hasNext()) {
            PhotoHistoryShippingAddress photoHistoryShippingAddress = (PhotoHistoryShippingAddress) it.next();
            if (!map.containsKey(photoHistoryShippingAddress)) {
                if ((photoHistoryShippingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoHistoryShippingAddress)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryShippingAddress;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoHistoryShippingAddress, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoHistoryShippingAddress, Long.valueOf(jCreateRow));
                String lastName = photoHistoryShippingAddress.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
                }
                String firstName = photoHistoryShippingAddress.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
                }
                String kana = photoHistoryShippingAddress.getKana();
                if (kana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
                }
                String postalCode = photoHistoryShippingAddress.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
                }
                String state = photoHistoryShippingAddress.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
                }
                String city = photoHistoryShippingAddress.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
                }
                String addressLine = photoHistoryShippingAddress.getAddressLine();
                if (addressLine != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
                }
                String phoneNumber = photoHistoryShippingAddress.getPhoneNumber();
                if (phoneNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, PhotoHistoryShippingAddress photoHistoryShippingAddress, Map<Z, Long> map) {
        if ((photoHistoryShippingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoHistoryShippingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryShippingAddress;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoHistoryShippingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoHistoryShippingAddress.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoHistoryShippingAddress, Long.valueOf(jCreateRow));
        String lastName = photoHistoryShippingAddress.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String firstName = photoHistoryShippingAddress.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String kana = photoHistoryShippingAddress.getKana();
        if (kana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String postalCode = photoHistoryShippingAddress.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String state = photoHistoryShippingAddress.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String city = photoHistoryShippingAddress.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String addressLine = photoHistoryShippingAddress.getAddressLine();
        if (addressLine != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String phoneNumber = photoHistoryShippingAddress.getPhoneNumber();
        if (phoneNumber != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoHistoryShippingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoHistoryShippingAddress.class);
        while (it.hasNext()) {
            PhotoHistoryShippingAddress photoHistoryShippingAddress = (PhotoHistoryShippingAddress) it.next();
            if (!map.containsKey(photoHistoryShippingAddress)) {
                if ((photoHistoryShippingAddress instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoHistoryShippingAddress)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryShippingAddress;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoHistoryShippingAddress, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoHistoryShippingAddress, Long.valueOf(jCreateRow));
                String lastName = photoHistoryShippingAddress.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String firstName = photoHistoryShippingAddress.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String kana = photoHistoryShippingAddress.getKana();
                if (kana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, kana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String postalCode = photoHistoryShippingAddress.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, postalCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String state = photoHistoryShippingAddress.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, state, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String city = photoHistoryShippingAddress.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, city, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String addressLine = photoHistoryShippingAddress.getAddressLine();
                if (addressLine != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, addressLine, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                String phoneNumber = photoHistoryShippingAddress.getPhoneNumber();
                if (phoneNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, phoneNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy rn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoHistoryShippingAddress.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photohistoryshippingaddressrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photohistoryshippingaddressrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    public void A2(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.k);
                return;
            } else {
                this.j.f().a(this.i.k, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.j != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.i = (a) dVar.c();
        J<PhotoHistoryShippingAddress> j = new J<>(this);
        this.j = j;
        j.m(dVar.e());
        this.j.n(dVar.f());
        this.j.j(dVar.b());
        this.j.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    /* JADX INFO: renamed from: M2 */
    public String getPhoneNumber() {
        this.j.e().i();
        return this.j.f().O(this.i.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    public void Q2(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.g);
                return;
            } else {
                this.j.f().a(this.i.g, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    public void T1(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.i);
                return;
            } else {
                this.j.f().a(this.i.i, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    /* JADX INFO: renamed from: U1 */
    public String getState() {
        this.j.e().i();
        return this.j.f().O(this.i.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    /* JADX INFO: renamed from: U2 */
    public String getAddressLine() {
        this.j.e().i();
        return this.j.f().O(this.i.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.j.e().i();
        return this.j.f().O(this.i.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    public void Y(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.f);
                return;
            } else {
                this.j.f().a(this.i.f, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    /* JADX INFO: renamed from: b2 */
    public String getCity() {
        this.j.e().i();
        return this.j.f().O(this.i.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    public void c2(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.h);
                return;
            } else {
                this.j.f().a(this.i.h, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    /* JADX INFO: renamed from: h2 */
    public String getPostalCode() {
        this.j.e().i();
        return this.j.f().O(this.i.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    public void i2(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.j);
                return;
            } else {
                this.j.f().a(this.i.j, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    public void j0(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.e);
                return;
            } else {
                this.j.f().a(this.i.e, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    public void o2(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.l);
                return;
            } else {
                this.j.f().a(this.i.l, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.j.e().i();
        return this.j.f().O(this.i.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress, io.realm.InterfaceC1481a3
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
