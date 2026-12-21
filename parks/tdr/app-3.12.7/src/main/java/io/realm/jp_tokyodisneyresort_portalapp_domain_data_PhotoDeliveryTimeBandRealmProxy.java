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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy extends PhotoDeliveryTimeBand implements io.realm.internal.o, InterfaceC3462b3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36387g = Mn();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f36388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private J<PhotoDeliveryTimeBand> f36389f;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36390e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f36391f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f36392g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f36393h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoDeliveryTimeBand");
            this.f36390e = a("photoDeliveryTimeBandEnumValue", "photoDeliveryTimeBandEnumValue", osObjectSchemaInfoB);
            this.f36391f = a("name", "name", osObjectSchemaInfoB);
            this.f36392g = a("sort", "sort", osObjectSchemaInfoB);
            this.f36393h = a("defaultFlg", "defaultFlg", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f36390e = aVar.f36390e;
            aVar2.f36391f = aVar.f36391f;
            aVar2.f36392g = aVar.f36392g;
            aVar2.f36393h = aVar.f36393h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy() {
        this.f36389f.k();
    }

    public static PhotoDeliveryTimeBand In(M m10, a aVar, PhotoDeliveryTimeBand photoDeliveryTimeBand, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(photoDeliveryTimeBand);
        if (oVar != null) {
            return (PhotoDeliveryTimeBand) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PhotoDeliveryTimeBand.class), set);
        osObjectBuilder.n1(aVar.f36390e, photoDeliveryTimeBand.getPhotoDeliveryTimeBandEnumValue());
        osObjectBuilder.n1(aVar.f36391f, photoDeliveryTimeBand.getName());
        osObjectBuilder.h1(aVar.f36392g, Integer.valueOf(photoDeliveryTimeBand.getSort()));
        osObjectBuilder.b1(aVar.f36393h, Boolean.valueOf(photoDeliveryTimeBand.getDefaultFlg()));
        jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photodeliverytimebandrealmproxySn = Sn(m10, osObjectBuilder.o1());
        map.put(photoDeliveryTimeBand, jp_tokyodisneyresort_portalapp_domain_data_photodeliverytimebandrealmproxySn);
        return jp_tokyodisneyresort_portalapp_domain_data_photodeliverytimebandrealmproxySn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoDeliveryTimeBand Jn(M m10, a aVar, PhotoDeliveryTimeBand photoDeliveryTimeBand, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((photoDeliveryTimeBand instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoDeliveryTimeBand)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoDeliveryTimeBand;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return photoDeliveryTimeBand;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(photoDeliveryTimeBand);
        return z11 != null ? (PhotoDeliveryTimeBand) z11 : In(m10, aVar, photoDeliveryTimeBand, z10, map, set);
    }

    public static a Kn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoDeliveryTimeBand Ln(PhotoDeliveryTimeBand photoDeliveryTimeBand, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoDeliveryTimeBand photoDeliveryTimeBand2;
        if (i10 > i11 || photoDeliveryTimeBand == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoDeliveryTimeBand);
        if (aVar == null) {
            photoDeliveryTimeBand2 = new PhotoDeliveryTimeBand();
            map.put(photoDeliveryTimeBand, new io.realm.internal.o.a<>(i10, photoDeliveryTimeBand2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PhotoDeliveryTimeBand) aVar.f34853b;
            }
            PhotoDeliveryTimeBand photoDeliveryTimeBand3 = (PhotoDeliveryTimeBand) aVar.f34853b;
            aVar.f34852a = i10;
            photoDeliveryTimeBand2 = photoDeliveryTimeBand3;
        }
        photoDeliveryTimeBand2.Ve(photoDeliveryTimeBand.getPhotoDeliveryTimeBandEnumValue());
        photoDeliveryTimeBand2.b(photoDeliveryTimeBand.getName());
        photoDeliveryTimeBand2.R1(photoDeliveryTimeBand.getSort());
        photoDeliveryTimeBand2.N6(photoDeliveryTimeBand.getDefaultFlg());
        return photoDeliveryTimeBand2;
    }

    private static OsObjectSchemaInfo Mn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoDeliveryTimeBand", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "photoDeliveryTimeBandEnumValue", realmFieldType, false, false, true);
        bVar.b("", "name", realmFieldType, false, false, true);
        bVar.b("", "sort", RealmFieldType.INTEGER, false, false, true);
        bVar.b("", "defaultFlg", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Nn() {
        return f36387g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, PhotoDeliveryTimeBand photoDeliveryTimeBand, Map<Z, Long> map) {
        if ((photoDeliveryTimeBand instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoDeliveryTimeBand)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoDeliveryTimeBand;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoDeliveryTimeBand.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoDeliveryTimeBand.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoDeliveryTimeBand, Long.valueOf(jCreateRow));
        String photoDeliveryTimeBandEnumValue = photoDeliveryTimeBand.getPhotoDeliveryTimeBandEnumValue();
        if (photoDeliveryTimeBandEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.f36390e, jCreateRow, photoDeliveryTimeBandEnumValue, false);
        }
        String name = photoDeliveryTimeBand.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f36391f, jCreateRow, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f36392g, jCreateRow, photoDeliveryTimeBand.getSort(), false);
        Table.nativeSetBoolean(nativePtr, aVar.f36393h, jCreateRow, photoDeliveryTimeBand.getDefaultFlg(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoDeliveryTimeBand.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoDeliveryTimeBand.class);
        while (it.hasNext()) {
            PhotoDeliveryTimeBand photoDeliveryTimeBand = (PhotoDeliveryTimeBand) it.next();
            if (!map.containsKey(photoDeliveryTimeBand)) {
                if ((photoDeliveryTimeBand instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoDeliveryTimeBand)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoDeliveryTimeBand;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoDeliveryTimeBand, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoDeliveryTimeBand, Long.valueOf(jCreateRow));
                String photoDeliveryTimeBandEnumValue = photoDeliveryTimeBand.getPhotoDeliveryTimeBandEnumValue();
                if (photoDeliveryTimeBandEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f36390e, jCreateRow, photoDeliveryTimeBandEnumValue, false);
                }
                String name = photoDeliveryTimeBand.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f36391f, jCreateRow, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f36392g, jCreateRow, photoDeliveryTimeBand.getSort(), false);
                Table.nativeSetBoolean(nativePtr, aVar.f36393h, jCreateRow, photoDeliveryTimeBand.getDefaultFlg(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Qn(M m10, PhotoDeliveryTimeBand photoDeliveryTimeBand, Map<Z, Long> map) {
        if ((photoDeliveryTimeBand instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoDeliveryTimeBand)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoDeliveryTimeBand;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PhotoDeliveryTimeBand.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoDeliveryTimeBand.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoDeliveryTimeBand, Long.valueOf(jCreateRow));
        String photoDeliveryTimeBandEnumValue = photoDeliveryTimeBand.getPhotoDeliveryTimeBandEnumValue();
        if (photoDeliveryTimeBandEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.f36390e, jCreateRow, photoDeliveryTimeBandEnumValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36390e, jCreateRow, false);
        }
        String name = photoDeliveryTimeBand.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f36391f, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36391f, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f36392g, jCreateRow, photoDeliveryTimeBand.getSort(), false);
        Table.nativeSetBoolean(nativePtr, aVar.f36393h, jCreateRow, photoDeliveryTimeBand.getDefaultFlg(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Rn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PhotoDeliveryTimeBand.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PhotoDeliveryTimeBand.class);
        while (it.hasNext()) {
            PhotoDeliveryTimeBand photoDeliveryTimeBand = (PhotoDeliveryTimeBand) it.next();
            if (!map.containsKey(photoDeliveryTimeBand)) {
                if ((photoDeliveryTimeBand instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(photoDeliveryTimeBand)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoDeliveryTimeBand;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(photoDeliveryTimeBand, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoDeliveryTimeBand, Long.valueOf(jCreateRow));
                String photoDeliveryTimeBandEnumValue = photoDeliveryTimeBand.getPhotoDeliveryTimeBandEnumValue();
                if (photoDeliveryTimeBandEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f36390e, jCreateRow, photoDeliveryTimeBandEnumValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36390e, jCreateRow, false);
                }
                String name = photoDeliveryTimeBand.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f36391f, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36391f, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f36392g, jCreateRow, photoDeliveryTimeBand.getSort(), false);
                Table.nativeSetBoolean(nativePtr, aVar.f36393h, jCreateRow, photoDeliveryTimeBand.getDefaultFlg(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy Sn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PhotoDeliveryTimeBand.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photodeliverytimebandrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoDeliveryTimeBandRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photodeliverytimebandrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.InterfaceC3462b3
    /* JADX INFO: renamed from: Cf */
    public String getPhotoDeliveryTimeBandEnumValue() {
        this.f36389f.e().i();
        return this.f36389f.f().O(this.f36388e.f36390e);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36389f;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.InterfaceC3462b3
    public void N6(boolean z10) {
        if (!this.f36389f.g()) {
            this.f36389f.e().i();
            this.f36389f.f().x(this.f36388e.f36393h, z10);
        } else if (this.f36389f.c()) {
            io.realm.internal.q qVarF = this.f36389f.f();
            qVarF.b().I(this.f36388e.f36393h, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.InterfaceC3462b3
    public void R1(int i10) {
        if (!this.f36389f.g()) {
            this.f36389f.e().i();
            this.f36389f.f().j(this.f36388e.f36392g, i10);
        } else if (this.f36389f.c()) {
            io.realm.internal.q qVarF = this.f36389f.f();
            qVarF.b().M(this.f36388e.f36392g, qVarF.S(), i10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.InterfaceC3462b3
    /* JADX INFO: renamed from: Tf */
    public boolean getDefaultFlg() {
        this.f36389f.e().i();
        return this.f36389f.f().D(this.f36388e.f36393h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.InterfaceC3462b3
    public void Ve(String str) {
        if (!this.f36389f.g()) {
            this.f36389f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photoDeliveryTimeBandEnumValue' to null.");
            }
            this.f36389f.f().a(this.f36388e.f36390e, str);
            return;
        }
        if (this.f36389f.c()) {
            io.realm.internal.q qVarF = this.f36389f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photoDeliveryTimeBandEnumValue' to null.");
            }
            qVarF.b().O(this.f36388e.f36390e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.InterfaceC3462b3
    public void b(String str) {
        if (!this.f36389f.g()) {
            this.f36389f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.f36389f.f().a(this.f36388e.f36391f, str);
            return;
        }
        if (this.f36389f.c()) {
            io.realm.internal.q qVarF = this.f36389f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.f36388e.f36391f, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.InterfaceC3462b3
    /* JADX INFO: renamed from: b2 */
    public int getSort() {
        this.f36389f.e().i();
        return (int) this.f36389f.f().F(this.f36388e.f36392g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand, io.realm.InterfaceC3462b3
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.f36389f.e().i();
        return this.f36389f.f().O(this.f36388e.f36391f);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36389f != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36388e = (a) dVar.c();
        J<PhotoDeliveryTimeBand> j10 = new J<>(this);
        this.f36389f = j10;
        j10.m(dVar.e());
        this.f36389f.n(dVar.f());
        this.f36389f.j(dVar.b());
        this.f36389f.l(dVar.d());
    }
}
