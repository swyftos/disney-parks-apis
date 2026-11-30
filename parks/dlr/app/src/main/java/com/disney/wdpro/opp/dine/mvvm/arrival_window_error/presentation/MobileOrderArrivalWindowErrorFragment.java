package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.n;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.databinding.MobileOrderRecommendAwFragmentBinding;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di.MobileOrderArrivalWindowErrorSubComponent;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderArrivalWindowErrorScreenKt;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowExpiredOfferModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOfferModel;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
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

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 72\u00020\u0001:\u000287B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0003R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R(\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001b\u00100\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "headerText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setHeader", "(Ljava/lang/String;)V", "handleScreenStates", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent;", "event", "handleScreenEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/di/MobileOrderArrivalWindowErrorSubComponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/di/MobileOrderArrivalWindowErrorSubComponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel;", "viewModel", "Lcom/disney/wdpro/opp/dine/databinding/MobileOrderRecommendAwFragmentBinding;", "binding", "Lcom/disney/wdpro/opp/dine/databinding/MobileOrderRecommendAwFragmentBinding;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorFragment$Listener;", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderArrivalWindowErrorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderArrivalWindowErrorFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,175:1\n65#2,2:176\n50#2:178\n67#2:179\n34#2,3:180\n37#2:184\n34#3:183\n1282#4,6:185\n1282#4,6:191\n*S KotlinDebug\n*F\n+ 1 MobileOrderArrivalWindowErrorFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorFragment\n*L\n69#1:176,2\n69#1:178\n69#1:179\n39#1:180,3\n39#1:184\n39#1:183\n105#1:185,6\n108#1:191,6\n*E\n"})
public final class MobileOrderArrivalWindowErrorFragment extends MobileOrderBaseFragment {

    @NotNull
    private static final String RECOMMEND_ARRIVAL_WINDOW_DISMISS_FLOW_PARAM = "RECOMMEND_ARRIVAL_WINDOW_DISMISS_FLOW_PARAM";

    @NotNull
    private static final String RECOMMEND_ARRIVAL_WINDOW_MODEL_PARAM = "RECOMMEND_ARRIVAL_WINDOW_MODEL_PARAM";

    @NotNull
    public static final String TAG = "MobileOrderRecommendArrivalWindowFragment";
    private MobileOrderRecommendAwFragmentBinding binding;

    @Nullable
    private MobileOrderArrivalWindowErrorSubComponent component;

    @Nullable
    private Listener listener;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.c
        public final Object invoke() {
            return MobileOrderArrivalWindowErrorFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderArrivalWindowErrorViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0007J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "TAG", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, MobileOrderArrivalWindowErrorFragment.RECOMMEND_ARRIVAL_WINDOW_MODEL_PARAM, MobileOrderArrivalWindowErrorFragment.RECOMMEND_ARRIVAL_WINDOW_DISMISS_FLOW_PARAM, "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "params", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "withEnterAnimation", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dismissFlowOnNavigationButton", "newInstance", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorFragment;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, ArrivalWindowErrorModel arrivalWindowErrorModel, boolean z, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            return companion.createNavigationEntry(arrivalWindowErrorModel, z, z2);
        }

        @JvmOverloads
        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull ArrivalWindowErrorModel arrivalWindowErrorModel, boolean z) {
            Intrinsics.checkNotNullParameter(arrivalWindowErrorModel, "params");
            return createNavigationEntry$default(this, arrivalWindowErrorModel, false, z, 2, null);
        }

        @JvmOverloads
        @NotNull
        public final MobileOrderArrivalWindowErrorFragment newInstance(@NotNull ArrivalWindowErrorModel params, boolean dismissFlowOnNavigationButton) {
            Intrinsics.checkNotNullParameter(params, "params");
            MobileOrderArrivalWindowErrorFragment mobileOrderArrivalWindowErrorFragment = new MobileOrderArrivalWindowErrorFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(MobileOrderArrivalWindowErrorFragment.RECOMMEND_ARRIVAL_WINDOW_MODEL_PARAM, params);
            bundle.putBoolean(MobileOrderArrivalWindowErrorFragment.RECOMMEND_ARRIVAL_WINDOW_DISMISS_FLOW_PARAM, dismissFlowOnNavigationButton);
            mobileOrderArrivalWindowErrorFragment.setArguments(bundle);
            return mobileOrderArrivalWindowErrorFragment;
        }

        private Companion() {
        }

        @JvmOverloads
        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull ArrivalWindowErrorModel params, boolean withEnterAnimation, boolean dismissFlowOnNavigationButton) {
            Intrinsics.checkNotNullParameter(params, "params");
            FragmentNavigationEntry.b bVarP = new FragmentNavigationEntry.b(newInstance(params, dismissFlowOnNavigationButton)).p(MobileOrderArrivalWindowErrorFragment.TAG);
            if (withEnterAnimation) {
                bVarP.withAnimations(new com.disney.wdpro.support.anim.c());
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVarP.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getMobileOrderRecommendArrivalWindowFragmentSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/di/MobileOrderArrivalWindowErrorSubComponent;", "onNavigateToMenuFromRecommendArrivalWindow", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @Nullable
        MobileOrderArrivalWindowErrorSubComponent getMobileOrderRecommendArrivalWindowFragmentSubComponent();

        void onNavigateToMenuFromRecommendArrivalWindow();
    }

    private final MobileOrderArrivalWindowErrorViewModel getViewModel() {
        return (MobileOrderArrivalWindowErrorViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenEvents(MobileOrderArrivalWindowErrorViewModel.MobileOrderRecommendAWEvent event) {
        if (event instanceof MobileOrderArrivalWindowErrorViewModel.MobileOrderRecommendAWEvent.NavigateToMenu) {
            Listener listener = this.listener;
            if (listener != null) {
                listener.onNavigateToMenuFromRecommendArrivalWindow();
                return;
            }
            return;
        }
        if (event instanceof MobileOrderArrivalWindowErrorViewModel.MobileOrderRecommendAWEvent.DismissHostActivity) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.b
                @Override // java.lang.Runnable
                public final void run() {
                    MobileOrderArrivalWindowErrorFragment.handleScreenEvents$lambda$0(this.a);
                }
            }, ((MobileOrderArrivalWindowErrorViewModel.MobileOrderRecommendAWEvent.DismissHostActivity) event).getDelay());
            return;
        }
        if (!(event instanceof MobileOrderArrivalWindowErrorViewModel.MobileOrderRecommendAWEvent.NavigateOneStepBack)) {
            if (event instanceof MobileOrderArrivalWindowErrorViewModel.MobileOrderRecommendAWEvent.SetHeaderText) {
                setHeader(((MobileOrderArrivalWindowErrorViewModel.MobileOrderRecommendAWEvent.SetHeaderText) event).getHeaderText());
            }
        } else {
            com.disney.wdpro.aligator.c navigator = getNavigator();
            if (navigator != null) {
                navigator.j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleScreenEvents$lambda$0(MobileOrderArrivalWindowErrorFragment mobileOrderArrivalWindowErrorFragment) {
        r activity = mobileOrderArrivalWindowErrorFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void handleScreenStates() {
        MobileOrderRecommendAwFragmentBinding mobileOrderRecommendAwFragmentBinding = this.binding;
        if (mobileOrderRecommendAwFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mobileOrderRecommendAwFragmentBinding = null;
        }
        mobileOrderRecommendAwFragmentBinding.composeRecommendArrivalWindow.setContent(v.c(-804041467, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.a
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderArrivalWindowErrorFragment.handleScreenStates$lambda$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleScreenStates$lambda$0(final MobileOrderArrivalWindowErrorFragment mobileOrderArrivalWindowErrorFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-804041467, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorFragment.handleScreenStates.<anonymous> (MobileOrderArrivalWindowErrorFragment.kt:98)");
            }
            MobileOrderArrivalWindowErrorViewModel.MobileOrderRecommendAWState mobileOrderRecommendAWState = (MobileOrderArrivalWindowErrorViewModel.MobileOrderRecommendAWState) j4.a(mobileOrderArrivalWindowErrorFragment.getViewModel().getRecommendAWState(), (CoroutineContext) null, mVar, 0, 1).getValue();
            boolean loading = mobileOrderRecommendAWState.getLoading();
            n locationBanner = mobileOrderRecommendAWState.getLocationBanner();
            MobileOrderRecommendArrivalWindowNewOfferModel newOfferModel = mobileOrderRecommendAWState.getNewOfferModel();
            MobileOrderRecommendArrivalWindowExpiredOfferModel expiredOfferModel = mobileOrderRecommendAWState.getExpiredOfferModel();
            boolean zP = mVar.P(mobileOrderArrivalWindowErrorFragment);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.e
                    public final Object invoke(Object obj) {
                        return MobileOrderArrivalWindowErrorFragment.handleScreenStates$lambda$0$0$0$0(this.a, (MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            boolean zP2 = mVar.P(mobileOrderArrivalWindowErrorFragment);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.f
                    public final Object invoke(Object obj) {
                        return MobileOrderArrivalWindowErrorFragment.handleScreenStates$lambda$0$0$1$0(this.a, (String) obj);
                    }
                };
                mVar.G(objN2);
            }
            MobileOrderArrivalWindowErrorScreenKt.MobileOrderRecommendArrivalWindowScreen(loading, locationBanner, newOfferModel, expiredOfferModel, function1, (Function1) objN2, mVar, n.$stable << 3);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleScreenStates$lambda$0$0$0$0(MobileOrderArrivalWindowErrorFragment mobileOrderArrivalWindowErrorFragment, MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel) {
        mobileOrderArrivalWindowErrorFragment.getViewModel().attemptToNavigateToMenu(mobileOrderRecommendArrivalWindowNewOfferModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleScreenStates$lambda$0$0$1$0(MobileOrderArrivalWindowErrorFragment mobileOrderArrivalWindowErrorFragment, String str) {
        mobileOrderArrivalWindowErrorFragment.getViewModel().handleOnCancel(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(MobileOrderArrivalWindowErrorFragment mobileOrderArrivalWindowErrorFragment) {
        mobileOrderArrivalWindowErrorFragment.getViewModel().handleOnBackPressed();
        return Unit.INSTANCE;
    }

    private final void setHeader(String headerText) {
        showHeaderNoAnimation();
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.setHeaderTitle(headerText);
            oppActions.removeAllHeaderRightViews();
            oppActions.setNavigationClickListener(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.d
                public final Object invoke() {
                    return MobileOrderArrivalWindowErrorFragment.setHeader$lambda$0$0(this.a);
                }
            });
        }
        MobileOrderBaseFragment.showDismissNavigation$default(this, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setHeader$lambda$0$0(MobileOrderArrivalWindowErrorFragment mobileOrderArrivalWindowErrorFragment) {
        MobileOrderArrivalWindowErrorViewModel viewModel = mobileOrderArrivalWindowErrorFragment.getViewModel();
        Bundle arguments = mobileOrderArrivalWindowErrorFragment.getArguments();
        boolean z = false;
        if (arguments != null && arguments.getBoolean(RECOMMEND_ARRIVAL_WINDOW_DISMISS_FLOW_PARAM, false)) {
            z = true;
        }
        viewModel.handleDismissNavigation(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderArrivalWindowErrorViewModel viewModel_delegate$lambda$0(MobileOrderArrivalWindowErrorFragment mobileOrderArrivalWindowErrorFragment) {
        return (MobileOrderArrivalWindowErrorViewModel) v1.d(mobileOrderArrivalWindowErrorFragment, mobileOrderArrivalWindowErrorFragment.getViewModelFactory()).a(MobileOrderArrivalWindowErrorViewModel.class);
    }

    @NotNull
    public final k<MobileOrderArrivalWindowErrorViewModel> getViewModelFactory() {
        k<MobileOrderArrivalWindowErrorViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderArrivalWindowErrorSubComponent mobileOrderRecommendArrivalWindowFragmentSubComponent = listener != null ? listener.getMobileOrderRecommendArrivalWindowFragmentSubComponent() : null;
        this.component = mobileOrderRecommendArrivalWindowFragmentSubComponent;
        if (mobileOrderRecommendArrivalWindowFragmentSubComponent != null) {
            mobileOrderRecommendArrivalWindowFragmentSubComponent.inject(this);
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MobileOrderRecommendAwFragmentBinding mobileOrderRecommendAwFragmentBindingInflate = MobileOrderRecommendAwFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(mobileOrderRecommendAwFragmentBindingInflate, "inflate(...)");
        this.binding = mobileOrderRecommendAwFragmentBindingInflate;
        if (mobileOrderRecommendAwFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mobileOrderRecommendAwFragmentBindingInflate = null;
        }
        ConstraintLayout root = mobileOrderRecommendAwFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onResume() {
        super.onResume();
        getViewModel().setHeaderText();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        handleScreenStates();
        m0<MobileOrderArrivalWindowErrorViewModel.MobileOrderRecommendAWEvent> recommendAwEvents = getViewModel().getRecommendAwEvents();
        ViewModelExtKt.a(this, recommendAwEvents);
        recommendAwEvents.observe(this, new MobileOrderArrivalWindowErrorFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderArrivalWindowErrorViewModel.MobileOrderRecommendAWEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21invoke((MobileOrderArrivalWindowErrorViewModel.MobileOrderRecommendAWEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m21invoke(MobileOrderArrivalWindowErrorViewModel.MobileOrderRecommendAWEvent mobileOrderRecommendAWEvent) {
                this.$receiver$inlined.handleScreenEvents(mobileOrderRecommendAWEvent);
            }
        }));
        MobileOrderArrivalWindowErrorViewModel viewModel = getViewModel();
        Bundle arguments = getArguments();
        viewModel.init(arguments != null ? (ArrivalWindowErrorModel) arguments.getParcelable(RECOMMEND_ARRIVAL_WINDOW_MODEL_PARAM) : null);
        getViewModel().startHoldOfferTimer();
        registerToBackPressedEvents(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.g
            public final Object invoke() {
                return MobileOrderArrivalWindowErrorFragment.onViewCreated$lambda$0(this.a);
            }
        });
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderArrivalWindowErrorViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
