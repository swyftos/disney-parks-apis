package com.disney.commerce.hkdlcommercelib.utilities;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.commerce.hkdlcommercelib.constants.AnalyticsAction;
import com.disney.commerce.hkdlcommercelib.constants.AnalyticsKey;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PriceVoucher;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PricesCalculateData;
import com.disney.commerce.hkdlcommercelib.extensions.CoreXKt;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.data.model.AnalyticsKeys;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.data.model.PoiLocationConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ya.m;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\tJ*\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ4\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\tJ\"\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ*\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJC\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001bJ;\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001dJE\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010!JE\u0010\"\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010!J,\u0010#\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010$\u001a\u0004\u0018\u00010\tJ\"\u0010%\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ;\u0010&\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001dJ;\u0010'\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001dJ*\u0010(\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010)\u001a\u00020*2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0016\u0010+\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\tJ\u001a\u0010,\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.J\u0016\u0010/\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u001aJ\u000e\u00101\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u00102\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u000fJ\u000e\u00104\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J)\u00105\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u00106\u001a\u00020\u000f¢\u0006\u0002\u00107¨\u00068"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/utilities/AnalyticsActionHelper;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "trackActionOnClickConfirmVoucher", C4Constants.LogDomain.DEFAULT, "analyticsTracker", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, C4Constants.LogDomain.DEFAULT, "uiConfig", "Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;", "discountListDisplayString", "trackActionOnClickApplyVoucher", VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL, C4Constants.LogDomain.DEFAULT, "trackActionOnClickCheckoutButton", "paymentMethodName", "guestCount", "trackActionOnClickUseVoucher", "trackActionOnClickPaymentMethod", "trackActionOnClickCheckoutElement", "action", "product", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "decimalPlace", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;Ljava/lang/String;Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;Ljava/lang/Integer;)V", "trackActionOnClickProductListUpdateItem", "(Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;Ljava/lang/String;Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;Ljava/lang/Integer;)V", "trackActionOnClickProductListBuyNow", "poiLocationConfig", "Lcom/disney/hkdlcore/data/model/PoiLocationConfig;", "(Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;Ljava/lang/String;Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;Lcom/disney/hkdlcore/data/model/PoiLocationConfig;Ljava/lang/Integer;)V", "trackActionOnClickProductListAddToBasket", "trackActionOnClickProductListCategoryTab", "tabName", "trackActionOnClickProductListViewBasket", "trackActionOnClickProductListSelectButton", "trackActionOnClickProductListPlusButton", "trackActionCheckout", "analyticsAction", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction;", "trackActionCheckoutOnClickPreferences", "trackActionOnOfferApplySuccess", "pricesCalculateData", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;", "trackActionOnOfferRemovedCount", "removedDiscountCount", "trackActionOnClickVoucher", "trackActionOnClickChangeToVoucherPopUp", "isConfirmed", "trackActionOnClickVoucherManualInput", "trackActionOnVoucherScan", "isSuccess", "(Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Ljava/lang/Boolean;Z)V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAnalyticsActionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsActionHelper.kt\ncom/disney/commerce/hkdlcommercelib/utilities/AnalyticsActionHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,731:1\n295#2,2:732\n295#2,2:734\n295#2,2:736\n295#2,2:739\n295#2,2:741\n295#2,2:743\n295#2,2:745\n295#2,2:747\n295#2,2:749\n295#2,2:751\n295#2,2:753\n295#2,2:755\n295#2,2:757\n1#3:738\n*S KotlinDebug\n*F\n+ 1 AnalyticsActionHelper.kt\ncom/disney/commerce/hkdlcommercelib/utilities/AnalyticsActionHelper\n*L\n27#1:732,2\n56#1:734,2\n91#1:736,2\n129#1:739,2\n157#1:741,2\n188#1:743,2\n227#1:745,2\n269#1:747,2\n328#1:749,2\n418#1:751,2\n455#1:753,2\n512#1:755,2\n569#1:757,2\n*E\n"})
public final class AnalyticsActionHelper {
    public static final int $stable = 0;
    public static final AnalyticsActionHelper INSTANCE = new AnalyticsActionHelper();

    private AnalyticsActionHelper() {
    }

    public static /* synthetic */ void trackActionOnOfferApplySuccess$default(AnalyticsActionHelper analyticsActionHelper, AnalyticsTracker analyticsTracker, PricesCalculateData pricesCalculateData, int i, Object obj) {
        if ((i & 2) != 0) {
            pricesCalculateData = null;
        }
        analyticsActionHelper.trackActionOnOfferApplySuccess(analyticsTracker, pricesCalculateData);
    }

    public static /* synthetic */ void trackActionOnVoucherScan$default(AnalyticsActionHelper analyticsActionHelper, AnalyticsTracker analyticsTracker, Boolean bool, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        analyticsActionHelper.trackActionOnVoucherScan(analyticsTracker, bool, z);
    }

    public final void trackActionCheckout(AnalyticsTracker analyticsTracker, AnalyticsAction analyticsAction, OnePlatformUiConfig uiConfig, String listingId) {
        OnePlatformListing onePlatformListing;
        AnalyticsKeys analyticsKeys;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(analyticsAction, "analyticsAction");
        String value = analyticsAction.getValue();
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
        String storeName = (onePlatformListing == null || (analyticsKeys = onePlatformListing.getAnalyticsKeys()) == null) ? null : analyticsKeys.getStoreName();
        String storeCode = onePlatformListing != null ? onePlatformListing.getStoreCode() : null;
        Pair pair = TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), storeName);
        if (storeName == null) {
            pair = null;
        }
        Pair pair2 = TuplesKt.to(AnalyticsKey.OneSourceId.INSTANCE.getValue(), storeCode);
        if (storeCode == null) {
            pair2 = null;
        }
        analyticsTracker.trackAction(null, value, MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair, pair2})));
    }

    public final void trackActionCheckoutOnClickPreferences(AnalyticsTracker analyticsTracker, String guestCount) {
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(guestCount, "guestCount");
        analyticsTracker.trackAction(null, "numberOfGuestsSelected", MapsKt.toMap(CollectionsKt.listOfNotNull(TuplesKt.to(AnalyticsKey.GuestCount.INSTANCE.getValue(), guestCount))));
    }

    public final void trackActionOnClickApplyVoucher(AnalyticsTracker analyticsTracker, String listingId, OnePlatformUiConfig uiConfig, boolean isManual) {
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
        String value = AnalyticsKey.LinkCategory.INSTANCE.getValue();
        if (storeType == null) {
            storeType = C4Constants.LogDomain.DEFAULT;
        }
        analyticsTracker.trackAction(null, "Apply Voucher", MapsKt.toMap(CollectionsKt.listOfNotNull(TuplesKt.to(value, storeType + (isManual ? "Manual" : "Scan")))));
    }

    public final void trackActionOnClickChangeToVoucherPopUp(AnalyticsTracker analyticsTracker, boolean isConfirmed) {
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        analyticsTracker.trackAction(null, isConfirmed ? "voucherModeConfirm" : "voucherModeCancel", MapsKt.toMap(CollectionsKt.listOfNotNull(TuplesKt.to(AnalyticsKey.OfferMode.INSTANCE.getValue(), isConfirmed ? "voucher" : "discount"))));
    }

    public final void trackActionOnClickCheckoutButton(AnalyticsTracker analyticsTracker, String listingId, OnePlatformUiConfig uiConfig, String paymentMethodName, String guestCount) {
        OnePlatformListing onePlatformListing;
        AnalyticsKeys analyticsKeys;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(paymentMethodName, "paymentMethodName");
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
        String storeName = (onePlatformListing == null || (analyticsKeys = onePlatformListing.getAnalyticsKeys()) == null) ? null : analyticsKeys.getStoreName();
        String storeCode = onePlatformListing != null ? onePlatformListing.getStoreCode() : null;
        Pair pair = TuplesKt.to(AnalyticsKey.PaymentMethod.INSTANCE.getValue(), paymentMethodName);
        if (paymentMethodName.length() <= 0) {
            pair = null;
        }
        Pair pair2 = TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), storeName);
        Pair pair3 = TuplesKt.to(AnalyticsKey.OneSourceId.INSTANCE.getValue(), onePlatformListing != null ? onePlatformListing.getStoreCode() : null);
        if (storeCode == null || !m.b(storeCode)) {
            pair3 = null;
        }
        Pair pair4 = TuplesKt.to(AnalyticsKey.GuestCount.INSTANCE.getValue(), guestCount);
        if (!m.b(guestCount)) {
            pair4 = null;
        }
        analyticsTracker.trackAction(null, "checkout", MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair, pair2, pair3, pair4})));
    }

    public final void trackActionOnClickCheckoutElement(String action, AnalyticsTracker analyticsTracker, HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig, Integer decimalPlace) {
        OnePlatformListing onePlatformListing;
        AnalyticsKeys analyticsKeys;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(action, "action");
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
        Pair pair = TuplesKt.to(AnalyticsKey.LinkCategory.INSTANCE.getValue(), (storeType == null ? C4Constants.LogDomain.DEFAULT : storeType) + "checkout");
        Pair pair2 = storeType != null ? TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), storeType) : null;
        AnalyticsKey.ProductsString productsString = AnalyticsKey.ProductsString.INSTANCE;
        analyticsTracker.trackAction(null, action, MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair, pair2, TuplesKt.to(productsString.getValue(), AnalyticsKey.ProductsString.getContextData$default(productsString, onePlatformListing, product != null ? product.getProductCode() : null, "1", null, null, null, product != null ? CoreXKt.toHKD(product.getUnitPrice(), decimalPlace) : null, null, null, 288, null))})));
    }

    public final void trackActionOnClickConfirmVoucher(AnalyticsTracker analyticsTracker, String listingId, OnePlatformUiConfig uiConfig, String discountListDisplayString) {
        OnePlatformListing onePlatformListing;
        AnalyticsKeys analyticsKeys;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(discountListDisplayString, "discountListDisplayString");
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
        String value = AnalyticsKey.LinkCategory.INSTANCE.getValue();
        if (storeType == null) {
            storeType = C4Constants.LogDomain.DEFAULT;
        }
        analyticsTracker.trackAction(null, "ApplyPromo", MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{TuplesKt.to(value, storeType + "promo"), TuplesKt.to(AnalyticsKey.DiscountCode.INSTANCE.getValue(), discountListDisplayString)})));
    }

    public final void trackActionOnClickPaymentMethod(AnalyticsTracker analyticsTracker, String paymentMethodName, String listingId, OnePlatformUiConfig uiConfig) {
        OnePlatformListing onePlatformListing;
        AnalyticsKeys analyticsKeys;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(paymentMethodName, "paymentMethodName");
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
        analyticsTracker.trackAction(null, "paymentMethodSelected", MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), (onePlatformListing == null || (analyticsKeys = onePlatformListing.getAnalyticsKeys()) == null) ? null : analyticsKeys.getStoreName()), TuplesKt.to(AnalyticsKey.PaymentMethod.INSTANCE.getValue(), paymentMethodName)})));
    }

    public final void trackActionOnClickProductListAddToBasket(AnalyticsTracker analyticsTracker, HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig, PoiLocationConfig poiLocationConfig, Integer decimalPlace) {
        OnePlatformListing onePlatformListing;
        Pair pair;
        List<String> productTag;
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
        String str = (product == null || (productTag = product.getProductTag()) == null) ? null : (String) CollectionsKt.firstOrNull(productTag);
        String name = poiLocationConfig != null ? poiLocationConfig.getName() : null;
        String value = AnalyticsKey.LinkCategory.INSTANCE.getValue();
        if (storeType == null) {
            storeType = C4Constants.LogDomain.DEFAULT;
        }
        Pair pair2 = TuplesKt.to(value, storeType + "listing");
        AnalyticsKey.OneSourceId oneSourceId = AnalyticsKey.OneSourceId.INSTANCE;
        Pair pair3 = TuplesKt.to(oneSourceId.getValue(), AnalyticsKey.OneSourceId.getContextData$default(oneSourceId, onePlatformListing, null, 2, null));
        Pair pair4 = TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), name);
        if (name == null) {
            pair4 = null;
        }
        AnalyticsKey.ProductsString productsString = AnalyticsKey.ProductsString.INSTANCE;
        Pair pair5 = pair4;
        Pair pair6 = TuplesKt.to(productsString.getValue(), AnalyticsKey.ProductsString.getContextData$default(productsString, onePlatformListing, product != null ? product.getProductCode() : null, "1", null, null, null, product != null ? CoreXKt.toHKD(product.getUnitPrice(), decimalPlace) : null, null, null, 288, null));
        if (str == null || !product.isProductTypeFood()) {
            pair = null;
        } else {
            AnalyticsKey.FoodCategory foodCategory = AnalyticsKey.FoodCategory.INSTANCE;
            pair = TuplesKt.to(foodCategory.getValue(), foodCategory.getContextData(onePlatformListing, str));
        }
        analyticsTracker.trackAction(null, "addToBasket", MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair2, pair3, pair5, pair6, pair})));
    }

    public final void trackActionOnClickProductListBuyNow(AnalyticsTracker analyticsTracker, HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig, PoiLocationConfig poiLocationConfig, Integer decimalPlace) {
        OnePlatformListing onePlatformListing;
        Pair pair;
        List<String> productTag;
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
        String str = (product == null || (productTag = product.getProductTag()) == null) ? null : (String) CollectionsKt.firstOrNull(productTag);
        String name = poiLocationConfig != null ? poiLocationConfig.getName() : null;
        String value = AnalyticsKey.LinkCategory.INSTANCE.getValue();
        if (storeType == null) {
            storeType = C4Constants.LogDomain.DEFAULT;
        }
        Pair pair2 = TuplesKt.to(value, storeType + "listing");
        AnalyticsKey.OneSourceId oneSourceId = AnalyticsKey.OneSourceId.INSTANCE;
        Pair pair3 = TuplesKt.to(oneSourceId.getValue(), AnalyticsKey.OneSourceId.getContextData$default(oneSourceId, onePlatformListing, null, 2, null));
        Pair pair4 = TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), name);
        if (name == null) {
            pair4 = null;
        }
        AnalyticsKey.ProductsString productsString = AnalyticsKey.ProductsString.INSTANCE;
        Pair pair5 = pair4;
        Pair pair6 = TuplesKt.to(productsString.getValue(), AnalyticsKey.ProductsString.getContextData$default(productsString, onePlatformListing, product != null ? product.getProductCode() : null, "1", null, null, null, product != null ? CoreXKt.toHKD(product.getUnitPrice(), decimalPlace) : null, null, null, 288, null));
        if (str == null || !product.isProductTypeFood()) {
            pair = null;
        } else {
            AnalyticsKey.FoodCategory foodCategory = AnalyticsKey.FoodCategory.INSTANCE;
            pair = TuplesKt.to(foodCategory.getValue(), foodCategory.getContextData(onePlatformListing, str));
        }
        analyticsTracker.trackAction(null, "buyNow", MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair2, pair3, pair5, pair6, pair})));
    }

    public final void trackActionOnClickProductListCategoryTab(AnalyticsTracker analyticsTracker, String listingId, OnePlatformUiConfig uiConfig, String tabName) {
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        analyticsTracker.trackAction(null, C4Replicator.REPLICATOR_OPTION_FILTER + (tabName != null ? StringsKt.replace$default(tabName, " ", C4Constants.LogDomain.DEFAULT, false, 4, (Object) null) : null));
    }

    public final void trackActionOnClickProductListPlusButton(AnalyticsTracker analyticsTracker, HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig, Integer decimalPlace) {
        OnePlatformListing onePlatformListing;
        Pair pair;
        List<String> productTag;
        AnalyticsKeys analyticsKeys;
        AnalyticsKeys analyticsKeys2;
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
        String storeType = (onePlatformListing == null || (analyticsKeys2 = onePlatformListing.getAnalyticsKeys()) == null) ? null : analyticsKeys2.getStoreType();
        String storeName = (onePlatformListing == null || (analyticsKeys = onePlatformListing.getAnalyticsKeys()) == null) ? null : analyticsKeys.getStoreName();
        String str = (product == null || (productTag = product.getProductTag()) == null) ? null : (String) CollectionsKt.firstOrNull(productTag);
        String value = AnalyticsKey.LinkCategory.INSTANCE.getValue();
        if (storeType == null) {
            storeType = C4Constants.LogDomain.DEFAULT;
        }
        Pair pair2 = TuplesKt.to(value, storeType + "listing");
        AnalyticsKey.OneSourceId oneSourceId = AnalyticsKey.OneSourceId.INSTANCE;
        Pair pair3 = TuplesKt.to(oneSourceId.getValue(), AnalyticsKey.OneSourceId.getContextData$default(oneSourceId, onePlatformListing, null, 2, null));
        Pair pair4 = storeName != null ? TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), storeName) : null;
        String str2 = str;
        AnalyticsKey.ProductsString productsString = AnalyticsKey.ProductsString.INSTANCE;
        Pair pair5 = TuplesKt.to(productsString.getValue(), AnalyticsKey.ProductsString.getContextData$default(productsString, onePlatformListing, product != null ? product.getProductCode() : null, "1", null, null, null, product != null ? CoreXKt.toHKD(product.getUnitPrice(), decimalPlace) : null, null, null, 288, null));
        if (str2 == null || !product.isProductTypeFood()) {
            pair = null;
        } else {
            AnalyticsKey.FoodCategory foodCategory = AnalyticsKey.FoodCategory.INSTANCE;
            pair = TuplesKt.to(foodCategory.getValue(), foodCategory.getContextData(onePlatformListing, str2));
        }
        analyticsTracker.trackAction(null, "plusButton", MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair2, pair3, pair4, pair5, pair})));
    }

    public final void trackActionOnClickProductListSelectButton(AnalyticsTracker analyticsTracker, HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig, Integer decimalPlace) {
        OnePlatformListing onePlatformListing;
        Pair pair;
        List<String> productTag;
        AnalyticsKeys analyticsKeys;
        AnalyticsKeys analyticsKeys2;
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
        String storeType = (onePlatformListing == null || (analyticsKeys2 = onePlatformListing.getAnalyticsKeys()) == null) ? null : analyticsKeys2.getStoreType();
        String storeName = (onePlatformListing == null || (analyticsKeys = onePlatformListing.getAnalyticsKeys()) == null) ? null : analyticsKeys.getStoreName();
        String str = (product == null || (productTag = product.getProductTag()) == null) ? null : (String) CollectionsKt.firstOrNull(productTag);
        String value = AnalyticsKey.LinkCategory.INSTANCE.getValue();
        if (storeType == null) {
            storeType = C4Constants.LogDomain.DEFAULT;
        }
        Pair pair2 = TuplesKt.to(value, storeType + "listing");
        AnalyticsKey.OneSourceId oneSourceId = AnalyticsKey.OneSourceId.INSTANCE;
        Pair pair3 = TuplesKt.to(oneSourceId.getValue(), AnalyticsKey.OneSourceId.getContextData$default(oneSourceId, onePlatformListing, null, 2, null));
        Pair pair4 = storeName != null ? TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), storeName) : null;
        String str2 = str;
        AnalyticsKey.ProductsString productsString = AnalyticsKey.ProductsString.INSTANCE;
        Pair pair5 = TuplesKt.to(productsString.getValue(), AnalyticsKey.ProductsString.getContextData$default(productsString, onePlatformListing, product != null ? product.getProductCode() : null, "1", null, null, null, product != null ? CoreXKt.toHKD(product.getUnitPrice(), decimalPlace) : null, null, null, 288, null));
        if (str2 == null || !product.isProductTypeFood()) {
            pair = null;
        } else {
            AnalyticsKey.FoodCategory foodCategory = AnalyticsKey.FoodCategory.INSTANCE;
            pair = TuplesKt.to(foodCategory.getValue(), foodCategory.getContextData(onePlatformListing, str2));
        }
        analyticsTracker.trackAction(null, "select", MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair2, pair3, pair4, pair5, pair})));
    }

    public final void trackActionOnClickProductListUpdateItem(AnalyticsTracker analyticsTracker, HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig, Integer decimalPlace) {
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
        Pair pair = TuplesKt.to(AnalyticsKey.LinkCategory.INSTANCE.getValue(), (storeType == null ? C4Constants.LogDomain.DEFAULT : storeType) + "listing");
        Pair pair2 = storeType != null ? TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), storeType) : null;
        AnalyticsKey.ProductsString productsString = AnalyticsKey.ProductsString.INSTANCE;
        analyticsTracker.trackAction(null, "Update", MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair, pair2, TuplesKt.to(productsString.getValue(), AnalyticsKey.ProductsString.getContextData$default(productsString, onePlatformListing, product != null ? product.getProductCode() : null, "1", null, null, null, product != null ? CoreXKt.toHKD(product.getUnitPrice(), decimalPlace) : null, null, null, 288, null))})));
    }

    public final void trackActionOnClickProductListViewBasket(AnalyticsTracker analyticsTracker, String listingId, OnePlatformUiConfig uiConfig) {
        OnePlatformListing onePlatformListing;
        AnalyticsKeys analyticsKeys;
        AnalyticsKeys analyticsKeys2;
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
        String storeType = (onePlatformListing == null || (analyticsKeys2 = onePlatformListing.getAnalyticsKeys()) == null) ? null : analyticsKeys2.getStoreType();
        String storeName = (onePlatformListing == null || (analyticsKeys = onePlatformListing.getAnalyticsKeys()) == null) ? null : analyticsKeys.getStoreName();
        String value = AnalyticsKey.LinkCategory.INSTANCE.getValue();
        if (storeType == null) {
            storeType = C4Constants.LogDomain.DEFAULT;
        }
        Pair pair = TuplesKt.to(value, storeType + "listing");
        AnalyticsKey.OneSourceId oneSourceId = AnalyticsKey.OneSourceId.INSTANCE;
        Pair pair2 = TuplesKt.to(oneSourceId.getValue(), AnalyticsKey.OneSourceId.getContextData$default(oneSourceId, onePlatformListing, null, 2, null));
        Pair pair3 = TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), storeName);
        if (!m.b(storeName)) {
            pair3 = null;
        }
        analyticsTracker.trackAction(null, "viewBasket", MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair, pair2, pair3})));
    }

    public final void trackActionOnClickUseVoucher(AnalyticsTracker analyticsTracker, String listingId, OnePlatformUiConfig uiConfig) {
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
        String value = AnalyticsKey.LinkCategory.INSTANCE.getValue();
        if (storeType == null) {
            storeType = C4Constants.LogDomain.DEFAULT;
        }
        analyticsTracker.trackAction(null, "UseVoucher", MapsKt.toMap(CollectionsKt.listOfNotNull(TuplesKt.to(value, storeType + "checkout"))));
    }

    public final void trackActionOnClickVoucher(AnalyticsTracker analyticsTracker) {
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        analyticsTracker.trackAction(null, "useVouchers", MapsKt.emptyMap());
    }

    public final void trackActionOnClickVoucherManualInput(AnalyticsTracker analyticsTracker) {
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        analyticsTracker.trackAction(null, "voucherManualInput", MapsKt.toMap(CollectionsKt.listOfNotNull(TuplesKt.to(AnalyticsKey.VoucherMethod.INSTANCE.getValue(), "<manual>"))));
    }

    public final void trackActionOnOfferApplySuccess(AnalyticsTracker analyticsTracker, PricesCalculateData pricesCalculateData) {
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        if (pricesCalculateData == null) {
            return;
        }
        List<PriceVoucher> applicableVouchers = pricesCalculateData.getApplicableVouchers();
        int size = applicableVouchers != null ? applicableVouchers.size() : 0;
        CardResponse applicableCard = pricesCalculateData.getApplicableCard();
        int i = size + ((applicableCard != null ? applicableCard.getCardNumber() : null) != null ? 1 : 0);
        Map<String, String> map = MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{TuplesKt.to(AnalyticsKey.OfferApplyResult.INSTANCE.getValue(), "success"), TuplesKt.to(AnalyticsKey.OfferAppliedCount.INSTANCE.getValue(), String.valueOf(i))}));
        if (i > 0) {
            analyticsTracker.trackAction(null, "offerApplySuccess", map);
        }
    }

    public final void trackActionOnOfferRemovedCount(AnalyticsTracker analyticsTracker, int removedDiscountCount) {
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        if (removedDiscountCount <= 0) {
            return;
        }
        analyticsTracker.trackAction(null, "offerRemoved", MapsKt.toMap(CollectionsKt.listOfNotNull(TuplesKt.to(AnalyticsKey.OfferAppliedCount.INSTANCE.getValue(), String.valueOf(removedDiscountCount)))));
    }

    public final void trackActionOnVoucherScan(AnalyticsTracker analyticsTracker, Boolean isManual, boolean isSuccess) {
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        analyticsTracker.trackAction(null, isSuccess ? "voucherScanSuccess" : "voucherScanFail", MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{TuplesKt.to(AnalyticsKey.VoucherResult.INSTANCE.getValue(), isSuccess ? "success" : "fail"), TuplesKt.to(AnalyticsKey.VoucherMethod.INSTANCE.getValue(), Intrinsics.areEqual(isManual, Boolean.TRUE) ? "manual" : "scan")})));
    }
}
