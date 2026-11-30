package com.disney.commerce.hkdlcommercelib.constants;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AnalyticsKey;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.commerce.hkdlcommercelib.models.ui.Item;
import com.disney.commerce.hkdlcommercelib.models.ui.ItemDetail;
import com.disney.commerce.hkdlcommercelib.models.ui.POIInfo;
import com.disney.hkdlcore.data.model.AnalyticsKeys;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformTab;
import com.disney.hkdlcore.data.model.TabAnalyticsKeys;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ya.m;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00122\u00020\u0001:\u0015\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001eB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t*\b\u0012\u0004\u0012\u00020\u00030\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0014\u001f !\"#$%&'()*+,-./012¨\u00063"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", C4Constants.LogDomain.DEFAULT, "value", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "removeLastPipe", C4Constants.LogDomain.DEFAULT, "PageDetailName", "Location", "Park", "ReturnTime", "BookingWindow", "OneSourceId", "FoodCategory", "ProductsString", "Companion", "CartValue", "CartView", "CartItems", "DiscountCode", "LinkCategory", "PaymentMethod", "OfferApplyResult", "OfferAppliedCount", "OfferMode", "VoucherMethod", "VoucherResult", "GuestCount", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$BookingWindow;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$CartItems;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$CartValue;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$CartView;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$DiscountCode;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$FoodCategory;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$GuestCount;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$LinkCategory;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$Location;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$OfferAppliedCount;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$OfferApplyResult;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$OfferMode;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$OneSourceId;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$PageDetailName;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$Park;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$PaymentMethod;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$ProductsString;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$ReturnTime;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$VoucherMethod;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$VoucherResult;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class AnalyticsKey {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$BookingWindow;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class BookingWindow extends AnalyticsKey {
        public static final int $stable = 0;
        public static final BookingWindow INSTANCE = new BookingWindow();

        private BookingWindow() {
            super("booking.window", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$CartItems;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class CartItems extends AnalyticsKey {
        public static final int $stable = 0;
        public static final CartItems INSTANCE = new CartItems();

        private CartItems() {
            super("cartitems", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$CartValue;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class CartValue extends AnalyticsKey {
        public static final int $stable = 0;
        public static final CartValue INSTANCE = new CartValue();

        private CartValue() {
            super("cart.value", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$CartView;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class CartView extends AnalyticsKey {
        public static final int $stable = 0;
        public static final CartView INSTANCE = new CartView();

        private CartView() {
            super("cartview", null);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getPoiCodeContextData", C4Constants.LogDomain.DEFAULT, "listingItemConfig", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "productCatalog", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getPoiCodeContextData(OnePlatformListing listingItemConfig, HKDLProductCatalog productCatalog) {
            POIInfo pOIInfo;
            Item item;
            ItemDetail itemDetail;
            String poiCode = null;
            String storeCode = listingItemConfig != null ? listingItemConfig.getStoreCode() : null;
            List<Item> items = productCatalog != null ? productCatalog.getItems() : null;
            List<POIInfo> poiList = (items == null || (item = (Item) CollectionsKt.firstOrNull(items)) == null || (itemDetail = item.getItemDetail()) == null) ? null : itemDetail.getPoiList();
            if (poiList != null && (pOIInfo = (POIInfo) CollectionsKt.firstOrNull(poiList)) != null) {
                poiCode = pOIInfo.getPoiCode();
            }
            if (storeCode == null || StringsKt.isBlank(storeCode)) {
                return ((items == null || items.size() != 1 || poiList == null || poiList.size() != 1 || poiCode == null) && poiCode == null) ? "0" : poiCode;
            }
            return storeCode;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u001a\u0010\u0006\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b\u0018\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$DiscountCode;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "getContextData", C4Constants.LogDomain.DEFAULT, "discountCodeAndAmountPairList", C4Constants.LogDomain.DEFAULT, "Lkotlin/Pair;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DiscountCode extends AnalyticsKey {
        public static final int $stable = 0;
        public static final DiscountCode INSTANCE = new DiscountCode();

        private DiscountCode() {
            super("discount.code", null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence getContextData$lambda$0(Pair pair) {
            Intrinsics.checkNotNullParameter(pair, "<destruct>");
            return ((String) pair.component1()) + ":" + ((String) pair.component2());
        }

        public final String getContextData(List<Pair<String, String>> discountCodeAndAmountPairList) {
            if (discountCodeAndAmountPairList == null) {
                return null;
            }
            return CollectionsKt.joinToString$default(discountCodeAndAmountPairList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: lk.a
                public final Object invoke(Object obj) {
                    return AnalyticsKey.DiscountCode.getContextData$lambda$0((Pair) obj);
                }
            }, 31, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$FoodCategory;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "getContextData", C4Constants.LogDomain.DEFAULT, "listingItemConfig", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "productTag", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nAnalyticsKey.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsKey.kt\ncom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$FoodCategory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n295#2,2:180\n*S KotlinDebug\n*F\n+ 1 AnalyticsKey.kt\ncom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$FoodCategory\n*L\n49#1:180,2\n*E\n"})
    public static final class FoodCategory extends AnalyticsKey {
        public static final int $stable = 0;
        public static final FoodCategory INSTANCE = new FoodCategory();

        private FoodCategory() {
            super("food.category", null);
        }

        public final String getContextData(OnePlatformListing listingItemConfig, String productTag) {
            List<OnePlatformTab> tabs;
            Object next;
            TabAnalyticsKeys analyticsKeys;
            String tabName;
            Intrinsics.checkNotNullParameter(productTag, "productTag");
            if (listingItemConfig == null || (tabs = listingItemConfig.getTabs()) == null) {
                return C4Constants.LogDomain.DEFAULT;
            }
            Iterator<T> it = tabs.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((OnePlatformTab) next).getProductTag(), productTag));
            OnePlatformTab onePlatformTab = (OnePlatformTab) next;
            return (onePlatformTab == null || (analyticsKeys = onePlatformTab.getAnalyticsKeys()) == null || (tabName = analyticsKeys.getTabName()) == null) ? C4Constants.LogDomain.DEFAULT : tabName;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$GuestCount;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class GuestCount extends AnalyticsKey {
        public static final int $stable = 0;
        public static final GuestCount INSTANCE = new GuestCount();

        private GuestCount() {
            super("mo.guestcount", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$LinkCategory;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class LinkCategory extends AnalyticsKey {
        public static final int $stable = 0;
        public static final LinkCategory INSTANCE = new LinkCategory();

        private LinkCategory() {
            super("link.category", null);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$Location;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "getContextData", C4Constants.LogDomain.DEFAULT, "listingItemConfig", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "productCatalog", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Location extends AnalyticsKey {
        public static final int $stable = 0;
        public static final Location INSTANCE = new Location();

        private Location() {
            super("location", null);
        }

        public final String getContextData(OnePlatformListing listingItemConfig, HKDLProductCatalog productCatalog) {
            return AnalyticsKey.INSTANCE.getPoiCodeContextData(listingItemConfig, productCatalog);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$OfferAppliedCount;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class OfferAppliedCount extends AnalyticsKey {
        public static final int $stable = 0;
        public static final OfferAppliedCount INSTANCE = new OfferAppliedCount();

        private OfferAppliedCount() {
            super("mo.offer.applied.count", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$OfferApplyResult;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class OfferApplyResult extends AnalyticsKey {
        public static final int $stable = 0;
        public static final OfferApplyResult INSTANCE = new OfferApplyResult();

        private OfferApplyResult() {
            super("mo.offer.apply.result", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$OfferMode;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class OfferMode extends AnalyticsKey {
        public static final int $stable = 0;
        public static final OfferMode INSTANCE = new OfferMode();

        private OfferMode() {
            super("mo.offer.mode", null);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$OneSourceId;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "getContextData", C4Constants.LogDomain.DEFAULT, "listingItemConfig", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "productCatalog", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class OneSourceId extends AnalyticsKey {
        public static final int $stable = 0;
        public static final OneSourceId INSTANCE = new OneSourceId();

        private OneSourceId() {
            super("onesourceid", null);
        }

        public static /* synthetic */ String getContextData$default(OneSourceId oneSourceId, OnePlatformListing onePlatformListing, HKDLProductCatalog hKDLProductCatalog, int i, Object obj) {
            if ((i & 2) != 0) {
                hKDLProductCatalog = null;
            }
            return oneSourceId.getContextData(onePlatformListing, hKDLProductCatalog);
        }

        public final String getContextData(OnePlatformListing listingItemConfig, HKDLProductCatalog productCatalog) {
            return AnalyticsKey.INSTANCE.getPoiCodeContextData(listingItemConfig, productCatalog);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$PageDetailName;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class PageDetailName extends AnalyticsKey {
        public static final int $stable = 0;
        public static final PageDetailName INSTANCE = new PageDetailName();

        private PageDetailName() {
            super("page.detailname", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$Park;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Park extends AnalyticsKey {
        public static final int $stable = 0;
        public static final Park INSTANCE = new Park();

        private Park() {
            super("park", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$PaymentMethod;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class PaymentMethod extends AnalyticsKey {
        public static final int $stable = 0;
        public static final PaymentMethod INSTANCE = new PaymentMethod();

        private PaymentMethod() {
            super("paymentmethod", null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jx\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0010\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$ProductsString;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "getContextData", C4Constants.LogDomain.DEFAULT, "listingItemConfig", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "productCode", "unitsGetting", "eVar15", "eVar17", "eVar20", "totalPrice", "discountDisplayList", C4Constants.LogDomain.DEFAULT, "Lkotlin/Pair;", "eVar67", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nAnalyticsKey.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsKey.kt\ncom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$ProductsString\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
    public static final class ProductsString extends AnalyticsKey {
        public static final int $stable = 0;
        public static final ProductsString INSTANCE = new ProductsString();

        private ProductsString() {
            super("&&products", null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String getContextData$default(ProductsString productsString, OnePlatformListing onePlatformListing, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, int i, Object obj) {
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                str4 = null;
            }
            if ((i & 32) != 0) {
                str5 = "new";
            }
            if ((i & 128) != 0) {
                list = null;
            }
            if ((i & 256) != 0) {
                str7 = "Regular";
            }
            return productsString.getContextData(onePlatformListing, str, str2, str3, str4, str5, str6, list, str7);
        }

        public final String getContextData(OnePlatformListing listingItemConfig, String productCode, String unitsGetting, String eVar15, String eVar17, String eVar20, String totalPrice, List<Pair<String, String>> discountDisplayList, String eVar67) {
            String storeType;
            AnalyticsKeys analyticsKeys;
            AnalyticsKeys analyticsKeys2;
            Intrinsics.checkNotNullParameter(eVar20, "eVar20");
            Intrinsics.checkNotNullParameter(eVar67, "eVar67");
            if (listingItemConfig == null || (analyticsKeys2 = listingItemConfig.getAnalyticsKeys()) == null || (storeType = analyticsKeys2.getStoreType()) == null) {
                storeType = C4Constants.LogDomain.DEFAULT;
            }
            List<Pair<String, String>> list = discountDisplayList;
            return CollectionsKt.joinToString$default(removeLastPipe(CollectionsKt.listOfNotNull(new String[]{"&&products = ", ((listingItemConfig == null || (analyticsKeys = listingItemConfig.getAnalyticsKeys()) == null) ? null : analyticsKeys.getStoreType()) != null ? storeType + ";" : null, m.b(productCode) ? productCode + ";" : null, m.b(unitsGetting) ? unitsGetting + ";" : null, m.b(totalPrice) ? totalPrice + ";" : null, m.b(eVar15) ? "eVar15=" + eVar15 + "|" : null, m.b(eVar17) ? "eVar17=" + eVar17 + "|" : null, m.b(eVar20) ? "eVar20=" + eVar20 + "|" : null, !(list == null || list.isEmpty()) ? "eVar21=" + DiscountCode.INSTANCE.getContextData(discountDisplayList) + "|" : null, m.b(eVar67) ? "eVar67=" + eVar67 + "|" : null})), C4Constants.LogDomain.DEFAULT, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$ReturnTime;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ReturnTime extends AnalyticsKey {
        public static final int $stable = 0;
        public static final ReturnTime INSTANCE = new ReturnTime();

        private ReturnTime() {
            super("return.time", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$VoucherMethod;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class VoucherMethod extends AnalyticsKey {
        public static final int $stable = 0;
        public static final VoucherMethod INSTANCE = new VoucherMethod();

        private VoucherMethod() {
            super("mo.voucher.method", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey$VoucherResult;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsKey;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class VoucherResult extends AnalyticsKey {
        public static final int $stable = 0;
        public static final VoucherResult INSTANCE = new VoucherResult();

        private VoucherResult() {
            super("mo.voucher.result", null);
        }
    }

    public /* synthetic */ AnalyticsKey(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getValue() {
        return this.value;
    }

    public final List<String> removeLastPipe(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return list;
        }
        List<String> mutableList = CollectionsKt.toMutableList(list);
        int lastIndex = CollectionsKt.getLastIndex(mutableList);
        String str = mutableList.get(lastIndex);
        if (StringsKt.endsWith$default(str, "|", false, 2, (Object) null)) {
            mutableList.set(lastIndex, StringsKt.removeSuffix(str, "|"));
        }
        return mutableList;
    }

    private AnalyticsKey(String str) {
        this.value = str;
    }
}
