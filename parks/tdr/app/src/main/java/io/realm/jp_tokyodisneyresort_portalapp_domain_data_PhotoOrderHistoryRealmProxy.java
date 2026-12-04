package io.realm;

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
import jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy extends PhotoOrderHistory implements io.realm.internal.o, InterfaceC1493c3 {
    private static final OsObjectSchemaInfo r = tn();
    private a p;
    private J<PhotoOrderHistory> q;

    static final class a extends io.realm.internal.c {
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

        a(OsSchemaInfo osSchemaInfo) {
            super(15);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PhotoOrderHistory");
            this.e = a("item", "item", osObjectSchemaInfoB);
            this.f = a("billingAddress", "billingAddress", osObjectSchemaInfoB);
            this.g = a("shippingAddress", "shippingAddress", osObjectSchemaInfoB);
            this.h = a("orderNumber", "orderNumber", osObjectSchemaInfoB);
            this.i = a("orderDateTime", "orderDateTime", osObjectSchemaInfoB);
            this.j = a("photoPaymentMethodEnumValue", "photoPaymentMethodEnumValue", osObjectSchemaInfoB);
            this.k = a("paymentFee", "paymentFee", osObjectSchemaInfoB);
            this.l = a("shippingFee", "shippingFee", osObjectSchemaInfoB);
            this.m = a("subTotal", "subTotal", osObjectSchemaInfoB);
            this.n = a("totalAmount", "totalAmount", osObjectSchemaInfoB);
            this.o = a("deliveryTimeBandName", "deliveryTimeBandName", osObjectSchemaInfoB);
            this.p = a("creditCardNumber", "creditCardNumber", osObjectSchemaInfoB);
            this.q = a("reorderEnabled", "reorderEnabled", osObjectSchemaInfoB);
            this.r = a("numberOfCd", "numberOfCd", osObjectSchemaInfoB);
            this.s = a("downloadExpiration", "downloadExpiration", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy() {
        this.q.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:17:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:19:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:20:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:23:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:29:0x0100  */
    public static PhotoOrderHistory pn(M m, a aVar, PhotoOrderHistory photoOrderHistory, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        PhotoHistoryBillingAddress billingAddress;
        PhotoHistoryBillingAddress photoHistoryBillingAddress;
        PhotoHistoryShippingAddress shippingAddress;
        PhotoHistoryShippingAddress photoHistoryShippingAddress;
        io.realm.internal.o oVar = map.get(photoOrderHistory);
        if (oVar != null) {
            return (PhotoOrderHistory) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PhotoOrderHistory.class), set);
        osObjectBuilder.n1(aVar.h, photoOrderHistory.getOrderNumber());
        osObjectBuilder.d1(aVar.i, photoOrderHistory.getOrderDateTime());
        osObjectBuilder.n1(aVar.j, photoOrderHistory.getPhotoPaymentMethodEnumValue());
        osObjectBuilder.h1(aVar.k, photoOrderHistory.getPaymentFee());
        osObjectBuilder.h1(aVar.l, photoOrderHistory.getShippingFee());
        osObjectBuilder.h1(aVar.m, photoOrderHistory.getSubTotal());
        osObjectBuilder.h1(aVar.n, photoOrderHistory.getTotalAmount());
        osObjectBuilder.n1(aVar.o, photoOrderHistory.getDeliveryTimeBandName());
        osObjectBuilder.n1(aVar.p, photoOrderHistory.getCreditCardNumber());
        osObjectBuilder.b1(aVar.q, photoOrderHistory.getReorderEnabled());
        osObjectBuilder.h1(aVar.r, photoOrderHistory.getNumberOfCd());
        osObjectBuilder.b1(aVar.s, photoOrderHistory.getDownloadExpiration());
        jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn = zn(m, osObjectBuilder.o1());
        map.put(photoOrderHistory, jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn);
        PhotoOrderItem item = photoOrderHistory.getItem();
        if (item != null) {
            PhotoOrderItem photoOrderItem = (PhotoOrderItem) map.get(item);
            if (photoOrderItem != null) {
                jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.he(photoOrderItem);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.he(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.a) m.Y().h(PhotoOrderItem.class), item, z2, map3, set2));
                map2 = map3;
            }
            billingAddress = photoOrderHistory.getBillingAddress();
            if (billingAddress == null) {
                jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.Jf(null);
            } else {
                photoHistoryBillingAddress = (PhotoHistoryBillingAddress) map2.get(billingAddress);
                if (photoHistoryBillingAddress != null) {
                    jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.Jf(photoHistoryBillingAddress);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.Jf(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.jn(m2, (jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.a) m2.Y().h(PhotoHistoryBillingAddress.class), billingAddress, z2, map2, set2));
                }
            }
            shippingAddress = photoOrderHistory.getShippingAddress();
            if (shippingAddress == null) {
                jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.kc(null);
                return jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn;
            }
            photoHistoryShippingAddress = (PhotoHistoryShippingAddress) map2.get(shippingAddress);
            if (photoHistoryShippingAddress != null) {
                jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.kc(photoHistoryShippingAddress);
                return jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn;
            }
            jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.kc(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.a) m2.Y().h(PhotoHistoryShippingAddress.class), shippingAddress, z2, map2, set2));
            return jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.he(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        billingAddress = photoOrderHistory.getBillingAddress();
        if (billingAddress == null) {
            jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.Jf(null);
        } else {
            photoHistoryBillingAddress = (PhotoHistoryBillingAddress) map2.get(billingAddress);
            if (photoHistoryBillingAddress != null) {
                jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.Jf(photoHistoryBillingAddress);
            } else {
                jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.Jf(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.jn(m2, (jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.a) m2.Y().h(PhotoHistoryBillingAddress.class), billingAddress, z2, map2, set2));
            }
        }
        shippingAddress = photoOrderHistory.getShippingAddress();
        if (shippingAddress == null) {
            jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.kc(null);
            return jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn;
        }
        photoHistoryShippingAddress = (PhotoHistoryShippingAddress) map2.get(shippingAddress);
        if (photoHistoryShippingAddress != null) {
            jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.kc(photoHistoryShippingAddress);
            return jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn.kc(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.in(m2, (jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.a) m2.Y().h(PhotoHistoryShippingAddress.class), shippingAddress, z2, map2, set2));
        return jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxyZn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderHistory qn(M m, a aVar, PhotoOrderHistory photoOrderHistory, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((photoOrderHistory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderHistory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderHistory;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return photoOrderHistory;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(photoOrderHistory);
        return z2 != null ? (PhotoOrderHistory) z2 : pn(m, aVar, photoOrderHistory, z, map, set);
    }

    public static a rn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotoOrderHistory sn(PhotoOrderHistory photoOrderHistory, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PhotoOrderHistory photoOrderHistory2;
        if (i > i2 || photoOrderHistory == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(photoOrderHistory);
        if (aVar == null) {
            photoOrderHistory2 = new PhotoOrderHistory();
            map.put(photoOrderHistory, new io.realm.internal.o.a<>(i, photoOrderHistory2));
        } else {
            if (i >= aVar.a) {
                return (PhotoOrderHistory) aVar.b;
            }
            PhotoOrderHistory photoOrderHistory3 = (PhotoOrderHistory) aVar.b;
            aVar.a = i;
            photoOrderHistory2 = photoOrderHistory3;
        }
        int i3 = i + 1;
        photoOrderHistory2.he(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.gn(photoOrderHistory.getItem(), i3, i2, map));
        photoOrderHistory2.Jf(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.ln(photoOrderHistory.getBillingAddress(), i3, i2, map));
        photoOrderHistory2.kc(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.kn(photoOrderHistory.getShippingAddress(), i3, i2, map));
        photoOrderHistory2.b3(photoOrderHistory.getOrderNumber());
        photoOrderHistory2.D3(photoOrderHistory.getOrderDateTime());
        photoOrderHistory2.Ic(photoOrderHistory.getPhotoPaymentMethodEnumValue());
        photoOrderHistory2.Y6(photoOrderHistory.getPaymentFee());
        photoOrderHistory2.Vk(photoOrderHistory.getShippingFee());
        photoOrderHistory2.T4(photoOrderHistory.getSubTotal());
        photoOrderHistory2.ki(photoOrderHistory.getTotalAmount());
        photoOrderHistory2.Pb(photoOrderHistory.getDeliveryTimeBandName());
        photoOrderHistory2.bc(photoOrderHistory.getCreditCardNumber());
        photoOrderHistory2.tm(photoOrderHistory.getReorderEnabled());
        photoOrderHistory2.D6(photoOrderHistory.getNumberOfCd());
        photoOrderHistory2.z5(photoOrderHistory.getDownloadExpiration());
        return photoOrderHistory2;
    }

    private static OsObjectSchemaInfo tn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PhotoOrderHistory", false, 15, 0);
        RealmFieldType realmFieldType = RealmFieldType.OBJECT;
        bVar.a("", "item", realmFieldType, "PhotoOrderItem");
        bVar.a("", "billingAddress", realmFieldType, "PhotoHistoryBillingAddress");
        bVar.a("", "shippingAddress", realmFieldType, "PhotoHistoryShippingAddress");
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "orderNumber", realmFieldType2, false, false, false);
        bVar.b("", "orderDateTime", RealmFieldType.DATE, false, false, false);
        bVar.b("", "photoPaymentMethodEnumValue", realmFieldType2, false, false, false);
        RealmFieldType realmFieldType3 = RealmFieldType.INTEGER;
        bVar.b("", "paymentFee", realmFieldType3, false, false, false);
        bVar.b("", "shippingFee", realmFieldType3, false, false, false);
        bVar.b("", "subTotal", realmFieldType3, false, false, false);
        bVar.b("", "totalAmount", realmFieldType3, false, false, false);
        bVar.b("", "deliveryTimeBandName", realmFieldType2, false, false, false);
        bVar.b("", "creditCardNumber", realmFieldType2, false, false, false);
        RealmFieldType realmFieldType4 = RealmFieldType.BOOLEAN;
        bVar.b("", "reorderEnabled", realmFieldType4, false, false, false);
        bVar.b("", "numberOfCd", realmFieldType3, false, false, false);
        bVar.b("", "downloadExpiration", realmFieldType4, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo un() {
        return r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long vn(M m, PhotoOrderHistory photoOrderHistory, Map<Z, Long> map) {
        if ((photoOrderHistory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderHistory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderHistory;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderHistory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderHistory.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderHistory, Long.valueOf(jCreateRow));
        PhotoOrderItem item = photoOrderHistory.getItem();
        if (item != null) {
            Long lValueOf = map.get(item);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.jn(m, item, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        }
        PhotoHistoryBillingAddress billingAddress = photoOrderHistory.getBillingAddress();
        if (billingAddress != null) {
            Long lValueOf2 = map.get(billingAddress);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.on(m, billingAddress, map));
            }
            Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf2.longValue(), false);
        }
        PhotoHistoryShippingAddress shippingAddress = photoOrderHistory.getShippingAddress();
        if (shippingAddress != null) {
            Long lValueOf3 = map.get(shippingAddress);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.nn(m, shippingAddress, map));
            }
            Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf3.longValue(), false);
        }
        String orderNumber = photoOrderHistory.getOrderNumber();
        if (orderNumber != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, orderNumber, false);
        }
        Date orderDateTime = photoOrderHistory.getOrderDateTime();
        if (orderDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, orderDateTime.getTime(), false);
        }
        String photoPaymentMethodEnumValue = photoOrderHistory.getPhotoPaymentMethodEnumValue();
        if (photoPaymentMethodEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, photoPaymentMethodEnumValue, false);
        }
        Integer paymentFee = photoOrderHistory.getPaymentFee();
        if (paymentFee != null) {
            Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, paymentFee.longValue(), false);
        }
        Integer shippingFee = photoOrderHistory.getShippingFee();
        if (shippingFee != null) {
            Table.nativeSetLong(nativePtr, aVar.l, jCreateRow, shippingFee.longValue(), false);
        }
        Integer subTotal = photoOrderHistory.getSubTotal();
        if (subTotal != null) {
            Table.nativeSetLong(nativePtr, aVar.m, jCreateRow, subTotal.longValue(), false);
        }
        Integer totalAmount = photoOrderHistory.getTotalAmount();
        if (totalAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.n, jCreateRow, totalAmount.longValue(), false);
        }
        String deliveryTimeBandName = photoOrderHistory.getDeliveryTimeBandName();
        if (deliveryTimeBandName != null) {
            Table.nativeSetString(nativePtr, aVar.o, jCreateRow, deliveryTimeBandName, false);
        }
        String creditCardNumber = photoOrderHistory.getCreditCardNumber();
        if (creditCardNumber != null) {
            Table.nativeSetString(nativePtr, aVar.p, jCreateRow, creditCardNumber, false);
        }
        Boolean reorderEnabled = photoOrderHistory.getReorderEnabled();
        if (reorderEnabled != null) {
            Table.nativeSetBoolean(nativePtr, aVar.q, jCreateRow, reorderEnabled.booleanValue(), false);
        }
        Integer numberOfCd = photoOrderHistory.getNumberOfCd();
        if (numberOfCd != null) {
            Table.nativeSetLong(nativePtr, aVar.r, jCreateRow, numberOfCd.longValue(), false);
        }
        Boolean downloadExpiration = photoOrderHistory.getDownloadExpiration();
        if (downloadExpiration != null) {
            Table.nativeSetBoolean(nativePtr, aVar.s, jCreateRow, downloadExpiration.booleanValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void wn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderHistory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderHistory.class);
        while (it.hasNext()) {
            PhotoOrderHistory photoOrderHistory = (PhotoOrderHistory) it.next();
            if (!map.containsKey(photoOrderHistory)) {
                if ((photoOrderHistory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderHistory)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderHistory;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderHistory, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderHistory, Long.valueOf(jCreateRow));
                PhotoOrderItem item = photoOrderHistory.getItem();
                if (item != null) {
                    Long lValueOf = map.get(item);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.jn(m, item, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                }
                PhotoHistoryBillingAddress billingAddress = photoOrderHistory.getBillingAddress();
                if (billingAddress != null) {
                    Long lValueOf2 = map.get(billingAddress);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.on(m, billingAddress, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf2.longValue(), false);
                }
                PhotoHistoryShippingAddress shippingAddress = photoOrderHistory.getShippingAddress();
                if (shippingAddress != null) {
                    Long lValueOf3 = map.get(shippingAddress);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.nn(m, shippingAddress, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf3.longValue(), false);
                }
                String orderNumber = photoOrderHistory.getOrderNumber();
                if (orderNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, orderNumber, false);
                }
                Date orderDateTime = photoOrderHistory.getOrderDateTime();
                if (orderDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, orderDateTime.getTime(), false);
                }
                String photoPaymentMethodEnumValue = photoOrderHistory.getPhotoPaymentMethodEnumValue();
                if (photoPaymentMethodEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, photoPaymentMethodEnumValue, false);
                }
                Integer paymentFee = photoOrderHistory.getPaymentFee();
                if (paymentFee != null) {
                    Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, paymentFee.longValue(), false);
                }
                Integer shippingFee = photoOrderHistory.getShippingFee();
                if (shippingFee != null) {
                    Table.nativeSetLong(nativePtr, aVar.l, jCreateRow, shippingFee.longValue(), false);
                }
                Integer subTotal = photoOrderHistory.getSubTotal();
                if (subTotal != null) {
                    Table.nativeSetLong(nativePtr, aVar.m, jCreateRow, subTotal.longValue(), false);
                }
                Integer totalAmount = photoOrderHistory.getTotalAmount();
                if (totalAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.n, jCreateRow, totalAmount.longValue(), false);
                }
                String deliveryTimeBandName = photoOrderHistory.getDeliveryTimeBandName();
                if (deliveryTimeBandName != null) {
                    Table.nativeSetString(nativePtr, aVar.o, jCreateRow, deliveryTimeBandName, false);
                }
                String creditCardNumber = photoOrderHistory.getCreditCardNumber();
                if (creditCardNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jCreateRow, creditCardNumber, false);
                }
                Boolean reorderEnabled = photoOrderHistory.getReorderEnabled();
                if (reorderEnabled != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.q, jCreateRow, reorderEnabled.booleanValue(), false);
                }
                Integer numberOfCd = photoOrderHistory.getNumberOfCd();
                if (numberOfCd != null) {
                    Table.nativeSetLong(nativePtr, aVar.r, jCreateRow, numberOfCd.longValue(), false);
                }
                Boolean downloadExpiration = photoOrderHistory.getDownloadExpiration();
                if (downloadExpiration != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.s, jCreateRow, downloadExpiration.booleanValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long xn(M m, PhotoOrderHistory photoOrderHistory, Map<Z, Long> map) {
        if ((photoOrderHistory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderHistory)) {
            io.realm.internal.o oVar = (io.realm.internal.o) photoOrderHistory;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PhotoOrderHistory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderHistory.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(photoOrderHistory, Long.valueOf(jCreateRow));
        PhotoOrderItem item = photoOrderHistory.getItem();
        if (item != null) {
            Long lValueOf = map.get(item);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.ln(m, item, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
        }
        PhotoHistoryBillingAddress billingAddress = photoOrderHistory.getBillingAddress();
        if (billingAddress != null) {
            Long lValueOf2 = map.get(billingAddress);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.qn(m, billingAddress, map));
            }
            Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf2.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.f, jCreateRow);
        }
        PhotoHistoryShippingAddress shippingAddress = photoOrderHistory.getShippingAddress();
        if (shippingAddress != null) {
            Long lValueOf3 = map.get(shippingAddress);
            if (lValueOf3 == null) {
                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.pn(m, shippingAddress, map));
            }
            Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf3.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.g, jCreateRow);
        }
        String orderNumber = photoOrderHistory.getOrderNumber();
        if (orderNumber != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, orderNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Date orderDateTime = photoOrderHistory.getOrderDateTime();
        if (orderDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, orderDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String photoPaymentMethodEnumValue = photoOrderHistory.getPhotoPaymentMethodEnumValue();
        if (photoPaymentMethodEnumValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, photoPaymentMethodEnumValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        Integer paymentFee = photoOrderHistory.getPaymentFee();
        if (paymentFee != null) {
            Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, paymentFee.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        Integer shippingFee = photoOrderHistory.getShippingFee();
        if (shippingFee != null) {
            Table.nativeSetLong(nativePtr, aVar.l, jCreateRow, shippingFee.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        }
        Integer subTotal = photoOrderHistory.getSubTotal();
        if (subTotal != null) {
            Table.nativeSetLong(nativePtr, aVar.m, jCreateRow, subTotal.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
        }
        Integer totalAmount = photoOrderHistory.getTotalAmount();
        if (totalAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.n, jCreateRow, totalAmount.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.n, jCreateRow, false);
        }
        String deliveryTimeBandName = photoOrderHistory.getDeliveryTimeBandName();
        if (deliveryTimeBandName != null) {
            Table.nativeSetString(nativePtr, aVar.o, jCreateRow, deliveryTimeBandName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.o, jCreateRow, false);
        }
        String creditCardNumber = photoOrderHistory.getCreditCardNumber();
        if (creditCardNumber != null) {
            Table.nativeSetString(nativePtr, aVar.p, jCreateRow, creditCardNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.p, jCreateRow, false);
        }
        Boolean reorderEnabled = photoOrderHistory.getReorderEnabled();
        if (reorderEnabled != null) {
            Table.nativeSetBoolean(nativePtr, aVar.q, jCreateRow, reorderEnabled.booleanValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.q, jCreateRow, false);
        }
        Integer numberOfCd = photoOrderHistory.getNumberOfCd();
        if (numberOfCd != null) {
            Table.nativeSetLong(nativePtr, aVar.r, jCreateRow, numberOfCd.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.r, jCreateRow, false);
        }
        Boolean downloadExpiration = photoOrderHistory.getDownloadExpiration();
        if (downloadExpiration != null) {
            Table.nativeSetBoolean(nativePtr, aVar.s, jCreateRow, downloadExpiration.booleanValue(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.s, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void yn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PhotoOrderHistory.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PhotoOrderHistory.class);
        while (it.hasNext()) {
            PhotoOrderHistory photoOrderHistory = (PhotoOrderHistory) it.next();
            if (!map.containsKey(photoOrderHistory)) {
                if ((photoOrderHistory instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(photoOrderHistory)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) photoOrderHistory;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(photoOrderHistory, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(photoOrderHistory, Long.valueOf(jCreateRow));
                PhotoOrderItem item = photoOrderHistory.getItem();
                if (item != null) {
                    Long lValueOf = map.get(item);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderItemRealmProxy.ln(m, item, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
                }
                PhotoHistoryBillingAddress billingAddress = photoOrderHistory.getBillingAddress();
                if (billingAddress != null) {
                    Long lValueOf2 = map.get(billingAddress);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryBillingAddressRealmProxy.qn(m, billingAddress, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf2.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.f, jCreateRow);
                }
                PhotoHistoryShippingAddress shippingAddress = photoOrderHistory.getShippingAddress();
                if (shippingAddress != null) {
                    Long lValueOf3 = map.get(shippingAddress);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PhotoHistoryShippingAddressRealmProxy.pn(m, shippingAddress, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf3.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.g, jCreateRow);
                }
                String orderNumber = photoOrderHistory.getOrderNumber();
                if (orderNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, orderNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Date orderDateTime = photoOrderHistory.getOrderDateTime();
                if (orderDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, orderDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String photoPaymentMethodEnumValue = photoOrderHistory.getPhotoPaymentMethodEnumValue();
                if (photoPaymentMethodEnumValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, photoPaymentMethodEnumValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                Integer paymentFee = photoOrderHistory.getPaymentFee();
                if (paymentFee != null) {
                    Table.nativeSetLong(nativePtr, aVar.k, jCreateRow, paymentFee.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                Integer shippingFee = photoOrderHistory.getShippingFee();
                if (shippingFee != null) {
                    Table.nativeSetLong(nativePtr, aVar.l, jCreateRow, shippingFee.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
                Integer subTotal = photoOrderHistory.getSubTotal();
                if (subTotal != null) {
                    Table.nativeSetLong(nativePtr, aVar.m, jCreateRow, subTotal.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
                }
                Integer totalAmount = photoOrderHistory.getTotalAmount();
                if (totalAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.n, jCreateRow, totalAmount.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.n, jCreateRow, false);
                }
                String deliveryTimeBandName = photoOrderHistory.getDeliveryTimeBandName();
                if (deliveryTimeBandName != null) {
                    Table.nativeSetString(nativePtr, aVar.o, jCreateRow, deliveryTimeBandName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.o, jCreateRow, false);
                }
                String creditCardNumber = photoOrderHistory.getCreditCardNumber();
                if (creditCardNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.p, jCreateRow, creditCardNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.p, jCreateRow, false);
                }
                Boolean reorderEnabled = photoOrderHistory.getReorderEnabled();
                if (reorderEnabled != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.q, jCreateRow, reorderEnabled.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.q, jCreateRow, false);
                }
                Integer numberOfCd = photoOrderHistory.getNumberOfCd();
                if (numberOfCd != null) {
                    Table.nativeSetLong(nativePtr, aVar.r, jCreateRow, numberOfCd.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.r, jCreateRow, false);
                }
                Boolean downloadExpiration = photoOrderHistory.getDownloadExpiration();
                if (downloadExpiration != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.s, jCreateRow, downloadExpiration.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.s, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy zn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PhotoOrderHistory.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PhotoOrderHistoryRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_photoorderhistoryrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: A3 */
    public String getOrderNumber() {
        this.q.e().i();
        return this.q.f().O(this.p.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void D3(Date date) {
        if (!this.q.g()) {
            this.q.e().i();
            if (date == null) {
                this.q.f().n(this.p.i);
                return;
            } else {
                this.q.f().t(this.p.i, date);
                return;
            }
        }
        if (this.q.c()) {
            io.realm.internal.q qVarF = this.q.f();
            if (date == null) {
                qVarF.b().N(this.p.i, qVarF.T(), true);
            } else {
                qVarF.b().J(this.p.i, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void D6(Integer num) {
        if (!this.q.g()) {
            this.q.e().i();
            if (num == null) {
                this.q.f().n(this.p.r);
                return;
            } else {
                this.q.f().j(this.p.r, num.intValue());
                return;
            }
        }
        if (this.q.c()) {
            io.realm.internal.q qVarF = this.q.f();
            if (num == null) {
                qVarF.b().N(this.p.r, qVarF.T(), true);
            } else {
                qVarF.b().M(this.p.r, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: F3 */
    public Date getOrderDateTime() {
        this.q.e().i();
        if (this.q.f().k(this.p.i)) {
            return null;
        }
        return this.q.f().H(this.p.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: H8 */
    public Boolean getReorderEnabled() {
        this.q.e().i();
        if (this.q.f().k(this.p.q)) {
            return null;
        }
        return Boolean.valueOf(this.q.f().D(this.p.q));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: Ib */
    public String getCreditCardNumber() {
        this.q.e().i();
        return this.q.f().O(this.p.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void Ic(String str) {
        if (!this.q.g()) {
            this.q.e().i();
            if (str == null) {
                this.q.f().n(this.p.j);
                return;
            } else {
                this.q.f().a(this.p.j, str);
                return;
            }
        }
        if (this.q.c()) {
            io.realm.internal.q qVarF = this.q.f();
            if (str == null) {
                qVarF.b().N(this.p.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.p.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: J4 */
    public Integer getShippingFee() {
        this.q.e().i();
        if (this.q.f().k(this.p.l)) {
            return null;
        }
        return Integer.valueOf((int) this.q.f().E(this.p.l));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void Jf(PhotoHistoryBillingAddress photoHistoryBillingAddress) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.q.e();
        if (!this.q.g()) {
            this.q.e().i();
            if (photoHistoryBillingAddress == 0) {
                this.q.f().J(this.p.f);
                return;
            } else {
                this.q.b(photoHistoryBillingAddress);
                this.q.f().i(this.p.f, ((io.realm.internal.o) photoHistoryBillingAddress).wd().f().T());
                return;
            }
        }
        if (this.q.c()) {
            if (this.q.d().contains("billingAddress")) {
                abstractC1490c0 = photoHistoryBillingAddress;
                return;
            }
            if (photoHistoryBillingAddress != 0) {
                boolean zWm = AbstractC1490c0.Wm(photoHistoryBillingAddress);
                abstractC1490c0 = photoHistoryBillingAddress;
                if (!zWm) {
                    abstractC1490c0 = (PhotoHistoryBillingAddress) m.Z0(photoHistoryBillingAddress, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.q.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.p.f);
            } else {
                this.q.b(abstractC1490c0);
                qVarF.b().L(this.p.f, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.q != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.p = (a) dVar.c();
        J<PhotoOrderHistory> j = new J<>(this);
        this.q = j;
        j.m(dVar.e());
        this.q.n(dVar.f());
        this.q.j(dVar.b());
        this.q.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: M8 */
    public String getPhotoPaymentMethodEnumValue() {
        this.q.e().i();
        return this.q.f().O(this.p.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void Pb(String str) {
        if (!this.q.g()) {
            this.q.e().i();
            if (str == null) {
                this.q.f().n(this.p.o);
                return;
            } else {
                this.q.f().a(this.p.o, str);
                return;
            }
        }
        if (this.q.c()) {
            io.realm.internal.q qVarF = this.q.f();
            if (str == null) {
                qVarF.b().N(this.p.o, qVarF.T(), true);
            } else {
                qVarF.b().O(this.p.o, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: R5 */
    public Integer getPaymentFee() {
        this.q.e().i();
        if (this.q.f().k(this.p.k)) {
            return null;
        }
        return Integer.valueOf((int) this.q.f().E(this.p.k));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void T4(Integer num) {
        if (!this.q.g()) {
            this.q.e().i();
            if (num == null) {
                this.q.f().n(this.p.m);
                return;
            } else {
                this.q.f().j(this.p.m, num.intValue());
                return;
            }
        }
        if (this.q.c()) {
            io.realm.internal.q qVarF = this.q.f();
            if (num == null) {
                qVarF.b().N(this.p.m, qVarF.T(), true);
            } else {
                qVarF.b().M(this.p.m, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: U4 */
    public Integer getNumberOfCd() {
        this.q.e().i();
        if (this.q.f().k(this.p.r)) {
            return null;
        }
        return Integer.valueOf((int) this.q.f().E(this.p.r));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void Vk(Integer num) {
        if (!this.q.g()) {
            this.q.e().i();
            if (num == null) {
                this.q.f().n(this.p.l);
                return;
            } else {
                this.q.f().j(this.p.l, num.intValue());
                return;
            }
        }
        if (this.q.c()) {
            io.realm.internal.q qVarF = this.q.f();
            if (num == null) {
                qVarF.b().N(this.p.l, qVarF.T(), true);
            } else {
                qVarF.b().M(this.p.l, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void Y6(Integer num) {
        if (!this.q.g()) {
            this.q.e().i();
            if (num == null) {
                this.q.f().n(this.p.k);
                return;
            } else {
                this.q.f().j(this.p.k, num.intValue());
                return;
            }
        }
        if (this.q.c()) {
            io.realm.internal.q qVarF = this.q.f();
            if (num == null) {
                qVarF.b().N(this.p.k, qVarF.T(), true);
            } else {
                qVarF.b().M(this.p.k, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void b3(String str) {
        if (!this.q.g()) {
            this.q.e().i();
            if (str == null) {
                this.q.f().n(this.p.h);
                return;
            } else {
                this.q.f().a(this.p.h, str);
                return;
            }
        }
        if (this.q.c()) {
            io.realm.internal.q qVarF = this.q.f();
            if (str == null) {
                qVarF.b().N(this.p.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.p.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void bc(String str) {
        if (!this.q.g()) {
            this.q.e().i();
            if (str == null) {
                this.q.f().n(this.p.p);
                return;
            } else {
                this.q.f().a(this.p.p, str);
                return;
            }
        }
        if (this.q.c()) {
            io.realm.internal.q qVarF = this.q.f();
            if (str == null) {
                qVarF.b().N(this.p.p, qVarF.T(), true);
            } else {
                qVarF.b().O(this.p.p, qVarF.T(), str, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void he(PhotoOrderItem photoOrderItem) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.q.e();
        if (!this.q.g()) {
            this.q.e().i();
            if (photoOrderItem == 0) {
                this.q.f().J(this.p.e);
                return;
            } else {
                this.q.b(photoOrderItem);
                this.q.f().i(this.p.e, ((io.realm.internal.o) photoOrderItem).wd().f().T());
                return;
            }
        }
        if (this.q.c()) {
            if (this.q.d().contains("item")) {
                abstractC1490c0 = photoOrderItem;
                return;
            }
            if (photoOrderItem != 0) {
                boolean zWm = AbstractC1490c0.Wm(photoOrderItem);
                abstractC1490c0 = photoOrderItem;
                if (!zWm) {
                    abstractC1490c0 = (PhotoOrderItem) m.Z0(photoOrderItem, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.q.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.p.e);
            } else {
                this.q.b(abstractC1490c0);
                qVarF.b().L(this.p.e, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void kc(PhotoHistoryShippingAddress photoHistoryShippingAddress) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.q.e();
        if (!this.q.g()) {
            this.q.e().i();
            if (photoHistoryShippingAddress == 0) {
                this.q.f().J(this.p.g);
                return;
            } else {
                this.q.b(photoHistoryShippingAddress);
                this.q.f().i(this.p.g, ((io.realm.internal.o) photoHistoryShippingAddress).wd().f().T());
                return;
            }
        }
        if (this.q.c()) {
            if (this.q.d().contains("shippingAddress")) {
                abstractC1490c0 = photoHistoryShippingAddress;
                return;
            }
            if (photoHistoryShippingAddress != 0) {
                boolean zWm = AbstractC1490c0.Wm(photoHistoryShippingAddress);
                abstractC1490c0 = photoHistoryShippingAddress;
                if (!zWm) {
                    abstractC1490c0 = (PhotoHistoryShippingAddress) m.Z0(photoHistoryShippingAddress, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.q.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.p.g);
            } else {
                this.q.b(abstractC1490c0);
                qVarF.b().L(this.p.g, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void ki(Integer num) {
        if (!this.q.g()) {
            this.q.e().i();
            if (num == null) {
                this.q.f().n(this.p.n);
                return;
            } else {
                this.q.f().j(this.p.n, num.intValue());
                return;
            }
        }
        if (this.q.c()) {
            io.realm.internal.q qVarF = this.q.f();
            if (num == null) {
                qVarF.b().N(this.p.n, qVarF.T(), true);
            } else {
                qVarF.b().M(this.p.n, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: m4 */
    public Integer getSubTotal() {
        this.q.e().i();
        if (this.q.f().k(this.p.m)) {
            return null;
        }
        return Integer.valueOf((int) this.q.f().E(this.p.m));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: md */
    public PhotoHistoryBillingAddress getBillingAddress() {
        this.q.e().i();
        if (this.q.f().N(this.p.f)) {
            return null;
        }
        return (PhotoHistoryBillingAddress) this.q.e().Q(PhotoHistoryBillingAddress.class, this.q.f().q(this.p.f), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: mk */
    public PhotoOrderItem getItem() {
        this.q.e().i();
        if (this.q.f().N(this.p.e)) {
            return null;
        }
        return (PhotoOrderItem) this.q.e().Q(PhotoOrderItem.class, this.q.f().q(this.p.e), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: ok */
    public String getDeliveryTimeBandName() {
        this.q.e().i();
        return this.q.f().O(this.p.o);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: t6 */
    public Integer getTotalAmount() {
        this.q.e().i();
        if (this.q.f().k(this.p.n)) {
            return null;
        }
        return Integer.valueOf((int) this.q.f().E(this.p.n));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: tk */
    public PhotoHistoryShippingAddress getShippingAddress() {
        this.q.e().i();
        if (this.q.f().N(this.p.g)) {
            return null;
        }
        return (PhotoHistoryShippingAddress) this.q.e().Q(PhotoHistoryShippingAddress.class, this.q.f().q(this.p.g), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void tm(Boolean bool) {
        if (!this.q.g()) {
            this.q.e().i();
            if (bool == null) {
                this.q.f().n(this.p.q);
                return;
            } else {
                this.q.f().x(this.p.q, bool.booleanValue());
                return;
            }
        }
        if (this.q.c()) {
            io.realm.internal.q qVarF = this.q.f();
            if (bool == null) {
                qVarF.b().N(this.p.q, qVarF.T(), true);
            } else {
                qVarF.b().I(this.p.q, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    /* JADX INFO: renamed from: v6 */
    public Boolean getDownloadExpiration() {
        this.q.e().i();
        if (this.q.f().k(this.p.s)) {
            return null;
        }
        return Boolean.valueOf(this.q.f().D(this.p.s));
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.q;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory, io.realm.InterfaceC1493c3
    public void z5(Boolean bool) {
        if (!this.q.g()) {
            this.q.e().i();
            if (bool == null) {
                this.q.f().n(this.p.s);
                return;
            } else {
                this.q.f().x(this.p.s, bool.booleanValue());
                return;
            }
        }
        if (this.q.c()) {
            io.realm.internal.q qVarF = this.q.f();
            if (bool == null) {
                qVarF.b().N(this.p.s, qVarF.T(), true);
            } else {
                qVarF.b().I(this.p.s, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }
}
