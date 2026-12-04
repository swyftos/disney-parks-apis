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
import jp.tokyodisneyresort.portalapp.domain.data.SeatImage;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy extends SeatImage implements io.realm.internal.o, M3 {
    private static final OsObjectSchemaInfo e = fn();
    private a c;
    private J<SeatImage> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("SeatImage");
            this.e = a("seatBlockName", "seatBlockName", osObjectSchemaInfoB);
            this.f = a("seatBlockImage", "seatBlockImage", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy() {
        this.d.k();
    }

    public static SeatImage bn(M m, a aVar, SeatImage seatImage, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(seatImage);
        if (oVar != null) {
            return (SeatImage) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SeatImage.class), set);
        osObjectBuilder.n1(aVar.e, seatImage.getSeatBlockName());
        osObjectBuilder.n1(aVar.f, seatImage.getSeatBlockImage());
        jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy jp_tokyodisneyresort_portalapp_domain_data_seatimagerealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(seatImage, jp_tokyodisneyresort_portalapp_domain_data_seatimagerealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_seatimagerealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SeatImage cn(M m, a aVar, SeatImage seatImage, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((seatImage instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(seatImage)) {
            io.realm.internal.o oVar = (io.realm.internal.o) seatImage;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return seatImage;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(seatImage);
        return z2 != null ? (SeatImage) z2 : bn(m, aVar, seatImage, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SeatImage en(SeatImage seatImage, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SeatImage seatImage2;
        if (i > i2 || seatImage == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(seatImage);
        if (aVar == null) {
            seatImage2 = new SeatImage();
            map.put(seatImage, new io.realm.internal.o.a<>(i, seatImage2));
        } else {
            if (i >= aVar.a) {
                return (SeatImage) aVar.b;
            }
            SeatImage seatImage3 = (SeatImage) aVar.b;
            aVar.a = i;
            seatImage2 = seatImage3;
        }
        seatImage2.C3(seatImage.getSeatBlockName());
        seatImage2.Ak(seatImage.getSeatBlockImage());
        return seatImage2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SeatImage", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "seatBlockName", realmFieldType, false, false, true);
        bVar.b("", "seatBlockImage", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, SeatImage seatImage, Map<Z, Long> map) {
        if ((seatImage instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(seatImage)) {
            io.realm.internal.o oVar = (io.realm.internal.o) seatImage;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SeatImage.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SeatImage.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(seatImage, Long.valueOf(jCreateRow));
        String seatBlockName = seatImage.getSeatBlockName();
        if (seatBlockName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, seatBlockName, false);
        }
        String seatBlockImage = seatImage.getSeatBlockImage();
        if (seatBlockImage != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, seatBlockImage, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SeatImage.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SeatImage.class);
        while (it.hasNext()) {
            SeatImage seatImage = (SeatImage) it.next();
            if (!map.containsKey(seatImage)) {
                if ((seatImage instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(seatImage)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) seatImage;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(seatImage, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(seatImage, Long.valueOf(jCreateRow));
                String seatBlockName = seatImage.getSeatBlockName();
                if (seatBlockName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, seatBlockName, false);
                }
                String seatBlockImage = seatImage.getSeatBlockImage();
                if (seatBlockImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, seatBlockImage, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, SeatImage seatImage, Map<Z, Long> map) {
        if ((seatImage instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(seatImage)) {
            io.realm.internal.o oVar = (io.realm.internal.o) seatImage;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SeatImage.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SeatImage.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(seatImage, Long.valueOf(jCreateRow));
        String seatBlockName = seatImage.getSeatBlockName();
        if (seatBlockName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, seatBlockName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String seatBlockImage = seatImage.getSeatBlockImage();
        if (seatBlockImage != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, seatBlockImage, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SeatImage.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SeatImage.class);
        while (it.hasNext()) {
            SeatImage seatImage = (SeatImage) it.next();
            if (!map.containsKey(seatImage)) {
                if ((seatImage instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(seatImage)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) seatImage;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(seatImage, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(seatImage, Long.valueOf(jCreateRow));
                String seatBlockName = seatImage.getSeatBlockName();
                if (seatBlockName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, seatBlockName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String seatBlockImage = seatImage.getSeatBlockImage();
                if (seatBlockImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, seatBlockImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SeatImage.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy jp_tokyodisneyresort_portalapp_domain_data_seatimagerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SeatImageRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_seatimagerealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SeatImage, io.realm.M3
    public void Ak(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'seatBlockImage' to null.");
            }
            this.d.f().a(this.c.f, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'seatBlockImage' to null.");
            }
            qVarF.b().O(this.c.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SeatImage, io.realm.M3
    public void C3(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'seatBlockName' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'seatBlockName' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SeatImage, io.realm.M3
    /* JADX INFO: renamed from: H3 */
    public String getSeatBlockName() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<SeatImage> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SeatImage, io.realm.M3
    /* JADX INFO: renamed from: yj */
    public String getSeatBlockImage() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }
}
