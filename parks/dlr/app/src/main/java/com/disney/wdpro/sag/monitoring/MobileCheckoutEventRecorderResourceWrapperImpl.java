package com.disney.wdpro.sag.monitoring;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u001b\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u001c\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010%\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u00101\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u00102\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u00103\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u000206H\u0016J\u0010\u00107\u001a\u00020\u00072\u0006\u00105\u001a\u000206H\u0016J\u0010\u00108\u001a\u00020\u00072\u0006\u00105\u001a\u000206H\u0016J\u0012\u00109\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010:\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010;\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010<\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010=\u001a\u00020>H\u0016J\u0012\u0010?\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010@\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010A\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010B\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010C\u001a\u00020\u00072\u0006\u00105\u001a\u000206H\u0016J\u0010\u0010D\u001a\u00020\u00072\u0006\u00105\u001a\u000206H\u0016J\u0010\u0010E\u001a\u00020\u00072\u0006\u00105\u001a\u000206H\u0016J\u0012\u0010F\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010G\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010H\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010I\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010J\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010K\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010L\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010S\u001a\u00020\u00072\b\u0010T\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010U\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010V\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010Y\u001a\u00020\u00072\b\b\u0001\u0010Z\u001a\u00020>H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\tR\u0014\u0010\u0013\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\tR\u0014\u0010\u0015\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\tR\u0014\u0010\u0017\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\tR\u0014\u0010\u0019\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\tR\u0014\u0010\u001d\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\tR\u0014\u0010!\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\tR\u0014\u0010'\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\tR\u0014\u0010)\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\tR\u0014\u0010+\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\tR\u0014\u0010-\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\tR\u0014\u0010/\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\tR\u0014\u0010M\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\tR\u0014\u0010O\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\tR\u0014\u0010Q\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010\tR\u0014\u0010W\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010\t¨\u0006["}, d2 = {"Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapperImpl;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "storeListInitializationBeginDescription", "", "getStoreListInitializationBeginDescription", "()Ljava/lang/String;", "storeListInitializationSuccessfulDescription", "getStoreListInitializationSuccessfulDescription", "storeListInitializationFailureDescription", "getStoreListInitializationFailureDescription", "storeListSelectStoreBeginDescription", "storeName", "storeId", "storeListPurchaseHistoryBeginDescription", "getStoreListPurchaseHistoryBeginDescription", "storeListCloseListBeginDescription", "getStoreListCloseListBeginDescription", "storeListUpLiftPageLoadBeginDescription", "getStoreListUpLiftPageLoadBeginDescription", "storeListUpLiftPageLoadSuccessDescription", "getStoreListUpLiftPageLoadSuccessDescription", "storeListUpLiftPageLoadFailureDescription", "getStoreListUpLiftPageLoadFailureDescription", "shoppingBagInitializationBeginDescription", "shoppingBagInitializationSuccessDescription", "shoppingBagDisplayTutorialBeginDescription", "getShoppingBagDisplayTutorialBeginDescription", "shoppingBagAddToCartSuccessDescription", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "shoppingBagAddToCartBeginDescription", "getShoppingBagAddToCartBeginDescription", "shoppingBagAddToCartSuccessMissingContent", "missingContent", "shoppingBagAddToCartFailureDescription", "errorCode", "shoppingBagScanItemBeginDescription", "getShoppingBagScanItemBeginDescription", "shoppingBagCheckoutBeginDescription", "getShoppingBagCheckoutBeginDescription", "shoppingBagSecondaryLoginBeginDescription", "getShoppingBagSecondaryLoginBeginDescription", "shoppingBagSecondaryLoginSuccessDescription", "getShoppingBagSecondaryLoginSuccessDescription", "shoppingBagSecondaryLoginFailureDescription", "getShoppingBagSecondaryLoginFailureDescription", "scannerInitializationBeginDescription", "scannerInitializationSuccessDescription", "scannerInitializationFailureDescription", "scannerToggleFlashLightBeginDescription", "enabledFlashLight", "", "scannerToggleFlashLightSuccessDescription", "scannerToggleFlashLightFailureDescription", "scannerGetProductDetailsBeginDescription", "scannerGetProductDetailsSuccessDescription", "scannerGetProductDetailsFailureDescription", "scannerManualEnterGoToShoppingBagDescription", "numberOfItems", "", "scannerErrorContentDescription", "priceCheckerInitializationBeginDescription", "priceCheckerInitializationSuccessDescription", "priceCheckerInitializationFailureDescription", "priceCheckerToggleFlashLightBeginDescription", "priceCheckerToggleFlashLightSuccessDescription", "priceCheckerToggleFlashLightFailureDescription", "priceCheckerGetProductDetailsBeginDescription", "priceCheckerGetProductDetailsSuccessDescription", "priceCheckerGetProductDetailsFailureDescription", "manualEnterCodeDisplay", "manualEnterCodeGoBackToScanner", "priceCheckerManualEnterCodeDisplay", "priceCheckerManualEnterCodeGoBackToScanner", "pastOrdersSecondaryLoginBeginDescription", "getPastOrdersSecondaryLoginBeginDescription", "pastOrdersSecondaryLoginSuccessDescription", "getPastOrdersSecondaryLoginSuccessDescription", "pastOrdersSecondaryLoginFailureDescription", "getPastOrdersSecondaryLoginFailureDescription", "pastOrdersViewDetailsBeginDescription", "orderId", "scannerAddItemLog", "scannerAddItemLogFailure", "pastOrdersBackBeginDescription", "getPastOrdersBackBeginDescription", "getString", "id", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MobileCheckoutEventRecorderResourceWrapperImpl implements MobileCheckoutEventRecorderResourceWrapper {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public MobileCheckoutEventRecorderResourceWrapperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final String getString(int id) {
        String string = this.context.getString(id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getPastOrdersBackBeginDescription() {
        return getString(R.string.past_orders_back_begin_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getPastOrdersSecondaryLoginBeginDescription() {
        return getString(R.string.past_orders_secondary_login_begin_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getPastOrdersSecondaryLoginFailureDescription() {
        return getString(R.string.past_orders_secondary_login_failure_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getPastOrdersSecondaryLoginSuccessDescription() {
        return getString(R.string.past_orders_secondary_login_success_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getShoppingBagAddToCartBeginDescription() {
        return getString(R.string.shopping_bag_add_to_cart_begin_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getShoppingBagCheckoutBeginDescription() {
        return getString(R.string.shopping_bag_checkout_begin_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getShoppingBagDisplayTutorialBeginDescription() {
        return getString(R.string.shopping_bag_display_tutorial_begin_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getShoppingBagScanItemBeginDescription() {
        return getString(R.string.shopping_bag_scan_item_begin_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getShoppingBagSecondaryLoginBeginDescription() {
        return getString(R.string.shopping_bag_secondary_login_begin_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getShoppingBagSecondaryLoginFailureDescription() {
        return getString(R.string.shopping_bag_secondary_login_failure_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getShoppingBagSecondaryLoginSuccessDescription() {
        return getString(R.string.shopping_bag_secondary_login_success_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getStoreListCloseListBeginDescription() {
        return getString(R.string.store_list_close_list_begin_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getStoreListInitializationBeginDescription() {
        return getString(R.string.store_list_initialization_begin_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getStoreListInitializationFailureDescription() {
        return getString(R.string.store_list_initialization_failure_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getStoreListInitializationSuccessfulDescription() {
        return getString(R.string.store_list_initialization_successful_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getStoreListPurchaseHistoryBeginDescription() {
        return getString(R.string.store_list_purchase_history_begin_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getStoreListUpLiftPageLoadBeginDescription() {
        return getString(R.string.store_list_uplift_page_load_begin_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getStoreListUpLiftPageLoadFailureDescription() {
        return getString(R.string.store_list_uplift_page_load_failure_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String getStoreListUpLiftPageLoadSuccessDescription() {
        return getString(R.string.store_list_uplift_page_load_success_description);
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String manualEnterCodeDisplay(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.manual_enter_code_display_screen, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String manualEnterCodeGoBackToScanner(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.manual_enter_code_go_back_to_scanner, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String pastOrdersViewDetailsBeginDescription(@Nullable String orderId) {
        Resources resources = this.context.getResources();
        int i = R.string.past_orders_view_details_begin_description;
        if (orderId == null) {
            orderId = "";
        }
        String string = resources.getString(i, orderId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String priceCheckerGetProductDetailsBeginDescription(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.price_check_get_product_details_begin_description, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String priceCheckerGetProductDetailsFailureDescription(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.price_check_get_product_details_failure_description, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String priceCheckerGetProductDetailsSuccessDescription(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.price_check_get_product_details_success_description, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String priceCheckerInitializationBeginDescription(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.price_check_scanner_initialization_begin_description, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String priceCheckerInitializationFailureDescription(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.price_check_scanner_initialization_failure_description, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String priceCheckerInitializationSuccessDescription(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.price_check_scanner_initialization_success_description, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String priceCheckerManualEnterCodeDisplay(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.price_check_manual_enter_code_display_screen, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String priceCheckerManualEnterCodeGoBackToScanner(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.price_check_manual_enter_code_go_back_to_scanner, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String priceCheckerToggleFlashLightBeginDescription(boolean enabledFlashLight) {
        String string = this.context.getResources().getString(R.string.price_check_flash_light_begin_description, String.valueOf(enabledFlashLight));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String priceCheckerToggleFlashLightFailureDescription(boolean enabledFlashLight) {
        String string = this.context.getResources().getString(R.string.price_check_flash_light_failure_description, String.valueOf(enabledFlashLight));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String priceCheckerToggleFlashLightSuccessDescription(boolean enabledFlashLight) {
        String string = this.context.getResources().getString(R.string.price_check_flash_light_success_description, String.valueOf(enabledFlashLight));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String scannerAddItemLog(@Nullable String sku) {
        String string = this.context.getResources().getString(R.string.scanner_add_item_begin, sku);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String scannerAddItemLogFailure(@Nullable String sku) {
        String string = this.context.getResources().getString(R.string.scanner_add_item_failure, sku);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String scannerErrorContentDescription(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.scanner_error_content_description, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String scannerGetProductDetailsBeginDescription(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.scanner_get_product_details_begin_description, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String scannerGetProductDetailsFailureDescription(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.scanner_get_product_details_failure_description, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String scannerGetProductDetailsSuccessDescription(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.scanner_get_product_details_success_description, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String scannerInitializationBeginDescription(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.scanner_initialization_begin_description, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String scannerInitializationFailureDescription(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.scanner_initialization_failure_description, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String scannerInitializationSuccessDescription(@Nullable String storeName) {
        String string = this.context.getResources().getString(R.string.scanner_initialization_success_description, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String scannerManualEnterGoToShoppingBagDescription(@Nullable String storeName, int numberOfItems) {
        String string = this.context.getResources().getString(R.string.scanner_manual_enter_code_go_to_bag_description, Integer.valueOf(numberOfItems), storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String scannerToggleFlashLightBeginDescription(boolean enabledFlashLight) {
        String string = this.context.getResources().getString(R.string.scanner_flash_light_begin_description, String.valueOf(enabledFlashLight));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String scannerToggleFlashLightFailureDescription(boolean enabledFlashLight) {
        String string = this.context.getResources().getString(R.string.scanner_flash_light_failure_description, String.valueOf(enabledFlashLight));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String scannerToggleFlashLightSuccessDescription(boolean enabledFlashLight) {
        String string = this.context.getResources().getString(R.string.scanner_flash_light_success_description, String.valueOf(enabledFlashLight));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String shoppingBagAddToCartFailureDescription(@Nullable String sku, @Nullable String errorCode) {
        Resources resources = this.context.getResources();
        int i = R.string.shopping_bag_add_to_cart_failure_description;
        if (sku == null) {
            sku = "";
        }
        if (errorCode == null) {
            errorCode = "";
        }
        String string = resources.getString(i, sku, errorCode);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String shoppingBagAddToCartSuccessDescription(@Nullable String sku) {
        Resources resources = this.context.getResources();
        int i = R.string.shopping_bag_add_to_cart_success_description;
        if (sku == null) {
            sku = "";
        }
        String string = resources.getString(i, sku);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String shoppingBagAddToCartSuccessMissingContent(@Nullable String missingContent) {
        if (missingContent == null || StringsKt.isBlank(missingContent)) {
            return getString(R.string.shopping_bag_add_to_cart_success_required_content_description);
        }
        String string = this.context.getResources().getString(R.string.shopping_bag_add_to_cart_success_missing_content_description, missingContent);
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String shoppingBagInitializationBeginDescription(@Nullable String storeName) {
        Resources resources = this.context.getResources();
        int i = R.string.shopping_bag_initialization_begin_description;
        if (storeName == null) {
            storeName = "";
        }
        String string = resources.getString(i, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String shoppingBagInitializationSuccessDescription(@Nullable String storeName) {
        Resources resources = this.context.getResources();
        int i = R.string.shopping_bag_initialization_success_description;
        if (storeName == null) {
            storeName = "";
        }
        String string = resources.getString(i, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper
    @NotNull
    public String storeListSelectStoreBeginDescription(@Nullable String storeName, @Nullable String storeId) {
        Resources resources = this.context.getResources();
        int i = R.string.store_list_select_store_begin_description;
        if (storeName == null) {
            storeName = "";
        }
        if (storeId == null) {
            storeId = "";
        }
        String string = resources.getString(i, storeName, storeId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
