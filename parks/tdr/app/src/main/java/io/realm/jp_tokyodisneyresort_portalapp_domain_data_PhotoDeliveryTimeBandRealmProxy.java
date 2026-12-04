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
import jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy extends PhotoDeliveryTimeBand implements io.realm.internal.o, X2 {
    private static final OsObjectSchemaInfo g = gn();
    private a e;
    private J<PhotoDeliveryTimeBand> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoDeliveryTimeBand");
            this.e = a("photoDeliveryTimeBandEnumValue", "photoDeliveryTimeBandEnumValue", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("sort", "sort", osObjectSchemaInfoB);
            this.h = a("defaultFlg", "defaultFlg", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy() {
        this.f.k();
    }

    public static PhotoDeliveryTimeBand cn(M m, a aVar, PhotoDeliveryTimeBand photoDeliveryTimeBand, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(photoDeliveryTimeBand);
        if (oVar != null) {
            return (PhotoDeliveryTimeBand) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoDeliveryTimeBand.class), set);
        osObjectBuilder.n1(aVar.e, photoDeliveryTimeBand.getPhotoDeliveryTimeBandEnumValue());
        osObjectBuilder.n1(aVar.f, photoDeliveryTimeBand.getName());
        osObjectBuilder.h1(aVar.g, Integer.valueOf(photoDeliveryTimeBand.getSort()));
        osObjectBuilder.b1(aVar.h, Boolean.valueOf(photoDeliveryTimeBand.getDefaultFlg()));
        jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photodeliverytimebandrealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(photoDeliveryTimeBand, jp_tokyodisneyresort_portalapp_domain_data_photodeliverytimebandrealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_photodeliverytimebandrealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoDeliveryTimeBand dn(M m, a aVar, PhotoDeliveryTimeBand photoDeliveryTimeBand, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoDeliveryTimeBand instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoDeliveryTimeBand)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoDeliveryTimeBand;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoDeliveryTimeBand;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoDeliveryTimeBand);
        return z2 != null ? (PhotoDeliveryTimeBand) z2 : cn(m, aVar, photoDeliveryTimeBand, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoDeliveryTimeBand fn(PhotoDeliveryTimeBand photoDeliveryTimeBand, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoDeliveryTimeBand photoDeliveryTimeBand2;
        if (i > i2 || photoDeliveryTimeBand == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoDeliveryTimeBand);
        if (aVar == null) {
            photoDeliveryTimeBand2 = new PhotoDeliveryTimeBand();
            map.put(photoDeliveryTimeBand, new io.realm.internal.o.a<>(i, photoDeliveryTimeBand2));
        } else {
            if (i >= aVar.a) {
                return (PhotoDeliveryTimeBand) aVar.b;
            }
            PhotoDeliveryTimeBand photoDeliveryTimeBand3 = (PhotoDeliveryTimeBand) aVar.b;
            aVar.a = i;
            photoDeliveryTimeBand2 = photoDeliveryTimeBand3;
        }
        photoDeliveryTimeBand2.Fe(photoDeliveryTimeBand.getPhotoDeliveryTimeBandEnumValue());
        photoDeliveryTimeBand2.b(photoDeliveryTimeBand.getName());
        photoDeliveryTimeBand2.P1(photoDeliveryTimeBand.getSort());
        photoDeliveryTimeBand2.N6(photoDeliveryTimeBand.getDefaultFlg());
        return photoDeliveryTimeBand2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoDeliveryTimeBand", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "photoDeliveryTimeBandEnumValue", realmFieldType, false, false, true);
        bVar.b("", "name", realmFieldType, false, false, true);
        bVar.b("", "sort", RealmFieldType.INTEGER, false, false, true);
        bVar.b("", "defaultFlg", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PhotoDeliveryTimeBand photoDeliveryTimeBand, Map<Z, Long> map) {
        if ((photoDeliveryTimeBand instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoDeliveryTimeBand)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoDeliveryTimeBand;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoDeliveryTimeBand.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoDeliveryTimeBand.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoDeliveryTimeBand, Long.valueOf(jCreateRow));
        String photoDeliveryTimeBandEnumValue = photoDeliveryTimeBand.getPhotoDeliveryTimeBandEnumValue();
        if (photoDeliveryTimeBandEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoDeliveryTimeBandEnumValue, false);
        }
        String name = photoDeliveryTimeBand.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, photoDeliveryTimeBand.getSort(), false);
        Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, photoDeliveryTimeBand.getDefaultFlg(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoDeliveryTimeBand.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoDeliveryTimeBand.class);
        while (it.hasNext()) {
            PhotoDeliveryTimeBand photoDeliveryTimeBand = (PhotoDeliveryTimeBand) it.next();
            if (!map.containsKey(photoDeliveryTimeBand)) {
                if ((photoDeliveryTimeBand instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoDeliveryTimeBand)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoDeliveryTimeBand;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoDeliveryTimeBand, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoDeliveryTimeBand, Long.valueOf(jCreateRow));
                String photoDeliveryTimeBandEnumValue = photoDeliveryTimeBand.getPhotoDeliveryTimeBandEnumValue();
                if (photoDeliveryTimeBandEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoDeliveryTimeBandEnumValue, false);
                }
                String name = photoDeliveryTimeBand.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, photoDeliveryTimeBand.getSort(), false);
                Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, photoDeliveryTimeBand.getDefaultFlg(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, PhotoDeliveryTimeBand photoDeliveryTimeBand, Map<Z, Long> map) {
        if ((photoDeliveryTimeBand instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoDeliveryTimeBand)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoDeliveryTimeBand;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoDeliveryTimeBand.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoDeliveryTimeBand.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoDeliveryTimeBand, Long.valueOf(jCreateRow));
        String photoDeliveryTimeBandEnumValue = photoDeliveryTimeBand.getPhotoDeliveryTimeBandEnumValue();
        if (photoDeliveryTimeBandEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoDeliveryTimeBandEnumValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String name = photoDeliveryTimeBand.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, photoDeliveryTimeBand.getSort(), false);
        Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, photoDeliveryTimeBand.getDefaultFlg(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoDeliveryTimeBand.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoDeliveryTimeBand.class);
        while (it.hasNext()) {
            PhotoDeliveryTimeBand photoDeliveryTimeBand = (PhotoDeliveryTimeBand) it.next();
            if (!map.containsKey(photoDeliveryTimeBand)) {
                if ((photoDeliveryTimeBand instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoDeliveryTimeBand)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoDeliveryTimeBand;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoDeliveryTimeBand, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoDeliveryTimeBand, Long.valueOf(jCreateRow));
                String photoDeliveryTimeBandEnumValue = photoDeliveryTimeBand.getPhotoDeliveryTimeBandEnumValue();
                if (photoDeliveryTimeBandEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoDeliveryTimeBandEnumValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String name = photoDeliveryTimeBand.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, photoDeliveryTimeBand.getSort(), false);
                Table.nativeSetBoolean(nativePtr, aVar.h, jCreateRow, photoDeliveryTimeBand.getDefaultFlg(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoDeliveryTimeBand.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photodeliverytimebandrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photodeliverytimebandrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.X2
    /* JADX INFO: renamed from: Cf */
    public boolean getDefaultFlg() {
        this.f.e().i();
        return this.f.f().D(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.X2
    public void Fe(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photoDeliveryTimeBandEnumValue' to null.");
            }
            this.f.f().a(this.e.e, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photoDeliveryTimeBandEnumValue' to null.");
            }
            qVarF.b().O(this.e.e, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<PhotoDeliveryTimeBand> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.X2
    public void N6(boolean z) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().x(this.e.h, z);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().I(this.e.h, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.X2
    public void P1(int i) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().j(this.e.g, i);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().M(this.e.g, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.X2
    /* JADX INFO: renamed from: a2 */
    public int getSort() {
        this.f.e().i();
        return (int) this.f.f().E(this.e.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.X2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.X2
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.X2
    /* JADX INFO: renamed from: mf */
    public String getPhotoDeliveryTimeBandEnumValue() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
