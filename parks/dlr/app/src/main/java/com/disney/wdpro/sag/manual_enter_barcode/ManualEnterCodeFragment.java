package com.disney.wdpro.sag.manual_enter_barcode;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.GetItemBySkuFragment;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.checkout.model.SignedCart;
import com.disney.wdpro.sag.common.OnBackButtonPressedListener;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.common.header.HeaderManager;
import com.disney.wdpro.sag.common.viewmodel.GetItemBySkuAccessibilityModel;
import com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.data.service.model.StoreSettings;
import com.disney.wdpro.sag.databinding.ManualEnterCodeFragmentBinding;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.sag.manual_enter_barcode.di.ManualEnterCodeModule;
import com.disney.wdpro.sag.manual_enter_barcode.model.ManualEnterCodeContentModel;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.input.DisneyEditText;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 u2\u00020\u00012\u00020\u0002:\u0001uB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0013\u0010\u001a\u001a\u00020\u0005*\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010$\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004J\u0019\u0010+\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b+\u0010\u0016J'\u0010/\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0013H\u0016¢\u0006\u0004\b/\u00100J'\u00104\u001a\u00020\u00052\u0006\u00102\u001a\u0002012\u0006\u0010.\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0013H\u0016¢\u0006\u0004\b4\u00105J!\u0010:\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u0001062\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J1\u0010@\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\u00132\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010?\u001a\u000208H\u0016¢\u0006\u0004\b@\u0010AJ'\u0010F\u001a\u00020\u00052\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u0002082\u0006\u0010E\u001a\u000208H\u0016¢\u0006\u0004\bF\u0010GJ+\u0010H\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010\u00132\u0006\u0010.\u001a\u00020\u00132\b\u00103\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bH\u00100J)\u0010I\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u00132\b\u00103\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bI\u00100J\u000f\u0010J\u001a\u00020\u0005H\u0016¢\u0006\u0004\bJ\u0010\u0004J\u000f\u0010K\u001a\u00020\u0005H\u0016¢\u0006\u0004\bK\u0010\u0004J\u0017\u0010N\u001a\u00020\u00052\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OR(\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0016\u0010X\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001b\u0010^\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u001b\u0010c\u001a\u00020_8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b`\u0010[\u001a\u0004\ba\u0010bR\u0016\u0010e\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020g8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bj\u0010kR\u0014\u0010p\u001a\u00020m8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0014\u0010t\u001a\u00020q8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\br\u0010s¨\u0006v"}, d2 = {"Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeFragment;", "Lcom/disney/wdpro/sag/base/GetItemBySkuFragment;", "Lcom/disney/wdpro/sag/common/OnBackButtonPressedListener;", "<init>", "()V", "", "initHeader", "initViews", "initObservers", "Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$ManualEnterCodeStates;", "manualEnterCodeState", "handleManualEnterCodeStates", "(Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$ManualEnterCodeStates;)V", "Lcom/disney/wdpro/sag/manual_enter_barcode/model/ManualEnterCodeContentModel;", "contentModel", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuAccessibilityModel;", "accessibilityModel", "setUI", "(Lcom/disney/wdpro/sag/manual_enter_barcode/model/ManualEnterCodeContentModel;Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuAccessibilityModel;)V", "", "errorMessage", "showErrorMessage", "(Ljava/lang/String;)V", "hideErrorMessage", "closeLoader", "Landroid/view/View;", "setupBarcodeEditTextAccessibility", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "inject", "copy", "onLoadingDataState", "title", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "message", "onErrorLoadingProduct", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$ProductRestrictions;", "restrictions", "barcode", "onProductRestrictions", "(Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$ProductRestrictions;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "cartSession", "", "refreshCartWhenReturn", "setResultToActivity", "(Lcom/disney/wdpro/sag/checkout/model/CartSession;Z)V", "facilityId", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "storeSettings", "isPriceCheck", "addItemToMMCCart", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/sag/data/service/model/StoreSettings;Z)V", "Lcom/disney/wdpro/sag/data/model/BagItem;", "product", "showAddToBagCTA", "isPriceCheckerFlow", "onPriceCheckedSuccessfully", "(Lcom/disney/wdpro/sag/data/model/BagItem;ZZ)V", "onErrorGettingProductPrice", "onNoConnectionError", "onBackPressed", "setResultForRefreshing", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$UpdateNumberOfItems;", "event", "updateBubbleNumberOfItems", "(Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$UpdateNumberOfItems;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "launchedFromScanner", "Z", "manualEnterCodeViewModel$delegate", "Lkotlin/Lazy;", "getManualEnterCodeViewModel", "()Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel;", "manualEnterCodeViewModel", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "fullScreenLoader$delegate", "getFullScreenLoader", "()Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "fullScreenLoader", "Lcom/disney/wdpro/sag/databinding/ManualEnterCodeFragmentBinding;", "binding", "Lcom/disney/wdpro/sag/databinding/ManualEnterCodeFragmentBinding;", "Landroidx/compose/ui/platform/ComposeView;", "bubbleBagComposeView", "Landroidx/compose/ui/platform/ComposeView;", "getBagBubbleComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "bagBubbleComposeView", "Landroidx/compose/ui/graphics/i0;", "getColorBubbleIcon-0d7_KjU", "()J", "colorBubbleIcon", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel;", "getGetItemBySkuParentViewModel", "()Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel;", "getItemBySkuParentViewModel", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ManualEnterCodeFragment extends GetItemBySkuFragment implements OnBackButtonPressedListener {

    @NotNull
    private static final String LAUNCHED_FROM_SCANNER = "LAUNCHED_FROM_SCANNER";
    private ManualEnterCodeFragmentBinding binding;
    private ComposeView bubbleBagComposeView;
    private boolean launchedFromScanner;

    @Inject
    public k<ManualEnterCodeViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: manualEnterCodeViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy manualEnterCodeViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.disney.wdpro.sag.manual_enter_barcode.a
        public final Object invoke() {
            return ManualEnterCodeFragment.manualEnterCodeViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: fullScreenLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fullScreenLoader = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.sag.manual_enter_barcode.b
        public final Object invoke() {
            return ManualEnterCodeFragment.fullScreenLoader_delegate$lambda$0();
        }
    });

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeFragment$Companion;", "", "<init>", "()V", ManualEnterCodeFragment.LAUNCHED_FROM_SCANNER, "", "newInstance", "Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeFragment;", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "isFirstScreenOfScannerFlow", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.createNavigationEntry(z);
        }

        private final ManualEnterCodeFragment newInstance() {
            return new ManualEnterCodeFragment();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(boolean isFirstScreenOfScannerFlow) {
            ManualEnterCodeFragment manualEnterCodeFragmentNewInstance = newInstance();
            Bundle bundle = new Bundle();
            bundle.putBoolean(ManualEnterCodeFragment.LAUNCHED_FROM_SCANNER, isFirstScreenOfScannerFlow);
            manualEnterCodeFragmentNewInstance.setArguments(bundle);
            FragmentNavigationEntry.b bVarWithAnimations = new FragmentNavigationEntry.b(manualEnterCodeFragmentNewInstance).withAnimations(new com.disney.wdpro.support.anim.e());
            if (isFirstScreenOfScannerFlow) {
                bVarWithAnimations.m();
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVarWithAnimations.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    private final void closeLoader() {
        removeLoaderFragment();
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding = this.binding;
        if (manualEnterCodeFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBinding = null;
        }
        HyperionButton hyperionButton = manualEnterCodeFragmentBinding.buttonSubmitSKU;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "buttonSubmitSKU");
        ViewExtensionsKt.makeVisible(hyperionButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FullScreenLoaderDialogFragment fullScreenLoader_delegate$lambda$0() {
        return FullScreenLoaderDialogFragment.INSTANCE.createNewInstance(Integer.valueOf(R.string.loading), Integer.valueOf(R.color.scanngo_color_transparent_white), FullScreenLoaderDialogFragment.LoaderPosition.BOTTOM);
    }

    private final ManualEnterCodeViewModel getManualEnterCodeViewModel() {
        return (ManualEnterCodeViewModel) this.manualEnterCodeViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleManualEnterCodeStates(ManualEnterCodeViewModel.ManualEnterCodeStates manualEnterCodeState) throws NoWhenBranchMatchedException {
        if (!(manualEnterCodeState instanceof ManualEnterCodeViewModel.ManualEnterCodeStates.ValidatedLengthBarcodeState)) {
            if (manualEnterCodeState instanceof ManualEnterCodeViewModel.ManualEnterCodeStates.ErrorBarcodeFormatState) {
                showErrorMessage(((ManualEnterCodeViewModel.ManualEnterCodeStates.ErrorBarcodeFormatState) manualEnterCodeState).getErrorMessage());
                return;
            } else {
                if (!(manualEnterCodeState instanceof ManualEnterCodeViewModel.ManualEnterCodeStates.SetUI)) {
                    throw new NoWhenBranchMatchedException();
                }
                ManualEnterCodeViewModel.ManualEnterCodeStates.SetUI setUI = (ManualEnterCodeViewModel.ManualEnterCodeStates.SetUI) manualEnterCodeState;
                setUI(setUI.getContentModel(), setUI.getAccessibilityModel());
                return;
            }
        }
        boolean hasMinChars = ((ManualEnterCodeViewModel.ManualEnterCodeStates.ValidatedLengthBarcodeState) manualEnterCodeState).getHasMinChars();
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding = this.binding;
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding2 = null;
        if (manualEnterCodeFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBinding = null;
        }
        manualEnterCodeFragmentBinding.buttonSubmitSKU.setEnabled(hasMinChars);
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding3 = this.binding;
        if (manualEnterCodeFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            manualEnterCodeFragmentBinding2 = manualEnterCodeFragmentBinding3;
        }
        manualEnterCodeFragmentBinding2.textInputLayoutBarcodeScanAndGo.setEndIconVisible(hasMinChars);
    }

    private final void hideErrorMessage() {
        Context context = getContext();
        if (context != null) {
            ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding = this.binding;
            ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding2 = null;
            if (manualEnterCodeFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                manualEnterCodeFragmentBinding = null;
            }
            ViewExtKt.i(manualEnterCodeFragmentBinding.linearIconTextError);
            ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding3 = this.binding;
            if (manualEnterCodeFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                manualEnterCodeFragmentBinding3 = null;
            }
            manualEnterCodeFragmentBinding3.editTextBarcodeNumber.setBackgroundTintList(androidx.core.content.a.getColorStateList(context, R.color.text_gray));
            ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding4 = this.binding;
            if (manualEnterCodeFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                manualEnterCodeFragmentBinding2 = manualEnterCodeFragmentBinding4;
            }
            manualEnterCodeFragmentBinding2.textInputLayoutBarcodeScanAndGo.setHintTextColor(androidx.core.content.a.getColorStateList(context, R.color.text_gray));
        }
    }

    private final void initHeader() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.bubbleBagComposeView = new ComposeView(contextRequireContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        HeaderManager headerManager = getHeaderManager();
        headerManager.showActionBarHeaderNoAnimation();
        headerManager.updateTitle(getString(R.string.enter_barcode_number));
        HeaderManager headerManager2 = getHeaderManager();
        View view = this.bubbleBagComposeView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bubbleBagComposeView");
            view = null;
        }
        headerManager2.modifyHeaderRightView(view);
        headerManager.hideDismissNavigation();
    }

    private final void initObservers() {
        ManualEnterCodeViewModel manualEnterCodeViewModel = getManualEnterCodeViewModel();
        manualEnterCodeViewModel.getManualEnterStatesLiveData().removeObservers(getViewLifecycleOwner());
        manualEnterCodeViewModel.getManualEnterStatesLiveData().observe(getViewLifecycleOwner(), new ManualEnterCodeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.sag.manual_enter_barcode.c
            public final Object invoke(Object obj) {
                return ManualEnterCodeFragment.initObservers$lambda$0$0(this.a, (ManualEnterCodeViewModel.ManualEnterCodeStates) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit initObservers$lambda$0$0(ManualEnterCodeFragment manualEnterCodeFragment, ManualEnterCodeViewModel.ManualEnterCodeStates manualEnterCodeStates) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(manualEnterCodeStates);
        manualEnterCodeFragment.handleManualEnterCodeStates(manualEnterCodeStates);
        return Unit.INSTANCE;
    }

    private final void initViews() {
        Window window;
        Window window2;
        r activity = getActivity();
        if (activity != null && (window2 = activity.getWindow()) != null) {
            window2.clearFlags(ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE);
        }
        r activity2 = getActivity();
        if (activity2 != null && (window = activity2.getWindow()) != null) {
            window.setSoftInputMode(20);
        }
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding = this.binding;
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding2 = null;
        if (manualEnterCodeFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBinding = null;
        }
        manualEnterCodeFragmentBinding.viewScanBarCode.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.manual_enter_barcode.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualEnterCodeFragment.initViews$lambda$0(this.a, view);
            }
        });
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding3 = this.binding;
        if (manualEnterCodeFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBinding3 = null;
        }
        final DisneyEditText disneyEditText = manualEnterCodeFragmentBinding3.editTextBarcodeNumber;
        int i = R.string.scanngo_accessibility_edit_barcode_required;
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding4 = this.binding;
        if (manualEnterCodeFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBinding4 = null;
        }
        disneyEditText.setContentDescription(getString(i, new Object[]{manualEnterCodeFragmentBinding4.textViewBarcodeLength.getText()}));
        InputFilter[] filters = disneyEditText.getFilters();
        Intrinsics.checkNotNullExpressionValue(filters, "getFilters(...)");
        disneyEditText.setFilters((InputFilter[]) ArraysKt.plus(filters, new InputFilter.LengthFilter(20)));
        Intrinsics.checkNotNull(disneyEditText);
        setupBarcodeEditTextAccessibility(disneyEditText);
        EditTextExtensionsKt.afterTextChanged(disneyEditText, new Function1() { // from class: com.disney.wdpro.sag.manual_enter_barcode.f
            public final Object invoke(Object obj) {
                return ManualEnterCodeFragment.initViews$lambda$1$0(this.a, disneyEditText, (String) obj);
            }
        });
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding5 = this.binding;
        if (manualEnterCodeFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            manualEnterCodeFragmentBinding2 = manualEnterCodeFragmentBinding5;
        }
        manualEnterCodeFragmentBinding2.buttonSubmitSKU.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.manual_enter_barcode.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualEnterCodeFragment.initViews$lambda$2(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$0(ManualEnterCodeFragment manualEnterCodeFragment, View view) {
        manualEnterCodeFragment.getManualEnterCodeViewModel().recordGoBackToScannerEvent();
        manualEnterCodeFragment.getNavigator().j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViews$lambda$1$0(ManualEnterCodeFragment manualEnterCodeFragment, DisneyEditText disneyEditText, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        manualEnterCodeFragment.getManualEnterCodeViewModel().validateMinLengthBarcode(str);
        int i = R.string.scanngo_accessibility_edit_barcode_value_required;
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding = manualEnterCodeFragment.binding;
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding2 = null;
        if (manualEnterCodeFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBinding = null;
        }
        CharSequence hint = manualEnterCodeFragmentBinding.textInputLayoutBarcodeScanAndGo.getHint();
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding3 = manualEnterCodeFragment.binding;
        if (manualEnterCodeFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            manualEnterCodeFragmentBinding2 = manualEnterCodeFragmentBinding3;
        }
        disneyEditText.setContentDescription(manualEnterCodeFragment.getString(i, new Object[]{hint, str, manualEnterCodeFragmentBinding2.textViewBarcodeLength.getText()}));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$2(ManualEnterCodeFragment manualEnterCodeFragment, View view) {
        manualEnterCodeFragment.hideErrorMessage();
        manualEnterCodeFragment.dismissPriceCheckerDialog();
        ManualEnterCodeViewModel manualEnterCodeViewModel = manualEnterCodeFragment.getManualEnterCodeViewModel();
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding = manualEnterCodeFragment.binding;
        if (manualEnterCodeFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBinding = null;
        }
        manualEnterCodeViewModel.validateBarcode(manualEnterCodeFragmentBinding.editTextBarcodeNumber.getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ManualEnterCodeViewModel manualEnterCodeViewModel_delegate$lambda$0(ManualEnterCodeFragment manualEnterCodeFragment) {
        return (ManualEnterCodeViewModel) v1.d(manualEnterCodeFragment, manualEnterCodeFragment.getViewModelFactory()).a(ManualEnterCodeViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onLoadingDataState$lambda$0(ManualEnterCodeFragment manualEnterCodeFragment) {
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding = manualEnterCodeFragment.binding;
        if (manualEnterCodeFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBinding = null;
        }
        HyperionButton hyperionButton = manualEnterCodeFragmentBinding.buttonSubmitSKU;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "buttonSubmitSKU");
        ViewExtensionsKt.makeGone(hyperionButton);
        return Unit.INSTANCE;
    }

    private final void setUI(ManualEnterCodeContentModel contentModel, GetItemBySkuAccessibilityModel accessibilityModel) {
        getHeaderManager().updateTitle(contentModel.getTitle());
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding = this.binding;
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding2 = null;
        if (manualEnterCodeFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBinding = null;
        }
        manualEnterCodeFragmentBinding.textViewMainText.setText(contentModel.getMainText());
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding3 = this.binding;
        if (manualEnterCodeFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBinding3 = null;
        }
        manualEnterCodeFragmentBinding3.textInputLayoutBarcodeScanAndGo.setHint(contentModel.getPlaceholder());
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding4 = this.binding;
        if (manualEnterCodeFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBinding4 = null;
        }
        manualEnterCodeFragmentBinding4.textViewBarcodeLength.setText(contentModel.getBarcodeLength());
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding5 = this.binding;
        if (manualEnterCodeFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBinding5 = null;
        }
        manualEnterCodeFragmentBinding5.textScanBarCode.setText(contentModel.getScanBarcode());
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding6 = this.binding;
        if (manualEnterCodeFragmentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            manualEnterCodeFragmentBinding2 = manualEnterCodeFragmentBinding6;
        }
        manualEnterCodeFragmentBinding2.buttonSubmitSKU.setText(contentModel.getSubmitCTA());
        updateBubbleNumberOfItems(new GetItemBySkuParentViewModel.GetItemBySkuEvents.UpdateNumberOfItems(contentModel.getBubbleNumberOfItems(), accessibilityModel.getNumberOfItemsItemsInBag(), accessibilityModel.getRoleForBagIcon()));
    }

    private final void setupBarcodeEditTextAccessibility(View view) {
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.sag.manual_enter_barcode.ManualEnterCodeFragment.setupBarcodeEditTextAccessibility.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setHintText(null);
                info.setShowingHintText(false);
            }
        });
    }

    private final void showErrorMessage(String errorMessage) {
        closeLoader();
        Context context = getContext();
        if (context != null) {
            if (errorMessage == null) {
                hideErrorMessage();
                return;
            }
            ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding = this.binding;
            ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding2 = null;
            if (manualEnterCodeFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                manualEnterCodeFragmentBinding = null;
            }
            manualEnterCodeFragmentBinding.textViewErrorBarcode.setText(errorMessage);
            ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding3 = this.binding;
            if (manualEnterCodeFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                manualEnterCodeFragmentBinding3 = null;
            }
            ViewExtKt.j(manualEnterCodeFragmentBinding3.linearIconTextError);
            ColorStateList colorStateList = androidx.core.content.a.getColorStateList(context, R.color.hyperion_orange_700);
            ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding4 = this.binding;
            if (manualEnterCodeFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                manualEnterCodeFragmentBinding4 = null;
            }
            manualEnterCodeFragmentBinding4.textInputLayoutBarcodeScanAndGo.setHintTextColor(colorStateList);
            ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding5 = this.binding;
            if (manualEnterCodeFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                manualEnterCodeFragmentBinding5 = null;
            }
            final DisneyEditText disneyEditText = manualEnterCodeFragmentBinding5.editTextBarcodeNumber;
            int i = R.string.scanngo_accessibility_edit_barcode_required_error_value;
            ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding6 = this.binding;
            if (manualEnterCodeFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                manualEnterCodeFragmentBinding2 = manualEnterCodeFragmentBinding6;
            }
            disneyEditText.setContentDescription(getString(i, new Object[]{errorMessage, manualEnterCodeFragmentBinding2.editTextBarcodeNumber.getText()}));
            disneyEditText.setBackgroundTintList(colorStateList);
            disneyEditText.post(new Runnable() { // from class: com.disney.wdpro.sag.manual_enter_barcode.d
                @Override // java.lang.Runnable
                public final void run() {
                    ManualEnterCodeFragment.showErrorMessage$lambda$0$0$0(disneyEditText);
                }
            });
            Intrinsics.checkNotNull(disneyEditText);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showErrorMessage$lambda$0$0$0(DisneyEditText disneyEditText) {
        disneyEditText.sendAccessibilityEvent(8);
        Intrinsics.checkNotNull(disneyEditText);
        ViewExtKt.e(disneyEditText);
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void addItemToMMCCart(@NotNull String barcode, @NotNull String facilityId, @Nullable StoreSettings storeSettings, boolean isPriceCheck) {
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        closeLoader();
        super.addItemToMMCCart(barcode, facilityId, storeSettings, isPriceCheck);
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    @NotNull
    public ComposeView getBagBubbleComposeView() {
        ComposeView composeView = this.bubbleBagComposeView;
        if (composeView != null) {
            return composeView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bubbleBagComposeView");
        return null;
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    /* JADX INFO: renamed from: getColorBubbleIcon-0d7_KjU */
    public long getColorBubbleIcon() {
        return xp.a.d();
    }

    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseFragment
    @NotNull
    public FullScreenLoaderDialogFragment getFullScreenLoader() {
        return (FullScreenLoaderDialogFragment) this.fullScreenLoader.getValue();
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    @NotNull
    public GetItemBySkuParentViewModel getGetItemBySkuParentViewModel() {
        return getManualEnterCodeViewModel();
    }

    @NotNull
    public final k<ManualEnterCodeViewModel> getViewModelFactory() {
        k<ManualEnterCodeViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void inject() {
        getScanAndGoComponent().getManualEnterCodeSubComponentBuilder().manualEnterCodeModule(new ManualEnterCodeModule(this)).build().inject(this);
    }

    @Override // com.disney.wdpro.sag.common.OnBackButtonPressedListener
    public void onBackPressed() {
        ManualEnterCodeViewModel.handleAnalytics$default(getManualEnterCodeViewModel(), ManualEnterCodeViewModel.AnalyticsStatesAndActions.EXIT_MANUAL_SEARCH, null, null, 6, null);
        if (this.launchedFromScanner) {
            finishActivity();
        } else {
            getNavigator().j();
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.launchedFromScanner = arguments.getBoolean(LAUNCHED_FROM_SCANNER, false);
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBindingInflate = ManualEnterCodeFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(manualEnterCodeFragmentBindingInflate, "inflate(...)");
        this.binding = manualEnterCodeFragmentBindingInflate;
        if (manualEnterCodeFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBindingInflate = null;
        }
        ConstraintLayout root = manualEnterCodeFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onErrorGettingProductPrice(@Nullable String title, @NotNull String message, @Nullable String barcode) {
        Intrinsics.checkNotNullParameter(message, "message");
        getManualEnterCodeViewModel().handleAnalytics(ManualEnterCodeViewModel.AnalyticsStatesAndActions.SCANNED_ERROR, barcode, message);
        showErrorMessage(message);
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onErrorLoadingProduct(@NotNull String title, @NotNull String sku, @NotNull String message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        Intrinsics.checkNotNullParameter(message, "message");
        showErrorMessage(message);
        getManualEnterCodeViewModel().handleAnalytics(ManualEnterCodeViewModel.AnalyticsStatesAndActions.SCANNED_ERROR, sku, message);
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onLoadingDataState(@Nullable String copy) {
        addLoaderFragment(copy, new Function0() { // from class: com.disney.wdpro.sag.manual_enter_barcode.h
            public final Object invoke() {
                return ManualEnterCodeFragment.onLoadingDataState$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onNoConnectionError(@NotNull String title, @NotNull String message, @Nullable String barcode) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        getManualEnterCodeViewModel().handleAnalytics(ManualEnterCodeViewModel.AnalyticsStatesAndActions.SCANNED_ERROR, barcode, message);
        GetItemBySkuFragment.showErrorBanner$default(this, title, message, null, null, null, 28, null);
        closeLoader();
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onPriceCheckedSuccessfully(@NotNull BagItem product, boolean showAddToBagCTA, boolean isPriceCheckerFlow) {
        Intrinsics.checkNotNullParameter(product, "product");
        ManualEnterCodeViewModel.handleAnalytics$default(getManualEnterCodeViewModel(), ManualEnterCodeViewModel.AnalyticsStatesAndActions.SCANNED_SUCCESSFUL, product.getSku(), null, 4, null);
        closeLoader();
        showPriceCheckerDialog(product, showAddToBagCTA, isPriceCheckerFlow);
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onProductRestrictions(@NotNull GetItemBySkuParentViewModel.ProductRestrictions restrictions, @NotNull String message, @NotNull String barcode) {
        Intrinsics.checkNotNullParameter(restrictions, "restrictions");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        getManualEnterCodeViewModel().handleAnalytics(ManualEnterCodeViewModel.AnalyticsStatesAndActions.SCANNED_ERROR, barcode, message);
        showErrorMessage(message);
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initHeader();
        initViews();
        initObservers();
        ManualEnterCodeViewModel.handleAnalytics$default(getManualEnterCodeViewModel(), ManualEnterCodeViewModel.AnalyticsStatesAndActions.MANUAL_SEARCH_STATE, null, null, 6, null);
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void setResultForRefreshing() {
        getManualEnterCodeViewModel().recordGoToShoppingBag();
        super.setResultForRefreshing();
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void setResultToActivity(@Nullable CartSession cartSession, boolean refreshCartWhenReturn) {
        SignedCart cart;
        List<CartItemWithDiscounts> cartItems;
        CartItemWithDiscounts cartItemWithDiscounts;
        closeLoader();
        if (cartSession != null && (cart = cartSession.getCart()) != null && (cartItems = cart.getCartItems()) != null && (cartItemWithDiscounts = (CartItemWithDiscounts) CollectionsKt.firstOrNull(cartItems)) != null) {
            ManualEnterCodeViewModel.handleAnalytics$default(getManualEnterCodeViewModel(), ManualEnterCodeViewModel.AnalyticsStatesAndActions.SCANNED_SUCCESSFUL, cartItemWithDiscounts.getSku(), null, 4, null);
        }
        super.setResultToActivity(cartSession, refreshCartWhenReturn);
    }

    public final void setViewModelFactory(@NotNull k<ManualEnterCodeViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void updateBubbleNumberOfItems(@NotNull GetItemBySkuParentViewModel.GetItemBySkuEvents.UpdateNumberOfItems event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ManualEnterCodeFragmentBinding manualEnterCodeFragmentBinding = this.binding;
        if (manualEnterCodeFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            manualEnterCodeFragmentBinding = null;
        }
        manualEnterCodeFragmentBinding.editTextBarcodeNumber.setText("");
        closeLoader();
        super.updateBubbleNumberOfItems(event);
    }
}
