package io.realm;

import io.realm.exceptions.RealmException;
import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy extends BbqReservationV2 implements io.realm.internal.o, B1 {
    private static final OsObjectSchemaInfo E = tn();
    private a B;
    private J<BbqReservationV2> C;
    private W<RealmString> D;

    static final class a extends io.realm.internal.c {
        long A;
        long B;
        long C;
        long D;
        long E;
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;
        long m;
        long n;
        long o;
        long p;
        long q;
        long r;
        long s;
        long t;
        long u;
        long v;
        long w;
        long x;
        long y;
        long z;

        a(OsSchemaInfo osSchemaInfo) {
            super(27);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("BbqReservationV2");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("owner", "owner", osObjectSchemaInfoB);
            this.g = a("url", "url", osObjectSchemaInfoB);
            this.h = a("displayDates", "displayDates", osObjectSchemaInfoB);
            this.i = a("receiptNo", "receiptNo", osObjectSchemaInfoB);
            this.j = a("reservationNo", "reservationNo", osObjectSchemaInfoB);
            this.k = a("receiptDatetime", "receiptDatetime", osObjectSchemaInfoB);
            this.l = a("changeReceiptDatetime", "changeReceiptDatetime", osObjectSchemaInfoB);
            this.m = a("reservationName", "reservationName", osObjectSchemaInfoB);
            this.n = a("allInclusive", "allInclusive", osObjectSchemaInfoB);
            this.o = a("shop", "shop", osObjectSchemaInfoB);
            this.p = a("productName", "productName", osObjectSchemaInfoB);
            this.q = a("useDate", "useDate", osObjectSchemaInfoB);
            this.r = a("useDateTime", "useDateTime", osObjectSchemaInfoB);
            this.s = a("seqNum", "seqNum", osObjectSchemaInfoB);
            this.t = a("userName", "userName", osObjectSchemaInfoB);
            this.u = a("userAge", "userAge", osObjectSchemaInfoB);
            this.v = a("wheelChairNum", "wheelChairNum", osObjectSchemaInfoB);
            this.w = a("stretcherNum", "stretcherNum", osObjectSchemaInfoB);
            this.x = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.y = a("mapId", "mapId", osObjectSchemaInfoB);
            this.z = a("latitude", "latitude", osObjectSchemaInfoB);
            this.A = a("longitude", "longitude", osObjectSchemaInfoB);
            this.B = a("insideMap", "insideMap", osObjectSchemaInfoB);
            this.C = a("iconRes", "iconRes", osObjectSchemaInfoB);
            this.D = a("selectedIconRes", "selectedIconRes", osObjectSchemaInfoB);
            this.E = a("title", "title", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
            aVar2.i = aVar.i;
            aVar2.j = aVar.j;
            aVar2.k = aVar.k;
            aVar2.l = aVar.l;
            aVar2.m = aVar.m;
            aVar2.n = aVar.n;
            aVar2.o = aVar.o;
            aVar2.p = aVar.p;
            aVar2.q = aVar.q;
            aVar2.r = aVar.r;
            aVar2.s = aVar.s;
            aVar2.t = aVar.t;
            aVar2.u = aVar.u;
            aVar2.v = aVar.v;
            aVar2.w = aVar.w;
            aVar2.x = aVar.x;
            aVar2.y = aVar.y;
            aVar2.z = aVar.z;
            aVar2.A = aVar.A;
            aVar2.B = aVar.B;
            aVar2.C = aVar.C;
            aVar2.D = aVar.D;
            aVar2.E = aVar.E;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy() {
        this.C.k();
    }

    static BbqReservationV2 An(M m, a aVar, BbqReservationV2 bbqReservationV2, BbqReservationV2 bbqReservationV3, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(BbqReservationV2.class), set);
        osObjectBuilder.n1(aVar.e, bbqReservationV3.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(bbqReservationV3.getOwner()));
        osObjectBuilder.n1(aVar.g, bbqReservationV3.getUrl());
        W<RealmString> displayDates = bbqReservationV3.getDisplayDates();
        if (displayDates != null) {
            W w = new W();
            for (int i = 0; i < displayDates.size(); i++) {
                RealmString realmString = displayDates.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    w.add(realmString2);
                } else {
                    w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, true, map, set));
                }
            }
            osObjectBuilder.m1(aVar.h, w);
        } else {
            osObjectBuilder.m1(aVar.h, new W());
        }
        osObjectBuilder.n1(aVar.i, bbqReservationV3.getReceiptNo());
        osObjectBuilder.n1(aVar.j, bbqReservationV3.getReservationNo());
        osObjectBuilder.d1(aVar.k, bbqReservationV3.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, bbqReservationV3.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, bbqReservationV3.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(bbqReservationV3.getAllInclusive()));
        Shop shop = bbqReservationV3.getShop();
        if (shop == null) {
            osObjectBuilder.k1(aVar.o);
        } else {
            Shop shop2 = (Shop) map.get(shop);
            if (shop2 != null) {
                osObjectBuilder.l1(aVar.o, shop2);
            } else {
                osObjectBuilder.l1(aVar.o, jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.sn(m, (jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.a) m.Y().h(Shop.class), shop, true, map, set));
            }
        }
        osObjectBuilder.n1(aVar.p, bbqReservationV3.getProductName());
        osObjectBuilder.d1(aVar.q, bbqReservationV3.getUseDate());
        osObjectBuilder.d1(aVar.r, bbqReservationV3.getUseDateTime());
        osObjectBuilder.h1(aVar.s, Integer.valueOf(bbqReservationV3.getSeqNum()));
        osObjectBuilder.n1(aVar.t, bbqReservationV3.getUserName());
        osObjectBuilder.n1(aVar.u, bbqReservationV3.getUserAge());
        osObjectBuilder.h1(aVar.v, bbqReservationV3.getWheelChairNum());
        osObjectBuilder.h1(aVar.w, bbqReservationV3.getStretcherNum());
        osObjectBuilder.n1(aVar.x, bbqReservationV3.getAnalyticsName());
        osObjectBuilder.n1(aVar.y, bbqReservationV3.getMapId());
        osObjectBuilder.n1(aVar.z, bbqReservationV3.getLatitude());
        osObjectBuilder.n1(aVar.A, bbqReservationV3.getLongitude());
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(bbqReservationV3.getInsideMap()));
        osObjectBuilder.h1(aVar.C, Integer.valueOf(bbqReservationV3.getIconRes()));
        osObjectBuilder.h1(aVar.D, Integer.valueOf(bbqReservationV3.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.E, bbqReservationV3.getTitle());
        osObjectBuilder.p1();
        return bbqReservationV2;
    }

    public static BbqReservationV2 pn(M m, a aVar, BbqReservationV2 bbqReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(bbqReservationV2);
        if (z3 != null) {
            return (BbqReservationV2) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(BbqReservationV2.class), set);
        osObjectBuilder.n1(aVar.e, bbqReservationV2.getId());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(bbqReservationV2.getOwner()));
        osObjectBuilder.n1(aVar.g, bbqReservationV2.getUrl());
        osObjectBuilder.n1(aVar.i, bbqReservationV2.getReceiptNo());
        osObjectBuilder.n1(aVar.j, bbqReservationV2.getReservationNo());
        osObjectBuilder.d1(aVar.k, bbqReservationV2.getReceiptDatetime());
        osObjectBuilder.d1(aVar.l, bbqReservationV2.getChangeReceiptDatetime());
        osObjectBuilder.n1(aVar.m, bbqReservationV2.getReservationName());
        osObjectBuilder.b1(aVar.n, Boolean.valueOf(bbqReservationV2.getAllInclusive()));
        osObjectBuilder.n1(aVar.p, bbqReservationV2.getProductName());
        osObjectBuilder.d1(aVar.q, bbqReservationV2.getUseDate());
        osObjectBuilder.d1(aVar.r, bbqReservationV2.getUseDateTime());
        osObjectBuilder.h1(aVar.s, Integer.valueOf(bbqReservationV2.getSeqNum()));
        osObjectBuilder.n1(aVar.t, bbqReservationV2.getUserName());
        osObjectBuilder.n1(aVar.u, bbqReservationV2.getUserAge());
        osObjectBuilder.h1(aVar.v, bbqReservationV2.getWheelChairNum());
        osObjectBuilder.h1(aVar.w, bbqReservationV2.getStretcherNum());
        osObjectBuilder.n1(aVar.x, bbqReservationV2.getAnalyticsName());
        osObjectBuilder.n1(aVar.y, bbqReservationV2.getMapId());
        osObjectBuilder.n1(aVar.z, bbqReservationV2.getLatitude());
        osObjectBuilder.n1(aVar.A, bbqReservationV2.getLongitude());
        osObjectBuilder.b1(aVar.B, Boolean.valueOf(bbqReservationV2.getInsideMap()));
        osObjectBuilder.h1(aVar.C, Integer.valueOf(bbqReservationV2.getIconRes()));
        osObjectBuilder.h1(aVar.D, Integer.valueOf(bbqReservationV2.getSelectedIconRes()));
        osObjectBuilder.n1(aVar.E, bbqReservationV2.getTitle());
        jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxyZn = zn(m, osObjectBuilder.o1());
        map.put(bbqReservationV2, jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxyZn);
        W<RealmString> displayDates = bbqReservationV2.getDisplayDates();
        if (displayDates != null) {
            W<RealmString> displayDates2 = jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxyZn.getDisplayDates();
            displayDates2.clear();
            int i = 0;
            while (i < displayDates.size()) {
                RealmString realmString = displayDates.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    displayDates2.add(realmString2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    M m3 = m;
                    boolean z8 = z;
                    Map<Z, io.realm.internal.o> map3 = map;
                    Set<EnumC1610u> set3 = set;
                    RealmString realmStringBn = jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m3, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z8, map3, set3);
                    m2 = m3;
                    z2 = z8;
                    map2 = map3;
                    set2 = set3;
                    displayDates2.add(realmStringBn);
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        M m4 = m;
        boolean z9 = z;
        Map<Z, io.realm.internal.o> map4 = map;
        Set<EnumC1610u> set4 = set;
        Shop shop = bbqReservationV2.getShop();
        if (shop == null) {
            jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxyZn.pm(null);
            return jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxyZn;
        }
        Shop shop2 = (Shop) map4.get(shop);
        if (shop2 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxyZn.pm(shop2);
            return jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxyZn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxyZn.pm(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.sn(m4, (jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.a) m4.Y().h(Shop.class), shop, z9, map4, set4));
        return jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxyZn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static BbqReservationV2 qn(M m, a aVar, BbqReservationV2 bbqReservationV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((bbqReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(bbqReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) bbqReservationV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return bbqReservationV2;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(bbqReservationV2);
        if (oVar2 != null) {
            return (BbqReservationV2) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(BbqReservationV2.class);
            long jI = tableN1.i(aVar.e, bbqReservationV2.getId());
            if (jI == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jI), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy();
                    map.put(bbqReservationV2, jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxy);
                    dVar.a();
                    z2 = z;
                } catch (Throwable th) {
                    dVar.a();
                    throw th;
                }
            }
        } else {
            z2 = z;
        }
        return z2 ? An(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxy, bbqReservationV2, map, set) : pn(m, aVar, bbqReservationV2, z, map, set);
    }

    public static a rn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static BbqReservationV2 sn(BbqReservationV2 bbqReservationV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        BbqReservationV2 bbqReservationV3;
        if (i > i2 || bbqReservationV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(bbqReservationV2);
        if (aVar == null) {
            bbqReservationV3 = new BbqReservationV2();
            map.put(bbqReservationV2, new io.realm.internal.o.a<>(i, bbqReservationV3));
        } else {
            if (i >= aVar.a) {
                return (BbqReservationV2) aVar.b;
            }
            BbqReservationV2 bbqReservationV4 = (BbqReservationV2) aVar.b;
            aVar.a = i;
            bbqReservationV3 = bbqReservationV4;
        }
        bbqReservationV3.N(bbqReservationV2.getId());
        bbqReservationV3.I(bbqReservationV2.getOwner());
        bbqReservationV3.u(bbqReservationV2.getUrl());
        if (i == i2) {
            bbqReservationV3.k0(null);
        } else {
            W<RealmString> displayDates = bbqReservationV2.getDisplayDates();
            W<RealmString> w = new W<>();
            bbqReservationV3.k0(w);
            int i3 = i + 1;
            int size = displayDates.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(displayDates.get(i4), i3, i2, map));
            }
        }
        bbqReservationV3.h0(bbqReservationV2.getReceiptNo());
        bbqReservationV3.Q0(bbqReservationV2.getReservationNo());
        bbqReservationV3.w0(bbqReservationV2.getReceiptDatetime());
        bbqReservationV3.B0(bbqReservationV2.getChangeReceiptDatetime());
        bbqReservationV3.F0(bbqReservationV2.getReservationName());
        bbqReservationV3.E0(bbqReservationV2.getAllInclusive());
        bbqReservationV3.pm(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.un(bbqReservationV2.getShop(), i + 1, i2, map));
        bbqReservationV3.I2(bbqReservationV2.getProductName());
        bbqReservationV3.a0(bbqReservationV2.getUseDate());
        bbqReservationV3.g1(bbqReservationV2.getUseDateTime());
        bbqReservationV3.q1(bbqReservationV2.getSeqNum());
        bbqReservationV3.o8(bbqReservationV2.getUserName());
        bbqReservationV3.ab(bbqReservationV2.getUserAge());
        bbqReservationV3.R2(bbqReservationV2.getWheelChairNum());
        bbqReservationV3.r3(bbqReservationV2.getStretcherNum());
        bbqReservationV3.q(bbqReservationV2.getAnalyticsName());
        bbqReservationV3.z(bbqReservationV2.getMapId());
        bbqReservationV3.p(bbqReservationV2.getLatitude());
        bbqReservationV3.o(bbqReservationV2.getLongitude());
        bbqReservationV3.t(bbqReservationV2.getInsideMap());
        bbqReservationV3.y(bbqReservationV2.getIconRes());
        bbqReservationV3.x(bbqReservationV2.getSelectedIconRes());
        bbqReservationV3.i(bbqReservationV2.getTitle());
        return bbqReservationV3;
    }

    private static OsObjectSchemaInfo tn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "BbqReservationV2", false, 27, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.BOOLEAN;
        bVar.b("", "owner", realmFieldType2, false, false, true);
        bVar.b("", "url", realmFieldType, false, false, false);
        bVar.a("", "displayDates", RealmFieldType.LIST, "RealmString");
        bVar.b("", "receiptNo", realmFieldType, false, false, true);
        bVar.b("", "reservationNo", realmFieldType, false, false, true);
        RealmFieldType realmFieldType3 = RealmFieldType.DATE;
        bVar.b("", "receiptDatetime", realmFieldType3, false, false, true);
        bVar.b("", "changeReceiptDatetime", realmFieldType3, false, false, false);
        bVar.b("", "reservationName", realmFieldType, false, false, false);
        bVar.b("", "allInclusive", realmFieldType2, false, false, true);
        bVar.a("", "shop", RealmFieldType.OBJECT, "Shop");
        bVar.b("", "productName", realmFieldType, false, false, false);
        bVar.b("", "useDate", realmFieldType3, false, false, true);
        bVar.b("", "useDateTime", realmFieldType3, false, false, false);
        RealmFieldType realmFieldType4 = RealmFieldType.INTEGER;
        bVar.b("", "seqNum", realmFieldType4, false, false, true);
        bVar.b("", "userName", realmFieldType, false, false, false);
        bVar.b("", "userAge", realmFieldType, false, false, false);
        bVar.b("", "wheelChairNum", realmFieldType4, false, false, false);
        bVar.b("", "stretcherNum", realmFieldType4, false, false, false);
        bVar.b("", "analyticsName", realmFieldType, false, false, true);
        bVar.b("", "mapId", realmFieldType, false, false, true);
        bVar.b("", "latitude", realmFieldType, false, false, false);
        bVar.b("", "longitude", realmFieldType, false, false, false);
        bVar.b("", "insideMap", realmFieldType2, false, false, true);
        bVar.b("", "iconRes", realmFieldType4, false, false, true);
        bVar.b("", "selectedIconRes", realmFieldType4, false, false, true);
        bVar.b("", "title", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo un() {
        return E;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long vn(M m, BbqReservationV2 bbqReservationV2, Map<Z, Long> map) {
        if ((bbqReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(bbqReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) bbqReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(BbqReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(BbqReservationV2.class);
        long j = aVar.e;
        String id = bbqReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
        } else {
            Table.Q(id);
        }
        long j2 = jNativeFindFirstString;
        map.put(bbqReservationV2, Long.valueOf(j2));
        Table.nativeSetBoolean(nativePtr, aVar.f, j2, bbqReservationV2.getOwner(), false);
        String url = bbqReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
        }
        W<RealmString> displayDates = bbqReservationV2.getDisplayDates();
        if (displayDates != null) {
            OsList osList = new OsList(tableN1.v(j2), aVar.h);
            for (RealmString realmString : displayDates) {
                Long lValueOf = map.get(realmString);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        String receiptNo = bbqReservationV2.getReceiptNo();
        if (receiptNo != null) {
            Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
        }
        String reservationNo = bbqReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
        }
        Date receiptDatetime = bbqReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
        }
        Date changeReceiptDatetime = bbqReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
        }
        String reservationName = bbqReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.n, j2, bbqReservationV2.getAllInclusive(), false);
        Shop shop = bbqReservationV2.getShop();
        if (shop != null) {
            Long lValueOf2 = map.get(shop);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.xn(m, shop, map));
            }
            Table.nativeSetLink(nativePtr, aVar.o, j2, lValueOf2.longValue(), false);
        }
        String productName = bbqReservationV2.getProductName();
        if (productName != null) {
            Table.nativeSetString(nativePtr, aVar.p, j2, productName, false);
        }
        Date useDate = bbqReservationV2.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.q, j2, useDate.getTime(), false);
        }
        Date useDateTime = bbqReservationV2.getUseDateTime();
        if (useDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.r, j2, useDateTime.getTime(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.s, j2, bbqReservationV2.getSeqNum(), false);
        String userName = bbqReservationV2.getUserName();
        if (userName != null) {
            Table.nativeSetString(nativePtr, aVar.t, j2, userName, false);
        }
        String userAge = bbqReservationV2.getUserAge();
        if (userAge != null) {
            Table.nativeSetString(nativePtr, aVar.u, j2, userAge, false);
        }
        Integer wheelChairNum = bbqReservationV2.getWheelChairNum();
        if (wheelChairNum != null) {
            Table.nativeSetLong(nativePtr, aVar.v, j2, wheelChairNum.longValue(), false);
        }
        Integer stretcherNum = bbqReservationV2.getStretcherNum();
        if (stretcherNum != null) {
            Table.nativeSetLong(nativePtr, aVar.w, j2, stretcherNum.longValue(), false);
        }
        String analyticsName = bbqReservationV2.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.x, j2, analyticsName, false);
        }
        String mapId = bbqReservationV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.y, j2, mapId, false);
        }
        String latitude = bbqReservationV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.z, j2, latitude, false);
        }
        String longitude = bbqReservationV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.A, j2, longitude, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.B, j2, bbqReservationV2.getInsideMap(), false);
        Table.nativeSetLong(nativePtr, aVar.C, j2, bbqReservationV2.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.D, j2, bbqReservationV2.getSelectedIconRes(), false);
        String title = bbqReservationV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.E, j2, title, false);
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void wn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(BbqReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(BbqReservationV2.class);
        long j = aVar.e;
        while (it.hasNext()) {
            BbqReservationV2 bbqReservationV2 = (BbqReservationV2) it.next();
            if (!map.containsKey(bbqReservationV2)) {
                if ((bbqReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(bbqReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) bbqReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(bbqReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = bbqReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
                } else {
                    Table.Q(id);
                }
                long j2 = jNativeFindFirstString;
                map.put(bbqReservationV2, Long.valueOf(j2));
                Table.nativeSetBoolean(nativePtr, aVar.f, j2, bbqReservationV2.getOwner(), false);
                String url = bbqReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
                }
                W<RealmString> displayDates = bbqReservationV2.getDisplayDates();
                if (displayDates != null) {
                    OsList osList = new OsList(tableN1.v(j2), aVar.h);
                    for (RealmString realmString : displayDates) {
                        Long lValueOf = map.get(realmString);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                String receiptNo = bbqReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
                }
                String reservationNo = bbqReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
                }
                Date receiptDatetime = bbqReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
                }
                Date changeReceiptDatetime = bbqReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
                }
                String reservationName = bbqReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.n, j2, bbqReservationV2.getAllInclusive(), false);
                Shop shop = bbqReservationV2.getShop();
                if (shop != null) {
                    Long lValueOf2 = map.get(shop);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.xn(m, shop, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.o, j2, lValueOf2.longValue(), false);
                }
                String productName = bbqReservationV2.getProductName();
                if (productName != null) {
                    Table.nativeSetString(nativePtr, aVar.p, j2, productName, false);
                }
                Date useDate = bbqReservationV2.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.q, j2, useDate.getTime(), false);
                }
                Date useDateTime = bbqReservationV2.getUseDateTime();
                if (useDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.r, j2, useDateTime.getTime(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.s, j2, bbqReservationV2.getSeqNum(), false);
                String userName = bbqReservationV2.getUserName();
                if (userName != null) {
                    Table.nativeSetString(nativePtr, aVar.t, j2, userName, false);
                }
                String userAge = bbqReservationV2.getUserAge();
                if (userAge != null) {
                    Table.nativeSetString(nativePtr, aVar.u, j2, userAge, false);
                }
                Integer wheelChairNum = bbqReservationV2.getWheelChairNum();
                if (wheelChairNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.v, j2, wheelChairNum.longValue(), false);
                }
                Integer stretcherNum = bbqReservationV2.getStretcherNum();
                if (stretcherNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.w, j2, stretcherNum.longValue(), false);
                }
                String analyticsName = bbqReservationV2.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.x, j2, analyticsName, false);
                }
                String mapId = bbqReservationV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.y, j2, mapId, false);
                }
                String latitude = bbqReservationV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.z, j2, latitude, false);
                }
                String longitude = bbqReservationV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.A, j2, longitude, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.B, j2, bbqReservationV2.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.C, j2, bbqReservationV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.D, j2, bbqReservationV2.getSelectedIconRes(), false);
                String title = bbqReservationV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.E, j2, title, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long xn(M m, BbqReservationV2 bbqReservationV2, Map<Z, Long> map) {
        if ((bbqReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(bbqReservationV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) bbqReservationV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(BbqReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(BbqReservationV2.class);
        long j = aVar.e;
        String id = bbqReservationV2.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j, id);
        }
        long j2 = jNativeFindFirstString;
        map.put(bbqReservationV2, Long.valueOf(j2));
        Table.nativeSetBoolean(nativePtr, aVar.f, j2, bbqReservationV2.getOwner(), false);
        String url = bbqReservationV2.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.g, j2, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, j2, false);
        }
        OsList osList = new OsList(tableN1.v(j2), aVar.h);
        W<RealmString> displayDates = bbqReservationV2.getDisplayDates();
        if (displayDates == null || displayDates.size() != osList.Y()) {
            osList.K();
            if (displayDates != null) {
                for (RealmString realmString : displayDates) {
                    Long lValueOf = map.get(realmString);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = displayDates.size();
            for (int i = 0; i < size; i++) {
                RealmString realmString2 = displayDates.get(i);
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        String receiptNo = bbqReservationV2.getReceiptNo();
        if (receiptNo != null) {
            Table.nativeSetString(nativePtr, aVar.i, j2, receiptNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, j2, false);
        }
        String reservationNo = bbqReservationV2.getReservationNo();
        if (reservationNo != null) {
            Table.nativeSetString(nativePtr, aVar.j, j2, reservationNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, j2, false);
        }
        Date receiptDatetime = bbqReservationV2.getReceiptDatetime();
        if (receiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, j2, receiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, j2, false);
        }
        Date changeReceiptDatetime = bbqReservationV2.getChangeReceiptDatetime();
        if (changeReceiptDatetime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.l, j2, changeReceiptDatetime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, j2, false);
        }
        String reservationName = bbqReservationV2.getReservationName();
        if (reservationName != null) {
            Table.nativeSetString(nativePtr, aVar.m, j2, reservationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.m, j2, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.n, j2, bbqReservationV2.getAllInclusive(), false);
        Shop shop = bbqReservationV2.getShop();
        if (shop != null) {
            Long lValueOf3 = map.get(shop);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.zn(m, shop, map));
            }
            Table.nativeSetLink(nativePtr, aVar.o, j2, lValueOf3.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.o, j2);
        }
        String productName = bbqReservationV2.getProductName();
        if (productName != null) {
            Table.nativeSetString(nativePtr, aVar.p, j2, productName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.p, j2, false);
        }
        Date useDate = bbqReservationV2.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.q, j2, useDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.q, j2, false);
        }
        Date useDateTime = bbqReservationV2.getUseDateTime();
        if (useDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.r, j2, useDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.r, j2, false);
        }
        Table.nativeSetLong(nativePtr, aVar.s, j2, bbqReservationV2.getSeqNum(), false);
        String userName = bbqReservationV2.getUserName();
        if (userName != null) {
            Table.nativeSetString(nativePtr, aVar.t, j2, userName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.t, j2, false);
        }
        String userAge = bbqReservationV2.getUserAge();
        if (userAge != null) {
            Table.nativeSetString(nativePtr, aVar.u, j2, userAge, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.u, j2, false);
        }
        Integer wheelChairNum = bbqReservationV2.getWheelChairNum();
        if (wheelChairNum != null) {
            Table.nativeSetLong(nativePtr, aVar.v, j2, wheelChairNum.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.v, j2, false);
        }
        Integer stretcherNum = bbqReservationV2.getStretcherNum();
        if (stretcherNum != null) {
            Table.nativeSetLong(nativePtr, aVar.w, j2, stretcherNum.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.w, j2, false);
        }
        String analyticsName = bbqReservationV2.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.x, j2, analyticsName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.x, j2, false);
        }
        String mapId = bbqReservationV2.getMapId();
        if (mapId != null) {
            Table.nativeSetString(nativePtr, aVar.y, j2, mapId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.y, j2, false);
        }
        String latitude = bbqReservationV2.getLatitude();
        if (latitude != null) {
            Table.nativeSetString(nativePtr, aVar.z, j2, latitude, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.z, j2, false);
        }
        String longitude = bbqReservationV2.getLongitude();
        if (longitude != null) {
            Table.nativeSetString(nativePtr, aVar.A, j2, longitude, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.A, j2, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.B, j2, bbqReservationV2.getInsideMap(), false);
        Table.nativeSetLong(nativePtr, aVar.C, j2, bbqReservationV2.getIconRes(), false);
        Table.nativeSetLong(nativePtr, aVar.D, j2, bbqReservationV2.getSelectedIconRes(), false);
        String title = bbqReservationV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.E, j2, title, false);
            return j2;
        }
        Table.nativeSetNull(nativePtr, aVar.E, j2, false);
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void yn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        long j3;
        Table tableN1 = m.n1(BbqReservationV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(BbqReservationV2.class);
        long j4 = aVar.e;
        while (it.hasNext()) {
            BbqReservationV2 bbqReservationV2 = (BbqReservationV2) it.next();
            if (!map.containsKey(bbqReservationV2)) {
                if ((bbqReservationV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(bbqReservationV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) bbqReservationV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(bbqReservationV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = bbqReservationV2.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j4, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j4, id);
                }
                long j9 = jNativeFindFirstString;
                map.put(bbqReservationV2, Long.valueOf(j9));
                Table.nativeSetBoolean(nativePtr, aVar.f, j9, bbqReservationV2.getOwner(), false);
                String url = bbqReservationV2.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j9, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, j9, false);
                }
                OsList osList = new OsList(tableN1.v(j9), aVar.h);
                W<RealmString> displayDates = bbqReservationV2.getDisplayDates();
                if (displayDates == null || displayDates.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = j9;
                    osList.K();
                    if (displayDates != null) {
                        for (RealmString realmString : displayDates) {
                            Long lValueOf = map.get(realmString);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = displayDates.size();
                    int i = 0;
                    while (i < size) {
                        RealmString realmString2 = displayDates.get(i);
                        Long lValueOf2 = map.get(realmString2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        displayDates = displayDates;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        j9 = j9;
                    }
                    table = tableN1;
                    j = nativePtr;
                    j2 = j9;
                }
                String receiptNo = bbqReservationV2.getReceiptNo();
                if (receiptNo != null) {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetString(nativePtr, aVar.i, j3, receiptNo, false);
                } else {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetNull(nativePtr, aVar.i, j3, false);
                }
                String reservationNo = bbqReservationV2.getReservationNo();
                if (reservationNo != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j3, reservationNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, j3, false);
                }
                Date receiptDatetime = bbqReservationV2.getReceiptDatetime();
                if (receiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, j3, receiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, j3, false);
                }
                Date changeReceiptDatetime = bbqReservationV2.getChangeReceiptDatetime();
                if (changeReceiptDatetime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.l, j3, changeReceiptDatetime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, j3, false);
                }
                String reservationName = bbqReservationV2.getReservationName();
                if (reservationName != null) {
                    Table.nativeSetString(nativePtr, aVar.m, j3, reservationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, j3, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.n, j3, bbqReservationV2.getAllInclusive(), false);
                Shop shop = bbqReservationV2.getShop();
                if (shop != null) {
                    Long lValueOf3 = map.get(shop);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.zn(m, shop, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.o, j3, lValueOf3.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.o, j3);
                }
                String productName = bbqReservationV2.getProductName();
                if (productName != null) {
                    Table.nativeSetString(nativePtr, aVar.p, j3, productName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.p, j3, false);
                }
                Date useDate = bbqReservationV2.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.q, j3, useDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.q, j3, false);
                }
                Date useDateTime = bbqReservationV2.getUseDateTime();
                if (useDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.r, j3, useDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.r, j3, false);
                }
                Table.nativeSetLong(nativePtr, aVar.s, j3, bbqReservationV2.getSeqNum(), false);
                String userName = bbqReservationV2.getUserName();
                if (userName != null) {
                    Table.nativeSetString(nativePtr, aVar.t, j3, userName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.t, j3, false);
                }
                String userAge = bbqReservationV2.getUserAge();
                if (userAge != null) {
                    Table.nativeSetString(nativePtr, aVar.u, j3, userAge, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.u, j3, false);
                }
                Integer wheelChairNum = bbqReservationV2.getWheelChairNum();
                if (wheelChairNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.v, j3, wheelChairNum.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.v, j3, false);
                }
                Integer stretcherNum = bbqReservationV2.getStretcherNum();
                if (stretcherNum != null) {
                    Table.nativeSetLong(nativePtr, aVar.w, j3, stretcherNum.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.w, j3, false);
                }
                String analyticsName = bbqReservationV2.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.x, j3, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.x, j3, false);
                }
                String mapId = bbqReservationV2.getMapId();
                if (mapId != null) {
                    Table.nativeSetString(nativePtr, aVar.y, j3, mapId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.y, j3, false);
                }
                String latitude = bbqReservationV2.getLatitude();
                if (latitude != null) {
                    Table.nativeSetString(nativePtr, aVar.z, j3, latitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.z, j3, false);
                }
                String longitude = bbqReservationV2.getLongitude();
                if (longitude != null) {
                    Table.nativeSetString(nativePtr, aVar.A, j3, longitude, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.A, j3, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.B, j3, bbqReservationV2.getInsideMap(), false);
                Table.nativeSetLong(nativePtr, aVar.C, j3, bbqReservationV2.getIconRes(), false);
                Table.nativeSetLong(nativePtr, aVar.D, j3, bbqReservationV2.getSelectedIconRes(), false);
                String title = bbqReservationV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.E, j3, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.E, j3, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy zn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(BbqReservationV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_bbqreservationv2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.C.e().i();
        return this.C.f().O(this.B.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void B0(Date date) {
        if (!this.C.g()) {
            this.C.e().i();
            if (date == null) {
                this.C.f().n(this.B.l);
                return;
            } else {
                this.C.f().t(this.B.l, date);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (date == null) {
                qVarF.b().N(this.B.l, qVarF.T(), true);
            } else {
                qVarF.b().J(this.B.l, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: C */
    public String getMapId() {
        this.C.e().i();
        return this.C.f().O(this.B.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: D */
    public int getSelectedIconRes() {
        this.C.e().i();
        return (int) this.C.f().E(this.B.D);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: Dk */
    public Shop getShop() {
        this.C.e().i();
        if (this.C.f().N(this.B.o)) {
            return null;
        }
        return (Shop) this.C.e().Q(Shop.class, this.C.f().q(this.B.o), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void E0(boolean z) {
        if (!this.C.g()) {
            this.C.e().i();
            this.C.f().x(this.B.n, z);
        } else if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            qVarF.b().I(this.B.n, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void F0(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                this.C.f().n(this.B.m);
                return;
            } else {
                this.C.f().a(this.B.m, str);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                qVarF.b().N(this.B.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.B.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: G0 */
    public Date getChangeReceiptDatetime() {
        this.C.e().i();
        if (this.C.f().k(this.B.l)) {
            return null;
        }
        return this.C.f().H(this.B.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void I(boolean z) {
        if (!this.C.g()) {
            this.C.e().i();
            this.C.f().x(this.B.f, z);
        } else if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            qVarF.b().I(this.B.f, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void I2(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                this.C.f().n(this.B.p);
                return;
            } else {
                this.C.f().a(this.B.p, str);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                qVarF.b().N(this.B.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.B.p, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.C != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.B = (a) dVar.c();
        J<BbqReservationV2> j = new J<>(this);
        this.C = j;
        j.m(dVar.e());
        this.C.n(dVar.f());
        this.C.j(dVar.b());
        this.C.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: L */
    public boolean getOwner() {
        this.C.e().i();
        return this.C.f().D(this.B.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void N(String str) {
        if (this.C.g()) {
            return;
        }
        this.C.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: P0 */
    public String getReservationName() {
        this.C.e().i();
        return this.C.f().O(this.B.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void Q0(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            this.C.f().a(this.B.j, str);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'reservationNo' to null.");
            }
            qVarF.b().O(this.B.j, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void R2(Integer num) {
        if (!this.C.g()) {
            this.C.e().i();
            if (num == null) {
                this.C.f().n(this.B.v);
                return;
            } else {
                this.C.f().j(this.B.v, num.intValue());
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (num == null) {
                qVarF.b().N(this.B.v, qVarF.T(), true);
            } else {
                qVarF.b().M(this.B.v, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: S2 */
    public String getProductName() {
        this.C.e().i();
        return this.C.f().O(this.B.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: a */
    public String getId() {
        this.C.e().i();
        return this.C.f().O(this.B.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void a0(Date date) {
        if (!this.C.g()) {
            this.C.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            this.C.f().t(this.B.q, date);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            qVarF.b().J(this.B.q, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void ab(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                this.C.f().n(this.B.u);
                return;
            } else {
                this.C.f().a(this.B.u, str);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                qVarF.b().N(this.B.u, qVarF.T(), true);
            } else {
                qVarF.b().O(this.B.u, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: af */
    public String getUserAge() {
        this.C.e().i();
        return this.C.f().O(this.B.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: cl */
    public String getUserName() {
        this.C.e().i();
        return this.C.f().O(this.B.t);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: d0 */
    public W<RealmString> getDisplayDates() {
        this.C.e().i();
        W<RealmString> w = this.D;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.C.f().G(this.B.h), this.C.e());
        this.D = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: d1 */
    public int getSeqNum() {
        this.C.e().i();
        return (int) this.C.f().E(this.B.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void g1(Date date) {
        if (!this.C.g()) {
            this.C.e().i();
            if (date == null) {
                this.C.f().n(this.B.r);
                return;
            } else {
                this.C.f().t(this.B.r, date);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (date == null) {
                qVarF.b().N(this.B.r, qVarF.T(), true);
            } else {
                qVarF.b().J(this.B.r, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void h0(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            this.C.f().a(this.B.i, str);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptNo' to null.");
            }
            qVarF.b().O(this.B.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void i(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.C.f().a(this.B.E, str);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.B.E, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: i0 */
    public Date getUseDate() {
        this.C.e().i();
        return this.C.f().H(this.B.q);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: i1 */
    public Date getUseDateTime() {
        this.C.e().i();
        if (this.C.f().k(this.B.r)) {
            return null;
        }
        return this.C.f().H(this.B.r);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.C.e().i();
        return this.C.f().O(this.B.E);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void k0(W<RealmString> w) {
        int i = 0;
        if (this.C.g()) {
            if (!this.C.c() || this.C.d().contains("displayDates")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.C.e();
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
        this.C.e().i();
        OsList osListG = this.C.f().G(this.B.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.C.b(z);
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
            this.C.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: l0 */
    public String getReceiptNo() {
        this.C.e().i();
        return this.C.f().O(this.B.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: m */
    public String getLatitude() {
        this.C.e().i();
        return this.C.f().O(this.B.z);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: n */
    public String getLongitude() {
        this.C.e().i();
        return this.C.f().O(this.B.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void o(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                this.C.f().n(this.B.A);
                return;
            } else {
                this.C.f().a(this.B.A, str);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                qVarF.b().N(this.B.A, qVarF.T(), true);
            } else {
                qVarF.b().O(this.B.A, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: o3 */
    public Integer getStretcherNum() {
        this.C.e().i();
        if (this.C.f().k(this.B.w)) {
            return null;
        }
        return Integer.valueOf((int) this.C.f().E(this.B.w));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void o8(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                this.C.f().n(this.B.t);
                return;
            } else {
                this.C.f().a(this.B.t, str);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                qVarF.b().N(this.B.t, qVarF.T(), true);
            } else {
                qVarF.b().O(this.B.t, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void p(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                this.C.f().n(this.B.z);
                return;
            } else {
                this.C.f().a(this.B.z, str);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                qVarF.b().N(this.B.z, qVarF.T(), true);
            } else {
                qVarF.b().O(this.B.z, qVarF.T(), str, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void pm(Shop shop) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.C.e();
        if (!this.C.g()) {
            this.C.e().i();
            if (shop == 0) {
                this.C.f().J(this.B.o);
                return;
            } else {
                this.C.b(shop);
                this.C.f().i(this.B.o, ((io.realm.internal.o) shop).wd().f().T());
                return;
            }
        }
        if (this.C.c()) {
            if (this.C.d().contains("shop")) {
                abstractC1490c0 = shop;
                return;
            }
            if (shop != 0) {
                boolean zWm = AbstractC1490c0.Wm(shop);
                abstractC1490c0 = shop;
                if (!zWm) {
                    abstractC1490c0 = (Shop) m.b1(shop, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.C.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.B.o);
            } else {
                this.C.b(abstractC1490c0);
                qVarF.b().L(this.B.o, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void q(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.C.f().a(this.B.x, str);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.B.x, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void q1(int i) {
        if (!this.C.g()) {
            this.C.e().i();
            this.C.f().j(this.B.s, i);
        } else if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            qVarF.b().M(this.B.s, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.C.e().i();
        return this.C.f().O(this.B.x);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void r3(Integer num) {
        if (!this.C.g()) {
            this.C.e().i();
            if (num == null) {
                this.C.f().n(this.B.w);
                return;
            } else {
                this.C.f().j(this.B.w, num.intValue());
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (num == null) {
                qVarF.b().N(this.B.w, qVarF.T(), true);
            } else {
                qVarF.b().M(this.B.w, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: s */
    public boolean getInsideMap() {
        this.C.e().i();
        return this.C.f().D(this.B.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: s0 */
    public boolean getAllInclusive() {
        this.C.e().i();
        return this.C.f().D(this.B.n);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void t(boolean z) {
        if (!this.C.g()) {
            this.C.e().i();
            this.C.f().x(this.B.B, z);
        } else if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            qVarF.b().I(this.B.B, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: t0 */
    public String getReservationNo() {
        this.C.e().i();
        return this.C.f().O(this.B.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void u(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                this.C.f().n(this.B.g);
                return;
            } else {
                this.C.f().a(this.B.g, str);
                return;
            }
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                qVarF.b().N(this.B.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.B.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: v */
    public int getIconRes() {
        this.C.e().i();
        return (int) this.C.f().E(this.B.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: v0 */
    public Date getReceiptDatetime() {
        this.C.e().i();
        return this.C.f().H(this.B.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void w0(Date date) {
        if (!this.C.g()) {
            this.C.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            this.C.f().t(this.B.k, date);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'receiptDatetime' to null.");
            }
            qVarF.b().J(this.B.k, qVarF.T(), date, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.C;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void x(int i) {
        if (!this.C.g()) {
            this.C.e().i();
            this.C.f().j(this.B.D, i);
        } else if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            qVarF.b().M(this.B.D, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void y(int i) {
        if (!this.C.g()) {
            this.C.e().i();
            this.C.f().j(this.B.C, i);
        } else if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            qVarF.b().M(this.B.C, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    /* JADX INFO: renamed from: y2 */
    public Integer getWheelChairNum() {
        this.C.e().i();
        if (this.C.f().k(this.B.v)) {
            return null;
        }
        return Integer.valueOf((int) this.C.f().E(this.B.v));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2, io.realm.B1
    public void z(String str) {
        if (!this.C.g()) {
            this.C.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            this.C.f().a(this.B.y, str);
            return;
        }
        if (this.C.c()) {
            io.realm.internal.q qVarF = this.C.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'mapId' to null.");
            }
            qVarF.b().O(this.B.y, qVarF.T(), str, true);
        }
    }
}
