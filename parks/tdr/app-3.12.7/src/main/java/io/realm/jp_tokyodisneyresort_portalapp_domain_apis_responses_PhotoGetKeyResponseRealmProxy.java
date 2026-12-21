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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy extends PhotoGetKeyResponse implements io.realm.internal.o, P0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35129e = Ln();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f35130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private J<PhotoGetKeyResponse> f35131d;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35132e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35133f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoGetKeyResponse");
            this.f35132e = a("photokeyNumber", "photokeyNumber", osObjectSchemaInfoB);
            this.f35133f = a("photokeyQrImageUrl", "photokeyQrImageUrl", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35132e = aVar.f35132e;
            aVar2.f35133f = aVar.f35133f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy() {
        this.f35131d.k();
    }

    public static PhotoGetKeyResponse Hn(M m10, a aVar, PhotoGetKeyResponse photoGetKeyResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(photoGetKeyResponse);
        if (oVar != null) {
            return (PhotoGetKeyResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PhotoGetKeyResponse.class), set);
        osObjectBuilder.n1(aVar.f35132e, photoGetKeyResponse.getPhotokeyNumber());
        osObjectBuilder.n1(aVar.f35133f, photoGetKeyResponse.getPhotokeyQrImageUrl());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetkeyresponserealmproxyRn = Rn(m10, osObjectBuilder.o1());
        map.put(photoGetKeyResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetkeyresponserealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetkeyresponserealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoGetKeyResponse In(M m10, a aVar, PhotoGetKeyResponse photoGetKeyResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((photoGetKeyResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoGetKeyResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoGetKeyResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return photoGetKeyResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(photoGetKeyResponse);
        return z11 != null ? (PhotoGetKeyResponse) z11 : Hn(m10, aVar, photoGetKeyResponse, z10, map, set);
    }

    public static a Jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoGetKeyResponse Kn(PhotoGetKeyResponse photoGetKeyResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoGetKeyResponse photoGetKeyResponse2;
        if (i10 > i11 || photoGetKeyResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoGetKeyResponse);
        if (aVar == null) {
            photoGetKeyResponse2 = new PhotoGetKeyResponse();
            map.put(photoGetKeyResponse, new io.realm.internal.o.a<>(i10, photoGetKeyResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PhotoGetKeyResponse) aVar.f34853b;
            }
            PhotoGetKeyResponse photoGetKeyResponse3 = (PhotoGetKeyResponse) aVar.f34853b;
            aVar.f34852a = i10;
            photoGetKeyResponse2 = photoGetKeyResponse3;
        }
        photoGetKeyResponse2.yl(photoGetKeyResponse.getPhotokeyNumber());
        photoGetKeyResponse2.Nf(photoGetKeyResponse.getPhotokeyQrImageUrl());
        return photoGetKeyResponse2;
    }

    private static OsObjectSchemaInfo Ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoGetKeyResponse", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "photokeyNumber", realmFieldType, false, false, true);
        bVar.b("", "photokeyQrImageUrl", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Mn() {
        return f35129e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Nn(M m10, PhotoGetKeyResponse photoGetKeyResponse, Map<Z, Long> map) {
        if ((photoGetKeyResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoGetKeyResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoGetKeyResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoGetKeyResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoGetKeyResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoGetKeyResponse, Long.valueOf(jCreateRow));
        String photokeyNumber = photoGetKeyResponse.getPhotokeyNumber();
        if (photokeyNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f35132e, jCreateRow, photokeyNumber, false);
        }
        String photokeyQrImageUrl = photoGetKeyResponse.getPhotokeyQrImageUrl();
        if (photokeyQrImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f35133f, jCreateRow, photokeyQrImageUrl, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void On(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoGetKeyResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoGetKeyResponse.class);
        while (it.hasNext()) {
            PhotoGetKeyResponse photoGetKeyResponse = (PhotoGetKeyResponse) it.next();
            if (!map.containsKey(photoGetKeyResponse)) {
                if ((photoGetKeyResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoGetKeyResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoGetKeyResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoGetKeyResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoGetKeyResponse, Long.valueOf(jCreateRow));
                String photokeyNumber = photoGetKeyResponse.getPhotokeyNumber();
                if (photokeyNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f35132e, jCreateRow, photokeyNumber, false);
                }
                String photokeyQrImageUrl = photoGetKeyResponse.getPhotokeyQrImageUrl();
                if (photokeyQrImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f35133f, jCreateRow, photokeyQrImageUrl, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, PhotoGetKeyResponse photoGetKeyResponse, Map<Z, Long> map) {
        if ((photoGetKeyResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoGetKeyResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoGetKeyResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoGetKeyResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoGetKeyResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoGetKeyResponse, Long.valueOf(jCreateRow));
        String photokeyNumber = photoGetKeyResponse.getPhotokeyNumber();
        if (photokeyNumber != null) {
            Table.nativeSetString(nativePtr, aVar.f35132e, jCreateRow, photokeyNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35132e, jCreateRow, false);
        }
        String photokeyQrImageUrl = photoGetKeyResponse.getPhotokeyQrImageUrl();
        if (photokeyQrImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f35133f, jCreateRow, photokeyQrImageUrl, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35133f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoGetKeyResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoGetKeyResponse.class);
        while (it.hasNext()) {
            PhotoGetKeyResponse photoGetKeyResponse = (PhotoGetKeyResponse) it.next();
            if (!map.containsKey(photoGetKeyResponse)) {
                if ((photoGetKeyResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoGetKeyResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoGetKeyResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoGetKeyResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoGetKeyResponse, Long.valueOf(jCreateRow));
                String photokeyNumber = photoGetKeyResponse.getPhotokeyNumber();
                if (photokeyNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.f35132e, jCreateRow, photokeyNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35132e, jCreateRow, false);
                }
                String photokeyQrImageUrl = photoGetKeyResponse.getPhotokeyQrImageUrl();
                if (photokeyQrImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f35133f, jCreateRow, photokeyQrImageUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35133f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy Rn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PhotoGetKeyResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetkeyresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetkeyresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse, io.realm.P0
    /* JADX INFO: renamed from: Jg */
    public String getPhotokeyNumber() {
        this.f35131d.e().i();
        return this.f35131d.f().O(this.f35130c.f35132e);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35131d;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse, io.realm.P0
    /* JADX INFO: renamed from: Lj */
    public String getPhotokeyQrImageUrl() {
        this.f35131d.e().i();
        return this.f35131d.f().O(this.f35130c.f35133f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse, io.realm.P0
    public void Nf(String str) {
        if (!this.f35131d.g()) {
            this.f35131d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photokeyQrImageUrl' to null.");
            }
            this.f35131d.f().a(this.f35130c.f35133f, str);
            return;
        }
        if (this.f35131d.c()) {
            io.realm.internal.q qVarF = this.f35131d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photokeyQrImageUrl' to null.");
            }
            qVarF.b().O(this.f35130c.f35133f, qVarF.S(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35131d != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35130c = (a) dVar.c();
        J<PhotoGetKeyResponse> j10 = new J<>(this);
        this.f35131d = j10;
        j10.m(dVar.e());
        this.f35131d.n(dVar.f());
        this.f35131d.j(dVar.b());
        this.f35131d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse, io.realm.P0
    public void yl(String str) {
        if (!this.f35131d.g()) {
            this.f35131d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photokeyNumber' to null.");
            }
            this.f35131d.f().a(this.f35130c.f35132e, str);
            return;
        }
        if (this.f35131d.c()) {
            io.realm.internal.q qVarF = this.f35131d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photokeyNumber' to null.");
            }
            qVarF.b().O(this.f35130c.f35132e, qVarF.S(), str, true);
        }
    }
}
