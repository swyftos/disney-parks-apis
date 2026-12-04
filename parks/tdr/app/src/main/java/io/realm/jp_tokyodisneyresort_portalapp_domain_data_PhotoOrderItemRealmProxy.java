package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy extends PhotoOrderItem implements io.realm.internal.o, InterfaceC1499d3 {
    private static final OsObjectSchemaInfo g = hn();
    private a d;
    private J<PhotoOrderItem> e;
    private W<RealmString> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoOrderItem");
            this.e = a("photoCategoryEnumValue", "photoCategoryEnumValue", osObjectSchemaInfoB);
            this.f = a("quantity", "quantity", osObjectSchemaInfoB);
            this.g = a("orderPhotoIds", "orderPhotoIds", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy() {
        this.e.k();
    }

    public static PhotoOrderItem dn(M m, a aVar, PhotoOrderItem photoOrderItem, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(photoOrderItem);
        if (z3 != null) {
            return (PhotoOrderItem) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoOrderItem.class), set);
        osObjectBuilder.n1(aVar.e, photoOrderItem.getPhotoCategoryEnumValue());
        osObjectBuilder.h1(aVar.f, Integer.valueOf(photoOrderItem.getQuantity()));
        jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photoorderitemrealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(photoOrderItem, jp_tokyodisneyresort_portalapp_domain_data_photoorderitemrealmproxyNn);
        W<RealmString> orderPhotoIds = photoOrderItem.getOrderPhotoIds();
        if (orderPhotoIds != null) {
            W<RealmString> orderPhotoIds2 = jp_tokyodisneyresort_portalapp_domain_data_photoorderitemrealmproxyNn.getOrderPhotoIds();
            orderPhotoIds2.clear();
            int i = 0;
            while (i < orderPhotoIds.size()) {
                RealmString realmString = orderPhotoIds.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    orderPhotoIds2.add(realmString2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    orderPhotoIds2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_photoorderitemrealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderItem en(M m, a aVar, PhotoOrderItem photoOrderItem, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoOrderItem instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderItem)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderItem;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoOrderItem;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoOrderItem);
        return z2 != null ? (PhotoOrderItem) z2 : dn(m, aVar, photoOrderItem, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderItem gn(PhotoOrderItem photoOrderItem, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoOrderItem photoOrderItem2;
        if (i > i2 || photoOrderItem == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoOrderItem);
        if (aVar == null) {
            photoOrderItem2 = new PhotoOrderItem();
            map.put(photoOrderItem, new io.realm.internal.o.a<>(i, photoOrderItem2));
        } else {
            if (i >= aVar.a) {
                return (PhotoOrderItem) aVar.b;
            }
            PhotoOrderItem photoOrderItem3 = (PhotoOrderItem) aVar.b;
            aVar.a = i;
            photoOrderItem2 = photoOrderItem3;
        }
        photoOrderItem2.A5(photoOrderItem.getPhotoCategoryEnumValue());
        photoOrderItem2.Dc(photoOrderItem.getQuantity());
        if (i == i2) {
            photoOrderItem2.xg(null);
            return photoOrderItem2;
        }
        W<RealmString> orderPhotoIds = photoOrderItem.getOrderPhotoIds();
        W<RealmString> w = new W<>();
        photoOrderItem2.xg(w);
        int i3 = i + 1;
        int size = orderPhotoIds.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(orderPhotoIds.get(i4), i3, i2, map));
        }
        return photoOrderItem2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoOrderItem", false, 3, 0);
        bVar.b("", "photoCategoryEnumValue", RealmFieldType.STRING, false, false, true);
        bVar.b("", "quantity", RealmFieldType.INTEGER, false, false, true);
        bVar.a("", "orderPhotoIds", RealmFieldType.LIST, "RealmString");
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, PhotoOrderItem photoOrderItem, Map<Z, Long> map) {
        if ((photoOrderItem instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderItem)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderItem;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderItem.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderItem.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderItem, Long.valueOf(jCreateRow));
        String photoCategoryEnumValue = photoOrderItem.getPhotoCategoryEnumValue();
        if (photoCategoryEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoCategoryEnumValue, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, photoOrderItem.getQuantity(), false);
        W<RealmString> orderPhotoIds = photoOrderItem.getOrderPhotoIds();
        if (orderPhotoIds != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
            for (RealmString realmString : orderPhotoIds) {
                Long lValueOf = map.get(realmString);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderItem.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderItem.class);
        while (it.hasNext()) {
            PhotoOrderItem photoOrderItem = (PhotoOrderItem) it.next();
            if (!map.containsKey(photoOrderItem)) {
                if ((photoOrderItem instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderItem)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderItem;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderItem, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderItem, Long.valueOf(jCreateRow));
                String photoCategoryEnumValue = photoOrderItem.getPhotoCategoryEnumValue();
                if (photoCategoryEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoCategoryEnumValue, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, photoOrderItem.getQuantity(), false);
                W<RealmString> orderPhotoIds = photoOrderItem.getOrderPhotoIds();
                if (orderPhotoIds != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
                    for (RealmString realmString : orderPhotoIds) {
                        Long lValueOf = map.get(realmString);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, PhotoOrderItem photoOrderItem, Map<Z, Long> map) {
        if ((photoOrderItem instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderItem)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderItem;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderItem.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderItem.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderItem, Long.valueOf(jCreateRow));
        String photoCategoryEnumValue = photoOrderItem.getPhotoCategoryEnumValue();
        if (photoCategoryEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoCategoryEnumValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, photoOrderItem.getQuantity(), false);
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
        W<RealmString> orderPhotoIds = photoOrderItem.getOrderPhotoIds();
        if (orderPhotoIds == null || orderPhotoIds.size() != osList.Y()) {
            osList.K();
            if (orderPhotoIds != null) {
                for (RealmString realmString : orderPhotoIds) {
                    Long lValueOf = map.get(realmString);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = orderPhotoIds.size();
            for (int i = 0; i < size; i++) {
                RealmString realmString2 = orderPhotoIds.get(i);
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderItem.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderItem.class);
        while (it.hasNext()) {
            PhotoOrderItem photoOrderItem = (PhotoOrderItem) it.next();
            if (!map.containsKey(photoOrderItem)) {
                if ((photoOrderItem instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderItem)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderItem;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderItem, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderItem, Long.valueOf(jCreateRow));
                String photoCategoryEnumValue = photoOrderItem.getPhotoCategoryEnumValue();
                if (photoCategoryEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, photoCategoryEnumValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, photoOrderItem.getQuantity(), false);
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
                W<RealmString> orderPhotoIds = photoOrderItem.getOrderPhotoIds();
                if (orderPhotoIds == null || orderPhotoIds.size() != osList.Y()) {
                    osList.K();
                    if (orderPhotoIds != null) {
                        for (RealmString realmString : orderPhotoIds) {
                            Long lValueOf = map.get(realmString);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = orderPhotoIds.size();
                    for (int i = 0; i < size; i++) {
                        RealmString realmString2 = orderPhotoIds.get(i);
                        Long lValueOf2 = map.get(realmString2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoOrderItem.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photoorderitemrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photoorderitemrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem, io.realm.InterfaceC1499d3
    public void A5(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photoCategoryEnumValue' to null.");
            }
            this.e.f().a(this.d.e, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'photoCategoryEnumValue' to null.");
            }
            qVarF.b().O(this.d.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem, io.realm.InterfaceC1499d3
    /* JADX INFO: renamed from: D5 */
    public String getPhotoCategoryEnumValue() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem, io.realm.InterfaceC1499d3
    public void Dc(int i) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().j(this.d.f, i);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().M(this.d.f, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem, io.realm.InterfaceC1499d3
    /* JADX INFO: renamed from: K9 */
    public W<RealmString> getOrderPhotoIds() {
        this.e.e().i();
        W<RealmString> w = this.f;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.e.f().G(this.d.g), this.e.e());
        this.f = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<PhotoOrderItem> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem, io.realm.InterfaceC1499d3
    /* JADX INFO: renamed from: Sk */
    public int getQuantity() {
        this.e.e().i();
        return (int) this.e.f().E(this.d.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem, io.realm.InterfaceC1499d3
    public void xg(W<RealmString> w) {
        int i = 0;
        if (this.e.g()) {
            if (!this.e.c() || this.e.d().contains("orderPhotoIds")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.e.e();
                W<RealmString> w2 = new W<>();
                for (RealmString realmString : w) {
                    if (realmString == null || AbstractC1490c0.Wm(realmString)) {
                        w2.add(realmString);
                    } else {
                        w2.add((RealmString) m.Z0(realmString, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.e.e().i();
        OsList osListG = this.e.f().G(this.d.g);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.e.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (RealmString) w.get(i);
            this.e.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }
}
