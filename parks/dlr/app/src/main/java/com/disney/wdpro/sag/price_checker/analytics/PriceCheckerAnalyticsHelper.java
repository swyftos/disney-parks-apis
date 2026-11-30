package com.disney.wdpro.sag.price_checker.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.sag.analytics.mapper.ProductAnalyticMapper;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Singleton
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\b\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0013\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J)\u0010\u001b\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u000fJ1\u0010\u001d\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u0014J\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0019J\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u0019J7\u0010#\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J\u001d\u0010)\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u001d\u0010+\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b+\u0010\u0019J-\u0010,\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\b¢\u0006\u0004\b,\u0010-J-\u0010.\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\b¢\u0006\u0004\b.\u0010-J\u001d\u0010/\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b/\u0010\u0019J\u001d\u00100\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b0\u0010\u0019J+\u00102\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00104R\u0014\u00107\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/analytics/PriceCheckerAnalyticsHelper;", "Lcom/disney/wdpro/sag/common/analytics/MMCPriceCheckBaseAnalytics;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/sag/analytics/mapper/ProductAnalyticMapper;", "productMapper", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/sag/analytics/mapper/ProductAnalyticMapper;)V", "", "facilityId", "facilityName", "", "numberOfItemsInCart", "", "trackStateScan", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "searchKeyword", "", "scanSuccessful", "trackActionScan", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toggle", "trackActionFlashlightToggle", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "trackActionExitScanner", "(Ljava/lang/String;Ljava/lang/String;)V", "trackActionOpenManualSearch", "trackStateManualSearch", "searchSuccessful", "trackActionManualSearch", "trackActionOnOpenScanner", "trackActionExitManualSearch", "alertTitle", "alertMessage", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "trackEnterBarcodeUserAlert", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/model/Facility;", ScanAndGoApiPathConstants.PATH_FACILITY, "Lcom/disney/wdpro/sag/data/model/BagItem;", "product", "trackActionAddToCart", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/sag/data/model/BagItem;)V", "trackActionCancelAddToBag", "trackStateErrorPriceCheckUnavailable", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackActionErrorPriceCheckUnavailable", "trackActionDismissPriceCheckUnavailable", "trackActionClosePriceCheckUnavailable", "", "getBaseFacilityContext", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/sag/analytics/mapper/ProductAnalyticMapper;", "getTag", "()Ljava/lang/String;", "tag", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class PriceCheckerAnalyticsHelper extends MMCPriceCheckBaseAnalytics {

    @NotNull
    private static final String ANALYTICS_ACTION_SCAN = "PriceCheck_Scan";

    @NotNull
    private static final String ANALYTICS_STATE_MANUAL_SEARCH = "content/pricecheck/search";

    @NotNull
    private static final String ANALYTICS_STATE_PRICE_CHECK_ERROR = "content/pricecheckerror";

    @NotNull
    private static final String ANALYTICS_STATE_SCAN = "content/pricecheck/scan";

    @NotNull
    private static final String ANALYTICS_VALUE_PRICE_CHECK = "PriceCheck";

    @NotNull
    private final ProductAnalyticMapper productMapper;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PriceCheckerAnalyticsHelper(@NotNull k kVar, @NotNull ProductAnalyticMapper productAnalyticMapper) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(productAnalyticMapper, "productMapper");
        this.productMapper = productAnalyticMapper;
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    @NotNull
    public Map<String, String> getBaseFacilityContext(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        return MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, facilityId, facilityName, ANALYTICS_VALUE_PRICE_CHECK, null, false, 24, null);
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    @NotNull
    public String getTag() {
        return "PriceCheckerAnalyticsHelper";
    }

    public final void trackActionAddToCart(@NotNull Facility facility, @NotNull BagItem product) {
        Intrinsics.checkNotNullParameter(facility, ScanAndGoApiPathConstants.PATH_FACILITY);
        Intrinsics.checkNotNullParameter(product, "product");
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        mapCreateAnalyticsMap$scan_and_go_lib_release.putAll(MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, id, name, ANALYTICS_VALUE_PRICE_CHECK, null, false, 24, null));
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PRODUCTS, MMCPriceCheckBaseAnalytics.getProductStringFromProductAnalytic$scan_and_go_lib_release$default(this, this.productMapper.createProductAnalyticFromBagItem(product, MMCPriceCheckBaseAnalytics.ANALYTICS_EVENTS_VALUE_223), MMCPriceCheckBaseAnalytics.ANALYTICS_EVENTS_VALUE_223, null, 4, null));
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_EVENTS, MMCPriceCheckBaseAnalytics.ANALYTICS_EVENTS_VALUE_223);
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_ADD_TO_CART, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    public final void trackActionCancelAddToBag(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_CANCEL_ADD_TO_BAG, getBaseFacilityContext(facilityId, facilityName));
    }

    public final void trackActionClosePriceCheckUnavailable(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_CLOSE, getBaseFacilityContext(facilityId, facilityName));
    }

    public final void trackActionDismissPriceCheckUnavailable(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_DISMISS, getBaseFacilityContext(facilityId, facilityName));
    }

    public final void trackActionErrorPriceCheckUnavailable(@NotNull String facilityId, @NotNull String facilityName, @NotNull String alertTitle, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Map<String, String> baseFacilityContext = getBaseFacilityContext(facilityId, facilityName);
        baseFacilityContext.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_PRICE_CHECK);
        baseFacilityContext.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_TITLE, alertTitle);
        baseFacilityContext.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_MESSAGE, alertMessage);
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_USER_ALERT, baseFacilityContext);
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionExitManualSearch(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_EXIT_MANUAL_SEARCH, getBaseFacilityContext(facilityId, facilityName));
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionExitScanner(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_EXIT_SCANNER, getBaseFacilityContext(facilityId, facilityName));
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionFlashlightToggle(@NotNull String facilityId, @NotNull String facilityName, @Nullable Boolean toggle) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        if (toggle != null) {
            trackAction$scan_and_go_lib_release(toggle.booleanValue() ? MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_FLASHLIGHT_ON : MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_FLASHLIGHT_OFF, getBaseFacilityContext(facilityId, facilityName));
        }
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionManualSearch(@NotNull String facilityId, @NotNull String facilityName, @Nullable String searchKeyword, boolean searchSuccessful) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_MANUAL_SCAN, getFacilityContext$scan_and_go_lib_release(facilityId, facilityName, ANALYTICS_VALUE_PRICE_CHECK, searchKeyword, searchSuccessful));
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionOnOpenScanner(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_OPEN_SCAN, getBaseFacilityContext(facilityId, facilityName));
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionOpenManualSearch(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_OPEN_MANUAL_SEARCH, getBaseFacilityContext(facilityId, facilityName));
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionScan(@NotNull String facilityId, @NotNull String facilityName, @Nullable String searchKeyword, boolean scanSuccessful) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_SCAN, getFacilityContext$scan_and_go_lib_release(facilityId, facilityName, ANALYTICS_VALUE_PRICE_CHECK, searchKeyword, scanSuccessful));
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackEnterBarcodeUserAlert(@NotNull String facilityId, @NotNull String facilityName, @NotNull String alertTitle, @NotNull String alertMessage, @NotNull String sku) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        Map<String, String> baseFacilityContext = getBaseFacilityContext(facilityId, facilityName);
        baseFacilityContext.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_PRICE_CHECK);
        baseFacilityContext.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_TITLE, alertTitle);
        baseFacilityContext.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_MESSAGE, alertMessage);
        baseFacilityContext.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_SEARCH_KEYWORD, sku);
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_USER_ALERT, baseFacilityContext);
    }

    public final void trackStateErrorPriceCheckUnavailable(@NotNull String facilityId, @NotNull String facilityName, @NotNull String alertTitle, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Map<String, String> facilityContext$scan_and_go_lib_release$default = MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, facilityId, facilityName, null, null, false, 28, null);
        facilityContext$scan_and_go_lib_release$default.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_TITLE, alertTitle);
        facilityContext$scan_and_go_lib_release$default.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_MESSAGE, alertMessage);
        Unit unit = Unit.INSTANCE;
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_PRICE_CHECK_ERROR, facilityContext$scan_and_go_lib_release$default);
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackStateManualSearch(@NotNull String facilityId, @NotNull String facilityName, @Nullable Integer numberOfItemsInCart) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_MANUAL_SEARCH, MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, facilityId, facilityName, null, null, false, 28, null));
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackStateScan(@NotNull String facilityId, @NotNull String facilityName, @Nullable Integer numberOfItemsInCart) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_SCAN, MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, facilityId, facilityName, null, null, false, 28, null));
    }
}
