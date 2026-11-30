package al;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AnalyticsValue;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.data.model.AnalyticsKeys;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlfulfillment.data.model.FulfillmentOrderDiscount;
import com.disney.hkdlfulfillment.data.model.OrderStatus;
import com.disney.hkdlfulfillment.domain.entity.HKDLProductCatalog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jl.OrderDetailModel;
import jl.OrderProduct;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010 \u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lal/f;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "storeTypeKey", "d", "(Ljava/lang/String;)Ljava/lang/String;", "storeNameKey", "Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "orderStatus", "c", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlfulfillment/data/model/OrderStatus;)Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "Lal/g;", "e", "(Ljava/util/List;)Ljava/lang/String;", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "analyticsTracker", "Ljl/f;", "orderDetailModel", "storeCode", "Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;", "uiConfig", C4Constants.LogDomain.DEFAULT, "decimalPlace", C4Constants.LogDomain.DEFAULT, "g", "(Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Ljl/f;Ljava/lang/String;Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;Ljava/lang/Integer;)V", "Lcom/disney/hkdlfulfillment/domain/entity/HKDLProductCatalog;", "product", VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, "i", "(Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Lcom/disney/hkdlfulfillment/domain/entity/HKDLProductCatalog;Ljava/lang/String;Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;)V", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAnalyticsPageHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsPageHelper.kt\ncom/disney/hkdlfulfillment/analytices/AnalyticsPageHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n295#2,2:185\n1617#2,9:187\n1869#2:196\n1870#2:198\n1626#2:199\n827#2:200\n855#2,2:201\n295#2,2:204\n774#2:206\n865#2,2:207\n1#3:197\n1#3:203\n*S KotlinDebug\n*F\n+ 1 AnalyticsPageHelper.kt\ncom/disney/hkdlfulfillment/analytices/AnalyticsPageHelper\n*L\n47#1:185,2\n54#1:187,9\n54#1:196\n54#1:198\n54#1:199\n74#1:200\n74#1:201,2\n109#1:204,2\n181#1:206\n181#1:207,2\n54#1:197\n*E\n"})
public final class f {
    public static final f a = new f();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[OrderStatus.values().length];
            try {
                iArr[OrderStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrderStatus.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrderStatus.CANCELLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrderStatus.PAYMENT_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OrderStatus.PRODUCT_UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OrderStatus.MANUAL_REFUND_REQUESTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[OrderStatus.PAYMENT_PARTIALLY_FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[OrderStatus.ORDER_CANCEL_REQUESTED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[OrderStatus.ORDER_MANUAL_CANCEL_REQUESTED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[OrderStatus.REFUND_REQUESTED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[OrderStatus.REFUND_MANUAL_REQUESTED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            a = iArr;
        }
    }

    private f() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String c(String storeTypeKey, String storeNameKey, OrderStatus orderStatus) throws NoWhenBranchMatchedException {
        g gVar;
        g.Value valueB = new g.Value(null, 1, null).b(storeTypeKey);
        g.Value valueB2 = new g.Value(null, 1, null).b(storeNameKey);
        switch (a.a[orderStatus.ordinal()]) {
            case 1:
                gVar = g.a.b;
                break;
            case 2:
                gVar = g.C0001g.b;
                break;
            case 3:
                gVar = g.d.b;
                break;
            case 4:
                gVar = g.e.b;
                break;
            case 5:
                gVar = g.h.b;
                break;
            case 6:
                gVar = g.i.b;
                break;
            case 7:
                gVar = g.f.b;
                break;
            case 8:
                gVar = g.i.b;
                break;
            case 9:
                gVar = g.i.b;
                break;
            case 10:
                gVar = g.i.b;
                break;
            case 11:
                gVar = g.i.b;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return e(CollectionsKt.listOfNotNull(new g[]{g.k.b, g.b.b, valueB, valueB2, g.c.b, gVar}));
    }

    private final String d(String storeTypeKey) {
        return e(CollectionsKt.listOfNotNull(new g[]{g.k.b, new g.Value(null, 1, null).b(storeTypeKey), g.j.b}));
    }

    private final String e(List<? extends g> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((g) obj).getValue().length() > 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: al.d
            public final Object invoke(Object obj2) {
                return f.f((g) obj2);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence f(g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "it");
        return gVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence h(OrderProduct orderProduct) {
        Intrinsics.checkNotNullParameter(orderProduct, "it");
        return orderProduct.getProductCode();
    }

    public static /* synthetic */ void j(f fVar, AnalyticsTracker analyticsTracker, HKDLProductCatalog hKDLProductCatalog, String str, OnePlatformUiConfig onePlatformUiConfig, int i, Object obj) {
        if ((i & 2) != 0) {
            hKDLProductCatalog = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            onePlatformUiConfig = null;
        }
        fVar.i(analyticsTracker, hKDLProductCatalog, str, onePlatformUiConfig);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void g(AnalyticsTracker analyticsTracker, OrderDetailModel orderDetailModel, String storeCode, OnePlatformUiConfig uiConfig, Integer decimalPlace) throws NoWhenBranchMatchedException {
        OnePlatformListing onePlatformListing;
        AnalyticsKeys analyticsKeys;
        AnalyticsKeys analyticsKeys2;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        if (storeCode == null || orderDetailModel == null || orderDetailModel.getStatus() == OrderStatus.SUCCESS) {
            if (uiConfig == null || (listings = uiConfig.getListings()) == null) {
                onePlatformListing = null;
            } else {
                Iterator<T> it = listings.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((OnePlatformListing) next).getStoreCode(), storeCode));
                onePlatformListing = (OnePlatformListing) next;
            }
            if (orderDetailModel == null) {
                return;
            }
            String storeType = (onePlatformListing == null || (analyticsKeys2 = onePlatformListing.getAnalyticsKeys()) == null) ? null : analyticsKeys2.getStoreType();
            String storeName = (onePlatformListing == null || (analyticsKeys = onePlatformListing.getAnalyticsKeys()) == null) ? null : analyticsKeys.getStoreName();
            List<FulfillmentOrderDiscount> listH = orderDetailModel.h();
            ArrayList arrayList = new ArrayList();
            for (FulfillmentOrderDiscount fulfillmentOrderDiscount : listH) {
                Pair pair = fulfillmentOrderDiscount.getDiscountAmount() != null ? new Pair(fulfillmentOrderDiscount.getDiscountCode(), kl.g.t(fulfillmentOrderDiscount.getDiscountAmount().doubleValue(), decimalPlace)) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            String strC = c(storeType, storeName, orderDetailModel.getStatus());
            b.h hVar = b.h.c;
            String value = hVar.getValue();
            List<OrderProduct> listM = orderDetailModel.m();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listM) {
                if (!StringsKt.isBlank(((OrderProduct) obj).getProductCode())) {
                    arrayList2.add(obj);
                }
            }
            Pair pair2 = TuplesKt.to(value, b.h.d(hVar, onePlatformListing, CollectionsKt.joinToString$default(arrayList2, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: al.e
                public final Object invoke(Object obj2) {
                    return f.h((OrderProduct) obj2);
                }
            }, 31, (Object) null), String.valueOf(orderDetailModel.getItemCount()), orderDetailModel.getOrderId(), "0", null, orderDetailModel.getPrice(), arrayList, null, 288, null));
            b.c cVar = b.c.c;
            Pair pair3 = TuplesKt.to(cVar.getValue(), cVar.d(arrayList));
            String value2 = b.a.c.getValue();
            int size = orderDetailModel.h().size();
            String strT = kl.g.t(orderDetailModel.getOriginalPrice(), decimalPlace);
            String price = orderDetailModel.getPrice();
            Iterator<T> it2 = orderDetailModel.h().iterator();
            double dDoubleValue = 0.0d;
            while (it2.hasNext()) {
                Double discountAmount = ((FulfillmentOrderDiscount) it2.next()).getDiscountAmount();
                dDoubleValue += discountAmount != null ? discountAmount.doubleValue() : 0.0d;
            }
            analyticsTracker.trackPage(strC, MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair2, pair3, TuplesKt.to(value2, size + ":" + strT + ":" + price + ":" + dDoubleValue + ":" + dl.f.a(orderDetailModel.h(), orderDetailModel.getOriginalPrice())), storeCode != null ? TuplesKt.to(b.f.c.getValue(), storeName) : null})));
        }
    }

    public final void i(AnalyticsTracker analyticsTracker, HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig) {
        OnePlatformListing onePlatformListing;
        AnalyticsKeys analyticsKeys;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        if (uiConfig == null || (listings = uiConfig.getListings()) == null) {
            onePlatformListing = null;
        } else {
            Iterator<T> it = listings.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((OnePlatformListing) next).getId(), listingId));
            onePlatformListing = (OnePlatformListing) next;
        }
        String storeType = (onePlatformListing == null || (analyticsKeys = onePlatformListing.getAnalyticsKeys()) == null) ? null : analyticsKeys.getStoreType();
        String strD = d(storeType);
        Pair pair = storeType != null ? TuplesKt.to(b.f.c.getValue(), storeType) : null;
        b.d dVar = b.d.c;
        Pair pair2 = TuplesKt.to(dVar.getValue(), dVar.c(onePlatformListing, product));
        Pair pair3 = TuplesKt.to(b.g.c.getValue(), AnalyticsValue.HongKongDisneyLandPark);
        b.e eVar = b.e.c;
        analyticsTracker.trackPage(strD, MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair, pair2, pair3, TuplesKt.to(eVar.getValue(), eVar.c(onePlatformListing, product))})));
    }
}
