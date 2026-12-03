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
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy extends PhotoPaymentConvenienceStore implements io.realm.internal.o, InterfaceC1505e3 {
    private static final OsObjectSchemaInfo g = gn();
    private a e;
    private J<PhotoPaymentConvenienceStore> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoPaymentConvenienceStore");
            this.e = a("photoConvenienceStoreEnumValue", "photoConvenienceStoreEnumValue", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("photoConvenienceStoreCategoryEnumValue", "photoConvenienceStoreCategoryEnumValue", osObjectSchemaInfoB);
            this.h = a("sort", "sort", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy() {
        this.f.k();
    }

    public static PhotoPaymentConvenienceStore cn(M m, a aVar, PhotoPaymentConvenienceStore photoPaymentConvenienceStore, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoPaymentConvenienceStore);
        if (oVar != null) {
            return (PhotoPaymentConvenienceStore) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoPaymentConvenienceStore.class), set);
        osObjectBuilder.n1(aVar.e, photoPaymentConvenienceStore.getPhotoConvenienceStoreEnumValue());
        osObjectBuilder.n1(aVar.f, photoPaymentConvenienceStore.getName());
        osObjectBuilder.n1(aVar.g, photoPaymentConvenienceStore.getPhotoConvenienceStoreCategoryEnumValue());
        osObjectBuilder.h1(aVar.h, Integer.valueOf(photoPaymentConvenienceStore.getSort()));
        jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photopaymentconveniencestorerealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(photoPaymentConvenienceStore, jp_tokyodisneyresort_portalapp_domain_data_photopaymentconveniencestorerealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_photopaymentconveniencestorerealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoPaymentConvenienceStore dn(M m, a aVar, PhotoPaymentConvenienceStore photoPaymentConvenienceStore, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoPaymentConvenienceStore instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPaymentConvenienceStore)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoPaymentConvenienceStore;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoPaymentConvenienceStore;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoPaymentConvenienceStore);
        return z2 != null ? (PhotoPaymentConvenienceStore) z2 : cn(m, aVar, photoPaymentConvenienceStore, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoPaymentConvenienceStore fn(PhotoPaymentConvenienceStore photoPaymentConvenienceStore, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoPaymentConvenienceStore photoPaymentConvenienceStore2;
        if (i > i2 || photoPaymentConvenienceStore == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoPaymentConvenienceStore);
        if (aVar == null) {
            photoPaymentConvenienceStore2 = new PhotoPaymentConvenienceStore();
            map.put(photoPaymentConvenienceStore, new io.realm.internal.o.a<>(i, photoPaymentConvenienceStore2));
        } else {
            if (i >= aVar.a) {
                return (PhotoPaymentConvenienceStore) aVar.b;
            }
            PhotoPaymentConvenienceStore photoPaymentConvenienceStore3 = (PhotoPaymentConvenienceStore) aVar.b;
            aVar.a = i;
            photoPaymentConvenienceStore2 = photoPaymentConvenienceStore3;
        }
        photoPaymentConvenienceStore2.Tj(photoPaymentConvenienceStore.getPhotoConvenienceStoreEnumValue());
        photoPaymentConvenienceStore2.b(photoPaymentConvenienceStore.getName());
        photoPaymentConvenienceStore2.J9(photoPaymentConvenienceStore.getPhotoConvenienceStoreCategoryEnumValue());
        photoPaymentConvenienceStore2.P1(photoPaymentConvenienceStore.getSort());
        return photoPaymentConvenienceStore2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoPaymentConvenienceStore", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "photoConvenienceStoreEnumValue", realmFieldType, false, false, true);
        bVar.b("", "name", realmFieldType, false, false, true);
        bVar.b("", "photoConvenienceStoreCategoryEnumValue", realmFieldType, false, false, false);
        bVar.b("", "sort", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PhotoPaymentConvenienceStore photoPaymentConvenienceStore, Map<Z, Long> map) {
        if ((photoPaymentConvenienceStore instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPaymentConvenienceStore)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoPaymentConvenienceStore;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoPaymentConvenienceStore.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoPaymentConvenienceStore.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoPaymentConvenienceStore, Long.valueOf(jCreateRow));
        String photoConvenienceStoreEnumValue = photoPaymentConvenienceStore.getPhotoConvenienceStoreEnumValue();
        if (photoConvenienceStoreEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoConvenienceStoreEnumValue, false);
        }
        String name = photoPaymentConvenienceStore.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        }
        String photoConvenienceStoreCategoryEnumValue = photoPaymentConvenienceStore.getPhotoConvenienceStoreCategoryEnumValue();
        if (photoConvenienceStoreCategoryEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, photoConvenienceStoreCategoryEnumValue, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, photoPaymentConvenienceStore.getSort(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoPaymentConvenienceStore.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoPaymentConvenienceStore.class);
        while (it.hasNext()) {
            PhotoPaymentConvenienceStore photoPaymentConvenienceStore = (PhotoPaymentConvenienceStore) it.next();
            if (!map.containsKey(photoPaymentConvenienceStore)) {
                if ((photoPaymentConvenienceStore instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPaymentConvenienceStore)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoPaymentConvenienceStore;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoPaymentConvenienceStore, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoPaymentConvenienceStore, Long.valueOf(jCreateRow));
                String photoConvenienceStoreEnumValue = photoPaymentConvenienceStore.getPhotoConvenienceStoreEnumValue();
                if (photoConvenienceStoreEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoConvenienceStoreEnumValue, false);
                }
                String name = photoPaymentConvenienceStore.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                }
                String photoConvenienceStoreCategoryEnumValue = photoPaymentConvenienceStore.getPhotoConvenienceStoreCategoryEnumValue();
                if (photoConvenienceStoreCategoryEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, photoConvenienceStoreCategoryEnumValue, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, photoPaymentConvenienceStore.getSort(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, PhotoPaymentConvenienceStore photoPaymentConvenienceStore, Map<Z, Long> map) {
        if ((photoPaymentConvenienceStore instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPaymentConvenienceStore)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoPaymentConvenienceStore;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoPaymentConvenienceStore.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoPaymentConvenienceStore.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoPaymentConvenienceStore, Long.valueOf(jCreateRow));
        String photoConvenienceStoreEnumValue = photoPaymentConvenienceStore.getPhotoConvenienceStoreEnumValue();
        if (photoConvenienceStoreEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoConvenienceStoreEnumValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String name = photoPaymentConvenienceStore.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String photoConvenienceStoreCategoryEnumValue = photoPaymentConvenienceStore.getPhotoConvenienceStoreCategoryEnumValue();
        if (photoConvenienceStoreCategoryEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, photoConvenienceStoreCategoryEnumValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, photoPaymentConvenienceStore.getSort(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoPaymentConvenienceStore.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoPaymentConvenienceStore.class);
        while (it.hasNext()) {
            PhotoPaymentConvenienceStore photoPaymentConvenienceStore = (PhotoPaymentConvenienceStore) it.next();
            if (!map.containsKey(photoPaymentConvenienceStore)) {
                if ((photoPaymentConvenienceStore instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoPaymentConvenienceStore)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoPaymentConvenienceStore;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoPaymentConvenienceStore, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoPaymentConvenienceStore, Long.valueOf(jCreateRow));
                String photoConvenienceStoreEnumValue = photoPaymentConvenienceStore.getPhotoConvenienceStoreEnumValue();
                if (photoConvenienceStoreEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoConvenienceStoreEnumValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String name = photoPaymentConvenienceStore.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String photoConvenienceStoreCategoryEnumValue = photoPaymentConvenienceStore.getPhotoConvenienceStoreCategoryEnumValue();
                if (photoConvenienceStoreCategoryEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, photoConvenienceStoreCategoryEnumValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, photoPaymentConvenienceStore.getSort(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoPaymentConvenienceStore.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photopaymentconveniencestorerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoPaymentConvenienceStoreRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photopaymentconveniencestorerealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore, io.realm.InterfaceC1505e3
    /* JADX INFO: renamed from: Gk */
    public String getPhotoConvenienceStoreEnumValue() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore, io.realm.InterfaceC1505e3
    public void J9(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.g);
                return;
            } else {
                this.f.f().a(this.e.g, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<PhotoPaymentConvenienceStore> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore, io.realm.InterfaceC1505e3
    public void P1(int i) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().j(this.e.h, i);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().M(this.e.h, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore, io.realm.InterfaceC1505e3
    public void Tj(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photoConvenienceStoreEnumValue' to null.");
            }
            this.f.f().a(this.e.e, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photoConvenienceStoreEnumValue' to null.");
            }
            qVarF.b().O(this.e.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore, io.realm.InterfaceC1505e3
    /* JADX INFO: renamed from: W8 */
    public String getPhotoConvenienceStoreCategoryEnumValue() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore, io.realm.InterfaceC1505e3
    /* JADX INFO: renamed from: a2 */
    public int getSort() {
        this.f.e().i();
        return (int) this.f.f().E(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore, io.realm.InterfaceC1505e3
    public void b(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.f.f().a(this.e.f, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.e.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore, io.realm.InterfaceC1505e3
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
