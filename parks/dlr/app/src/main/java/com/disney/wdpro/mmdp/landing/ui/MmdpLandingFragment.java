package com.disney.wdpro.mmdp.landing.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import be.j;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.MmdpBaseFragment;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.AccessibilityExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.KotlinExtKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.common.lottie.MmdpLottieAnimationCompositionOwner;
import com.disney.wdpro.mmdp.common.lottie.cache_warmer.MmdpLottieAnimationCacheWarmer;
import com.disney.wdpro.mmdp.common.navigation.MmdpInFragmentCloseListener;
import com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelExtensionsKt;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.databinding.MmdpLandingFragmentBinding;
import com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.landing.di.MmdpLandingFragmentModule;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 c2\u00020\u00012\u00020\u0002:\u0001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0007H\u0014¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020$H\u0016¢\u0006\u0004\b*\u0010+R(\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R2\u00108\u001a\u0012\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020604j\u0002`78\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001b\u0010Z\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR(\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0[8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010b¨\u0006d"}, d2 = {"Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingFragment;", "Lcom/disney/wdpro/mmdp/common/MmdpBaseFragment;", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener;", "<init>", "()V", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "mmdpAccessibilityText", "", "updateHeader", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;)V", "subscribeToLiveData", "Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$NfcNotSupportedDialog;", "nfcNotSupportedDialog", "createNoNfcDialog", "(Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$NfcNotSupportedDialog;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lbe/j;", "result", "onCompositionResult", "(Lcom/disney/wdpro/ma/support/core/result/Result;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "layoutId", "()I", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;", "event", "", "onNavigationEvent", "(Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;)Z", "onDestroyView", "onDestroy", "initDependencyInjection", "shouldAddSnowballHeaderTopPadding", "()Z", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel;", "mmdpLandingViewModelFactory", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "getMmdpLandingViewModelFactory$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "setMmdpLandingViewModelFactory$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/common/typealisases/MmdpErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$mmdp_lib_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$mmdp_lib_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper$mmdp_lib_release", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$mmdp_lib_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/mmdp/common/lottie/MmdpLottieAnimationCompositionOwner;", "lottieAnimationCompositionOwner", "Lcom/disney/wdpro/mmdp/common/lottie/MmdpLottieAnimationCompositionOwner;", "getLottieAnimationCompositionOwner$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/lottie/MmdpLottieAnimationCompositionOwner;", "setLottieAnimationCompositionOwner$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/lottie/MmdpLottieAnimationCompositionOwner;)V", "Lcom/disney/wdpro/mmdp/common/lottie/cache_warmer/MmdpLottieAnimationCacheWarmer;", "lottieAnimationCacheWarmer", "Lcom/disney/wdpro/mmdp/common/lottie/cache_warmer/MmdpLottieAnimationCacheWarmer;", "getLottieAnimationCacheWarmer$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/lottie/cache_warmer/MmdpLottieAnimationCacheWarmer;", "setLottieAnimationCacheWarmer$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/lottie/cache_warmer/MmdpLottieAnimationCacheWarmer;)V", "Lcom/disney/wdpro/mmdp/databinding/MmdpLandingFragmentBinding;", "binding", "Lcom/disney/wdpro/mmdp/databinding/MmdpLandingFragmentBinding;", "landingViewModel$delegate", "Lkotlin/Lazy;", "getLandingViewModel", "()Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel;", "landingViewModel", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "featureListAdapter", "Lcom/disney/wdpro/commons/adapter/e;", "getFeatureListAdapter$mmdp_lib_release", "()Lcom/disney/wdpro/commons/adapter/e;", "setFeatureListAdapter$mmdp_lib_release", "(Lcom/disney/wdpro/commons/adapter/e;)V", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMmdpLandingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpLandingFragment.kt\ncom/disney/wdpro/mmdp/landing/ui/MmdpLandingFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt\n+ 4 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,235:1\n1#2:236\n41#3,2:237\n29#3:239\n43#3:240\n41#3,2:241\n29#3:243\n43#3:244\n13#3,3:245\n16#3:249\n13#4:248\n*S KotlinDebug\n*F\n+ 1 MmdpLandingFragment.kt\ncom/disney/wdpro/mmdp/landing/ui/MmdpLandingFragment\n*L\n132#1:237,2\n132#1:239\n132#1:240\n153#1:241,2\n153#1:243\n153#1:244\n72#1:245,3\n72#1:249\n72#1:248\n*E\n"})
public final class MmdpLandingFragment extends MmdpBaseFragment implements MmdpNavigationEventListener {

    @NotNull
    private static final String ARG_RUN_FLOW_GATING_VALIDATIONS = "RUN_FLOW_GATING_VALIDATIONS";

    @NotNull
    private static final String ARG_STARTED_AS_STACK_FLOW = "STARTED_AS_STACK_FLOW";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "TAG_LANDING_FRAGMENT";

    @Inject
    public BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory;

    @Nullable
    private MmdpLandingFragmentBinding binding;

    @Inject
    public o crashHelper;

    @Inject
    @Named(MmdpLandingFragmentModule.ADAPTER)
    public com.disney.wdpro.commons.adapter.e<g> featureListAdapter;

    /* JADX INFO: renamed from: landingViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy landingViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.mmdp.landing.ui.d
        public final Object invoke() {
            return MmdpLandingFragment.landingViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MmdpLottieAnimationCacheWarmer lottieAnimationCacheWarmer;

    @Inject
    public MmdpLottieAnimationCompositionOwner lottieAnimationCompositionOwner;

    @Inject
    public ViewModelFactory<MmdpLandingViewModel> mmdpLandingViewModelFactory;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingFragment$Companion;", "", "<init>", "()V", "ARG_STARTED_AS_STACK_FLOW", "", "ARG_RUN_FLOW_GATING_VALIDATIONS", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "startedAsStackFlow", "", "runFlowGatingValidations", "TAG", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, boolean z, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                z2 = true;
            }
            return companion.createNavigationEntry(z, z2);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(boolean startedAsStackFlow, boolean runFlowGatingValidations) {
            MmdpLandingFragment mmdpLandingFragment = new MmdpLandingFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean(MmdpLandingFragment.ARG_STARTED_AS_STACK_FLOW, startedAsStackFlow);
            bundle.putBoolean(MmdpLandingFragment.ARG_RUN_FLOW_GATING_VALIDATIONS, runFlowGatingValidations);
            mmdpLandingFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(mmdpLandingFragment).p(MmdpLandingFragment.TAG).l().m().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createNoNfcDialog(MmdpLandingViewModel.NfcNotSupportedDialog nfcNotSupportedDialog) {
        new p90.b(requireContext()).C(nfcNotSupportedDialog.getMessage()).L(nfcNotSupportedDialog.getCloseCta(), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.mmdp.landing.ui.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MmdpLandingFragment.createNoNfcDialog$lambda$0(this.a, dialogInterface, i);
            }
        }).r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createNoNfcDialog$lambda$0(MmdpLandingFragment mmdpLandingFragment, DialogInterface dialogInterface, int i) {
        mmdpLandingFragment.getLandingViewModel().onNoNfcDismissed();
        dialogInterface.dismiss();
    }

    private final MmdpLandingViewModel getLandingViewModel() {
        return (MmdpLandingViewModel) this.landingViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MmdpLandingViewModel landingViewModel_delegate$lambda$0(MmdpLandingFragment mmdpLandingFragment) {
        return (MmdpLandingViewModel) v1.d(mmdpLandingFragment, mmdpLandingFragment.getMmdpLandingViewModelFactory$mmdp_lib_release()).a(MmdpLandingViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$0$0$0(MmdpLandingFragmentBinding mmdpLandingFragmentBinding) {
        mmdpLandingFragmentBinding.mmdpLandingCancelImg.setBackgroundColor(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$0$0$1(MmdpLandingFragment mmdpLandingFragment) {
        MmdpInFragmentCloseListener activity = mmdpLandingFragment.getActivity();
        MmdpInFragmentCloseListener mmdpInFragmentCloseListener = activity instanceof MmdpInFragmentCloseListener ? activity : null;
        if (mmdpInFragmentCloseListener != null) {
            mmdpInFragmentCloseListener.onInFragmentCloseClicked();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onCompositionResult(Result<? extends j> result) throws NoWhenBranchMatchedException {
        Object obj;
        if (!(result instanceof Result.Success)) {
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            Exception exception = ((Result.Failure) result).getException();
            LogInstrumentation.e("Animation", "Failure", exception);
            getCrashHelper$mmdp_lib_release().recordHandledException(exception);
            return;
        }
        MmdpLandingFragmentBinding mmdpLandingFragmentBinding = this.binding;
        Unit unit = null;
        LottieAnimationView lottieAnimationView = mmdpLandingFragmentBinding != null ? mmdpLandingFragmentBinding.landingLottieAnimationView : null;
        LogInstrumentation.d("Animation", "Playing Animation");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            if (lottieAnimationView != null) {
                lottieAnimationView.setComposition((j) ((Result.Success) result).getData());
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.u();
                unit = Unit.INSTANCE;
            }
            obj = kotlin.Result.constructor-impl(unit);
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            getCrashHelper$mmdp_lib_release().recordHandledException(new Exception(th2));
        }
        kotlin.Result.box-impl(obj);
    }

    private final void subscribeToLiveData() {
        m0<MmdpLandingViewModel.UiState> uiState = getLandingViewModel().getUiState();
        ViewModelExtensionsKt.unObserve(this, uiState);
        uiState.observe(this, new s0() { // from class: com.disney.wdpro.mmdp.landing.ui.MmdpLandingFragment$subscribeToLiveData$$inlined$reObserve$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) throws NoWhenBranchMatchedException {
                TextView textView;
                TextView textView2;
                TextView textView3;
                MmdpLandingViewModel.UiState uiState2 = (MmdpLandingViewModel.UiState) t;
                if (uiState2 != null) {
                    if (!(uiState2 instanceof MmdpLandingViewModel.UiState.ScreenInfoRetrieved)) {
                        if (uiState2 instanceof MmdpLandingViewModel.UiState.ErrorRetrievingCMS) {
                            MmdpLandingViewModel.UiState.ErrorRetrievingCMS errorRetrievingCMS = (MmdpLandingViewModel.UiState.ErrorRetrievingCMS) uiState2;
                            this.this$0.getBannerFactory$mmdp_lib_release().showBannerForMessageType(errorRetrievingCMS.getErrorType(), errorRetrievingCMS.getDismissListener());
                            return;
                        } else {
                            if (!(uiState2 instanceof MmdpLandingViewModel.UiState.DigitalPassDisabled)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            r activity = this.this$0.getActivity();
                            if (activity != null) {
                                activity.finish();
                                return;
                            }
                            return;
                        }
                    }
                    MmdpLandingViewModel.UiState.ScreenInfoRetrieved screenInfoRetrieved = (MmdpLandingViewModel.UiState.ScreenInfoRetrieved) uiState2;
                    this.this$0.updateHeader(screenInfoRetrieved.getTitle());
                    MmdpLandingFragmentBinding mmdpLandingFragmentBinding = this.this$0.binding;
                    if (mmdpLandingFragmentBinding != null && (textView3 = mmdpLandingFragmentBinding.landingTitleTv) != null) {
                        AccessibilityExtensionsKt.setTextWithContentDescriptionAsHeading(textView3, screenInfoRetrieved.getSubTitle());
                    }
                    if (screenInfoRetrieved.getSubTitle().getText().length() > 0) {
                        MmdpLandingFragmentBinding mmdpLandingFragmentBinding2 = this.this$0.binding;
                        if (mmdpLandingFragmentBinding2 != null && (textView2 = mmdpLandingFragmentBinding2.landingTitleTv) != null) {
                            AccessibilityExtensionsKt.setTextWithContentDescriptionAsHeading(textView2, screenInfoRetrieved.getSubTitle());
                        }
                    } else {
                        MmdpLandingFragmentBinding mmdpLandingFragmentBinding3 = this.this$0.binding;
                        if (mmdpLandingFragmentBinding3 != null && (textView = mmdpLandingFragmentBinding3.landingTitleTv) != null) {
                            textView.setVisibility(8);
                        }
                    }
                    MmdpLottieAnimationCompositionOwner lottieAnimationCompositionOwner$mmdp_lib_release = this.this$0.getLottieAnimationCompositionOwner$mmdp_lib_release();
                    Context contextRequireContext = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    lottieAnimationCompositionOwner$mmdp_lib_release.loadCompositionRawRes(contextRequireContext, R.raw.mm_landing, new MmdpLandingFragment$subscribeToLiveData$1$1$1(this.this$0));
                    this.this$0.getFeatureListAdapter$mmdp_lib_release().setItemsAndNotify(screenInfoRetrieved.getViewTypes());
                }
            }
        });
        m0<MAConsumeOnceEvent<MmdpLandingViewModel.NfcNotSupportedDialog>> nfcNotSupportedEvent = getLandingViewModel().getNfcNotSupportedEvent();
        ViewModelExtensionsKt.unObserve(this, nfcNotSupportedEvent);
        nfcNotSupportedEvent.observe(this, new s0() { // from class: com.disney.wdpro.mmdp.landing.ui.MmdpLandingFragment$subscribeToLiveData$$inlined$reObserve$2
            public final void onChanged(T t) {
                MmdpLandingViewModel.NfcNotSupportedDialog nfcNotSupportedDialog;
                MAConsumeOnceEvent mAConsumeOnceEvent = (MAConsumeOnceEvent) t;
                if (mAConsumeOnceEvent == null || (nfcNotSupportedDialog = (MmdpLandingViewModel.NfcNotSupportedDialog) mAConsumeOnceEvent.getPayloadIfNotHandled()) == null) {
                    return;
                }
                this.this$0.createNoNfcDialog(nfcNotSupportedDialog);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateHeader(MmdpAccessibilityText mmdpAccessibilityText) {
        getBaseHeaderActions$mmdp_lib_release().updateTitle(mmdpAccessibilityText.getText());
        getBaseHeaderActions$mmdp_lib_release().updateTitleContentDescription(mmdpAccessibilityText.getAccessibilityText());
    }

    @NotNull
    public final BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> getBannerFactory$mmdp_lib_release() {
        BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final o getCrashHelper$mmdp_lib_release() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.adapter.e<g> getFeatureListAdapter$mmdp_lib_release() {
        com.disney.wdpro.commons.adapter.e<g> eVar = this.featureListAdapter;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("featureListAdapter");
        return null;
    }

    @NotNull
    public final MmdpLottieAnimationCacheWarmer getLottieAnimationCacheWarmer$mmdp_lib_release() {
        MmdpLottieAnimationCacheWarmer mmdpLottieAnimationCacheWarmer = this.lottieAnimationCacheWarmer;
        if (mmdpLottieAnimationCacheWarmer != null) {
            return mmdpLottieAnimationCacheWarmer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationCacheWarmer");
        return null;
    }

    @NotNull
    public final MmdpLottieAnimationCompositionOwner getLottieAnimationCompositionOwner$mmdp_lib_release() {
        MmdpLottieAnimationCompositionOwner mmdpLottieAnimationCompositionOwner = this.lottieAnimationCompositionOwner;
        if (mmdpLottieAnimationCompositionOwner != null) {
            return mmdpLottieAnimationCompositionOwner;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationCompositionOwner");
        return null;
    }

    @NotNull
    public final ViewModelFactory<MmdpLandingViewModel> getMmdpLandingViewModelFactory$mmdp_lib_release() {
        ViewModelFactory<MmdpLandingViewModel> viewModelFactory = this.mmdpLandingViewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mmdpLandingViewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    protected void initDependencyInjection() {
        MmdpActivityComponentProvider activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider");
        activity.getActivitySubComponent().landingFragmentComponent().landingFragmentModule(new MmdpLandingFragmentModule(this)).build().inject(this);
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    protected int layoutId() {
        return R.layout.mmdp_landing_fragment;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        ImageButton imageButton;
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        Boolean boolValueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean(ARG_STARTED_AS_STACK_FLOW)) : null;
        Bundle arguments2 = getArguments();
        boolean z = arguments2 != null ? arguments2.getBoolean(ARG_RUN_FLOW_GATING_VALIDATIONS) : true;
        final MmdpLandingFragmentBinding mmdpLandingFragmentBinding = this.binding;
        if (mmdpLandingFragmentBinding != null) {
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                getLandingViewModel().setStartedAsStackFlow(zBooleanValue);
                if (zBooleanValue) {
                    getBaseHeaderActions$mmdp_lib_release().showTitle(false);
                    ImageButton imageButton2 = mmdpLandingFragmentBinding.mmdpLandingCancelImg;
                    Intrinsics.checkNotNullExpressionValue(imageButton2, "mmdpLandingCancelImg");
                    ViewExtensionsKt.setAsVisibleOrGone(imageButton2, true);
                    mmdpLandingFragmentBinding.mmdpLandingCancelImg.post(new Runnable() { // from class: com.disney.wdpro.mmdp.landing.ui.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            MmdpLandingFragment.onActivityCreated$lambda$0$0$0(mmdpLandingFragmentBinding);
                        }
                    });
                    MmdpLandingFragmentBinding mmdpLandingFragmentBinding2 = this.binding;
                    if (mmdpLandingFragmentBinding2 != null && (imageButton = mmdpLandingFragmentBinding2.mmdpLandingCancelImg) != null) {
                        ViewExtensionsKt.setOnDebouncedClickListener$default(imageButton, 0, new Function0() { // from class: com.disney.wdpro.mmdp.landing.ui.c
                            public final Object invoke() {
                                return MmdpLandingFragment.onActivityCreated$lambda$0$0$1(this.a);
                            }
                        }, 1, null);
                    }
                } else {
                    getBaseHeaderActions$mmdp_lib_release().showTitle(true);
                    getBaseHeaderActions$mmdp_lib_release().updateTitle(getString(R.string.mmdp_landing_foundation_header_title));
                    ImageButton imageButton3 = mmdpLandingFragmentBinding.mmdpLandingCancelImg;
                    Intrinsics.checkNotNullExpressionValue(imageButton3, "mmdpLandingCancelImg");
                    ViewExtensionsKt.setAsVisibleOrGone(imageButton3, false);
                }
            }
            RecyclerView recyclerView = mmdpLandingFragmentBinding.featureListRecyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setHasFixedSize(true);
            recyclerView.setFocusable(false);
            recyclerView.setAdapter(getFeatureListAdapter$mmdp_lib_release());
            mmdpLandingFragmentBinding.scrollViewContainer.requestFocus();
        }
        subscribeToLiveData();
        getLandingViewModel().startFlow(z);
        Context context = getContext();
        if (context != null) {
            getLottieAnimationCacheWarmer$mmdp_lib_release().preLoadAssetsIntoLottieCache(context);
        }
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MmdpLandingFragmentBinding mmdpLandingFragmentBindingInflate = MmdpLandingFragmentBinding.inflate(inflater, container, false);
        this.binding = mmdpLandingFragmentBindingInflate;
        if (mmdpLandingFragmentBindingInflate != null) {
            return mmdpLandingFragmentBindingInflate.getRoot();
        }
        return null;
    }

    public void onDestroy() {
        super.onDestroy();
        getLottieAnimationCacheWarmer$mmdp_lib_release().stopAllTasks();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener
    public boolean onNavigationEvent(@NotNull MmdpNavigationEventListener.NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getLandingViewModel().onBackNavigationEvent(event);
        return false;
    }

    public final void setBannerFactory$mmdp_lib_release(@NotNull BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setCrashHelper$mmdp_lib_release(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setFeatureListAdapter$mmdp_lib_release(@NotNull com.disney.wdpro.commons.adapter.e<g> eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.featureListAdapter = eVar;
    }

    public final void setLottieAnimationCacheWarmer$mmdp_lib_release(@NotNull MmdpLottieAnimationCacheWarmer mmdpLottieAnimationCacheWarmer) {
        Intrinsics.checkNotNullParameter(mmdpLottieAnimationCacheWarmer, "<set-?>");
        this.lottieAnimationCacheWarmer = mmdpLottieAnimationCacheWarmer;
    }

    public final void setLottieAnimationCompositionOwner$mmdp_lib_release(@NotNull MmdpLottieAnimationCompositionOwner mmdpLottieAnimationCompositionOwner) {
        Intrinsics.checkNotNullParameter(mmdpLottieAnimationCompositionOwner, "<set-?>");
        this.lottieAnimationCompositionOwner = mmdpLottieAnimationCompositionOwner;
    }

    public final void setMmdpLandingViewModelFactory$mmdp_lib_release(@NotNull ViewModelFactory<MmdpLandingViewModel> viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.mmdpLandingViewModelFactory = viewModelFactory;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    public boolean shouldAddSnowballHeaderTopPadding() {
        return false;
    }
}
