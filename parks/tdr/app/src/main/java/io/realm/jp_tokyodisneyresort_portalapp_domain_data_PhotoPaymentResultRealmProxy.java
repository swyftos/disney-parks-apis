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
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy extends PhotoPaymentResult implements io.realm.internal.o, InterfaceC1511f3 {
    private static final OsObjectSchemaInfo f = gn();
    private a d;
    private J<PhotoPaymentResult> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoPaymentResult");
            this.e = a("status", "status", osObjectSchemaInfoB);
            this.f = a("resultCode", "resultCode", osObjectSchemaInfoB);
            this.g = a("errorMessage", "errorMessage", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy() {
        this.e.k();
    }

    public static PhotoPaymentResult cn(M m, a aVar, PhotoPaymentResult photoPaymentResult, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoPaymentResult);
        if (oVar != null) {
            return (PhotoPaymentResult) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoPaymentResult.class), set);
        osObjectBuilder.n1(aVar.e, photoPaymentResult.getStatus());
        osObjectBuilder.n1(aVar.f, photoPaymentResult.getResultCode());
        osObjectBuilder.n1(aVar.g, photoPaymentResult.getErrorMessage());
        jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photopaymentresultrealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(photoPaymentResult, jp_tokyodisneyresort_portalapp_domain_data_photopaymentresultrealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_photopaymentresultrealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoPaymentResult dn(M m, a aVar, PhotoPaymentResult photoPaymentResult, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoPaymentResult instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPaymentResult)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoPaymentResult;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoPaymentResult;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoPaymentResult);
        return z2 != null ? (PhotoPaymentResult) z2 : cn(m, aVar, photoPaymentResult, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoPaymentResult fn(PhotoPaymentResult photoPaymentResult, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoPaymentResult photoPaymentResult2;
        if (i > i2 || photoPaymentResult == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoPaymentResult);
        if (aVar == null) {
            photoPaymentResult2 = new PhotoPaymentResult();
            map.put(photoPaymentResult, new io.realm.internal.o.a<>(i, photoPaymentResult2));
        } else {
            if (i >= aVar.a) {
                return (PhotoPaymentResult) aVar.b;
            }
            PhotoPaymentResult photoPaymentResult3 = (PhotoPaymentResult) aVar.b;
            aVar.a = i;
            photoPaymentResult2 = photoPaymentResult3;
        }
        photoPaymentResult2.lb(photoPaymentResult.getStatus());
        photoPaymentResult2.hd(photoPaymentResult.getResultCode());
        photoPaymentResult2.Cb(photoPaymentResult.getErrorMessage());
        return photoPaymentResult2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoPaymentResult", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "status", realmFieldType, false, false, false);
        bVar.b("", "resultCode", realmFieldType, false, false, false);
        bVar.b("", "errorMessage", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PhotoPaymentResult photoPaymentResult, Map<Z, Long> map) {
        if ((photoPaymentResult instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPaymentResult)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoPaymentResult;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoPaymentResult.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoPaymentResult.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoPaymentResult, Long.valueOf(jCreateRow));
        String status = photoPaymentResult.getStatus();
        if (status != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, status, false);
        }
        String resultCode = photoPaymentResult.getResultCode();
        if (resultCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, resultCode, false);
        }
        String errorMessage = photoPaymentResult.getErrorMessage();
        if (errorMessage != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, errorMessage, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoPaymentResult.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoPaymentResult.class);
        while (it.hasNext()) {
            PhotoPaymentResult photoPaymentResult = (PhotoPaymentResult) it.next();
            if (!map.containsKey(photoPaymentResult)) {
                if ((photoPaymentResult instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPaymentResult)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoPaymentResult;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoPaymentResult, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoPaymentResult, Long.valueOf(jCreateRow));
                String status = photoPaymentResult.getStatus();
                if (status != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, status, false);
                }
                String resultCode = photoPaymentResult.getResultCode();
                if (resultCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, resultCode, false);
                }
                String errorMessage = photoPaymentResult.getErrorMessage();
                if (errorMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, errorMessage, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, PhotoPaymentResult photoPaymentResult, Map<Z, Long> map) {
        if ((photoPaymentResult instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPaymentResult)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoPaymentResult;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoPaymentResult.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoPaymentResult.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoPaymentResult, Long.valueOf(jCreateRow));
        String status = photoPaymentResult.getStatus();
        if (status != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, status, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String resultCode = photoPaymentResult.getResultCode();
        if (resultCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, resultCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String errorMessage = photoPaymentResult.getErrorMessage();
        if (errorMessage != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, errorMessage, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoPaymentResult.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoPaymentResult.class);
        while (it.hasNext()) {
            PhotoPaymentResult photoPaymentResult = (PhotoPaymentResult) it.next();
            if (!map.containsKey(photoPaymentResult)) {
                if ((photoPaymentResult instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPaymentResult)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoPaymentResult;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoPaymentResult, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoPaymentResult, Long.valueOf(jCreateRow));
                String status = photoPaymentResult.getStatus();
                if (status != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, status, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String resultCode = photoPaymentResult.getResultCode();
                if (resultCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, resultCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String errorMessage = photoPaymentResult.getErrorMessage();
                if (errorMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, errorMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoPaymentResult.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photopaymentresultrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentResultRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photopaymentresultrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult, io.realm.InterfaceC1511f3
    public void Cb(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.g);
                return;
            } else {
                this.e.f().a(this.d.g, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<PhotoPaymentResult> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult, io.realm.InterfaceC1511f3
    /* JADX INFO: renamed from: Le */
    public String getErrorMessage() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult, io.realm.InterfaceC1511f3
    /* JADX INFO: renamed from: Q7 */
    public String getStatus() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult, io.realm.InterfaceC1511f3
    /* JADX INFO: renamed from: dm */
    public String getResultCode() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult, io.realm.InterfaceC1511f3
    public void hd(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.f);
                return;
            } else {
                this.e.f().a(this.d.f, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult, io.realm.InterfaceC1511f3
    public void lb(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.e);
                return;
            } else {
                this.e.f().a(this.d.e, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
