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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy extends PhotoNewImageResponse implements io.realm.internal.o, S0 {
    private static final OsObjectSchemaInfo d = fn();
    private a b;
    private J<PhotoNewImageResponse> c;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("exists", "exists", osSchemaInfo.b("PhotoNewImageResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy() {
        this.c.k();
    }

    public static PhotoNewImageResponse bn(M m, a aVar, PhotoNewImageResponse photoNewImageResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoNewImageResponse);
        if (oVar != null) {
            return (PhotoNewImageResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoNewImageResponse.class), set);
        osObjectBuilder.b1(aVar.e, photoNewImageResponse.getExists());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photonewimageresponserealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(photoNewImageResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_photonewimageresponserealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photonewimageresponserealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoNewImageResponse cn(M m, a aVar, PhotoNewImageResponse photoNewImageResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoNewImageResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoNewImageResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoNewImageResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoNewImageResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoNewImageResponse);
        return z2 != null ? (PhotoNewImageResponse) z2 : bn(m, aVar, photoNewImageResponse, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoNewImageResponse en(PhotoNewImageResponse photoNewImageResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoNewImageResponse photoNewImageResponse2;
        if (i > i2 || photoNewImageResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoNewImageResponse);
        if (aVar == null) {
            photoNewImageResponse2 = new PhotoNewImageResponse();
            map.put(photoNewImageResponse, new io.realm.internal.o.a<>(i, photoNewImageResponse2));
        } else {
            if (i >= aVar.a) {
                return (PhotoNewImageResponse) aVar.b;
            }
            PhotoNewImageResponse photoNewImageResponse3 = (PhotoNewImageResponse) aVar.b;
            aVar.a = i;
            photoNewImageResponse2 = photoNewImageResponse3;
        }
        photoNewImageResponse2.xj(photoNewImageResponse.getExists());
        return photoNewImageResponse2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoNewImageResponse", false, 1, 0);
        bVar.b("", "exists", RealmFieldType.BOOLEAN, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, PhotoNewImageResponse photoNewImageResponse, Map<Z, Long> map) {
        if ((photoNewImageResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoNewImageResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoNewImageResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoNewImageResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoNewImageResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoNewImageResponse, Long.valueOf(jCreateRow));
        Boolean exists = photoNewImageResponse.getExists();
        if (exists != null) {
            Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, exists.booleanValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoNewImageResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoNewImageResponse.class);
        while (it.hasNext()) {
            PhotoNewImageResponse photoNewImageResponse = (PhotoNewImageResponse) it.next();
            if (!map.containsKey(photoNewImageResponse)) {
                if ((photoNewImageResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoNewImageResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoNewImageResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoNewImageResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoNewImageResponse, Long.valueOf(jCreateRow));
                Boolean exists = photoNewImageResponse.getExists();
                if (exists != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, exists.booleanValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PhotoNewImageResponse photoNewImageResponse, Map<Z, Long> map) {
        if ((photoNewImageResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoNewImageResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoNewImageResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoNewImageResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoNewImageResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoNewImageResponse, Long.valueOf(jCreateRow));
        Boolean exists = photoNewImageResponse.getExists();
        if (exists != null) {
            Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, exists.booleanValue(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoNewImageResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoNewImageResponse.class);
        while (it.hasNext()) {
            PhotoNewImageResponse photoNewImageResponse = (PhotoNewImageResponse) it.next();
            if (!map.containsKey(photoNewImageResponse)) {
                if ((photoNewImageResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoNewImageResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoNewImageResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoNewImageResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoNewImageResponse, Long.valueOf(jCreateRow));
                Boolean exists = photoNewImageResponse.getExists();
                if (exists != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, exists.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoNewImageResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_photonewimageresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PhotoNewImageResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_photonewimageresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<PhotoNewImageResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse, io.realm.S0
    public void xj(Boolean bool) {
        if (!this.c.g()) {
            this.c.e().i();
            if (bool == null) {
                this.c.f().n(this.b.e);
                return;
            } else {
                this.c.f().x(this.b.e, bool.booleanValue());
                return;
            }
        }
        if (this.c.c()) {
            io.realm.internal.q qVarF = this.c.f();
            if (bool == null) {
                qVarF.b().N(this.b.e, qVarF.T(), true);
            } else {
                qVarF.b().I(this.b.e, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse, io.realm.S0
    /* JADX INFO: renamed from: y8 */
    public Boolean getExists() {
        this.c.e().i();
        if (this.c.f().k(this.b.e)) {
            return null;
        }
        return Boolean.valueOf(this.c.f().D(this.b.e));
    }
}
