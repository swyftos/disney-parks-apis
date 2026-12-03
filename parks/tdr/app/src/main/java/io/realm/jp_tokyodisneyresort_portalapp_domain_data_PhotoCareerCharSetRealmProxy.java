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
import jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy extends PhotoCareerCharSet implements io.realm.internal.o, W2 {
    private static final OsObjectSchemaInfo e = gn();
    private a c;
    private J<PhotoCareerCharSet> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoCareerCharSet");
            this.e = a("photoCareerEnumValue", "photoCareerEnumValue", osObjectSchemaInfoB);
            this.f = a("charset", "charset", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy() {
        this.d.k();
    }

    public static PhotoCareerCharSet cn(M m, a aVar, PhotoCareerCharSet photoCareerCharSet, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoCareerCharSet);
        if (oVar != null) {
            return (PhotoCareerCharSet) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoCareerCharSet.class), set);
        osObjectBuilder.n1(aVar.e, photoCareerCharSet.getPhotoCareerEnumValue());
        osObjectBuilder.n1(aVar.f, photoCareerCharSet.getCharset());
        jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photocareercharsetrealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(photoCareerCharSet, jp_tokyodisneyresort_portalapp_domain_data_photocareercharsetrealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_photocareercharsetrealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoCareerCharSet dn(M m, a aVar, PhotoCareerCharSet photoCareerCharSet, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoCareerCharSet instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoCareerCharSet)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoCareerCharSet;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoCareerCharSet;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoCareerCharSet);
        return z2 != null ? (PhotoCareerCharSet) z2 : cn(m, aVar, photoCareerCharSet, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoCareerCharSet fn(PhotoCareerCharSet photoCareerCharSet, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoCareerCharSet photoCareerCharSet2;
        if (i > i2 || photoCareerCharSet == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoCareerCharSet);
        if (aVar == null) {
            photoCareerCharSet2 = new PhotoCareerCharSet();
            map.put(photoCareerCharSet, new io.realm.internal.o.a<>(i, photoCareerCharSet2));
        } else {
            if (i >= aVar.a) {
                return (PhotoCareerCharSet) aVar.b;
            }
            PhotoCareerCharSet photoCareerCharSet3 = (PhotoCareerCharSet) aVar.b;
            aVar.a = i;
            photoCareerCharSet2 = photoCareerCharSet3;
        }
        photoCareerCharSet2.X9(photoCareerCharSet.getPhotoCareerEnumValue());
        photoCareerCharSet2.rf(photoCareerCharSet.getCharset());
        return photoCareerCharSet2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoCareerCharSet", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "photoCareerEnumValue", realmFieldType, false, false, true);
        bVar.b("", "charset", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PhotoCareerCharSet photoCareerCharSet, Map<Z, Long> map) {
        if ((photoCareerCharSet instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoCareerCharSet)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoCareerCharSet;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoCareerCharSet.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoCareerCharSet.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoCareerCharSet, Long.valueOf(jCreateRow));
        String photoCareerEnumValue = photoCareerCharSet.getPhotoCareerEnumValue();
        if (photoCareerEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoCareerEnumValue, false);
        }
        String charset = photoCareerCharSet.getCharset();
        if (charset != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, charset, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoCareerCharSet.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoCareerCharSet.class);
        while (it.hasNext()) {
            PhotoCareerCharSet photoCareerCharSet = (PhotoCareerCharSet) it.next();
            if (!map.containsKey(photoCareerCharSet)) {
                if ((photoCareerCharSet instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoCareerCharSet)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoCareerCharSet;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoCareerCharSet, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoCareerCharSet, Long.valueOf(jCreateRow));
                String photoCareerEnumValue = photoCareerCharSet.getPhotoCareerEnumValue();
                if (photoCareerEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoCareerEnumValue, false);
                }
                String charset = photoCareerCharSet.getCharset();
                if (charset != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, charset, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, PhotoCareerCharSet photoCareerCharSet, Map<Z, Long> map) {
        if ((photoCareerCharSet instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoCareerCharSet)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoCareerCharSet;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoCareerCharSet.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoCareerCharSet.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoCareerCharSet, Long.valueOf(jCreateRow));
        String photoCareerEnumValue = photoCareerCharSet.getPhotoCareerEnumValue();
        if (photoCareerEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoCareerEnumValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String charset = photoCareerCharSet.getCharset();
        if (charset != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, charset, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoCareerCharSet.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoCareerCharSet.class);
        while (it.hasNext()) {
            PhotoCareerCharSet photoCareerCharSet = (PhotoCareerCharSet) it.next();
            if (!map.containsKey(photoCareerCharSet)) {
                if ((photoCareerCharSet instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoCareerCharSet)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoCareerCharSet;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoCareerCharSet, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoCareerCharSet, Long.valueOf(jCreateRow));
                String photoCareerEnumValue = photoCareerCharSet.getPhotoCareerEnumValue();
                if (photoCareerEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoCareerEnumValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String charset = photoCareerCharSet.getCharset();
                if (charset != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, charset, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoCareerCharSet.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photocareercharsetrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoCareerCharSetRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photocareercharsetrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<PhotoCareerCharSet> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet, io.realm.W2
    /* JADX INFO: renamed from: W7 */
    public String getPhotoCareerEnumValue() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet, io.realm.W2
    public void X9(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photoCareerEnumValue' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photoCareerEnumValue' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet, io.realm.W2
    /* JADX INFO: renamed from: qj */
    public String getCharset() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet, io.realm.W2
    public void rf(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'charset' to null.");
            }
            this.d.f().a(this.c.f, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'charset' to null.");
            }
            qVarF.b().O(this.c.f, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
