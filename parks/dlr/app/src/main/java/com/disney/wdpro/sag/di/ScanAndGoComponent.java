package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.analytics.payments.DPayAnalyticsHelperManager;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.bag.di.MyBagSubComponent;
import com.disney.wdpro.sag.checkout.di.CheckoutSubComponent;
import com.disney.wdpro.sag.confirmation.di.OrderConfirmationSubComponent;
import com.disney.wdpro.sag.find_merchandise.di.FindMerchandiseSubcomponent;
import com.disney.wdpro.sag.manual_enter_barcode.di.ManualEnterCodeSubComponent;
import com.disney.wdpro.sag.price_checker.di.PriceCheckerStartSubComponent;
import com.disney.wdpro.sag.product_price.di.ProductPriceBottomDialogSubComponent;
import com.disney.wdpro.sag.purchases.di.PastPurchasesSubcomponent;
import com.disney.wdpro.sag.scanner.di.ScannerSubComponent;
import com.disney.wdpro.sag.store_list_uplift.di.StoreListUpliftSubcomponent;
import com.disney.wdpro.sag.stores.di.StoreListSubcomponent;
import com.disney.wdpro.sag.tutorial.di.ScanAndGoTutorialSubcomponent;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.webpage.di.WebViewSubcomponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u001bH&J\b\u0010\u001c\u001a\u00020\u001dH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/di/ScanAndGoComponent;", "", "storeListSubcomponentBuilder", "Lcom/disney/wdpro/sag/stores/di/StoreListSubcomponent$Builder;", "storeListUpliftSubcomponentBuilder", "Lcom/disney/wdpro/sag/store_list_uplift/di/StoreListUpliftSubcomponent$Builder;", "getPriceCheckerStartSubComponentBuilder", "Lcom/disney/wdpro/sag/price_checker/di/PriceCheckerStartSubComponent$Builder;", "getProductPriceBottomDialogSubComponentBuilder", "Lcom/disney/wdpro/sag/product_price/di/ProductPriceBottomDialogSubComponent$Builder;", "getScannerSubComponentBuilder", "Lcom/disney/wdpro/sag/scanner/di/ScannerSubComponent$Builder;", "getManualEnterCodeSubComponentBuilder", "Lcom/disney/wdpro/sag/manual_enter_barcode/di/ManualEnterCodeSubComponent$Builder;", "getMyBagSubcomponentBuilder", "Lcom/disney/wdpro/sag/bag/di/MyBagSubComponent$Builder;", "getCheckoutSubcomponentBuilder", "Lcom/disney/wdpro/sag/checkout/di/CheckoutSubComponent$Builder;", "getPastPurchasesSubcomponentBuilder", "Lcom/disney/wdpro/sag/purchases/di/PastPurchasesSubcomponent$Builder;", "getWebViewSubcomponentBuilder", "Lcom/disney/wdpro/sag/webpage/di/WebViewSubcomponent$Builder;", "getOrderConfirmationSubcomponentBuilder", "Lcom/disney/wdpro/sag/confirmation/di/OrderConfirmationSubComponent$Builder;", "getTutorialSubcomponentBuilder", "Lcom/disney/wdpro/sag/tutorial/di/ScanAndGoTutorialSubcomponent$Builder;", "getFindMerchandiseSubcomponentBuilder", "Lcom/disney/wdpro/sag/find_merchandise/di/FindMerchandiseSubcomponent$Builder;", "getDPayAnalyticsManager", "Lcom/disney/wdpro/sag/analytics/payments/DPayAnalyticsHelperManager;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface ScanAndGoComponent {
    @NotNull
    CheckoutSubComponent.Builder getCheckoutSubcomponentBuilder();

    @NotNull
    DPayAnalyticsHelperManager getDPayAnalyticsManager();

    @NotNull
    FindMerchandiseSubcomponent.Builder getFindMerchandiseSubcomponentBuilder();

    @NotNull
    ManualEnterCodeSubComponent.Builder getManualEnterCodeSubComponentBuilder();

    @NotNull
    MyBagSubComponent.Builder getMyBagSubcomponentBuilder();

    @NotNull
    OrderConfirmationSubComponent.Builder getOrderConfirmationSubcomponentBuilder();

    @NotNull
    PastPurchasesSubcomponent.Builder getPastPurchasesSubcomponentBuilder();

    @NotNull
    PriceCheckerStartSubComponent.Builder getPriceCheckerStartSubComponentBuilder();

    @NotNull
    ProductPriceBottomDialogSubComponent.Builder getProductPriceBottomDialogSubComponentBuilder();

    @NotNull
    ScannerSubComponent.Builder getScannerSubComponentBuilder();

    @NotNull
    ScanAndGoTutorialSubcomponent.Builder getTutorialSubcomponentBuilder();

    @NotNull
    WebViewSubcomponent.Builder getWebViewSubcomponentBuilder();

    @NotNull
    StoreListSubcomponent.Builder storeListSubcomponentBuilder();

    @NotNull
    StoreListUpliftSubcomponent.Builder storeListUpliftSubcomponentBuilder();
}
