package com.disney.wdpro.dine.mvvm.modify.search;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardDA;
import com.disney.wdpro.dine.mvvm.common.actions.ScreenAction;
import com.disney.wdpro.dine.mvvm.common.actions.ScreenActionHandler;
import com.disney.wdpro.dine.mvvm.common.view.HorizontalMarginItemDecoration;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dine.mvvm.modify.ModifyReservationActivityViewModel;
import com.disney.wdpro.dine.mvvm.modify.search.di.ModifyReservationModule;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiModifyReservationFragmentBinding;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e*\u00014\u0018\u0000 _2\u00020\u0001:\u0001_B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J)\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0014H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0003J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u001cH\u0016¢\u0006\u0004\b+\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R(\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER(\u0010G\u001a\b\u0012\u0004\u0012\u00020F0>8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bG\u0010A\u001a\u0004\bH\u0010C\"\u0004\bI\u0010ER(\u0010L\u001a\b\u0012\u0004\u0012\u00020K0J8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001b\u0010[\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010T\u001a\u0004\bY\u0010ZR\u0014\u0010^\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006`"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "<init>", "()V", "", "value", "", "onExitAnimationChanged", "(Ljava/lang/Boolean;)V", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "state", "onScreenAction", "(Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;)V", "Lcom/disney/wdpro/dine/mvvm/modify/search/TimerAction;", "action", "onTimerAction", "(Lcom/disney/wdpro/dine/mvvm/modify/search/TimerAction;)V", "start", "onTimer", "(Z)V", "", "resultCode", "onLoginResult", "(Ljava/lang/Integer;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "transit", "enter", "nextAnim", "Landroid/view/animation/Animation;", "onCreateAnimation", "(IZI)Landroid/view/animation/Animation;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "outState", "onSaveInstanceState", "Lcom/disney/wdpro/dine/ui/databinding/DineUiModifyReservationFragmentBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/DineUiModifyReservationFragmentBinding;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenActionHandler;", "screenActionHandler", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenActionHandler;", "showExitSlideOutAnimation", "Z", "com/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFragment$countDownTimer$1", "countDownTimer", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFragment$countDownTimer$1;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions$dine_ui_release", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions$dine_ui_release", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationActivityViewModel;", "dineActivityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getDineActivityViewModelFactory$dine_ui_release", "()Lcom/disney/wdpro/fnb/commons/k;", "setDineActivityViewModelFactory$dine_ui_release", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel;", "modifyReservationViewModelFactory", "getModifyReservationViewModelFactory$dine_ui_release", "setModifyReservationViewModelFactory$dine_ui_release", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "modifyReservationAdapter", "Lcom/disney/wdpro/commons/adapter/e;", "getModifyReservationAdapter$dine_ui_release", "()Lcom/disney/wdpro/commons/adapter/e;", "setModifyReservationAdapter$dine_ui_release", "(Lcom/disney/wdpro/commons/adapter/e;)V", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "dineActivityViewModel$delegate", "Lkotlin/Lazy;", "getDineActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "dineActivityViewModel", "modifyReservationViewModel$delegate", "getModifyReservationViewModel", "()Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel;", "modifyReservationViewModel", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/DineUiModifyReservationFragmentBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifyReservationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifyReservationFragment.kt\ncom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,160:1\n41#2,2:161\n29#2:163\n43#2:164\n41#2,2:165\n29#2:167\n43#2:168\n41#2,2:169\n29#2:171\n43#2:172\n41#2,2:173\n29#2:175\n43#2:176\n19#2,3:177\n22#2:181\n13#2,3:182\n16#2:186\n19#3:180\n13#4:185\n*S KotlinDebug\n*F\n+ 1 ModifyReservationFragment.kt\ncom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFragment\n*L\n110#1:161,2\n110#1:163\n110#1:164\n111#1:165,2\n111#1:167\n111#1:168\n112#1:169,2\n112#1:171\n112#1:172\n113#1:173,2\n113#1:175\n113#1:176\n76#1:177,3\n76#1:181\n80#1:182,3\n80#1:186\n76#1:180\n80#1:185\n*E\n"})
public final class ModifyReservationFragment extends KDineBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long TIMER_INTERVAL = 100;
    private static final long TIMER_MILLIS_IN_FUTURE = 1000;

    @Nullable
    private DineUiModifyReservationFragmentBinding _binding;

    @Inject
    public com.disney.wdpro.fnb.commons.k<ModifyReservationActivityViewModel> dineActivityViewModelFactory;

    @Inject
    public HeaderActions headerActions;

    @Inject
    @Named(ModifyReservationModule.ADAPTER)
    public com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> modifyReservationAdapter;

    @Inject
    public com.disney.wdpro.fnb.commons.k<ModifyReservationViewModel> modifyReservationViewModelFactory;
    private ScreenActionHandler screenActionHandler;
    private boolean showExitSlideOutAnimation;

    @NotNull
    private final ModifyReservationFragment$countDownTimer$1 countDownTimer = new CountDownTimer() { // from class: com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFragment$countDownTimer$1
        {
            super(1000L, 100L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.this$0.getModifyReservationViewModel().onTimerFinished();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
        }
    };

    /* JADX INFO: renamed from: dineActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dineActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.modify.search.a
        public final Object invoke() {
            return ModifyReservationFragment.dineActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: modifyReservationViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy modifyReservationViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.modify.search.b
        public final Object invoke() {
            return ModifyReservationFragment.modifyReservationViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFragment$Companion;", "", "<init>", "()V", "TIMER_MILLIS_IN_FUTURE", "", "TIMER_INTERVAL", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry createNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(new ModifyReservationFragment()).m().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry createNavigationEntry() {
        return INSTANCE.createNavigationEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommonActivityViewModel dineActivityViewModel_delegate$lambda$0(ModifyReservationFragment modifyReservationFragment) {
        r rVarRequireActivity = modifyReservationFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (CommonActivityViewModel) v1.f(rVarRequireActivity, modifyReservationFragment.getDineActivityViewModelFactory$dine_ui_release()).a(CommonActivityViewModel.class);
    }

    private final DineUiModifyReservationFragmentBinding getBinding() {
        DineUiModifyReservationFragmentBinding dineUiModifyReservationFragmentBinding = this._binding;
        Intrinsics.checkNotNull(dineUiModifyReservationFragmentBinding);
        return dineUiModifyReservationFragmentBinding;
    }

    private final CommonActivityViewModel getDineActivityViewModel() {
        return (CommonActivityViewModel) this.dineActivityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ModifyReservationViewModel getModifyReservationViewModel() {
        return (ModifyReservationViewModel) this.modifyReservationViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModifyReservationViewModel modifyReservationViewModel_delegate$lambda$0(ModifyReservationFragment modifyReservationFragment) {
        return (ModifyReservationViewModel) v1.d(modifyReservationFragment, modifyReservationFragment.getModifyReservationViewModelFactory$dine_ui_release()).a(ModifyReservationViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onExitAnimationChanged(Boolean value) {
        this.showExitSlideOutAnimation = value != null ? value.booleanValue() : false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoginResult(Integer resultCode) {
        getModifyReservationViewModel().onLoginResult(resultCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onScreenAction(ScreenAction state) throws NoWhenBranchMatchedException {
        if (state != null) {
            ScreenActionHandler screenActionHandler = this.screenActionHandler;
            if (screenActionHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenActionHandler");
                screenActionHandler = null;
            }
            screenActionHandler.post(state);
        }
    }

    private final void onTimer(boolean start) {
        cancel();
        if (start) {
            start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTimerAction(TimerAction action) {
        if (action instanceof TimerAction.Start) {
            onTimer(true);
        } else if (action instanceof TimerAction.Cancel) {
            onTimer(false);
        }
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<ModifyReservationActivityViewModel> getDineActivityViewModelFactory$dine_ui_release() {
        com.disney.wdpro.fnb.commons.k<ModifyReservationActivityViewModel> kVar = this.dineActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dineActivityViewModelFactory");
        return null;
    }

    @NotNull
    public final HeaderActions getHeaderActions$dine_ui_release() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> getModifyReservationAdapter$dine_ui_release() {
        com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> eVar = this.modifyReservationAdapter;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("modifyReservationAdapter");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<ModifyReservationViewModel> getModifyReservationViewModelFactory$dine_ui_release() {
        com.disney.wdpro.fnb.commons.k<ModifyReservationViewModel> kVar = this.modifyReservationViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("modifyReservationViewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        getHeaderActions$dine_ui_release().updateTitle(getString(R.string.dine_reservation_modify_fragment_name));
        RecyclerView recyclerView = getBinding().dineModifyReservationRecyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(getModifyReservationAdapter$dine_ui_release());
        recyclerView.addItemDecoration(new HorizontalMarginItemDecoration(recyclerView.getResources().getDimensionPixelOffset(R.dimen.margin_normal), HorizontalMarginItemDecoration.FilterType.INCLUDE, SetsKt.setOf(SearchResultCardDA.ViewHolder.class)));
        this.screenActionHandler = new ScreenActionHandler(this, getBinding().dineModifyReservationRecyclerView, getModifyReservationAdapter$dine_ui_release());
        m0<ScreenAction> stateLiveData = getModifyReservationViewModel().getStateLiveData();
        ViewModelExtKt.unObserve(this, stateLiveData);
        stateLiveData.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) throws NoWhenBranchMatchedException {
                this.$receiver$inlined.onScreenAction((ScreenAction) t);
            }
        });
        m0<Boolean> updateAnimationToCallForAssistance = getModifyReservationViewModel().getUpdateAnimationToCallForAssistance();
        ViewModelExtKt.unObserve(this, updateAnimationToCallForAssistance);
        updateAnimationToCallForAssistance.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFragment$onActivityCreated$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onExitAnimationChanged((Boolean) t);
            }
        });
        m0<TimerAction> timerActionLiveData$dine_ui_release = getModifyReservationViewModel().getTimerActionLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, timerActionLiveData$dine_ui_release);
        timerActionLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFragment$onActivityCreated$$inlined$reObserve$3
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onTimerAction((TimerAction) t);
            }
        });
        m0<Integer> loginResultLiveData$dine_ui_release = getDineActivityViewModel().getLoginResultLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, loginResultLiveData$dine_ui_release);
        loginResultLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFragment$onActivityCreated$$inlined$reObserve$4
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onLoginResult((Integer) t);
            }
        });
        if (savedInstanceState == null) {
            getModifyReservationViewModel().startFlow();
        } else {
            getModifyReservationViewModel().onRestore(savedInstanceState);
        }
    }

    @Nullable
    public Animation onCreateAnimation(int transit, boolean enter, int nextAnim) {
        return this.showExitSlideOutAnimation ? AnimationUtils.loadAnimation(getContext(), R.anim.slide_out_to_left) : super/*androidx.fragment.app.Fragment*/.onCreateAnimation(transit, enter, nextAnim);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DineUiModifyReservationFragmentBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getModifyReservationViewModel().onSaveInstance(outState);
    }

    public final void setDineActivityViewModelFactory$dine_ui_release(@NotNull com.disney.wdpro.fnb.commons.k<ModifyReservationActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.dineActivityViewModelFactory = kVar;
    }

    public final void setHeaderActions$dine_ui_release(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setModifyReservationAdapter$dine_ui_release(@NotNull com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.modifyReservationAdapter = eVar;
    }

    public final void setModifyReservationViewModelFactory$dine_ui_release(@NotNull com.disney.wdpro.fnb.commons.k<ModifyReservationViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.modifyReservationViewModelFactory = kVar;
    }
}
