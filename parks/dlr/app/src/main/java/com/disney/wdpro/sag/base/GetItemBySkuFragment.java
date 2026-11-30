package com.disney.wdpro.sag.base;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.ComposeView;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.ScanAndGoActivity;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.common.components.MobileCheckoutCartBubbleButtonAccessibilityModel;
import com.disney.wdpro.sag.common.components.MobileCheckoutCartBubbleButtonKt;
import com.disney.wdpro.sag.common.components.MobileCheckoutCartBubbleButtonModel;
import com.disney.wdpro.sag.common.domain.usecase.model.RestoredCartCopyModel;
import com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.service.model.StoreSettings;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPlugin;
import com.disney.wdpro.sag.product_price.ProductPriceBottomDialogFragment;
import com.disney.wdpro.sag.scanner.ScannerActivity;
import com.disney.wdpro.sag.tutorial.ScanAndGoTutorialActivity;
import com.disney.wdpro.sag.util.BannerUtils;
import com.disney.wdpro.sag.util.DialogUtils;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 a2\u00020\u00012\u00020\u0002:\u0001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H&¢\u0006\u0004\b\u001c\u0010\u0004J\u001b\u0010\u001f\u001a\u00020\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b\u001f\u0010 J'\u0010$\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001dH&¢\u0006\u0004\b$\u0010%J'\u0010)\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001dH&¢\u0006\u0004\b)\u0010*J)\u0010+\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b+\u0010%J'\u00101\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.H&¢\u0006\u0004\b1\u00102J-\u00103\u001a\u00020\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001d2\u0006\u0010#\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b3\u0010%J#\u00105\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u00104\u001a\u00020.H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0005H\u0016¢\u0006\u0004\b7\u0010\u0004J3\u0010<\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u001d2\u0006\u00108\u001a\u00020\u001d2\b\u0010:\u001a\u0004\u0018\u0001092\b\b\u0002\u0010;\u001a\u00020.H\u0016¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0005¢\u0006\u0004\b>\u0010\u0004J%\u0010?\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.¢\u0006\u0004\b?\u00102J\u000f\u0010@\u001a\u00020\u0005H\u0016¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010A\u001a\u00020\u0005H\u0016¢\u0006\u0004\bA\u0010\u0004J\u001f\u0010B\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,2\u0006\u00100\u001a\u00020.H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0005H\u0016¢\u0006\u0004\bD\u0010\u0004JQ\u0010I\u001a\u00020\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001d2\b\u0010#\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010F\u001a\u00020E2\u0010\b\u0002\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010G2\u0010\b\u0002\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010G¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020KH\u0016¢\u0006\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001a\u0010U\u001a\u00020T8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0016\u0010\\\u001a\u0004\u0018\u00010Y8&X¦\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8&X¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006b"}, d2 = {"Lcom/disney/wdpro/sag/base/GetItemBySkuFragment;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseFragment;", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment$Listener;", "<init>", "()V", "", "initObservers", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;", "event", "handleScannerEvents", "(Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;)V", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "cartSession", "Lcom/disney/wdpro/sag/common/domain/usecase/model/RestoredCartCopyModel;", "copyModel", "showRestoreCartDialog", "(Lcom/disney/wdpro/sag/checkout/model/CartSession;Lcom/disney/wdpro/sag/common/domain/usecase/model/RestoredCartCopyModel;)V", "launchTutorial", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuStates;", "scannerState", "handleScannerStates", "(Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuStates;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "inject", "", "copy", "onLoadingDataState", "(Ljava/lang/String;)V", "title", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "message", "onErrorLoadingProduct", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$ProductRestrictions;", "restrictions", "barcode", "onProductRestrictions", "(Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$ProductRestrictions;Ljava/lang/String;Ljava/lang/String;)V", "onNoConnectionError", "Lcom/disney/wdpro/sag/data/model/BagItem;", "product", "", "showAddToBagCTA", "isPriceCheckerFlow", "onPriceCheckedSuccessfully", "(Lcom/disney/wdpro/sag/data/model/BagItem;ZZ)V", "onErrorGettingProductPrice", "refreshCartWhenReturn", "setResultToActivity", "(Lcom/disney/wdpro/sag/checkout/model/CartSession;Z)V", "setResultForRefreshing", "facilityId", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "storeSettings", "isPriceCheck", "addItemToMMCCart", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/sag/data/service/model/StoreSettings;Z)V", "dismissPriceCheckerDialog", "showPriceCheckerDialog", "onDestroy", "onResume", "onAddItem", "(Lcom/disney/wdpro/sag/data/model/BagItem;Z)V", "onDismiss", "Lcom/disney/wdpro/support/dialog/c$c;", "hierarchy", "Lkotlin/Function0;", "onRetry", FindMerchHybridPlugin.KEY_NAME_SHOW_ERROR_BANNER, "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/c$c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$UpdateNumberOfItems;", "updateBubbleNumberOfItems", "(Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$UpdateNumberOfItems;)V", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment;", "priceCheckerDialog", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "bannerFragment", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "Landroidx/compose/ui/graphics/i0;", "colorBubbleIcon", "J", "getColorBubbleIcon-0d7_KjU", "()J", "Landroidx/compose/ui/platform/ComposeView;", "getBagBubbleComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "bagBubbleComposeView", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel;", "getGetItemBySkuParentViewModel", "()Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel;", "getItemBySkuParentViewModel", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetItemBySkuFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetItemBySkuFragment.kt\ncom/disney/wdpro/sag/base/GetItemBySkuFragment\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,286:1\n1282#2,6:287\n*S KotlinDebug\n*F\n+ 1 GetItemBySkuFragment.kt\ncom/disney/wdpro/sag/base/GetItemBySkuFragment\n*L\n267#1:287,6\n*E\n"})
public abstract class GetItemBySkuFragment extends ScanAndGoBaseFragment implements ProductPriceBottomDialogFragment.Listener {

    @NotNull
    private static final String TAG_PRICE_CHECKER_DIALOG = "PriceCheckerDialogFragment";

    @Nullable
    private ErrorBannerFragment bannerFragment;
    private final long colorBubbleIcon = i0.b.k();

    @Nullable
    private ProductPriceBottomDialogFragment priceCheckerDialog;
    public static final int $stable = 8;

    public static /* synthetic */ void addItemToMMCCart$default(GetItemBySkuFragment getItemBySkuFragment, String str, String str2, StoreSettings storeSettings, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItemToMMCCart");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        getItemBySkuFragment.addItemToMMCCart(str, str2, storeSettings, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleScannerEvents(GetItemBySkuParentViewModel.GetItemBySkuEvents event) throws NoWhenBranchMatchedException {
        if (event instanceof GetItemBySkuParentViewModel.GetItemBySkuEvents.ErrorLoadingProduct) {
            GetItemBySkuParentViewModel.GetItemBySkuEvents.ErrorLoadingProduct errorLoadingProduct = (GetItemBySkuParentViewModel.GetItemBySkuEvents.ErrorLoadingProduct) event;
            onErrorLoadingProduct(errorLoadingProduct.getTitle(), errorLoadingProduct.getSku(), errorLoadingProduct.getMessageError());
            return;
        }
        if (event instanceof GetItemBySkuParentViewModel.GetItemBySkuEvents.UpdateNumberOfItems) {
            performHapticFeedback();
            updateBubbleNumberOfItems((GetItemBySkuParentViewModel.GetItemBySkuEvents.UpdateNumberOfItems) event);
            return;
        }
        if (event instanceof GetItemBySkuParentViewModel.GetItemBySkuEvents.ProductRestriction) {
            GetItemBySkuParentViewModel.GetItemBySkuEvents.ProductRestriction productRestriction = (GetItemBySkuParentViewModel.GetItemBySkuEvents.ProductRestriction) event;
            onProductRestrictions(productRestriction.getRestrictions(), productRestriction.getMessage(), productRestriction.getSku());
            return;
        }
        if (event instanceof GetItemBySkuParentViewModel.GetItemBySkuEvents.ErrorNoConnection) {
            GetItemBySkuParentViewModel.GetItemBySkuEvents.ErrorNoConnection errorNoConnection = (GetItemBySkuParentViewModel.GetItemBySkuEvents.ErrorNoConnection) event;
            onNoConnectionError(errorNoConnection.getTitleError(), errorNoConnection.getMessageError(), errorNoConnection.getSku());
            return;
        }
        if (event instanceof GetItemBySkuParentViewModel.GetItemBySkuEvents.PriceCheckerProductSuccessful) {
            GetItemBySkuParentViewModel.GetItemBySkuEvents.PriceCheckerProductSuccessful priceCheckerProductSuccessful = (GetItemBySkuParentViewModel.GetItemBySkuEvents.PriceCheckerProductSuccessful) event;
            onPriceCheckedSuccessfully(priceCheckerProductSuccessful.getProduct(), priceCheckerProductSuccessful.getShowAddToBagCTA(), priceCheckerProductSuccessful.getIsPriceCheckerFlow());
            return;
        }
        if (event instanceof GetItemBySkuParentViewModel.GetItemBySkuEvents.ErrorCheckingPriceProduct) {
            GetItemBySkuParentViewModel.GetItemBySkuEvents.ErrorCheckingPriceProduct errorCheckingPriceProduct = (GetItemBySkuParentViewModel.GetItemBySkuEvents.ErrorCheckingPriceProduct) event;
            onErrorGettingProductPrice(errorCheckingPriceProduct.getTitleError(), errorCheckingPriceProduct.getMessageError(), errorCheckingPriceProduct.getSku());
            return;
        }
        if (event instanceof GetItemBySkuParentViewModel.GetItemBySkuEvents.AddItemToMMCBag) {
            GetItemBySkuParentViewModel.GetItemBySkuEvents.AddItemToMMCBag addItemToMMCBag = (GetItemBySkuParentViewModel.GetItemBySkuEvents.AddItemToMMCBag) event;
            addItemToMMCCart(addItemToMMCBag.getSku(), addItemToMMCBag.getFacilityId(), addItemToMMCBag.getStoreSettings(), addItemToMMCBag.getIsPriceCheck());
            return;
        }
        if (event instanceof GetItemBySkuParentViewModel.GetItemBySkuEvents.SetResultToCartScreen) {
            GetItemBySkuParentViewModel.GetItemBySkuEvents.SetResultToCartScreen setResultToCartScreen = (GetItemBySkuParentViewModel.GetItemBySkuEvents.SetResultToCartScreen) event;
            setResultToActivity(setResultToCartScreen.getCartSession(), setResultToCartScreen.getRefreshCartWhenReturn());
        } else if (event instanceof GetItemBySkuParentViewModel.GetItemBySkuEvents.LaunchTutorial) {
            launchTutorial();
        } else {
            if (!(event instanceof GetItemBySkuParentViewModel.GetItemBySkuEvents.RestoreSavedCart)) {
                throw new NoWhenBranchMatchedException();
            }
            GetItemBySkuParentViewModel.GetItemBySkuEvents.RestoreSavedCart restoreSavedCart = (GetItemBySkuParentViewModel.GetItemBySkuEvents.RestoreSavedCart) event;
            showRestoreCartDialog(restoreSavedCart.getCartSession(), restoreSavedCart.getCopyModel());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleScannerStates(GetItemBySkuParentViewModel.GetItemBySkuStates scannerState) throws NoWhenBranchMatchedException {
        if (!(scannerState instanceof GetItemBySkuParentViewModel.GetItemBySkuStates.LoadingDataState)) {
            throw new NoWhenBranchMatchedException();
        }
        onLoadingDataState(((GetItemBySkuParentViewModel.GetItemBySkuStates.LoadingDataState) scannerState).getCopyLoading());
    }

    private final void initObservers() {
        GetItemBySkuParentViewModel getItemBySkuParentViewModel = getGetItemBySkuParentViewModel();
        getItemBySkuParentViewModel.getGetItemBySkuEventsLiveData().removeObservers(getViewLifecycleOwner());
        getItemBySkuParentViewModel.getGetItemBySkuEventsLiveData().observe(getViewLifecycleOwner(), new GetItemBySkuFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.sag.base.d
            public final Object invoke(Object obj) {
                return GetItemBySkuFragment.initObservers$lambda$0$0(this.a, (GetItemBySkuParentViewModel.GetItemBySkuEvents) obj);
            }
        }));
        getItemBySkuParentViewModel.getGetItemBySKuStatesLiveData().removeObservers(getViewLifecycleOwner());
        getItemBySkuParentViewModel.getGetItemBySKuStatesLiveData().observe(getViewLifecycleOwner(), new GetItemBySkuFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.sag.base.e
            public final Object invoke(Object obj) {
                return GetItemBySkuFragment.initObservers$lambda$0$1(this.a, (GetItemBySkuParentViewModel.GetItemBySkuStates) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit initObservers$lambda$0$0(GetItemBySkuFragment getItemBySkuFragment, GetItemBySkuParentViewModel.GetItemBySkuEvents getItemBySkuEvents) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(getItemBySkuEvents);
        getItemBySkuFragment.handleScannerEvents(getItemBySkuEvents);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit initObservers$lambda$0$1(GetItemBySkuFragment getItemBySkuFragment, GetItemBySkuParentViewModel.GetItemBySkuStates getItemBySkuStates) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(getItemBySkuStates);
        getItemBySkuFragment.handleScannerStates(getItemBySkuStates);
        return Unit.INSTANCE;
    }

    private final void launchTutorial() {
        Context context = getContext();
        if (context != null) {
            getNavigator().o(ScanAndGoTutorialActivity.Companion.createNavigationEntry$default(ScanAndGoTutorialActivity.INSTANCE, context, null, 2, null));
        }
    }

    public static /* synthetic */ void onErrorGettingProductPrice$default(GetItemBySkuFragment getItemBySkuFragment, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onErrorGettingProductPrice");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        getItemBySkuFragment.onErrorGettingProductPrice(str, str2, str3);
    }

    public static /* synthetic */ void onLoadingDataState$default(GetItemBySkuFragment getItemBySkuFragment, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLoadingDataState");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        getItemBySkuFragment.onLoadingDataState(str);
    }

    public static /* synthetic */ void setResultToActivity$default(GetItemBySkuFragment getItemBySkuFragment, CartSession cartSession, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setResultToActivity");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        getItemBySkuFragment.setResultToActivity(cartSession, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showErrorBanner$default(GetItemBySkuFragment getItemBySkuFragment, String str, String str2, com.disney.wdpro.support.dialog.c.c cVar, Function0 function0, Function0 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showErrorBanner");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            cVar = com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        if ((i & 16) != 0) {
            function1 = null;
        }
        getItemBySkuFragment.showErrorBanner(str, str2, cVar, function0, function1);
    }

    private final void showRestoreCartDialog(final CartSession cartSession, RestoredCartCopyModel copyModel) {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return;
        }
        DialogUtils.showDialog$default(DialogUtils.INSTANCE, activity, copyModel.getTitle(), copyModel.getMessage(), copyModel.getConfirmCTA(), new Function0() { // from class: com.disney.wdpro.sag.base.a
            public final Object invoke() {
                return GetItemBySkuFragment.showRestoreCartDialog$lambda$0(this.a, cartSession);
            }
        }, copyModel.getDenyCTA(), new Function0() { // from class: com.disney.wdpro.sag.base.b
            public final Object invoke() {
                return GetItemBySkuFragment.showRestoreCartDialog$lambda$1(this.a);
            }
        }, false, 0, 0, 896, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRestoreCartDialog$lambda$0(GetItemBySkuFragment getItemBySkuFragment, CartSession cartSession) {
        getItemBySkuFragment.getGetItemBySkuParentViewModel().keepBagAndGoToBagScreen(cartSession);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRestoreCartDialog$lambda$1(GetItemBySkuFragment getItemBySkuFragment) {
        getItemBySkuFragment.getGetItemBySkuParentViewModel().discardBagAndContinueScanning();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateBubbleNumberOfItems$lambda$0$0(final GetItemBySkuFragment getItemBySkuFragment, int i, GetItemBySkuParentViewModel.GetItemBySkuEvents.UpdateNumberOfItems updateNumberOfItems, n1.m mVar, int i2) {
        if (mVar.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-184056519, i2, -1, "com.disney.wdpro.sag.base.GetItemBySkuFragment.updateBubbleNumberOfItems.<anonymous>.<anonymous> (GetItemBySkuFragment.kt:262)");
            }
            long colorBubbleIcon = getItemBySkuFragment.getColorBubbleIcon();
            boolean zP = mVar.P(getItemBySkuFragment);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.sag.base.c
                    public final Object invoke() {
                        return GetItemBySkuFragment.updateBubbleNumberOfItems$lambda$0$0$0$0(this.a);
                    }
                };
                mVar.G(objN);
            }
            MobileCheckoutCartBubbleButtonModel mobileCheckoutCartBubbleButtonModel = new MobileCheckoutCartBubbleButtonModel(colorBubbleIcon, null, i, (Function0) objN, 2, null);
            String accessibilityRoleIcon = updateNumberOfItems.getAccessibilityRoleIcon();
            if (accessibilityRoleIcon == null) {
                accessibilityRoleIcon = "";
            }
            String accessibilityIcon = updateNumberOfItems.getAccessibilityIcon();
            MobileCheckoutCartBubbleButtonKt.MobileCheckoutCartBubbleButton(mobileCheckoutCartBubbleButtonModel, new MobileCheckoutCartBubbleButtonAccessibilityModel(accessibilityIcon != null ? accessibilityIcon : "", accessibilityRoleIcon), mVar, 0, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateBubbleNumberOfItems$lambda$0$0$0$0(GetItemBySkuFragment getItemBySkuFragment) {
        getItemBySkuFragment.setResultForRefreshing();
        return Unit.INSTANCE;
    }

    public void addItemToMMCCart(@NotNull String barcode, @NotNull String facilityId, @Nullable StoreSettings storeSettings, boolean isPriceCheck) {
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        com.disney.wdpro.aligator.c navigator = getNavigator();
        ScanAndGoActivity.Companion companion = ScanAndGoActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        navigator.o(ScanAndGoActivity.Companion.createNavigationEntry$default(companion, contextRequireContext, true, false, false, facilityId, null, false, CollectionsKt.listOf(barcode), storeSettings, Boolean.valueOf(isPriceCheck), 108, null));
    }

    public final void dismissPriceCheckerDialog() {
        ProductPriceBottomDialogFragment productPriceBottomDialogFragment = this.priceCheckerDialog;
        if (productPriceBottomDialogFragment != null) {
            productPriceBottomDialogFragment.dismiss();
        }
        this.priceCheckerDialog = null;
    }

    @Nullable
    public abstract ComposeView getBagBubbleComposeView();

    /* JADX INFO: renamed from: getColorBubbleIcon-0d7_KjU, reason: not valid java name and from getter */
    public long getColorBubbleIcon() {
        return this.colorBubbleIcon;
    }

    @NotNull
    public abstract GetItemBySkuParentViewModel getGetItemBySkuParentViewModel();

    public abstract void inject();

    @Override // com.disney.wdpro.sag.product_price.ProductPriceBottomDialogFragment.Listener
    public void onAddItem(@NotNull BagItem product, boolean isPriceCheckerFlow) {
        ProductPriceBottomDialogFragment productPriceBottomDialogFragment;
        Intrinsics.checkNotNullParameter(product, "product");
        getGetItemBySkuParentViewModel().addItemToMMCBag(product);
        if (!isPriceCheckerFlow || (productPriceBottomDialogFragment = this.priceCheckerDialog) == null) {
            return;
        }
        productPriceBottomDialogFragment.dismiss();
    }

    public void onDestroy() {
        super.onDestroy();
        this.bannerFragment = null;
    }

    @Override // com.disney.wdpro.sag.product_price.ProductPriceBottomDialogFragment.Listener
    public void onDismiss() {
        getGetItemBySkuParentViewModel().recordAnalyticsDismissPriceCheckerDialog();
    }

    public abstract void onErrorGettingProductPrice(@Nullable String title, @NotNull String message, @Nullable String barcode);

    public abstract void onErrorLoadingProduct(@NotNull String title, @NotNull String sku, @NotNull String message);

    public abstract void onLoadingDataState(@Nullable String copy);

    public abstract void onNoConnectionError(@NotNull String title, @NotNull String message, @Nullable String barcode);

    public abstract void onPriceCheckedSuccessfully(@NotNull BagItem product, boolean showAddToBagCTA, boolean isPriceCheckerFlow);

    public abstract void onProductRestrictions(@NotNull GetItemBySkuParentViewModel.ProductRestrictions restrictions, @NotNull String message, @NotNull String barcode);

    public void onResume() {
        super.onResume();
        ErrorBannerFragment errorBannerFragment = this.bannerFragment;
        if (errorBannerFragment != null) {
            errorBannerFragment.dismiss();
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        inject();
        initObservers();
    }

    public void setResultForRefreshing() {
        GetItemBySkuParentViewModel.setResultToCartScreen$default(getGetItemBySkuParentViewModel(), false, 1, null);
    }

    public void setResultToActivity(@Nullable CartSession cartSession, boolean refreshCartWhenReturn) {
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent();
            intent.putExtra(ScannerActivity.SCAN_RESULT_CART_SESSION_KEY, cartSession);
            intent.putExtra(ScannerActivity.KEEP_BAG_WHEN_RETURN, refreshCartWhenReturn);
            Unit unit = Unit.INSTANCE;
            activity.setResult(-1, intent);
        }
        androidx.fragment.app.r activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public final void showErrorBanner(@Nullable String title, @Nullable String message, @NotNull com.disney.wdpro.support.dialog.c.c hierarchy, @Nullable Function0<Unit> onRetry, @Nullable Function0<Unit> onDismiss) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(hierarchy, "hierarchy");
        removeLoaderFragment();
        if (message != null) {
            str = message;
        } else {
            Context context = getContext();
            if (context != null) {
                message = context.getString(R.string.scanngo_there_was_a_problem_loading_the_requested_info);
                str = message;
            } else {
                str = null;
            }
        }
        BannerUtils bannerUtils = BannerUtils.INSTANCE;
        androidx.fragment.app.r activity = getActivity();
        if (title != null) {
            str2 = title;
        } else {
            Context context2 = getContext();
            if (context2 != null) {
                title = context2.getString(R.string.empty_string);
                str2 = title;
            } else {
                str2 = null;
            }
        }
        this.bannerFragment = BannerUtils.showBanner$default(bannerUtils, activity, str2, str, null, hierarchy, onRetry, onDismiss, 8, null);
    }

    public final void showPriceCheckerDialog(@NotNull BagItem product, boolean showAddToBagCTA, boolean isPriceCheckerFlow) {
        Intrinsics.checkNotNullParameter(product, "product");
        dismissPriceCheckerDialog();
        ProductPriceBottomDialogFragment productPriceBottomDialogFragmentNewInstance = ProductPriceBottomDialogFragment.INSTANCE.newInstance(product, showAddToBagCTA, isPriceCheckerFlow);
        this.priceCheckerDialog = productPriceBottomDialogFragmentNewInstance;
        if (productPriceBottomDialogFragmentNewInstance != null) {
            productPriceBottomDialogFragmentNewInstance.show(getChildFragmentManager(), TAG_PRICE_CHECKER_DIALOG);
        }
    }

    public void updateBubbleNumberOfItems(@NotNull final GetItemBySkuParentViewModel.GetItemBySkuEvents.UpdateNumberOfItems event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Integer totalOfItems = event.getTotalOfItems();
        if (totalOfItems != null) {
            final int iIntValue = totalOfItems.intValue();
            ComposeView bagBubbleComposeView = getBagBubbleComposeView();
            if (bagBubbleComposeView != null) {
                bagBubbleComposeView.setContent(v.c(-184056519, true, new Function2() { // from class: com.disney.wdpro.sag.base.f
                    public final Object invoke(Object obj, Object obj2) {
                        return GetItemBySkuFragment.updateBubbleNumberOfItems$lambda$0$0(this.a, iIntValue, event, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }));
            } else {
                ViewExtKt.i(getBagBubbleComposeView());
            }
            ProductPriceBottomDialogFragment productPriceBottomDialogFragment = this.priceCheckerDialog;
            if (productPriceBottomDialogFragment != null) {
                productPriceBottomDialogFragment.showItemAddedState();
            }
        }
    }
}
