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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy extends PhotoGetKeyResponse implements io.realm.internal.o, P0 {
    private static final OsObjectSchemaInfo e = fn();
    private a c;
    private J<PhotoGetKeyResponse> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoGetKeyResponse");
            this.e = a("photokeyNumber", "photokeyNumber", osObjectSchemaInfoB);
            this.f = a("photokeyQrImageUrl", "photokeyQrImageUrl", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy() {
        this.d.k();
    }

    public static PhotoGetKeyResponse bn(M m, a aVar, PhotoGetKeyResponse photoGetKeyResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoGetKeyResponse);
        if (oVar != null) {
            return (PhotoGetKeyResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoGetKeyResponse.class), set);
        osObjectBuilder.n1(aVar.e, photoGetKeyResponse.getPhotokeyNumber());
        osObjectBuilder.n1(aVar.f, photoGetKeyResponse.getPhotokeyQrImageUrl());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetkeyresponserealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(photoGetKeyResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetkeyresponserealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetkeyresponserealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoGetKeyResponse cn(M m, a aVar, PhotoGetKeyResponse photoGetKeyResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoGetKeyResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoGetKeyResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoGetKeyResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoGetKeyResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoGetKeyResponse);
        return z2 != null ? (PhotoGetKeyResponse) z2 : bn(m, aVar, photoGetKeyResponse, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoGetKeyResponse en(PhotoGetKeyResponse photoGetKeyResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoGetKeyResponse photoGetKeyResponse2;
        if (i > i2 || photoGetKeyResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoGetKeyResponse);
        if (aVar == null) {
            photoGetKeyResponse2 = new PhotoGetKeyResponse();
            map.put(photoGetKeyResponse, new io.realm.internal.o.a<>(i, photoGetKeyResponse2));
        } else {
            if (i >= aVar.a) {
                return (PhotoGetKeyResponse) aVar.b;
            }
            PhotoGetKeyResponse photoGetKeyResponse3 = (PhotoGetKeyResponse) aVar.b;
            aVar.a = i;
            photoGetKeyResponse2 = photoGetKeyResponse3;
        }
        photoGetKeyResponse2.Wk(photoGetKeyResponse.getPhotokeyNumber());
        photoGetKeyResponse2.wf(photoGetKeyResponse.getPhotokeyQrImageUrl());
        return photoGetKeyResponse2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoGetKeyResponse", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "photokeyNumber", realmFieldType, false, false, true);
        bVar.b("", "photokeyQrImageUrl", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, PhotoGetKeyResponse photoGetKeyResponse, Map<Z, Long> map) {
        if ((photoGetKeyResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoGetKeyResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoGetKeyResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoGetKeyResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoGetKeyResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoGetKeyResponse, Long.valueOf(jCreateRow));
        String photokeyNumber = photoGetKeyResponse.getPhotokeyNumber();
        if (photokeyNumber != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photokeyNumber, false);
        }
        String photokeyQrImageUrl = photoGetKeyResponse.getPhotokeyQrImageUrl();
        if (photokeyQrImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, photokeyQrImageUrl, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoGetKeyResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoGetKeyResponse.class);
        while (it.hasNext()) {
            PhotoGetKeyResponse photoGetKeyResponse = (PhotoGetKeyResponse) it.next();
            if (!map.containsKey(photoGetKeyResponse)) {
                if ((photoGetKeyResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoGetKeyResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoGetKeyResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoGetKeyResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoGetKeyResponse, Long.valueOf(jCreateRow));
                String photokeyNumber = photoGetKeyResponse.getPhotokeyNumber();
                if (photokeyNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photokeyNumber, false);
                }
                String photokeyQrImageUrl = photoGetKeyResponse.getPhotokeyQrImageUrl();
                if (photokeyQrImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, photokeyQrImageUrl, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PhotoGetKeyResponse photoGetKeyResponse, Map<Z, Long> map) {
        if ((photoGetKeyResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoGetKeyResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoGetKeyResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoGetKeyResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoGetKeyResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoGetKeyResponse, Long.valueOf(jCreateRow));
        String photokeyNumber = photoGetKeyResponse.getPhotokeyNumber();
        if (photokeyNumber != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photokeyNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String photokeyQrImageUrl = photoGetKeyResponse.getPhotokeyQrImageUrl();
        if (photokeyQrImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, photokeyQrImageUrl, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoGetKeyResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoGetKeyResponse.class);
        while (it.hasNext()) {
            PhotoGetKeyResponse photoGetKeyResponse = (PhotoGetKeyResponse) it.next();
            if (!map.containsKey(photoGetKeyResponse)) {
                if ((photoGetKeyResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoGetKeyResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoGetKeyResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoGetKeyResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoGetKeyResponse, Long.valueOf(jCreateRow));
                String photokeyNumber = photoGetKeyResponse.getPhotokeyNumber();
                if (photokeyNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photokeyNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String photokeyQrImageUrl = photoGetKeyResponse.getPhotokeyQrImageUrl();
                if (photokeyQrImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, photokeyQrImageUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoGetKeyResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetkeyresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoGetKeyResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photogetkeyresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<PhotoGetKeyResponse> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse, io.realm.P0
    public void Wk(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photokeyNumber' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photokeyNumber' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse, io.realm.P0
    /* JADX INFO: renamed from: lj */
    public String getPhotokeyQrImageUrl() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse, io.realm.P0
    /* JADX INFO: renamed from: rg */
    public String getPhotokeyNumber() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse, io.realm.P0
    public void wf(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photokeyQrImageUrl' to null.");
            }
            this.d.f().a(this.c.f, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photokeyQrImageUrl' to null.");
            }
            qVarF.b().O(this.c.f, qVarF.T(), str, true);
        }
    }
}
