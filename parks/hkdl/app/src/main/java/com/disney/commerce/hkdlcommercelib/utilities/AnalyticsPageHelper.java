package com.disney.commerce.hkdlcommercelib.utilities;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AnalyticsKey;
import com.disney.commerce.hkdlcommercelib.constants.AnalyticsStateValue;
import com.disney.commerce.hkdlcommercelib.constants.AnalyticsValue;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.DiscountList;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PriceSummary;
import com.disney.commerce.hkdlcommercelib.extensions.CoreXKt;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.ProductTimeslot;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.ProductTimeslotGroup;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.commerce.hkdlcommercelib.models.enums.OrderStatus;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.data.model.AnalyticsKeys;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ya.m;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ*\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000fJu\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u001bJJ\u0010\u001c\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001f\u001a\u00020\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\b\u0010#\u001a\u0004\u0018\u00010\u0005J2\u0010$\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001f\u001a\u00020\u000fJ2\u0010%\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001f\u001a\u00020\u000fJ2\u0010&\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fJ*\u0010'\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ*\u0010(\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u001c\u0010)\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0005H\u0002J$\u0010,\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0012\u0010-\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010.\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0005H\u0002J\u001c\u0010/\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0005H\u0002J\u001c\u00100\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0005H\u0002J\u001c\u00101\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0005H\u0002J\u001c\u00102\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0005H\u0002J$\u00103\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u00052\u0006\u00104\u001a\u000205H\u0002J\u0012\u00106\u001a\u00020\u0005*\b\u0012\u0004\u0012\u0002070!H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/utilities/AnalyticsPageHelper;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "KEY_ERROR_MESSAGE", C4Constants.LogDomain.DEFAULT, "trackVoucherApplyPageEvent", C4Constants.LogDomain.DEFAULT, "analyticsTracker", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, "uiConfig", "Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;", "trackVoucherPageEvent", "isManualPage", C4Constants.LogDomain.DEFAULT, "trackCheckoutPageEvent", "productCode", "unitsGetting", "eVar15", "eVar17", "eVar60", "priceSummary", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PriceSummary;", "decimalPlace", C4Constants.LogDomain.DEFAULT, "itemCount", "(Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Ljava/lang/String;Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PriceSummary;Ljava/lang/Integer;Ljava/lang/String;)V", "trackTimeboundDPAProductDetailPageEvent", "product", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "isUpdateItem", "timeslotGroupList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/ProductTimeslotGroup;", "errorMessage", "trackProductDetailPageEvent", "trackDPADetailPageEvent", "trackSystemErrorPageEvent", "trackProductListingUnavailablePageEvent", "trackProductListingPageEvent", "getVoucherApplyState", "storeTypeKey", "storeNameKey", "getVoucherState", "getSystemErrorState", "getProductListingUnavailableState", "getProductListingState", "getProductDetailState", "getProductUpdateState", "getCheckoutState", "getOrderState", "orderStatus", "Lcom/disney/commerce/hkdlcommercelib/models/enums/OrderStatus;", "toStatePath", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsStateValue;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAnalyticsPageHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsPageHelper.kt\ncom/disney/commerce/hkdlcommercelib/utilities/AnalyticsPageHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,585:1\n295#2,2:586\n295#2,2:588\n295#2,2:590\n1563#2:592\n1634#2,3:593\n295#2,2:597\n295#2,2:599\n295#2,2:601\n295#2,2:603\n295#2,2:605\n295#2,2:607\n774#2:609\n865#2,2:610\n1#3:596\n*S KotlinDebug\n*F\n+ 1 AnalyticsPageHelper.kt\ncom/disney/commerce/hkdlcommercelib/utilities/AnalyticsPageHelper\n*L\n31#1:586,2\n49#1:588,2\n74#1:590,2\n93#1:592\n93#1:593,3\n135#1:597,2\n224#1:599,2\n279#1:601,2\n324#1:603,2\n366#1:605,2\n410#1:607,2\n582#1:609\n582#1:610,2\n*E\n"})
public final class AnalyticsPageHelper {
    public static final int $stable = 0;
    public static final AnalyticsPageHelper INSTANCE = new AnalyticsPageHelper();
    private static final String KEY_ERROR_MESSAGE = "errormessage";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AnalyticsPageHelper() {
    }

    private final String getCheckoutState(String storeTypeKey, String storeNameKey) {
        return toStatePath(CollectionsKt.listOfNotNull(new AnalyticsStateValue[]{AnalyticsStateValue.Tools.INSTANCE, AnalyticsStateValue.OnePlatform.INSTANCE, new AnalyticsStateValue.Value(null, 1, null).applyValue(storeTypeKey), new AnalyticsStateValue.Value(null, 1, null).applyValue(storeNameKey), AnalyticsStateValue.Order.INSTANCE, AnalyticsStateValue.Checkout.INSTANCE}));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getOrderState(String storeTypeKey, String storeNameKey, OrderStatus orderStatus) throws NoWhenBranchMatchedException {
        AnalyticsStateValue analyticsStateValue;
        AnalyticsStateValue.Value valueApplyValue = new AnalyticsStateValue.Value(null, 1, null).applyValue(storeTypeKey);
        AnalyticsStateValue.Value valueApplyValue2 = new AnalyticsStateValue.Value(null, 1, null).applyValue(storeNameKey);
        switch (WhenMappings.$EnumSwitchMapping$0[orderStatus.ordinal()]) {
            case 1:
                analyticsStateValue = AnalyticsStateValue.Confirmation.INSTANCE;
                break;
            case 2:
                analyticsStateValue = AnalyticsStateValue.Pending.INSTANCE;
                break;
            case 3:
                analyticsStateValue = AnalyticsStateValue.PaymentCancelled.INSTANCE;
                break;
            case 4:
                analyticsStateValue = AnalyticsStateValue.PaymentFailed.INSTANCE;
                break;
            case 5:
                analyticsStateValue = AnalyticsStateValue.ProductUnavailable.INSTANCE;
                break;
            case 6:
                analyticsStateValue = AnalyticsStateValue.RefundRequested.INSTANCE;
                break;
            case 7:
                analyticsStateValue = AnalyticsStateValue.PaymentPartiallyFailed.INSTANCE;
                break;
            case 8:
                analyticsStateValue = AnalyticsStateValue.RefundRequested.INSTANCE;
                break;
            case 9:
                analyticsStateValue = AnalyticsStateValue.RefundRequested.INSTANCE;
                break;
            case 10:
                analyticsStateValue = AnalyticsStateValue.RefundRequested.INSTANCE;
                break;
            case 11:
                analyticsStateValue = AnalyticsStateValue.RefundRequested.INSTANCE;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return toStatePath(CollectionsKt.listOfNotNull(new AnalyticsStateValue[]{AnalyticsStateValue.Tools.INSTANCE, AnalyticsStateValue.OnePlatform.INSTANCE, valueApplyValue, valueApplyValue2, AnalyticsStateValue.Order.INSTANCE, analyticsStateValue}));
    }

    private final String getProductDetailState(String storeTypeKey, String storeNameKey) {
        return toStatePath(CollectionsKt.listOfNotNull(new AnalyticsStateValue[]{AnalyticsStateValue.Tools.INSTANCE, AnalyticsStateValue.OnePlatform.INSTANCE, new AnalyticsStateValue.Value(null, 1, null).applyValue(storeTypeKey), new AnalyticsStateValue.Value(null, 1, null).applyValue(storeNameKey), AnalyticsStateValue.ItemDetail.INSTANCE}));
    }

    private final String getProductListingState(String storeTypeKey, String storeNameKey) {
        return toStatePath(CollectionsKt.listOfNotNull(new AnalyticsStateValue[]{AnalyticsStateValue.Tools.INSTANCE, AnalyticsStateValue.OnePlatform.INSTANCE, new AnalyticsStateValue.Value(null, 1, null).applyValue(storeTypeKey), new AnalyticsStateValue.Value(null, 1, null).applyValue(storeNameKey), AnalyticsStateValue.Menu.INSTANCE}));
    }

    private final String getProductListingUnavailableState(String storeTypeKey) {
        return toStatePath(CollectionsKt.listOfNotNull(new AnalyticsStateValue[]{AnalyticsStateValue.Tools.INSTANCE, new AnalyticsStateValue.Value(null, 1, null).applyValue(storeTypeKey), AnalyticsStateValue.ProductUnavailable.INSTANCE}));
    }

    private final String getProductUpdateState(String storeTypeKey, String storeNameKey) {
        return toStatePath(CollectionsKt.listOfNotNull(new AnalyticsStateValue[]{AnalyticsStateValue.Tools.INSTANCE, AnalyticsStateValue.OnePlatform.INSTANCE, new AnalyticsStateValue.Value(null, 1, null).applyValue(storeTypeKey), new AnalyticsStateValue.Value(null, 1, null).applyValue(storeNameKey), AnalyticsStateValue.ItemModify.INSTANCE}));
    }

    private final String getSystemErrorState(String storeTypeKey) {
        return toStatePath(CollectionsKt.listOfNotNull(new AnalyticsStateValue[]{AnalyticsStateValue.Tools.INSTANCE, new AnalyticsStateValue.Value(null, 1, null).applyValue(storeTypeKey), AnalyticsStateValue.SystemError.INSTANCE}));
    }

    private final String getVoucherApplyState(String storeTypeKey, String storeNameKey) {
        return toStatePath(CollectionsKt.listOfNotNull(new AnalyticsStateValue[]{AnalyticsStateValue.Tools.INSTANCE, AnalyticsStateValue.OnePlatform.INSTANCE, new AnalyticsStateValue.Value(null, 1, null).applyValue(storeTypeKey), new AnalyticsStateValue.Value(null, 1, null).applyValue(storeNameKey), AnalyticsStateValue.Voucher.INSTANCE, AnalyticsStateValue.RedeemableVouchers.INSTANCE}));
    }

    private final String getVoucherState(String storeTypeKey, String storeNameKey, boolean isManualPage) {
        return toStatePath(CollectionsKt.listOfNotNull(new AnalyticsStateValue[]{AnalyticsStateValue.Tools.INSTANCE, AnalyticsStateValue.OnePlatform.INSTANCE, new AnalyticsStateValue.Value(null, 1, null).applyValue(storeTypeKey), new AnalyticsStateValue.Value(null, 1, null).applyValue(storeNameKey), AnalyticsStateValue.Voucher.INSTANCE, isManualPage ? AnalyticsStateValue.Manual.INSTANCE : AnalyticsStateValue.Scan.INSTANCE}));
    }

    private final String toStatePath(List<? extends AnalyticsStateValue> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((AnalyticsStateValue) obj).getValue().length() > 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.utilities.a
            public final Object invoke(Object obj2) {
                return AnalyticsPageHelper.toStatePath$lambda$1((AnalyticsStateValue) obj2);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toStatePath$lambda$1(AnalyticsStateValue analyticsStateValue) {
        Intrinsics.checkNotNullParameter(analyticsStateValue, "it");
        return analyticsStateValue.getValue();
    }

    public static /* synthetic */ void trackSystemErrorPageEvent$default(AnalyticsPageHelper analyticsPageHelper, AnalyticsTracker analyticsTracker, HKDLProductCatalog hKDLProductCatalog, String str, OnePlatformUiConfig onePlatformUiConfig, int i, Object obj) {
        if ((i & 2) != 0) {
            hKDLProductCatalog = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            onePlatformUiConfig = null;
        }
        analyticsPageHelper.trackSystemErrorPageEvent(analyticsTracker, hKDLProductCatalog, str, onePlatformUiConfig);
    }

    public final void trackCheckoutPageEvent(AnalyticsTracker analyticsTracker, String listingId, OnePlatformUiConfig uiConfig, String productCode, String unitsGetting, String eVar15, String eVar17, String eVar60, PriceSummary priceSummary, Integer decimalPlace, String itemCount) {
        OnePlatformListing onePlatformListing;
        ArrayList arrayList;
        List<DiscountList> discounts;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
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
        if (onePlatformListing == null) {
            return;
        }
        AnalyticsKeys analyticsKeys = onePlatformListing.getAnalyticsKeys();
        String storeType = analyticsKeys != null ? analyticsKeys.getStoreType() : null;
        AnalyticsKeys analyticsKeys2 = onePlatformListing.getAnalyticsKeys();
        String checkoutState = getCheckoutState(storeType, analyticsKeys2 != null ? analyticsKeys2.getStoreName() : null);
        AnalyticsKey.ProductsString productsString = AnalyticsKey.ProductsString.INSTANCE;
        String value = productsString.getValue();
        String hkd = priceSummary != null ? CoreXKt.toHKD(priceSummary.getPrice(), decimalPlace) : null;
        if (priceSummary == null || (discounts = priceSummary.getDiscounts()) == null) {
            arrayList = null;
        } else {
            List<DiscountList> list = discounts;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (DiscountList discountList : list) {
                Double discountAmount = discountList.getDiscountAmount();
                arrayList2.add(TuplesKt.to(discountList.getDiscountCode(), CoreXKt.toHKD(discountAmount != null ? discountAmount.doubleValue() : 0.0d, decimalPlace)));
            }
            arrayList = arrayList2;
        }
        Pair pair = TuplesKt.to(value, AnalyticsKey.ProductsString.getContextData$default(productsString, onePlatformListing, productCode, unitsGetting, eVar15, eVar17, null, hkd, arrayList, null, 288, null));
        AnalyticsKey.OneSourceId oneSourceId = AnalyticsKey.OneSourceId.INSTANCE;
        Map mutableMap = MapsKt.toMutableMap(MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair, TuplesKt.to(oneSourceId.getValue(), AnalyticsKey.OneSourceId.getContextData$default(oneSourceId, onePlatformListing, null, 2, null)), (priceSummary != null ? Double.valueOf(priceSummary.getPrice()) : null) != null ? TuplesKt.to(AnalyticsKey.CartValue.INSTANCE.getValue(), priceSummary != null ? CoreXKt.toHKD(priceSummary.getPrice(), decimalPlace) : null) : null, TuplesKt.to(AnalyticsKey.CartView.INSTANCE.getValue(), "1"), TuplesKt.to(AnalyticsKey.CartItems.INSTANCE.getValue(), itemCount)})));
        if (eVar60 != null) {
            mutableMap.put("eVar60", eVar60);
        }
        analyticsTracker.trackPage(checkoutState, MapsKt.toMap(mutableMap));
    }

    public final void trackDPADetailPageEvent(AnalyticsTracker analyticsTracker, HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig, boolean isUpdateItem) {
        OnePlatformListing onePlatformListing;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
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
        if (onePlatformListing == null) {
            return;
        }
        AnalyticsKeys analyticsKeys = onePlatformListing.getAnalyticsKeys();
        String storeType = analyticsKeys != null ? analyticsKeys.getStoreType() : null;
        AnalyticsKeys analyticsKeys2 = onePlatformListing.getAnalyticsKeys();
        String storeName = analyticsKeys2 != null ? analyticsKeys2.getStoreName() : null;
        String productNameEn = product != null ? product.getProductNameEn() : null;
        String productUpdateState = isUpdateItem ? getProductUpdateState(storeType, storeName) : getProductDetailState(storeType, storeName);
        Pair pair = TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), productNameEn);
        if (productNameEn == null) {
            pair = null;
        }
        AnalyticsKey.Location location = AnalyticsKey.Location.INSTANCE;
        analyticsTracker.trackPage(productUpdateState, MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair, TuplesKt.to(location.getValue(), location.getContextData(onePlatformListing, product)), TuplesKt.to(AnalyticsKey.Park.INSTANCE.getValue(), AnalyticsValue.HongKongDisneyLandPark), TuplesKt.to(AnalyticsKey.OneSourceId.INSTANCE.getValue(), product != null ? product.getProductCode() : null)})));
    }

    public final void trackProductDetailPageEvent(AnalyticsTracker analyticsTracker, HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig, boolean isUpdateItem) {
        OnePlatformListing onePlatformListing;
        List<String> productTag;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        Pair pair = null;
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
        if (onePlatformListing == null) {
            return;
        }
        AnalyticsKeys analyticsKeys = onePlatformListing.getAnalyticsKeys();
        String storeType = analyticsKeys != null ? analyticsKeys.getStoreType() : null;
        AnalyticsKeys analyticsKeys2 = onePlatformListing.getAnalyticsKeys();
        String storeName = analyticsKeys2 != null ? analyticsKeys2.getStoreName() : null;
        String productUpdateState = isUpdateItem ? getProductUpdateState(storeType, storeName) : getProductDetailState(storeType, storeName);
        String str = (product == null || (productTag = product.getProductTag()) == null) ? null : (String) CollectionsKt.firstOrNull(productTag);
        Pair pair2 = TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), storeType);
        if (storeType == null) {
            pair2 = null;
        }
        AnalyticsKey.Location location = AnalyticsKey.Location.INSTANCE;
        Pair pair3 = TuplesKt.to(location.getValue(), location.getContextData(onePlatformListing, product));
        Pair pair4 = TuplesKt.to(AnalyticsKey.Park.INSTANCE.getValue(), AnalyticsValue.HongKongDisneyLandPark);
        AnalyticsKey.OneSourceId oneSourceId = AnalyticsKey.OneSourceId.INSTANCE;
        Pair pair5 = TuplesKt.to(oneSourceId.getValue(), oneSourceId.getContextData(onePlatformListing, product));
        if (str != null && product.isProductTypeFood()) {
            AnalyticsKey.FoodCategory foodCategory = AnalyticsKey.FoodCategory.INSTANCE;
            pair = TuplesKt.to(foodCategory.getValue(), foodCategory.getContextData(onePlatformListing, str));
        }
        analyticsTracker.trackPage(productUpdateState, MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair2, pair3, pair4, pair5, pair})));
    }

    public final void trackProductListingPageEvent(AnalyticsTracker analyticsTracker, HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig) {
        OnePlatformListing onePlatformListing;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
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
        if (onePlatformListing == null) {
            return;
        }
        AnalyticsKeys analyticsKeys = onePlatformListing.getAnalyticsKeys();
        String storeType = analyticsKeys != null ? analyticsKeys.getStoreType() : null;
        AnalyticsKeys analyticsKeys2 = onePlatformListing.getAnalyticsKeys();
        String productListingState = getProductListingState(storeType, analyticsKeys2 != null ? analyticsKeys2.getStoreName() : null);
        Pair pair = storeType != null ? TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), storeType) : null;
        AnalyticsKey.Location location = AnalyticsKey.Location.INSTANCE;
        Pair pair2 = TuplesKt.to(location.getValue(), location.getContextData(onePlatformListing, product));
        Pair pair3 = TuplesKt.to(AnalyticsKey.Park.INSTANCE.getValue(), AnalyticsValue.HongKongDisneyLandPark);
        AnalyticsKey.OneSourceId oneSourceId = AnalyticsKey.OneSourceId.INSTANCE;
        analyticsTracker.trackPage(productListingState, MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair, pair2, pair3, TuplesKt.to(oneSourceId.getValue(), oneSourceId.getContextData(onePlatformListing, product))})));
    }

    public final void trackProductListingUnavailablePageEvent(AnalyticsTracker analyticsTracker, HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig) {
        OnePlatformListing onePlatformListing;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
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
        if (onePlatformListing == null) {
            return;
        }
        AnalyticsKeys analyticsKeys = onePlatformListing.getAnalyticsKeys();
        String storeType = analyticsKeys != null ? analyticsKeys.getStoreType() : null;
        String productListingUnavailableState = getProductListingUnavailableState(storeType);
        Pair pair = storeType != null ? TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), storeType) : null;
        AnalyticsKey.Location location = AnalyticsKey.Location.INSTANCE;
        Pair pair2 = TuplesKt.to(location.getValue(), location.getContextData(onePlatformListing, product));
        Pair pair3 = TuplesKt.to(AnalyticsKey.Park.INSTANCE.getValue(), AnalyticsValue.HongKongDisneyLandPark);
        AnalyticsKey.OneSourceId oneSourceId = AnalyticsKey.OneSourceId.INSTANCE;
        analyticsTracker.trackPage(productListingUnavailableState, MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair, pair2, pair3, TuplesKt.to(oneSourceId.getValue(), oneSourceId.getContextData(onePlatformListing, product))})));
    }

    public final void trackSystemErrorPageEvent(AnalyticsTracker analyticsTracker, HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig) {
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
        String systemErrorState = getSystemErrorState(storeType);
        Pair pair = storeType != null ? TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), storeType) : null;
        AnalyticsKey.Location location = AnalyticsKey.Location.INSTANCE;
        Pair pair2 = TuplesKt.to(location.getValue(), location.getContextData(onePlatformListing, product));
        Pair pair3 = TuplesKt.to(AnalyticsKey.Park.INSTANCE.getValue(), AnalyticsValue.HongKongDisneyLandPark);
        AnalyticsKey.OneSourceId oneSourceId = AnalyticsKey.OneSourceId.INSTANCE;
        analyticsTracker.trackPage(systemErrorState, MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair, pair2, pair3, TuplesKt.to(oneSourceId.getValue(), oneSourceId.getContextData(onePlatformListing, product))})));
    }

    public final void trackTimeboundDPAProductDetailPageEvent(AnalyticsTracker analyticsTracker, HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig, boolean isUpdateItem, List<ProductTimeslotGroup> timeslotGroupList, String errorMessage) {
        OnePlatformListing onePlatformListing;
        String strValueOf;
        Pair pair;
        List<String> productTag;
        Date from;
        Date from2;
        List<ProductTimeslot> timeslotList;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        Intrinsics.checkNotNullParameter(timeslotGroupList, "timeslotGroupList");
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
        if (onePlatformListing == null) {
            return;
        }
        AnalyticsKeys analyticsKeys = onePlatformListing.getAnalyticsKeys();
        String storeType = analyticsKeys != null ? analyticsKeys.getStoreType() : null;
        AnalyticsKeys analyticsKeys2 = onePlatformListing.getAnalyticsKeys();
        String storeName = analyticsKeys2 != null ? analyticsKeys2.getStoreName() : null;
        String productNameEn = product != null ? product.getProductNameEn() : null;
        ProductTimeslotGroup productTimeslotGroup = (ProductTimeslotGroup) CollectionsKt.firstOrNull(timeslotGroupList);
        ProductTimeslot productTimeslot = (productTimeslotGroup == null || (timeslotList = productTimeslotGroup.getTimeslotList()) == null) ? null : (ProductTimeslot) CollectionsKt.firstOrNull(timeslotList);
        String strHHmmHongKong = (productTimeslot == null || (from2 = productTimeslot.getFrom()) == null) ? null : CoreXKt.HHmmHongKong(from2);
        if (strHHmmHongKong == null) {
            strHHmmHongKong = C4Constants.LogDomain.DEFAULT;
        }
        Long epochMillis = (productTimeslot == null || (from = productTimeslot.getFrom()) == null) ? null : CoreXKt.getEpochMillis(from);
        Long epochMillis$default = CoreXKt.getEpochMillis$default(LocalDateTime.now(ZoneId.of("Asia/Hong_Kong")), null, 1, null);
        if (epochMillis$default != null) {
            strValueOf = String.valueOf(epochMillis != null ? Long.valueOf((epochMillis.longValue() - epochMillis$default.longValue()) / ((long) 60000)) : null);
        } else {
            strValueOf = null;
        }
        String productUpdateState = isUpdateItem ? getProductUpdateState(storeType, storeName) : getProductDetailState(storeType, storeName);
        String str = (product == null || (productTag = product.getProductTag()) == null) ? null : (String) CollectionsKt.firstOrNull(productTag);
        Pair pair2 = productNameEn != null ? TuplesKt.to(AnalyticsKey.PageDetailName.INSTANCE.getValue(), productNameEn) : null;
        AnalyticsKey.Location location = AnalyticsKey.Location.INSTANCE;
        Pair pair3 = TuplesKt.to(location.getValue(), location.getContextData(onePlatformListing, product));
        Pair pair4 = TuplesKt.to(AnalyticsKey.Park.INSTANCE.getValue(), AnalyticsValue.HongKongDisneyLandPark);
        Pair pair5 = TuplesKt.to(AnalyticsKey.OneSourceId.INSTANCE.getValue(), product != null ? product.getProductCode() : null);
        if (str == null || !product.isProductTypeFood()) {
            pair = null;
        } else {
            AnalyticsKey.FoodCategory foodCategory = AnalyticsKey.FoodCategory.INSTANCE;
            pair = TuplesKt.to(foodCategory.getValue(), foodCategory.getContextData(onePlatformListing, str));
        }
        analyticsTracker.trackPage(productUpdateState, MapsKt.toMap(CollectionsKt.listOfNotNull(new Pair[]{pair2, pair3, pair4, pair5, pair, m.b(errorMessage) ? TuplesKt.to(KEY_ERROR_MESSAGE, errorMessage) : null, strHHmmHongKong.length() > 0 ? TuplesKt.to(AnalyticsKey.ReturnTime.INSTANCE.getValue(), strHHmmHongKong) : null, m.b(strValueOf) ? TuplesKt.to(AnalyticsKey.BookingWindow.INSTANCE.getValue(), strValueOf) : null})));
    }

    public final void trackVoucherApplyPageEvent(AnalyticsTracker analyticsTracker, String listingId, OnePlatformUiConfig uiConfig) {
        OnePlatformListing onePlatformListing;
        AnalyticsKeys analyticsKeys;
        AnalyticsKeys analyticsKeys2;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        String storeName = null;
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
        if (onePlatformListing != null && (analyticsKeys = onePlatformListing.getAnalyticsKeys()) != null) {
            storeName = analyticsKeys.getStoreName();
        }
        analyticsTracker.trackPage(getVoucherApplyState(storeType, storeName));
    }

    public final void trackVoucherPageEvent(AnalyticsTracker analyticsTracker, String listingId, OnePlatformUiConfig uiConfig, boolean isManualPage) {
        OnePlatformListing onePlatformListing;
        AnalyticsKeys analyticsKeys;
        AnalyticsKeys analyticsKeys2;
        List<OnePlatformListing> listings;
        Object next;
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        String storeName = null;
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
        if (onePlatformListing != null && (analyticsKeys = onePlatformListing.getAnalyticsKeys()) != null) {
            storeName = analyticsKeys.getStoreName();
        }
        analyticsTracker.trackPage(getVoucherState(storeType, storeName, isManualPage));
    }
}
