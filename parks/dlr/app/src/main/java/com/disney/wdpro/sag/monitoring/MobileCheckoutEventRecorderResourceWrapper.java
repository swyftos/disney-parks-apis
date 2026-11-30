package com.disney.wdpro.sag.monitoring;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b8\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0011\bf\u0018\u00002\u00020\u0001J\u001c\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0003H&J\u001c\u0010!\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0003H&J\u0012\u00103\u001a\u00020\u00032\b\u00104\u001a\u0004\u0018\u00010\u0003H&J\u0012\u00107\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u00108\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u00109\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010:\u001a\u00020\u00032\u0006\u0010;\u001a\u00020<H&J\u0010\u0010=\u001a\u00020\u00032\u0006\u0010;\u001a\u00020<H&J\u0010\u0010>\u001a\u00020\u00032\u0006\u0010;\u001a\u00020<H&J\u0012\u0010?\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010@\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010A\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u001a\u0010B\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010C\u001a\u00020DH&J\u0012\u0010E\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010F\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010G\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010H\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010I\u001a\u00020\u00032\u0006\u0010;\u001a\u00020<H&J\u0010\u0010J\u001a\u00020\u00032\u0006\u0010;\u001a\u00020<H&J\u0010\u0010K\u001a\u00020\u00032\u0006\u0010;\u001a\u00020<H&J\u0012\u0010L\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010M\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010N\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010O\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010P\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010Q\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010R\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010S\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010T\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\r\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0005R\u0012\u0010\u000f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0005R\u0012\u0010\u0011\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0005R\u0012\u0010\u0013\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0005R\u0012\u0010\u0015\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0005R\u0012\u0010\u0019\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0005R\u0012\u0010\u001b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0005R\u0012\u0010#\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0005R\u0012\u0010%\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0005R\u0012\u0010'\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0005R\u0012\u0010)\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0005R\u0012\u0010+\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0005R\u0012\u0010-\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0005R\u0012\u0010/\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0005R\u0012\u00101\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0005R\u0012\u00105\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006UÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "", "storeListInitializationBeginDescription", "", "getStoreListInitializationBeginDescription", "()Ljava/lang/String;", "storeListInitializationSuccessfulDescription", "getStoreListInitializationSuccessfulDescription", "storeListInitializationFailureDescription", "getStoreListInitializationFailureDescription", "storeListSelectStoreBeginDescription", "storeName", "storeId", "storeListPurchaseHistoryBeginDescription", "getStoreListPurchaseHistoryBeginDescription", "storeListCloseListBeginDescription", "getStoreListCloseListBeginDescription", "storeListUpLiftPageLoadBeginDescription", "getStoreListUpLiftPageLoadBeginDescription", "storeListUpLiftPageLoadSuccessDescription", "getStoreListUpLiftPageLoadSuccessDescription", "storeListUpLiftPageLoadFailureDescription", "getStoreListUpLiftPageLoadFailureDescription", "shoppingBagInitializationBeginDescription", "shoppingBagInitializationSuccessDescription", "shoppingBagDisplayTutorialBeginDescription", "getShoppingBagDisplayTutorialBeginDescription", "shoppingBagAddToCartBeginDescription", "getShoppingBagAddToCartBeginDescription", "shoppingBagAddToCartSuccessDescription", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "shoppingBagAddToCartSuccessMissingContent", "missingContent", "shoppingBagAddToCartFailureDescription", "errorCode", "shoppingBagScanItemBeginDescription", "getShoppingBagScanItemBeginDescription", "shoppingBagCheckoutBeginDescription", "getShoppingBagCheckoutBeginDescription", "shoppingBagSecondaryLoginBeginDescription", "getShoppingBagSecondaryLoginBeginDescription", "shoppingBagSecondaryLoginSuccessDescription", "getShoppingBagSecondaryLoginSuccessDescription", "shoppingBagSecondaryLoginFailureDescription", "getShoppingBagSecondaryLoginFailureDescription", "pastOrdersSecondaryLoginBeginDescription", "getPastOrdersSecondaryLoginBeginDescription", "pastOrdersSecondaryLoginSuccessDescription", "getPastOrdersSecondaryLoginSuccessDescription", "pastOrdersSecondaryLoginFailureDescription", "getPastOrdersSecondaryLoginFailureDescription", "pastOrdersViewDetailsBeginDescription", "orderId", "pastOrdersBackBeginDescription", "getPastOrdersBackBeginDescription", "scannerInitializationBeginDescription", "scannerInitializationSuccessDescription", "scannerInitializationFailureDescription", "scannerToggleFlashLightBeginDescription", "enabledFlashLight", "", "scannerToggleFlashLightSuccessDescription", "scannerToggleFlashLightFailureDescription", "scannerGetProductDetailsBeginDescription", "scannerGetProductDetailsSuccessDescription", "scannerGetProductDetailsFailureDescription", "scannerManualEnterGoToShoppingBagDescription", "numberOfItems", "", "scannerErrorContentDescription", "priceCheckerInitializationBeginDescription", "priceCheckerInitializationSuccessDescription", "priceCheckerInitializationFailureDescription", "priceCheckerToggleFlashLightBeginDescription", "priceCheckerToggleFlashLightSuccessDescription", "priceCheckerToggleFlashLightFailureDescription", "priceCheckerGetProductDetailsBeginDescription", "priceCheckerGetProductDetailsSuccessDescription", "priceCheckerGetProductDetailsFailureDescription", "manualEnterCodeDisplay", "manualEnterCodeGoBackToScanner", "priceCheckerManualEnterCodeDisplay", "priceCheckerManualEnterCodeGoBackToScanner", "scannerAddItemLog", "scannerAddItemLogFailure", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface MobileCheckoutEventRecorderResourceWrapper {
    @NotNull
    String getPastOrdersBackBeginDescription();

    @NotNull
    String getPastOrdersSecondaryLoginBeginDescription();

    @NotNull
    String getPastOrdersSecondaryLoginFailureDescription();

    @NotNull
    String getPastOrdersSecondaryLoginSuccessDescription();

    @NotNull
    String getShoppingBagAddToCartBeginDescription();

    @NotNull
    String getShoppingBagCheckoutBeginDescription();

    @NotNull
    String getShoppingBagDisplayTutorialBeginDescription();

    @NotNull
    String getShoppingBagScanItemBeginDescription();

    @NotNull
    String getShoppingBagSecondaryLoginBeginDescription();

    @NotNull
    String getShoppingBagSecondaryLoginFailureDescription();

    @NotNull
    String getShoppingBagSecondaryLoginSuccessDescription();

    @NotNull
    String getStoreListCloseListBeginDescription();

    @NotNull
    String getStoreListInitializationBeginDescription();

    @NotNull
    String getStoreListInitializationFailureDescription();

    @NotNull
    String getStoreListInitializationSuccessfulDescription();

    @NotNull
    String getStoreListPurchaseHistoryBeginDescription();

    @NotNull
    String getStoreListUpLiftPageLoadBeginDescription();

    @NotNull
    String getStoreListUpLiftPageLoadFailureDescription();

    @NotNull
    String getStoreListUpLiftPageLoadSuccessDescription();

    @NotNull
    String manualEnterCodeDisplay(@Nullable String storeName);

    @NotNull
    String manualEnterCodeGoBackToScanner(@Nullable String storeName);

    @NotNull
    String pastOrdersViewDetailsBeginDescription(@Nullable String orderId);

    @NotNull
    String priceCheckerGetProductDetailsBeginDescription(@Nullable String storeName);

    @NotNull
    String priceCheckerGetProductDetailsFailureDescription(@Nullable String storeName);

    @NotNull
    String priceCheckerGetProductDetailsSuccessDescription(@Nullable String storeName);

    @NotNull
    String priceCheckerInitializationBeginDescription(@Nullable String storeName);

    @NotNull
    String priceCheckerInitializationFailureDescription(@Nullable String storeName);

    @NotNull
    String priceCheckerInitializationSuccessDescription(@Nullable String storeName);

    @NotNull
    String priceCheckerManualEnterCodeDisplay(@Nullable String storeName);

    @NotNull
    String priceCheckerManualEnterCodeGoBackToScanner(@Nullable String storeName);

    @NotNull
    String priceCheckerToggleFlashLightBeginDescription(boolean enabledFlashLight);

    @NotNull
    String priceCheckerToggleFlashLightFailureDescription(boolean enabledFlashLight);

    @NotNull
    String priceCheckerToggleFlashLightSuccessDescription(boolean enabledFlashLight);

    @NotNull
    String scannerAddItemLog(@Nullable String sku);

    @NotNull
    String scannerAddItemLogFailure(@Nullable String sku);

    @NotNull
    String scannerErrorContentDescription(@Nullable String storeName);

    @NotNull
    String scannerGetProductDetailsBeginDescription(@Nullable String storeName);

    @NotNull
    String scannerGetProductDetailsFailureDescription(@Nullable String storeName);

    @NotNull
    String scannerGetProductDetailsSuccessDescription(@Nullable String storeName);

    @NotNull
    String scannerInitializationBeginDescription(@Nullable String storeName);

    @NotNull
    String scannerInitializationFailureDescription(@Nullable String storeName);

    @NotNull
    String scannerInitializationSuccessDescription(@Nullable String storeName);

    @NotNull
    String scannerManualEnterGoToShoppingBagDescription(@Nullable String storeName, int numberOfItems);

    @NotNull
    String scannerToggleFlashLightBeginDescription(boolean enabledFlashLight);

    @NotNull
    String scannerToggleFlashLightFailureDescription(boolean enabledFlashLight);

    @NotNull
    String scannerToggleFlashLightSuccessDescription(boolean enabledFlashLight);

    @NotNull
    String shoppingBagAddToCartFailureDescription(@Nullable String sku, @Nullable String errorCode);

    @NotNull
    String shoppingBagAddToCartSuccessDescription(@Nullable String sku);

    @NotNull
    String shoppingBagAddToCartSuccessMissingContent(@Nullable String missingContent);

    @NotNull
    String shoppingBagInitializationBeginDescription(@Nullable String storeName);

    @NotNull
    String shoppingBagInitializationSuccessDescription(@Nullable String storeName);

    @NotNull
    String storeListSelectStoreBeginDescription(@Nullable String storeName, @Nullable String storeId);
}
