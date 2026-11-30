package com.disney.wdpro.sag.price_checker;

import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment;
import com.disney.wdpro.sag.common.OnBackButtonPressedListener;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.common.header.HeaderManager;
import com.disney.wdpro.sag.databinding.PriceCheckerStartFragmentBinding;
import com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPlugin;
import com.disney.wdpro.sag.loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.sag.manual_enter_barcode.ManualEnterCodeFragment;
import com.disney.wdpro.sag.price_checker.di.PriceCheckerStartModule;
import com.disney.wdpro.sag.scanner.view.ScannerFragment;
import com.disney.wdpro.sag.util.BannerUtils;
import com.disney.wdpro.sag.util.DialogUtils;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.permissions.z;
import com.google.common.base.s;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.j4;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 a2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002baB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J/\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005JS\u0010!\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001e2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010\"J+\u0010*\u001a\u00020)2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u0005R.\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n06058\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001b\u0010P\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010X\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020]8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006c"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartFragment;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseFragment;", "Ljm/e;", "Lcom/disney/wdpro/sag/common/OnBackButtonPressedListener;", "<init>", "()V", "", "initFlow", "startPermissionLauncher", "requestCameraPermission", "", "title", "message", "dismissCTA", "settingsCTA", "showDialogSettingsWhenCameraPermissionsAreDenied", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "initHeader", "initViews", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent;", "event", "handleEvents", "(Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent;)V", "", "cooldownInMillis", "navigateToScanner", "(J)V", "navigateToManualEnterCode", "Lcom/disney/wdpro/support/dialog/c$c;", "hierarchy", "Lkotlin/Function0;", "onRetry", "onDismiss", FindMerchHybridPlugin.KEY_NAME_SHOW_ERROR_BANNER, "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/c$c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onBackPressed", "Lg/c;", "", "permissionLauncher", "Lg/c;", "getPermissionLauncher", "()Lg/c;", "setPermissionLauncher", "(Lg/c;)V", "Lk70/g;", "launcherRegistration", "Lk70/g;", "getLauncherRegistration", "()Lk70/g;", "setLauncherRegistration", "(Lk70/g;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel;", "viewModel", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "bannerFragment", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "", "appSettingsWasOpened", "Z", "Lcom/disney/wdpro/sag/databinding/PriceCheckerStartFragmentBinding;", "binding", "Lcom/disney/wdpro/sag/databinding/PriceCheckerStartFragmentBinding;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartFragment$Listener;", "listener", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartFragment$Listener;", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "getFullScreenLoader", "()Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "fullScreenLoader", "Companion", "Listener", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPriceCheckerStartFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PriceCheckerStartFragment.kt\ncom/disney/wdpro/sag/price_checker/PriceCheckerStartFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n*L\n1#1,283:1\n65#2,2:284\n50#2:286\n67#2:287\n*S KotlinDebug\n*F\n+ 1 PriceCheckerStartFragment.kt\ncom/disney/wdpro/sag/price_checker/PriceCheckerStartFragment\n*L\n99#1:284,2\n99#1:286\n99#1:287\n*E\n"})
public final class PriceCheckerStartFragment extends ScanAndGoBaseFragment implements jm.e, OnBackButtonPressedListener {
    private boolean appSettingsWasOpened;

    @Nullable
    private ErrorBannerFragment bannerFragment;
    private PriceCheckerStartFragmentBinding binding;

    @Inject
    @Named("launcherRegistration")
    public k70.g launcherRegistration;

    @Nullable
    private Listener listener;
    public g.c<String[]> permissionLauncher;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.disney.wdpro.sag.price_checker.g
        public final Object invoke() {
            return PriceCheckerStartFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<PriceCheckerStartViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartFragment;", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final PriceCheckerStartFragment newInstance() {
            return new PriceCheckerStartFragment();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(newInstance()).withAnimations(new com.disney.wdpro.support.anim.e()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartFragment$Listener;", "", "displayMetrics", "Landroid/util/DisplayMetrics;", "getDisplayMetrics", "()Landroid/util/DisplayMetrics;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface Listener {
        @NotNull
        DisplayMetrics getDisplayMetrics();
    }

    private final PriceCheckerStartViewModel getViewModel() {
        return (PriceCheckerStartViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleEvents(PriceCheckerStartViewModel.PriceCheckerStartEvent event) {
        if (event instanceof PriceCheckerStartViewModel.PriceCheckerStartEvent.ErrorGettingSettings) {
            PriceCheckerStartViewModel.PriceCheckerStartEvent.ErrorGettingSettings errorGettingSettings = (PriceCheckerStartViewModel.PriceCheckerStartEvent.ErrorGettingSettings) event;
            showErrorBanner$default(this, errorGettingSettings.getTitle(), errorGettingSettings.getMessage(), null, new Function0() { // from class: com.disney.wdpro.sag.price_checker.e
                public final Object invoke() {
                    return PriceCheckerStartFragment.handleEvents$lambda$0(this.a);
                }
            }, new Function0() { // from class: com.disney.wdpro.sag.price_checker.f
                public final Object invoke() {
                    return PriceCheckerStartFragment.handleEvents$lambda$1(this.a);
                }
            }, 4, null);
            return;
        }
        if (event instanceof PriceCheckerStartViewModel.PriceCheckerStartEvent.NavigateToScanner) {
            navigateToScanner(((PriceCheckerStartViewModel.PriceCheckerStartEvent.NavigateToScanner) event).getCooldownMillis());
            return;
        }
        if (event instanceof PriceCheckerStartViewModel.PriceCheckerStartEvent.NavigateToManualEnterCode) {
            navigateToManualEnterCode();
            return;
        }
        if (event instanceof PriceCheckerStartViewModel.PriceCheckerStartEvent.RequestCameraPermissions) {
            requestCameraPermission();
            return;
        }
        if (event instanceof PriceCheckerStartViewModel.PriceCheckerStartEvent.Dismiss) {
            finishActivity();
        } else if (event instanceof PriceCheckerStartViewModel.PriceCheckerStartEvent.ShowDialogOpenSettings) {
            PriceCheckerStartViewModel.PriceCheckerStartEvent.ShowDialogOpenSettings showDialogOpenSettings = (PriceCheckerStartViewModel.PriceCheckerStartEvent.ShowDialogOpenSettings) event;
            showDialogSettingsWhenCameraPermissionsAreDenied(showDialogOpenSettings.getTitle(), showDialogOpenSettings.getMessage(), showDialogOpenSettings.getDismissCTA(), showDialogOpenSettings.getSettingsCTA());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleEvents$lambda$0(PriceCheckerStartFragment priceCheckerStartFragment) {
        priceCheckerStartFragment.initFlow();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleEvents$lambda$1(PriceCheckerStartFragment priceCheckerStartFragment) {
        priceCheckerStartFragment.finishActivity();
        return Unit.INSTANCE;
    }

    private final void initFlow() {
        PriceCheckerStartViewModel viewModel = getViewModel();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        viewModel.validatePriceCheckerSettings(jm.g.e(contextRequireContext, jm.f.CAMERA));
    }

    private final void initHeader() {
        HeaderManager headerManager = getHeaderManager();
        headerManager.showActionBarHeaderNoAnimation();
        headerManager.updateTitle(getString(R.string.scanngo_price_checker_title));
        headerManager.showDismissNavigation();
    }

    private final void initViews() {
        PriceCheckerStartFragmentBinding priceCheckerStartFragmentBinding = this.binding;
        if (priceCheckerStartFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            priceCheckerStartFragmentBinding = null;
        }
        priceCheckerStartFragmentBinding.priceCheckerStartComposeView.setContent(v.c(-1980145737, true, new Function2() { // from class: com.disney.wdpro.sag.price_checker.d
            public final Object invoke(Object obj, Object obj2) {
                return PriceCheckerStartFragment.initViews$lambda$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViews$lambda$0(PriceCheckerStartFragment priceCheckerStartFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1980145737, i, -1, "com.disney.wdpro.sag.price_checker.PriceCheckerStartFragment.initViews.<anonymous> (PriceCheckerStartFragment.kt:167)");
            }
            PriceCheckerStartViewModel.PriceCheckerStartState priceCheckerStartState = (PriceCheckerStartViewModel.PriceCheckerStartState) j4.a(priceCheckerStartFragment.getViewModel().getPriceCheckerStartScreenState(), (CoroutineContext) null, mVar, 0, 1).getValue();
            PriceCheckerStartFragmentBinding priceCheckerStartFragmentBinding = priceCheckerStartFragment.binding;
            if (priceCheckerStartFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                priceCheckerStartFragmentBinding = null;
            }
            ConstraintLayout constraintLayout = priceCheckerStartFragmentBinding.loaderContainer.loaderContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "loaderContainer");
            ViewExtensionsKt.makeVisibleElseGone(constraintLayout, priceCheckerStartState.getLoading());
            rp.e errorScreenModel = priceCheckerStartState.getErrorScreenModel();
            if (errorScreenModel == null) {
                mVar.s(854371913);
            } else {
                mVar.s(854371914);
                rp.d.d((androidx.compose.ui.e) null, errorScreenModel, mVar, rp.e.$stable << 3, 1);
            }
            mVar.q();
            priceCheckerStartFragment.getHeaderManager().updateTitle(priceCheckerStartState.getHeaderTitle());
            Function0<Unit> onCloseToolbar = priceCheckerStartState.getOnCloseToolbar();
            if (onCloseToolbar != null) {
                priceCheckerStartFragment.getHeaderManager().showDismissNavigation();
                priceCheckerStartFragment.getHeaderManager().setNavigationBehavior(onCloseToolbar);
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private final void navigateToManualEnterCode() {
        getNavigator().o(ManualEnterCodeFragment.INSTANCE.createNavigationEntry(true));
    }

    private final void navigateToScanner(long cooldownInMillis) {
        DisplayMetrics displayMetrics;
        Listener listener = this.listener;
        if (listener == null || (displayMetrics = listener.getDisplayMetrics()) == null) {
            return;
        }
        getNavigator().o(ScannerFragment.INSTANCE.createNavigationEntry(displayMetrics, cooldownInMillis));
    }

    private final void requestCameraPermission() {
        z.j(this, jm.f.CAMERA);
    }

    private final void showDialogSettingsWhenCameraPermissionsAreDenied(String title, String message, String dismissCTA, String settingsCTA) {
        DialogUtils.showDialog$default(DialogUtils.INSTANCE, requireContext(), title, message, settingsCTA, new Function0() { // from class: com.disney.wdpro.sag.price_checker.b
            public final Object invoke() {
                return PriceCheckerStartFragment.showDialogSettingsWhenCameraPermissionsAreDenied$lambda$0(this.a);
            }
        }, dismissCTA, new Function0() { // from class: com.disney.wdpro.sag.price_checker.c
            public final Object invoke() {
                return PriceCheckerStartFragment.showDialogSettingsWhenCameraPermissionsAreDenied$lambda$1(this.a);
            }
        }, true, 0, 0, 768, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDialogSettingsWhenCameraPermissionsAreDenied$lambda$0(PriceCheckerStartFragment priceCheckerStartFragment) {
        priceCheckerStartFragment.appSettingsWasOpened = true;
        Context contextRequireContext = priceCheckerStartFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        com.disney.wdpro.support.util.c.a(contextRequireContext);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDialogSettingsWhenCameraPermissionsAreDenied$lambda$1(PriceCheckerStartFragment priceCheckerStartFragment) {
        priceCheckerStartFragment.getViewModel().navigateToManualEnterCode();
        return Unit.INSTANCE;
    }

    private final void showErrorBanner(String title, String message, com.disney.wdpro.support.dialog.c.c hierarchy, Function0<Unit> onRetry, Function0<Unit> onDismiss) {
        removeLoaderFragment();
        if (message == null) {
            Context context = getContext();
            message = context != null ? context.getString(R.string.scanngo_there_was_a_problem_loading_the_requested_info) : null;
        }
        this.bannerFragment = BannerUtils.showBanner$default(BannerUtils.INSTANCE, getActivity(), title, message, null, hierarchy, onRetry, onDismiss, 8, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showErrorBanner$default(PriceCheckerStartFragment priceCheckerStartFragment, String str, String str2, com.disney.wdpro.support.dialog.c.c cVar, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            Context context = priceCheckerStartFragment.getContext();
            str = context != null ? context.getString(R.string.empty_string) : null;
        }
        if ((i & 4) != 0) {
            cVar = com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        priceCheckerStartFragment.showErrorBanner(str, str2, cVar, function0, (i & 16) != 0 ? null : function1);
    }

    private final void startPermissionLauncher() {
        k70.g launcherRegistration = getLauncherRegistration();
        e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        setPermissionLauncher(launcherRegistration.s(viewLifecycleOwner, requireActivity().getActivityResultRegistry(), new Function1() { // from class: com.disney.wdpro.sag.price_checker.a
            public final Object invoke(Object obj) {
                return PriceCheckerStartFragment.startPermissionLauncher$lambda$0(this.a, (Map) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startPermissionLauncher$lambda$0(PriceCheckerStartFragment priceCheckerStartFragment, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGrantedMap");
        Boolean bool = (Boolean) map.get("android.permission.CAMERA");
        if (bool != null ? bool.booleanValue() : false) {
            priceCheckerStartFragment.getViewModel().navigateToScanner();
        } else {
            priceCheckerStartFragment.getViewModel().showShowDialogOpenSettings();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PriceCheckerStartViewModel viewModel_delegate$lambda$0(PriceCheckerStartFragment priceCheckerStartFragment) {
        return (PriceCheckerStartViewModel) v1.d(priceCheckerStartFragment, priceCheckerStartFragment.getViewModelFactory()).a(PriceCheckerStartViewModel.class);
    }

    @NotNull
    public /* bridge */ /* synthetic */ Context asContext() throws UnsupportedOperationException {
        return super/*jm.h*/.asContext();
    }

    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseFragment
    @NotNull
    public FullScreenLoaderDialogFragment getFullScreenLoader() {
        return FullScreenLoaderDialogFragment.INSTANCE.createNewInstance(Integer.valueOf(R.string.scanngo_price_checker_checking_price), Integer.valueOf(R.color.scanngo_color_transparent_white), FullScreenLoaderDialogFragment.LoaderPosition.BOTTOM);
    }

    @NotNull
    public final k70.g getLauncherRegistration() {
        k70.g gVar = this.launcherRegistration;
        if (gVar != null) {
            return gVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("launcherRegistration");
        return null;
    }

    @NotNull
    public g.c<String[]> getPermissionLauncher() {
        g.c<String[]> cVar = this.permissionLauncher;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionLauncher");
        return null;
    }

    @NotNull
    public final k<PriceCheckerStartViewModel> getViewModelFactory() {
        k<PriceCheckerStartViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        s.F(context instanceof Listener, "activity must implement " + Listener.class.getName(), new Object[0]);
        this.listener = (Listener) context;
    }

    @Override // com.disney.wdpro.sag.common.OnBackButtonPressedListener
    public void onBackPressed() {
        getViewModel().close();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PriceCheckerStartFragmentBinding priceCheckerStartFragmentBindingInflate = PriceCheckerStartFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(priceCheckerStartFragmentBindingInflate, "inflate(...)");
        this.binding = priceCheckerStartFragmentBindingInflate;
        if (priceCheckerStartFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            priceCheckerStartFragmentBindingInflate = null;
        }
        ConstraintLayout root = priceCheckerStartFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onResume() {
        super.onResume();
        if (this.appSettingsWasOpened) {
            this.appSettingsWasOpened = false;
            initFlow();
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getScanAndGoComponent().getPriceCheckerStartSubComponentBuilder().priceCheckerStartModule(new PriceCheckerStartModule(this)).build().inject(this);
        m0<PriceCheckerStartViewModel.PriceCheckerStartEvent> priceCheckerStartEvents = getViewModel().getPriceCheckerStartEvents();
        ViewModelExtKt.a(this, priceCheckerStartEvents);
        priceCheckerStartEvents.observe(this, new PriceCheckerStartFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<PriceCheckerStartViewModel.PriceCheckerStartEvent, Unit>() { // from class: com.disney.wdpro.sag.price_checker.PriceCheckerStartFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m265invoke((PriceCheckerStartViewModel.PriceCheckerStartEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m265invoke(PriceCheckerStartViewModel.PriceCheckerStartEvent priceCheckerStartEvent) {
                this.$receiver$inlined.handleEvents(priceCheckerStartEvent);
            }
        }));
        startPermissionLauncher();
        initHeader();
        initViews();
        initFlow();
    }

    public final void setLauncherRegistration(@NotNull k70.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<set-?>");
        this.launcherRegistration = gVar;
    }

    public void setPermissionLauncher(@NotNull g.c<String[]> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.permissionLauncher = cVar;
    }

    public final void setViewModelFactory(@NotNull k<PriceCheckerStartViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
