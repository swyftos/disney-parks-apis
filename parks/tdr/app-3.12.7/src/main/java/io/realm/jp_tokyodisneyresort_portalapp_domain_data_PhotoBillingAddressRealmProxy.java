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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy extends PhotoBillingAddress implements io.realm.internal.o, Z2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36370l = Sn();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f36371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private J<PhotoBillingAddress> f36372k;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36373e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f36374f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f36375g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f36376h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f36377i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f36378j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f36379k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f36380l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f36381m;

        a(OsSchemaInfo osSchemaInfo) {
            super(9);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoBillingAddress");
            this.f36373e = a("lastName", "lastName", osObjectSchemaInfoB);
            this.f36374f = a("firstName", "firstName", osObjectSchemaInfoB);
            this.f36375g = a("kana", "kana", osObjectSchemaInfoB);
            this.f36376h = a("postalCode", "postalCode", osObjectSchemaInfoB);
            this.f36377i = a("state", "state", osObjectSchemaInfoB);
            this.f36378j = a("city", "city", osObjectSchemaInfoB);
            this.f36379k = a("addressLine", "addressLine", osObjectSchemaInfoB);
            this.f36380l = a("phoneNumber", "phoneNumber", osObjectSchemaInfoB);
            this.f36381m = a("emailAddress", "emailAddress", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f36373e = aVar.f36373e;
            aVar2.f36374f = aVar.f36374f;
            aVar2.f36375g = aVar.f36375g;
            aVar2.f36376h = aVar.f36376h;
            aVar2.f36377i = aVar.f36377i;
            aVar2.f36378j = aVar.f36378j;
            aVar2.f36379k = aVar.f36379k;
            aVar2.f36380l = aVar.f36380l;
            aVar2.f36381m = aVar.f36381m;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy() {
        this.f36372k.k();
    }

    public static PhotoBillingAddress On(M m10, a aVar, PhotoBillingAddress photoBillingAddress, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(photoBillingAddress);
        if (oVar != null) {
            return (PhotoBillingAddress) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PhotoBillingAddress.class), set);
        osObjectBuilder.n1(aVar.f36373e, photoBillingAddress.getLastName());
        osObjectBuilder.n1(aVar.f36374f, photoBillingAddress.getFirstName());
        osObjectBuilder.n1(aVar.f36375g, photoBillingAddress.getKana());
        osObjectBuilder.n1(aVar.f36376h, photoBillingAddress.getPostalCode());
        osObjectBuilder.n1(aVar.f36377i, photoBillingAddress.getState());
        osObjectBuilder.n1(aVar.f36378j, photoBillingAddress.getCity());
        osObjectBuilder.n1(aVar.f36379k, photoBillingAddress.getAddressLine());
        osObjectBuilder.n1(aVar.f36380l, photoBillingAddress.getPhoneNumber());
        osObjectBuilder.n1(aVar.f36381m, photoBillingAddress.getEmailAddress());
        jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photobillingaddressrealmproxyYn = Yn(m10, osObjectBuilder.o1());
        map.put(photoBillingAddress, jp_tokyodisneyresort_portalapp_domain_data_photobillingaddressrealmproxyYn);
        return jp_tokyodisneyresort_portalapp_domain_data_photobillingaddressrealmproxyYn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoBillingAddress Pn(M m10, a aVar, PhotoBillingAddress photoBillingAddress, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((photoBillingAddress instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoBillingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoBillingAddress;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return photoBillingAddress;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(photoBillingAddress);
        return z11 != null ? (PhotoBillingAddress) z11 : On(m10, aVar, photoBillingAddress, z10, map, set);
    }

    public static a Qn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoBillingAddress Rn(PhotoBillingAddress photoBillingAddress, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoBillingAddress photoBillingAddress2;
        if (i10 > i11 || photoBillingAddress == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoBillingAddress);
        if (aVar == null) {
            photoBillingAddress2 = new PhotoBillingAddress();
            map.put(photoBillingAddress, new io.realm.internal.o.a<>(i10, photoBillingAddress2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PhotoBillingAddress) aVar.f34853b;
            }
            PhotoBillingAddress photoBillingAddress3 = (PhotoBillingAddress) aVar.f34853b;
            aVar.f34852a = i10;
            photoBillingAddress2 = photoBillingAddress3;
        }
        photoBillingAddress2.j0(photoBillingAddress.getLastName());
        photoBillingAddress2.Y(photoBillingAddress.getFirstName());
        photoBillingAddress2.Q2(photoBillingAddress.getKana());
        photoBillingAddress2.d2(photoBillingAddress.getPostalCode());
        photoBillingAddress2.V1(photoBillingAddress.getState());
        photoBillingAddress2.j2(photoBillingAddress.getCity());
        photoBillingAddress2.A2(photoBillingAddress.getAddressLine());
        photoBillingAddress2.o2(photoBillingAddress.getPhoneNumber());
        photoBillingAddress2.q5(photoBillingAddress.getEmailAddress());
        return photoBillingAddress2;
    }

    private static OsObjectSchemaInfo Sn() {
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

    public static OsObjectSchemaInfo Tn() {
        return f36370l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Un(M m10, PhotoBillingAddress photoBillingAddress, Map<Z, Long> map) {
        if ((photoBillingAddress instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoBillingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoBillingAddress;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoBillingAddress.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoBillingAddress, Long.valueOf(jCreateRow));
        String lastName = photoBillingAddress.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f36373e, jCreateRow, lastName, false);
        }
        String firstName = photoBillingAddress.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f36374f, jCreateRow, firstName, false);
        }
        String kana = photoBillingAddress.getKana();
        if (kana != null) {
            Table.nativeSetString(nativePtr, aVar.f36375g, jCreateRow, kana, false);
        }
        String postalCode = photoBillingAddress.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.f36376h, jCreateRow, postalCode, false);
        }
        String state = photoBillingAddress.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.f36377i, jCreateRow, state, false);
        }
        String city = photoBillingAddress.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.f36378j, jCreateRow, city, false);
        }
        String addressLine = photoBillingAddress.getAddressLine();
        if (addressLine != null) {
            Table.nativeSetString(nativePtr, aVar.f36379k, jCreateRow, addressLine, false);
        }
        String phoneNumber = photoBillingAddress.getPhoneNumber();
        if (phoneNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f36380l, jCreateRow, phoneNumber, false);
        }
        String emailAddress = photoBillingAddress.getEmailAddress();
        if (emailAddress != null) {
            Table.nativeSetString(nativePtr, aVar.f36381m, jCreateRow, emailAddress, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Vn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoBillingAddress.class);
        while (it.hasNext()) {
            PhotoBillingAddress photoBillingAddress = (PhotoBillingAddress) it.next();
            if (!map.containsKey(photoBillingAddress)) {
                if ((photoBillingAddress instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoBillingAddress)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoBillingAddress;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoBillingAddress, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoBillingAddress, Long.valueOf(jCreateRow));
                String lastName = photoBillingAddress.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36373e, jCreateRow, lastName, false);
                }
                String firstName = photoBillingAddress.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36374f, jCreateRow, firstName, false);
                }
                String kana = photoBillingAddress.getKana();
                if (kana != null) {
                    Table.nativeSetString(nativePtr, aVar.f36375g, jCreateRow, kana, false);
                }
                String postalCode = photoBillingAddress.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f36376h, jCreateRow, postalCode, false);
                }
                String state = photoBillingAddress.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.f36377i, jCreateRow, state, false);
                }
                String city = photoBillingAddress.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.f36378j, jCreateRow, city, false);
                }
                String addressLine = photoBillingAddress.getAddressLine();
                if (addressLine != null) {
                    Table.nativeSetString(nativePtr, aVar.f36379k, jCreateRow, addressLine, false);
                }
                String phoneNumber = photoBillingAddress.getPhoneNumber();
                if (phoneNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f36380l, jCreateRow, phoneNumber, false);
                }
                String emailAddress = photoBillingAddress.getEmailAddress();
                if (emailAddress != null) {
                    Table.nativeSetString(nativePtr, aVar.f36381m, jCreateRow, emailAddress, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Wn(M m10, PhotoBillingAddress photoBillingAddress, Map<Z, Long> map) {
        if ((photoBillingAddress instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoBillingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoBillingAddress;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoBillingAddress.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoBillingAddress, Long.valueOf(jCreateRow));
        String lastName = photoBillingAddress.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f36373e, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36373e, jCreateRow, false);
        }
        String firstName = photoBillingAddress.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f36374f, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36374f, jCreateRow, false);
        }
        String kana = photoBillingAddress.getKana();
        if (kana != null) {
            Table.nativeSetString(nativePtr, aVar.f36375g, jCreateRow, kana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36375g, jCreateRow, false);
        }
        String postalCode = photoBillingAddress.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.f36376h, jCreateRow, postalCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36376h, jCreateRow, false);
        }
        String state = photoBillingAddress.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.f36377i, jCreateRow, state, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36377i, jCreateRow, false);
        }
        String city = photoBillingAddress.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.f36378j, jCreateRow, city, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36378j, jCreateRow, false);
        }
        String addressLine = photoBillingAddress.getAddressLine();
        if (addressLine != null) {
            Table.nativeSetString(nativePtr, aVar.f36379k, jCreateRow, addressLine, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36379k, jCreateRow, false);
        }
        String phoneNumber = photoBillingAddress.getPhoneNumber();
        if (phoneNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f36380l, jCreateRow, phoneNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36380l, jCreateRow, false);
        }
        String emailAddress = photoBillingAddress.getEmailAddress();
        if (emailAddress != null) {
            Table.nativeSetString(nativePtr, aVar.f36381m, jCreateRow, emailAddress, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f36381m, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Xn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoBillingAddress.class);
        while (it.hasNext()) {
            PhotoBillingAddress photoBillingAddress = (PhotoBillingAddress) it.next();
            if (!map.containsKey(photoBillingAddress)) {
                if ((photoBillingAddress instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoBillingAddress)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoBillingAddress;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoBillingAddress, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoBillingAddress, Long.valueOf(jCreateRow));
                String lastName = photoBillingAddress.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36373e, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36373e, jCreateRow, false);
                }
                String firstName = photoBillingAddress.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36374f, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36374f, jCreateRow, false);
                }
                String kana = photoBillingAddress.getKana();
                if (kana != null) {
                    Table.nativeSetString(nativePtr, aVar.f36375g, jCreateRow, kana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36375g, jCreateRow, false);
                }
                String postalCode = photoBillingAddress.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f36376h, jCreateRow, postalCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36376h, jCreateRow, false);
                }
                String state = photoBillingAddress.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.f36377i, jCreateRow, state, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36377i, jCreateRow, false);
                }
                String city = photoBillingAddress.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.f36378j, jCreateRow, city, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36378j, jCreateRow, false);
                }
                String addressLine = photoBillingAddress.getAddressLine();
                if (addressLine != null) {
                    Table.nativeSetString(nativePtr, aVar.f36379k, jCreateRow, addressLine, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36379k, jCreateRow, false);
                }
                String phoneNumber = photoBillingAddress.getPhoneNumber();
                if (phoneNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f36380l, jCreateRow, phoneNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36380l, jCreateRow, false);
                }
                String emailAddress = photoBillingAddress.getEmailAddress();
                if (emailAddress != null) {
                    Table.nativeSetString(nativePtr, aVar.f36381m, jCreateRow, emailAddress, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36381m, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy Yn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PhotoBillingAddress.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photobillingaddressrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoBillingAddressRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photobillingaddressrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    public void A2(String str) {
        if (!this.f36372k.g()) {
            this.f36372k.e().i();
            if (str == null) {
                this.f36372k.f().n(this.f36371j.f36379k);
                return;
            } else {
                this.f36372k.f().a(this.f36371j.f36379k, str);
                return;
            }
        }
        if (this.f36372k.c()) {
            io.realm.internal.q qVarF = this.f36372k.f();
            if (str == null) {
                qVarF.b().N(this.f36371j.f36379k, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36371j.f36379k, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36372k;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: M2 */
    public String getPhoneNumber() {
        this.f36372k.e().i();
        return this.f36372k.f().O(this.f36371j.f36380l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    public void Q2(String str) {
        if (!this.f36372k.g()) {
            this.f36372k.e().i();
            if (str == null) {
                this.f36372k.f().n(this.f36371j.f36375g);
                return;
            } else {
                this.f36372k.f().a(this.f36371j.f36375g, str);
                return;
            }
        }
        if (this.f36372k.c()) {
            io.realm.internal.q qVarF = this.f36372k.f();
            if (str == null) {
                qVarF.b().N(this.f36371j.f36375g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36371j.f36375g, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: U2 */
    public String getAddressLine() {
        this.f36372k.e().i();
        return this.f36372k.f().O(this.f36371j.f36379k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.f36372k.e().i();
        return this.f36372k.f().O(this.f36371j.f36374f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    public void V1(String str) {
        if (!this.f36372k.g()) {
            this.f36372k.e().i();
            if (str == null) {
                this.f36372k.f().n(this.f36371j.f36377i);
                return;
            } else {
                this.f36372k.f().a(this.f36371j.f36377i, str);
                return;
            }
        }
        if (this.f36372k.c()) {
            io.realm.internal.q qVarF = this.f36372k.f();
            if (str == null) {
                qVarF.b().N(this.f36371j.f36377i, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36371j.f36377i, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: W1 */
    public String getState() {
        this.f36372k.e().i();
        return this.f36372k.f().O(this.f36371j.f36377i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    public void Y(String str) {
        if (!this.f36372k.g()) {
            this.f36372k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'firstName' to null.");
            }
            this.f36372k.f().a(this.f36371j.f36374f, str);
            return;
        }
        if (this.f36372k.c()) {
            io.realm.internal.q qVarF = this.f36372k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'firstName' to null.");
            }
            qVarF.b().O(this.f36371j.f36374f, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: Z4 */
    public String getEmailAddress() {
        this.f36372k.e().i();
        return this.f36372k.f().O(this.f36371j.f36381m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: c2 */
    public String getCity() {
        this.f36372k.e().i();
        return this.f36372k.f().O(this.f36371j.f36378j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    public void d2(String str) {
        if (!this.f36372k.g()) {
            this.f36372k.e().i();
            if (str == null) {
                this.f36372k.f().n(this.f36371j.f36376h);
                return;
            } else {
                this.f36372k.f().a(this.f36371j.f36376h, str);
                return;
            }
        }
        if (this.f36372k.c()) {
            io.realm.internal.q qVarF = this.f36372k.f();
            if (str == null) {
                qVarF.b().N(this.f36371j.f36376h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36371j.f36376h, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: i2 */
    public String getPostalCode() {
        this.f36372k.e().i();
        return this.f36372k.f().O(this.f36371j.f36376h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    public void j0(String str) {
        if (!this.f36372k.g()) {
            this.f36372k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'lastName' to null.");
            }
            this.f36372k.f().a(this.f36371j.f36373e, str);
            return;
        }
        if (this.f36372k.c()) {
            io.realm.internal.q qVarF = this.f36372k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'lastName' to null.");
            }
            qVarF.b().O(this.f36371j.f36373e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    public void j2(String str) {
        if (!this.f36372k.g()) {
            this.f36372k.e().i();
            if (str == null) {
                this.f36372k.f().n(this.f36371j.f36378j);
                return;
            } else {
                this.f36372k.f().a(this.f36371j.f36378j, str);
                return;
            }
        }
        if (this.f36372k.c()) {
            io.realm.internal.q qVarF = this.f36372k.f();
            if (str == null) {
                qVarF.b().N(this.f36371j.f36378j, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36371j.f36378j, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36372k != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36371j = (a) dVar.c();
        J<PhotoBillingAddress> j10 = new J<>(this);
        this.f36372k = j10;
        j10.m(dVar.e());
        this.f36372k.n(dVar.f());
        this.f36372k.j(dVar.b());
        this.f36372k.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    public void o2(String str) {
        if (!this.f36372k.g()) {
            this.f36372k.e().i();
            if (str == null) {
                this.f36372k.f().n(this.f36371j.f36380l);
                return;
            } else {
                this.f36372k.f().a(this.f36371j.f36380l, str);
                return;
            }
        }
        if (this.f36372k.c()) {
            io.realm.internal.q qVarF = this.f36372k.f();
            if (str == null) {
                qVarF.b().N(this.f36371j.f36380l, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36371j.f36380l, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.f36372k.e().i();
        return this.f36372k.f().O(this.f36371j.f36373e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    public void q5(String str) {
        if (!this.f36372k.g()) {
            this.f36372k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'emailAddress' to null.");
            }
            this.f36372k.f().a(this.f36371j.f36381m, str);
            return;
        }
        if (this.f36372k.c()) {
            io.realm.internal.q qVarF = this.f36372k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'emailAddress' to null.");
            }
            qVarF.b().O(this.f36371j.f36381m, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress, io.realm.Z2
    /* JADX INFO: renamed from: v2 */
    public String getKana() {
        this.f36372k.e().i();
        return this.f36372k.f().O(this.f36371j.f36375g);
    }
}
