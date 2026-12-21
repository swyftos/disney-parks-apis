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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy extends PhotoHistoryBillingAddress implements io.realm.internal.o, InterfaceC3474d3 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36402l = Sn();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f36403j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private J<PhotoHistoryBillingAddress> f36404k;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36405e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f36406f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f36407g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f36408h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f36409i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f36410j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f36411k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f36412l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f36413m;

        a(OsSchemaInfo osSchemaInfo) {
            super(9);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoHistoryBillingAddress");
            this.f36405e = a("lastName", "lastName", osObjectSchemaInfoB);
            this.f36406f = a("firstName", "firstName", osObjectSchemaInfoB);
            this.f36407g = a("kana", "kana", osObjectSchemaInfoB);
            this.f36408h = a("postalCode", "postalCode", osObjectSchemaInfoB);
            this.f36409i = a("state", "state", osObjectSchemaInfoB);
            this.f36410j = a("city", "city", osObjectSchemaInfoB);
            this.f36411k = a("addressLine", "addressLine", osObjectSchemaInfoB);
            this.f36412l = a("phoneNumber", "phoneNumber", osObjectSchemaInfoB);
            this.f36413m = a("emailAddress", "emailAddress", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f36405e = aVar.f36405e;
            aVar2.f36406f = aVar.f36406f;
            aVar2.f36407g = aVar.f36407g;
            aVar2.f36408h = aVar.f36408h;
            aVar2.f36409i = aVar.f36409i;
            aVar2.f36410j = aVar.f36410j;
            aVar2.f36411k = aVar.f36411k;
            aVar2.f36412l = aVar.f36412l;
            aVar2.f36413m = aVar.f36413m;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy() {
        this.f36404k.k();
    }

    public static PhotoHistoryBillingAddress On(M m10, a aVar, PhotoHistoryBillingAddress photoHistoryBillingAddress, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(photoHistoryBillingAddress);
        if (oVar != null) {
            return (PhotoHistoryBillingAddress) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PhotoHistoryBillingAddress.class), set);
        osObjectBuilder.n1(aVar.f36405e, photoHistoryBillingAddress.getLastName());
        osObjectBuilder.n1(aVar.f36406f, photoHistoryBillingAddress.getFirstName());
        osObjectBuilder.n1(aVar.f36407g, photoHistoryBillingAddress.getKana());
        osObjectBuilder.n1(aVar.f36408h, photoHistoryBillingAddress.getPostalCode());
        osObjectBuilder.n1(aVar.f36409i, photoHistoryBillingAddress.getState());
        osObjectBuilder.n1(aVar.f36410j, photoHistoryBillingAddress.getCity());
        osObjectBuilder.n1(aVar.f36411k, photoHistoryBillingAddress.getAddressLine());
        osObjectBuilder.n1(aVar.f36412l, photoHistoryBillingAddress.getPhoneNumber());
        osObjectBuilder.n1(aVar.f36413m, photoHistoryBillingAddress.getEmailAddress());
        jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photohistorybillingaddressrealmproxyYn = Yn(m10, osObjectBuilder.o1());
        map.put(photoHistoryBillingAddress, jp_tokyodisneyresort_portalapp_domain_data_photohistorybillingaddressrealmproxyYn);
        return jp_tokyodisneyresort_portalapp_domain_data_photohistorybillingaddressrealmproxyYn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoHistoryBillingAddress Pn(M m10, a aVar, PhotoHistoryBillingAddress photoHistoryBillingAddress, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((photoHistoryBillingAddress instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoHistoryBillingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryBillingAddress;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return photoHistoryBillingAddress;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(photoHistoryBillingAddress);
        return z11 != null ? (PhotoHistoryBillingAddress) z11 : On(m10, aVar, photoHistoryBillingAddress, z10, map, set);
    }

    public static a Qn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoHistoryBillingAddress Rn(PhotoHistoryBillingAddress photoHistoryBillingAddress, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoHistoryBillingAddress photoHistoryBillingAddress2;
        if (i10 > i11 || photoHistoryBillingAddress == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoHistoryBillingAddress);
        if (aVar == null) {
            photoHistoryBillingAddress2 = new PhotoHistoryBillingAddress();
            map.put(photoHistoryBillingAddress, new io.realm.internal.o.a<>(i10, photoHistoryBillingAddress2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PhotoHistoryBillingAddress) aVar.f34853b;
            }
            PhotoHistoryBillingAddress photoHistoryBillingAddress3 = (PhotoHistoryBillingAddress) aVar.f34853b;
            aVar.f34852a = i10;
            photoHistoryBillingAddress2 = photoHistoryBillingAddress3;
        }
        photoHistoryBillingAddress2.j0(photoHistoryBillingAddress.getLastName());
        photoHistoryBillingAddress2.Y(photoHistoryBillingAddress.getFirstName());
        photoHistoryBillingAddress2.Q2(photoHistoryBillingAddress.getKana());
        photoHistoryBillingAddress2.d2(photoHistoryBillingAddress.getPostalCode());
        photoHistoryBillingAddress2.V1(photoHistoryBillingAddress.getState());
        photoHistoryBillingAddress2.j2(photoHistoryBillingAddress.getCity());
        photoHistoryBillingAddress2.A2(photoHistoryBillingAddress.getAddressLine());
        photoHistoryBillingAddress2.o2(photoHistoryBillingAddress.getPhoneNumber());
        photoHistoryBillingAddress2.q5(photoHistoryBillingAddress.getEmailAddress());
        return photoHistoryBillingAddress2;
    }

    private static OsObjectSchemaInfo Sn() {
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

    public static OsObjectSchemaInfo Tn() {
        return f36402l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Un(M m10, PhotoHistoryBillingAddress photoHistoryBillingAddress, Map<Z, Long> map) {
        if ((photoHistoryBillingAddress instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoHistoryBillingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryBillingAddress;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoHistoryBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoHistoryBillingAddress.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoHistoryBillingAddress, Long.valueOf(jCreateRow));
        String lastName = photoHistoryBillingAddress.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f36405e, jCreateRow, lastName, false);
        }
        String firstName = photoHistoryBillingAddress.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f36406f, jCreateRow, firstName, false);
        }
        String kana = photoHistoryBillingAddress.getKana();
        if (kana != null) {
            Table.nativeSetString(nativePtr, aVar.f36407g, jCreateRow, kana, false);
        }
        String postalCode = photoHistoryBillingAddress.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.f36408h, jCreateRow, postalCode, false);
        }
        String state = photoHistoryBillingAddress.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.f36409i, jCreateRow, state, false);
        }
        String city = photoHistoryBillingAddress.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.f36410j, jCreateRow, city, false);
        }
        String addressLine = photoHistoryBillingAddress.getAddressLine();
        if (addressLine != null) {
            Table.nativeSetString(nativePtr, aVar.f36411k, jCreateRow, addressLine, false);
        }
        String phoneNumber = photoHistoryBillingAddress.getPhoneNumber();
        if (phoneNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f36412l, jCreateRow, phoneNumber, false);
        }
        String emailAddress = photoHistoryBillingAddress.getEmailAddress();
        if (emailAddress != null) {
            Table.nativeSetString(nativePtr, aVar.f36413m, jCreateRow, emailAddress, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Vn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoHistoryBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoHistoryBillingAddress.class);
        while (it.hasNext()) {
            PhotoHistoryBillingAddress photoHistoryBillingAddress = (PhotoHistoryBillingAddress) it.next();
            if (!map.containsKey(photoHistoryBillingAddress)) {
                if ((photoHistoryBillingAddress instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoHistoryBillingAddress)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryBillingAddress;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoHistoryBillingAddress, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoHistoryBillingAddress, Long.valueOf(jCreateRow));
                String lastName = photoHistoryBillingAddress.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36405e, jCreateRow, lastName, false);
                }
                String firstName = photoHistoryBillingAddress.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36406f, jCreateRow, firstName, false);
                }
                String kana = photoHistoryBillingAddress.getKana();
                if (kana != null) {
                    Table.nativeSetString(nativePtr, aVar.f36407g, jCreateRow, kana, false);
                }
                String postalCode = photoHistoryBillingAddress.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f36408h, jCreateRow, postalCode, false);
                }
                String state = photoHistoryBillingAddress.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.f36409i, jCreateRow, state, false);
                }
                String city = photoHistoryBillingAddress.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.f36410j, jCreateRow, city, false);
                }
                String addressLine = photoHistoryBillingAddress.getAddressLine();
                if (addressLine != null) {
                    Table.nativeSetString(nativePtr, aVar.f36411k, jCreateRow, addressLine, false);
                }
                String phoneNumber = photoHistoryBillingAddress.getPhoneNumber();
                if (phoneNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f36412l, jCreateRow, phoneNumber, false);
                }
                String emailAddress = photoHistoryBillingAddress.getEmailAddress();
                if (emailAddress != null) {
                    Table.nativeSetString(nativePtr, aVar.f36413m, jCreateRow, emailAddress, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Wn(M m10, PhotoHistoryBillingAddress photoHistoryBillingAddress, Map<Z, Long> map) {
        if ((photoHistoryBillingAddress instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoHistoryBillingAddress)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryBillingAddress;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoHistoryBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoHistoryBillingAddress.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoHistoryBillingAddress, Long.valueOf(jCreateRow));
        String lastName = photoHistoryBillingAddress.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f36405e, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36405e, jCreateRow, false);
        }
        String firstName = photoHistoryBillingAddress.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f36406f, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36406f, jCreateRow, false);
        }
        String kana = photoHistoryBillingAddress.getKana();
        if (kana != null) {
            Table.nativeSetString(nativePtr, aVar.f36407g, jCreateRow, kana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36407g, jCreateRow, false);
        }
        String postalCode = photoHistoryBillingAddress.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.f36408h, jCreateRow, postalCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36408h, jCreateRow, false);
        }
        String state = photoHistoryBillingAddress.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.f36409i, jCreateRow, state, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36409i, jCreateRow, false);
        }
        String city = photoHistoryBillingAddress.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.f36410j, jCreateRow, city, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36410j, jCreateRow, false);
        }
        String addressLine = photoHistoryBillingAddress.getAddressLine();
        if (addressLine != null) {
            Table.nativeSetString(nativePtr, aVar.f36411k, jCreateRow, addressLine, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36411k, jCreateRow, false);
        }
        String phoneNumber = photoHistoryBillingAddress.getPhoneNumber();
        if (phoneNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f36412l, jCreateRow, phoneNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36412l, jCreateRow, false);
        }
        String emailAddress = photoHistoryBillingAddress.getEmailAddress();
        if (emailAddress != null) {
            Table.nativeSetString(nativePtr, aVar.f36413m, jCreateRow, emailAddress, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f36413m, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Xn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoHistoryBillingAddress.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoHistoryBillingAddress.class);
        while (it.hasNext()) {
            PhotoHistoryBillingAddress photoHistoryBillingAddress = (PhotoHistoryBillingAddress) it.next();
            if (!map.containsKey(photoHistoryBillingAddress)) {
                if ((photoHistoryBillingAddress instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoHistoryBillingAddress)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoHistoryBillingAddress;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoHistoryBillingAddress, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoHistoryBillingAddress, Long.valueOf(jCreateRow));
                String lastName = photoHistoryBillingAddress.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36405e, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36405e, jCreateRow, false);
                }
                String firstName = photoHistoryBillingAddress.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36406f, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36406f, jCreateRow, false);
                }
                String kana = photoHistoryBillingAddress.getKana();
                if (kana != null) {
                    Table.nativeSetString(nativePtr, aVar.f36407g, jCreateRow, kana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36407g, jCreateRow, false);
                }
                String postalCode = photoHistoryBillingAddress.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f36408h, jCreateRow, postalCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36408h, jCreateRow, false);
                }
                String state = photoHistoryBillingAddress.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.f36409i, jCreateRow, state, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36409i, jCreateRow, false);
                }
                String city = photoHistoryBillingAddress.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.f36410j, jCreateRow, city, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36410j, jCreateRow, false);
                }
                String addressLine = photoHistoryBillingAddress.getAddressLine();
                if (addressLine != null) {
                    Table.nativeSetString(nativePtr, aVar.f36411k, jCreateRow, addressLine, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36411k, jCreateRow, false);
                }
                String phoneNumber = photoHistoryBillingAddress.getPhoneNumber();
                if (phoneNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f36412l, jCreateRow, phoneNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36412l, jCreateRow, false);
                }
                String emailAddress = photoHistoryBillingAddress.getEmailAddress();
                if (emailAddress != null) {
                    Table.nativeSetString(nativePtr, aVar.f36413m, jCreateRow, emailAddress, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36413m, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy Yn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PhotoHistoryBillingAddress.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photohistorybillingaddressrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photohistorybillingaddressrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    public void A2(String str) {
        if (!this.f36404k.g()) {
            this.f36404k.e().i();
            if (str == null) {
                this.f36404k.f().n(this.f36403j.f36411k);
                return;
            } else {
                this.f36404k.f().a(this.f36403j.f36411k, str);
                return;
            }
        }
        if (this.f36404k.c()) {
            io.realm.internal.q qVarF = this.f36404k.f();
            if (str == null) {
                qVarF.b().N(this.f36403j.f36411k, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36403j.f36411k, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36404k;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    /* JADX INFO: renamed from: M2 */
    public String getPhoneNumber() {
        this.f36404k.e().i();
        return this.f36404k.f().O(this.f36403j.f36412l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    public void Q2(String str) {
        if (!this.f36404k.g()) {
            this.f36404k.e().i();
            if (str == null) {
                this.f36404k.f().n(this.f36403j.f36407g);
                return;
            } else {
                this.f36404k.f().a(this.f36403j.f36407g, str);
                return;
            }
        }
        if (this.f36404k.c()) {
            io.realm.internal.q qVarF = this.f36404k.f();
            if (str == null) {
                qVarF.b().N(this.f36403j.f36407g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36403j.f36407g, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    /* JADX INFO: renamed from: U2 */
    public String getAddressLine() {
        this.f36404k.e().i();
        return this.f36404k.f().O(this.f36403j.f36411k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.f36404k.e().i();
        return this.f36404k.f().O(this.f36403j.f36406f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    public void V1(String str) {
        if (!this.f36404k.g()) {
            this.f36404k.e().i();
            if (str == null) {
                this.f36404k.f().n(this.f36403j.f36409i);
                return;
            } else {
                this.f36404k.f().a(this.f36403j.f36409i, str);
                return;
            }
        }
        if (this.f36404k.c()) {
            io.realm.internal.q qVarF = this.f36404k.f();
            if (str == null) {
                qVarF.b().N(this.f36403j.f36409i, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36403j.f36409i, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    /* JADX INFO: renamed from: W1 */
    public String getState() {
        this.f36404k.e().i();
        return this.f36404k.f().O(this.f36403j.f36409i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    public void Y(String str) {
        if (!this.f36404k.g()) {
            this.f36404k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'firstName' to null.");
            }
            this.f36404k.f().a(this.f36403j.f36406f, str);
            return;
        }
        if (this.f36404k.c()) {
            io.realm.internal.q qVarF = this.f36404k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'firstName' to null.");
            }
            qVarF.b().O(this.f36403j.f36406f, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    /* JADX INFO: renamed from: Z4 */
    public String getEmailAddress() {
        this.f36404k.e().i();
        return this.f36404k.f().O(this.f36403j.f36413m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    /* JADX INFO: renamed from: c2 */
    public String getCity() {
        this.f36404k.e().i();
        return this.f36404k.f().O(this.f36403j.f36410j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    public void d2(String str) {
        if (!this.f36404k.g()) {
            this.f36404k.e().i();
            if (str == null) {
                this.f36404k.f().n(this.f36403j.f36408h);
                return;
            } else {
                this.f36404k.f().a(this.f36403j.f36408h, str);
                return;
            }
        }
        if (this.f36404k.c()) {
            io.realm.internal.q qVarF = this.f36404k.f();
            if (str == null) {
                qVarF.b().N(this.f36403j.f36408h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36403j.f36408h, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    /* JADX INFO: renamed from: i2 */
    public String getPostalCode() {
        this.f36404k.e().i();
        return this.f36404k.f().O(this.f36403j.f36408h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    public void j0(String str) {
        if (!this.f36404k.g()) {
            this.f36404k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'lastName' to null.");
            }
            this.f36404k.f().a(this.f36403j.f36405e, str);
            return;
        }
        if (this.f36404k.c()) {
            io.realm.internal.q qVarF = this.f36404k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'lastName' to null.");
            }
            qVarF.b().O(this.f36403j.f36405e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    public void j2(String str) {
        if (!this.f36404k.g()) {
            this.f36404k.e().i();
            if (str == null) {
                this.f36404k.f().n(this.f36403j.f36410j);
                return;
            } else {
                this.f36404k.f().a(this.f36403j.f36410j, str);
                return;
            }
        }
        if (this.f36404k.c()) {
            io.realm.internal.q qVarF = this.f36404k.f();
            if (str == null) {
                qVarF.b().N(this.f36403j.f36410j, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36403j.f36410j, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36404k != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36403j = (a) dVar.c();
        J<PhotoHistoryBillingAddress> j10 = new J<>(this);
        this.f36404k = j10;
        j10.m(dVar.e());
        this.f36404k.n(dVar.f());
        this.f36404k.j(dVar.b());
        this.f36404k.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    public void o2(String str) {
        if (!this.f36404k.g()) {
            this.f36404k.e().i();
            if (str == null) {
                this.f36404k.f().n(this.f36403j.f36412l);
                return;
            } else {
                this.f36404k.f().a(this.f36403j.f36412l, str);
                return;
            }
        }
        if (this.f36404k.c()) {
            io.realm.internal.q qVarF = this.f36404k.f();
            if (str == null) {
                qVarF.b().N(this.f36403j.f36412l, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36403j.f36412l, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.f36404k.e().i();
        return this.f36404k.f().O(this.f36403j.f36405e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    public void q5(String str) {
        if (!this.f36404k.g()) {
            this.f36404k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'emailAddress' to null.");
            }
            this.f36404k.f().a(this.f36403j.f36413m, str);
            return;
        }
        if (this.f36404k.c()) {
            io.realm.internal.q qVarF = this.f36404k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'emailAddress' to null.");
            }
            qVarF.b().O(this.f36403j.f36413m, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress, io.realm.InterfaceC3474d3
    /* JADX INFO: renamed from: v2 */
    public String getKana() {
        this.f36404k.e().i();
        return this.f36404k.f().O(this.f36403j.f36407g);
    }
}
