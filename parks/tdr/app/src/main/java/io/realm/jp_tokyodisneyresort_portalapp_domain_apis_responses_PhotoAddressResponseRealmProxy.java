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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy extends PhotoAddressResponse implements io.realm.internal.o, M0 {
    private static final OsObjectSchemaInfo h = in();
    private a f;
    private J<PhotoAddressResponse> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoAddressResponse");
            this.e = a("postalCode", "postalCode", osObjectSchemaInfoB);
            this.f = a("state", "state", osObjectSchemaInfoB);
            this.g = a("city", "city", osObjectSchemaInfoB);
            this.h = a("addressLine1", "addressLine1", osObjectSchemaInfoB);
            this.i = a("addressLine2", "addressLine2", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy() {
        this.g.k();
    }

    public static PhotoAddressResponse en(M m, a aVar, PhotoAddressResponse photoAddressResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoAddressResponse);
        if (oVar != null) {
            return (PhotoAddressResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoAddressResponse.class), set);
        osObjectBuilder.n1(aVar.e, photoAddressResponse.getPostalCode());
        osObjectBuilder.n1(aVar.f, photoAddressResponse.getState());
        osObjectBuilder.n1(aVar.g, photoAddressResponse.getCity());
        osObjectBuilder.n1(aVar.h, photoAddressResponse.getAddressLine1());
        osObjectBuilder.n1(aVar.i, photoAddressResponse.getAddressLine2());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoaddressresponserealmproxyOn = on(m, osObjectBuilder.o1());
        map.put(photoAddressResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photoaddressresponserealmproxyOn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoaddressresponserealmproxyOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoAddressResponse fn(M m, a aVar, PhotoAddressResponse photoAddressResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoAddressResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoAddressResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoAddressResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoAddressResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoAddressResponse);
        return z2 != null ? (PhotoAddressResponse) z2 : en(m, aVar, photoAddressResponse, z, map, set);
    }

    public static a gn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoAddressResponse hn(PhotoAddressResponse photoAddressResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoAddressResponse photoAddressResponse2;
        if (i > i2 || photoAddressResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoAddressResponse);
        if (aVar == null) {
            photoAddressResponse2 = new PhotoAddressResponse();
            map.put(photoAddressResponse, new io.realm.internal.o.a<>(i, photoAddressResponse2));
        } else {
            if (i >= aVar.a) {
                return (PhotoAddressResponse) aVar.b;
            }
            PhotoAddressResponse photoAddressResponse3 = (PhotoAddressResponse) aVar.b;
            aVar.a = i;
            photoAddressResponse2 = photoAddressResponse3;
        }
        photoAddressResponse2.c2(photoAddressResponse.getPostalCode());
        photoAddressResponse2.T1(photoAddressResponse.getState());
        photoAddressResponse2.i2(photoAddressResponse.getCity());
        photoAddressResponse2.Pk(photoAddressResponse.getAddressLine1());
        photoAddressResponse2.Qj(photoAddressResponse.getAddressLine2());
        return photoAddressResponse2;
    }

    private static OsObjectSchemaInfo in() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoAddressResponse", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "postalCode", realmFieldType, false, false, false);
        bVar.b("", "state", realmFieldType, false, false, false);
        bVar.b("", "city", realmFieldType, false, false, false);
        bVar.b("", "addressLine1", realmFieldType, false, false, false);
        bVar.b("", "addressLine2", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo jn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, PhotoAddressResponse photoAddressResponse, Map<Z, Long> map) {
        if ((photoAddressResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoAddressResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoAddressResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoAddressResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoAddressResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoAddressResponse, Long.valueOf(jCreateRow));
        String postalCode = photoAddressResponse.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, postalCode, false);
        }
        String state = photoAddressResponse.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, state, false);
        }
        String city = photoAddressResponse.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, city, false);
        }
        String addressLine1 = photoAddressResponse.getAddressLine1();
        if (addressLine1 != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, addressLine1, false);
        }
        String addressLine2 = photoAddressResponse.getAddressLine2();
        if (addressLine2 != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, addressLine2, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoAddressResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoAddressResponse.class);
        while (it.hasNext()) {
            PhotoAddressResponse photoAddressResponse = (PhotoAddressResponse) it.next();
            if (!map.containsKey(photoAddressResponse)) {
                if ((photoAddressResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoAddressResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoAddressResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoAddressResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoAddressResponse, Long.valueOf(jCreateRow));
                String postalCode = photoAddressResponse.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, postalCode, false);
                }
                String state = photoAddressResponse.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, state, false);
                }
                String city = photoAddressResponse.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, city, false);
                }
                String addressLine1 = photoAddressResponse.getAddressLine1();
                if (addressLine1 != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, addressLine1, false);
                }
                String addressLine2 = photoAddressResponse.getAddressLine2();
                if (addressLine2 != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, addressLine2, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, PhotoAddressResponse photoAddressResponse, Map<Z, Long> map) {
        if ((photoAddressResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoAddressResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoAddressResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoAddressResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoAddressResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoAddressResponse, Long.valueOf(jCreateRow));
        String postalCode = photoAddressResponse.getPostalCode();
        if (postalCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, postalCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String state = photoAddressResponse.getState();
        if (state != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, state, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String city = photoAddressResponse.getCity();
        if (city != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, city, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String addressLine1 = photoAddressResponse.getAddressLine1();
        if (addressLine1 != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, addressLine1, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String addressLine2 = photoAddressResponse.getAddressLine2();
        if (addressLine2 != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, addressLine2, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoAddressResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoAddressResponse.class);
        while (it.hasNext()) {
            PhotoAddressResponse photoAddressResponse = (PhotoAddressResponse) it.next();
            if (!map.containsKey(photoAddressResponse)) {
                if ((photoAddressResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoAddressResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoAddressResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoAddressResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoAddressResponse, Long.valueOf(jCreateRow));
                String postalCode = photoAddressResponse.getPostalCode();
                if (postalCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, postalCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String state = photoAddressResponse.getState();
                if (state != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, state, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String city = photoAddressResponse.getCity();
                if (city != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, city, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String addressLine1 = photoAddressResponse.getAddressLine1();
                if (addressLine1 != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, addressLine1, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String addressLine2 = photoAddressResponse.getAddressLine2();
                if (addressLine2 != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, addressLine2, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy on(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoAddressResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photoaddressresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoAddressResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photoaddressresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<PhotoAddressResponse> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    public void Pk(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.h);
                return;
            } else {
                this.g.f().a(this.f.h, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    public void Qj(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.i);
                return;
            } else {
                this.g.f().a(this.f.i, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    public void T1(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.f);
                return;
            } else {
                this.g.f().a(this.f.f, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    /* JADX INFO: renamed from: U1 */
    public String getState() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    /* JADX INFO: renamed from: b2 */
    public String getCity() {
        this.g.e().i();
        return this.g.f().O(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    public void c2(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.e);
                return;
            } else {
                this.g.f().a(this.f.e, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    /* JADX INFO: renamed from: h2 */
    public String getPostalCode() {
        this.g.e().i();
        return this.g.f().O(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    public void i2(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.g);
                return;
            } else {
                this.g.f().a(this.f.g, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    /* JADX INFO: renamed from: ih */
    public String getAddressLine2() {
        this.g.e().i();
        return this.g.f().O(this.f.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse, io.realm.M0
    /* JADX INFO: renamed from: ti */
    public String getAddressLine1() {
        this.g.e().i();
        return this.g.f().O(this.f.h);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }
}
