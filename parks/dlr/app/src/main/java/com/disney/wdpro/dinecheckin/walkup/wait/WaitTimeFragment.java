package com.disney.wdpro.dinecheckin.walkup.wait;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.monitor.ContextExtKt;
import com.disney.wdpro.commons.monitor.FragmentExtKt;
import com.disney.wdpro.commons.monitor.KotlinExtKt;
import com.disney.wdpro.commons.monitor.RecyclerViewExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.commons.monitor.ViewModelExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInFragmentWaitTimeLayoutBinding;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeFragmentAdapter;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeGenericErrorDA;
import com.disney.wdpro.dinecheckin.walkup.wait.model.WaitTimeCtaState;
import com.disney.wdpro.dinecheckin.walkup.wait.model.WaitTimeFragmentState;
import com.disney.wdpro.fnb.commons.k;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0003J\u0019\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J+\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020-2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0003J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u0003J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0003R\"\u00109\u001a\u0002088\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER(\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0018\u0010N\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u001b\u0010T\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0018\u0010U\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010VR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006^"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment;", "Lcom/disney/wdpro/dinecheckin/common/BaseDineCheckInFragment;", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeCtaState;", "waitTimeCtaState", "", "onUpdateCtaState", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeCtaState;)V", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState;", "waitTimeFragmentState", "onStateUpdate", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState;)V", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$SetIdleTimeLimit;", "setIdleTimeLimit", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$SetIdleTimeLimit;)V", "Lkotlin/Function0;", "displayWaitTimes", "handleStateUpdate", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayConflicts;", "displayConflictScreen", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayConflicts;)V", "Lcom/disney/wdpro/commons/adapter/g;", "model", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "displayErrorScreen", "(Lcom/disney/wdpro/commons/adapter/g;Ljava/lang/String;)V", "displayLoader", "(Lcom/disney/wdpro/commons/adapter/g;)V", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayWaitTimeError;", "state", "handleWaitTimeError", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayWaitTimeError;)V", "setUpRecyclerView", "startFlow", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onStop", "showLocationServicesRequiredScreen", "onPrecisedLocationEnabled", "onGeolocationValidatorDismissed", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions$dinecheckin_release", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions$dinecheckin_release", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeFragmentAdapter;", "waitTimeAdapter", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeFragmentAdapter;", "getWaitTimeAdapter", "()Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeFragmentAdapter;", "setWaitTimeAdapter", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeFragmentAdapter;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "locationServicesDisabledSection", "Lcom/disney/wdpro/commons/adapter/g;", "waitTimeViewModel$delegate", "Lkotlin/Lazy;", "getWaitTimeViewModel", "()Lcom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeViewModel;", "waitTimeViewModel", "restaurantId", "Ljava/lang/String;", "", "restaurantParty", "Ljava/lang/Integer;", "flowCompletionDeepLink", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInFragmentWaitTimeLayoutBinding;", "binding", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInFragmentWaitTimeLayoutBinding;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWaitTimeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaitTimeFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,202:1\n41#2,2:203\n29#2:205\n43#2:206\n41#2,2:207\n29#2:209\n43#2:210\n13#2,3:211\n16#2:215\n13#3:214\n*S KotlinDebug\n*F\n+ 1 WaitTimeFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment\n*L\n60#1:203,2\n60#1:205\n60#1:206\n61#1:207,2\n61#1:209\n61#1:210\n49#1:211,3\n49#1:215\n49#1:214\n*E\n"})
public final class WaitTimeFragment extends BaseDineCheckInFragment {
    public static final int $stable = 8;
    private DineCheckInFragmentWaitTimeLayoutBinding binding;

    @Nullable
    private String flowCompletionDeepLink;

    @Inject
    public HeaderActions headerActions;

    @Nullable
    private com.disney.wdpro.commons.adapter.g locationServicesDisabledSection;

    @Nullable
    private String restaurantId;

    @Nullable
    private Integer restaurantParty;

    @Inject
    public k<WaitTimeViewModel> viewModelFactory;

    @Inject
    public WaitTimeFragmentAdapter waitTimeAdapter;

    /* JADX INFO: renamed from: waitTimeViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy waitTimeViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.c
        public final Object invoke() {
            return WaitTimeFragment.waitTimeViewModel_delegate$lambda$0(this.a);
        }
    });

    private final void displayConflictScreen(WaitTimeFragmentState.DisplayConflicts waitTimeFragmentState) {
        getHeaderActions$dinecheckin_release().updateTitle(getString(R.string.dine_conflict_just_a_moment));
        getHeaderActions$dinecheckin_release().toggleHeaderVisibility(true);
        getWaitTimeAdapter().displayConflicts(waitTimeFragmentState.getModel());
        Context context = getContext();
        if (context != null) {
            ContextExtKt.runIfScreenReaderOn(context, new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.e
                public final Object invoke() {
                    return WaitTimeFragment.displayConflictScreen$lambda$0(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayConflictScreen$lambda$0(WaitTimeFragment waitTimeFragment) {
        WalkUpListActivity activity = waitTimeFragment.getActivity();
        WalkUpListActivity walkUpListActivity = activity instanceof WalkUpListActivity ? activity : null;
        if (walkUpListActivity != null) {
            walkUpListActivity.sendAccessibilityFocusToHeader();
        }
        return Unit.INSTANCE;
    }

    private final void displayErrorScreen(com.disney.wdpro.commons.adapter.g model, String title) {
        HeaderActions.HeaderNavigationAction headerNavigationAction;
        if ((model instanceof WaitTimeGenericErrorDA.Model) && (headerNavigationAction = ((WaitTimeGenericErrorDA.Model) model).getHeaderNavigationAction()) != null) {
            getHeaderActions$dinecheckin_release().setNavigationHeader(headerNavigationAction);
        }
        getHeaderActions$dinecheckin_release().updateTitle(title);
        getHeaderActions$dinecheckin_release().toggleHeaderVisibility(true);
        getWaitTimeAdapter().displayError(model);
    }

    private final void displayLoader(com.disney.wdpro.commons.adapter.g model) {
        getHeaderActions$dinecheckin_release().toggleHeaderVisibility(false);
        getWaitTimeAdapter().displayLoader(model);
    }

    private final WaitTimeViewModel getWaitTimeViewModel() {
        return (WaitTimeViewModel) this.waitTimeViewModel.getValue();
    }

    private final void handleStateUpdate(Function0<Unit> displayWaitTimes) {
        getHeaderActions$dinecheckin_release().toggleHeaderVisibility(false);
        displayWaitTimes.invoke();
        DineCheckInFragmentWaitTimeLayoutBinding dineCheckInFragmentWaitTimeLayoutBinding = this.binding;
        if (dineCheckInFragmentWaitTimeLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInFragmentWaitTimeLayoutBinding = null;
        }
        ConstraintLayout constraintLayout = dineCheckInFragmentWaitTimeLayoutBinding.waitTimeCtaContainer.waitTimeContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "waitTimeContainer");
        ViewExtKt.setAsVisible(constraintLayout);
    }

    private final void handleWaitTimeError(WaitTimeFragmentState.DisplayWaitTimeError state) {
        FragmentExtKt.showBanner$default(this, state.getErrorMessage(), null, false, state.getErrorTitle(), 6, null);
        getWaitTimeAdapter().updateWaitTime(state.getModel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStateUpdate(final WaitTimeFragmentState waitTimeFragmentState) {
        if (waitTimeFragmentState instanceof WaitTimeFragmentState.DisplayWaitTime) {
            handleStateUpdate(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.d
                public final Object invoke() {
                    return WaitTimeFragment.onStateUpdate$lambda$0(this.a, waitTimeFragmentState);
                }
            });
            return;
        }
        if (waitTimeFragmentState instanceof WaitTimeFragmentState.UpdateWaitTime) {
            getWaitTimeAdapter().updateWaitTime(((WaitTimeFragmentState.UpdateWaitTime) waitTimeFragmentState).getModel());
            return;
        }
        if (waitTimeFragmentState instanceof WaitTimeFragmentState.DisplayWaitTimeError) {
            handleWaitTimeError((WaitTimeFragmentState.DisplayWaitTimeError) waitTimeFragmentState);
            return;
        }
        if (waitTimeFragmentState instanceof WaitTimeFragmentState.DisplayLoader) {
            displayLoader(((WaitTimeFragmentState.DisplayLoader) waitTimeFragmentState).getModel());
            return;
        }
        if (waitTimeFragmentState instanceof WaitTimeFragmentState.DisplayConflicts) {
            displayConflictScreen((WaitTimeFragmentState.DisplayConflicts) waitTimeFragmentState);
            return;
        }
        if (waitTimeFragmentState instanceof WaitTimeFragmentState.DisplayError) {
            WaitTimeFragmentState.DisplayError displayError = (WaitTimeFragmentState.DisplayError) waitTimeFragmentState;
            displayErrorScreen(displayError.getModel(), displayError.getTitle());
        } else if (waitTimeFragmentState instanceof WaitTimeFragmentState.DisplayLocationPermission) {
            this.locationServicesDisabledSection = ((WaitTimeFragmentState.DisplayLocationPermission) waitTimeFragmentState).getModel();
            handleLocationServicesRequired();
        } else if (waitTimeFragmentState instanceof WaitTimeFragmentState.RequestLocationPermission) {
            checkOrRequestLocationPermission();
        } else if (waitTimeFragmentState instanceof WaitTimeFragmentState.SetIdleTimeLimit) {
            setIdleTimeLimit((WaitTimeFragmentState.SetIdleTimeLimit) waitTimeFragmentState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onStateUpdate$lambda$0(WaitTimeFragment waitTimeFragment, WaitTimeFragmentState waitTimeFragmentState) {
        waitTimeFragment.getWaitTimeAdapter().displayWaitTimes(((WaitTimeFragmentState.DisplayWaitTime) waitTimeFragmentState).getModel());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUpdateCtaState(WaitTimeCtaState waitTimeCtaState) {
        DineCheckInFragmentWaitTimeLayoutBinding dineCheckInFragmentWaitTimeLayoutBinding = null;
        if (waitTimeCtaState instanceof WaitTimeCtaState.EnableButton) {
            DineCheckInFragmentWaitTimeLayoutBinding dineCheckInFragmentWaitTimeLayoutBinding2 = this.binding;
            if (dineCheckInFragmentWaitTimeLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dineCheckInFragmentWaitTimeLayoutBinding = dineCheckInFragmentWaitTimeLayoutBinding2;
            }
            dineCheckInFragmentWaitTimeLayoutBinding.waitTimeCtaContainer.waitTimeCta.setEnabled(true);
            return;
        }
        if (waitTimeCtaState instanceof WaitTimeCtaState.DisableButton) {
            DineCheckInFragmentWaitTimeLayoutBinding dineCheckInFragmentWaitTimeLayoutBinding3 = this.binding;
            if (dineCheckInFragmentWaitTimeLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dineCheckInFragmentWaitTimeLayoutBinding = dineCheckInFragmentWaitTimeLayoutBinding3;
            }
            dineCheckInFragmentWaitTimeLayoutBinding.waitTimeCtaContainer.waitTimeCta.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(WaitTimeFragment waitTimeFragment, View view) {
        waitTimeFragment.getWaitTimeViewModel().onContinueCtaClicked();
    }

    private final void setIdleTimeLimit(WaitTimeFragmentState.SetIdleTimeLimit waitTimeFragmentState) {
        WalkUpListActivity activity = getActivity();
        WalkUpListActivity walkUpListActivity = activity instanceof WalkUpListActivity ? activity : null;
        if (walkUpListActivity != null) {
            walkUpListActivity.setIdleTimeLimit(waitTimeFragmentState.getIdleTimeLimit());
        }
    }

    private final void setUpRecyclerView() {
        DineCheckInFragmentWaitTimeLayoutBinding dineCheckInFragmentWaitTimeLayoutBinding = this.binding;
        if (dineCheckInFragmentWaitTimeLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInFragmentWaitTimeLayoutBinding = null;
        }
        RecyclerView recyclerView = dineCheckInFragmentWaitTimeLayoutBinding.waitTimeRecyclerview;
        recyclerView.setAdapter(getWaitTimeAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
    }

    private final void startFlow() {
        String str = this.restaurantId;
        if (str != null) {
            KotlinExtKt.and(str, this.restaurantParty, new Function2() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.a
                public final Object invoke(Object obj, Object obj2) {
                    return WaitTimeFragment.startFlow$lambda$0(this.a, (String) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startFlow$lambda$0(WaitTimeFragment waitTimeFragment, String str, int i) {
        Intrinsics.checkNotNullParameter(str, "restaurantId");
        waitTimeFragment.getHeaderActions$dinecheckin_release().toggleHeaderVisibility(false);
        waitTimeFragment.getWaitTimeViewModel().startFlow(str, i, true, waitTimeFragment.flowCompletionDeepLink);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WaitTimeViewModel waitTimeViewModel_delegate$lambda$0(WaitTimeFragment waitTimeFragment) {
        return (WaitTimeViewModel) v1.d(waitTimeFragment, waitTimeFragment.getViewModelFactory()).a(WaitTimeViewModel.class);
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void denied(@NotNull jm.f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull jm.f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public final HeaderActions getHeaderActions$dinecheckin_release() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    @NotNull
    public final k<WaitTimeViewModel> getViewModelFactory() {
        k<WaitTimeViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @NotNull
    public final WaitTimeFragmentAdapter getWaitTimeAdapter() {
        WaitTimeFragmentAdapter waitTimeFragmentAdapter = this.waitTimeAdapter;
        if (waitTimeFragmentAdapter != null) {
            return waitTimeFragmentAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("waitTimeAdapter");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m0<WaitTimeFragmentState> stateLiveData$dinecheckin_release = getWaitTimeViewModel().getStateLiveData$dinecheckin_release();
        ViewModelExtKt.unObserve(this, stateLiveData$dinecheckin_release);
        stateLiveData$dinecheckin_release.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeFragment$onCreate$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onStateUpdate((WaitTimeFragmentState) t);
            }
        });
        m0<WaitTimeCtaState> ctaStateLiveData$dinecheckin_release = getWaitTimeViewModel().getCtaStateLiveData$dinecheckin_release();
        ViewModelExtKt.unObserve(this, ctaStateLiveData$dinecheckin_release);
        ctaStateLiveData$dinecheckin_release.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeFragment$onCreate$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onUpdateCtaState((WaitTimeCtaState) t);
            }
        });
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DineCheckInFragmentWaitTimeLayoutBinding dineCheckInFragmentWaitTimeLayoutBindingInflate = DineCheckInFragmentWaitTimeLayoutBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(dineCheckInFragmentWaitTimeLayoutBindingInflate, "inflate(...)");
        this.binding = dineCheckInFragmentWaitTimeLayoutBindingInflate;
        if (dineCheckInFragmentWaitTimeLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInFragmentWaitTimeLayoutBindingInflate = null;
        }
        ConstraintLayout root = dineCheckInFragmentWaitTimeLayoutBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public void onGeolocationValidatorDismissed() {
        getWaitTimeViewModel().recordPermissionDeniedEvent();
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public void onPrecisedLocationEnabled() {
        getWaitTimeViewModel().recordPermissionEnabledEvent();
        startFlow();
    }

    public void onStart() {
        super.onStart();
        setUpRecyclerView();
    }

    public void onStop() {
        DineCheckInFragmentWaitTimeLayoutBinding dineCheckInFragmentWaitTimeLayoutBinding = this.binding;
        if (dineCheckInFragmentWaitTimeLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInFragmentWaitTimeLayoutBinding = null;
        }
        RecyclerView recyclerView = dineCheckInFragmentWaitTimeLayoutBinding.waitTimeRecyclerview;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "waitTimeRecyclerview");
        RecyclerViewExtKt.clear(recyclerView);
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        getHeaderActions$dinecheckin_release().toggleHeaderVisibility(false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            WaitTimeFragmentArgs waitTimeFragmentArgsFromBundle = WaitTimeFragmentArgs.fromBundle(arguments);
            this.restaurantId = waitTimeFragmentArgsFromBundle.getFacilityId();
            this.restaurantParty = Integer.valueOf(waitTimeFragmentArgsFromBundle.getPartySize());
            this.flowCompletionDeepLink = waitTimeFragmentArgsFromBundle.getCompletionDeepLink();
            Context context = getContext();
            if (context != null) {
                WaitTimeViewModel waitTimeViewModel = getWaitTimeViewModel();
                String facilityId = waitTimeFragmentArgsFromBundle.getFacilityId();
                Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
                waitTimeViewModel.startFlow(facilityId, waitTimeFragmentArgsFromBundle.getPartySize(), jm.g.e(context, jm.f.LOCATION), waitTimeFragmentArgsFromBundle.getCompletionDeepLink());
            }
        }
        DineCheckInFragmentWaitTimeLayoutBinding dineCheckInFragmentWaitTimeLayoutBinding = this.binding;
        if (dineCheckInFragmentWaitTimeLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInFragmentWaitTimeLayoutBinding = null;
        }
        dineCheckInFragmentWaitTimeLayoutBinding.waitTimeCtaContainer.waitTimeCta.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WaitTimeFragment.onViewCreated$lambda$1(this.a, view2);
            }
        });
    }

    public final void setHeaderActions$dinecheckin_release(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setViewModelFactory(@NotNull k<WaitTimeViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }

    public final void setWaitTimeAdapter(@NotNull WaitTimeFragmentAdapter waitTimeFragmentAdapter) {
        Intrinsics.checkNotNullParameter(waitTimeFragmentAdapter, "<set-?>");
        this.waitTimeAdapter = waitTimeFragmentAdapter;
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public void showLocationServicesRequiredScreen() {
        getWaitTimeViewModel().recordPermissionDisabledEvent();
        HeaderActions headerActions$dinecheckin_release = getHeaderActions$dinecheckin_release();
        DineCheckInCopyProvider dineCheckInCopyProvider = this.copyProvider;
        String locationPermissionDeniedSettingsDialogTitle = dineCheckInCopyProvider != null ? dineCheckInCopyProvider.getLocationPermissionDeniedSettingsDialogTitle() : null;
        if (locationPermissionDeniedSettingsDialogTitle == null) {
            locationPermissionDeniedSettingsDialogTitle = "";
        }
        headerActions$dinecheckin_release.updateTitle(locationPermissionDeniedSettingsDialogTitle);
        getHeaderActions$dinecheckin_release().toggleHeaderVisibility(true);
        com.disney.wdpro.commons.adapter.g gVar = this.locationServicesDisabledSection;
        if (gVar != null) {
            getWaitTimeAdapter().displayError(gVar);
        }
    }
}
