package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaAdapter;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaChartDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaRecyclerModelWrapper;
import com.disney.wdpro.dine.mvvm.common.actions.ScreenAction;
import com.disney.wdpro.dine.mvvm.common.actions.ScreenActionHandler;
import com.disney.wdpro.dine.mvvm.common.adapter.SimpleTextDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.view.DineLineDividerItemDecoration;
import com.disney.wdpro.dine.mvvm.common.view.HorizontalMarginItemDecoration;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiSeatingAreaFragmentBinding;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.anim.g;
import com.disney.wdpro.support.widget.Loader;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001RB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010\u0003R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R(\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R(\u0010@\u001a\b\u0012\u0004\u0012\u00020?0)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010,\u001a\u0004\bA\u0010.\"\u0004\bB\u00100R\u001b\u0010G\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001b\u0010K\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010D\u001a\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "<init>", "()V", "", "mainRecyclerViewSetup", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaRecyclerModelWrapper;", "modelWrapper", "onRecyclerModelWrapperUpdated", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaRecyclerModelWrapper;)V", "showLoader", "hideLoader", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState;", "state", "onStateChanged", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState;)V", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "onScreenAction", "(Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;)V", "", "resultCode", "onLoginResult", "(Ljava/lang/Integer;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lcom/disney/wdpro/dine/ui/databinding/DineUiSeatingAreaFragmentBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/DineUiSeatingAreaFragmentBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaViewModel;", "mActivityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getMActivityViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setMActivityViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaAdapter;", "seatingAreaAdapter", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaAdapter;", "getSeatingAreaAdapter", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaAdapter;", "setSeatingAreaAdapter", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaAdapter;)V", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModelFactory", "getCommonActivityViewModelFactory", "setCommonActivityViewModelFactory", "seatingAreaViewModel$delegate", "Lkotlin/Lazy;", "getSeatingAreaViewModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaViewModel;", "seatingAreaViewModel", "commonActivityViewModel$delegate", "getCommonActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModel", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenActionHandler;", "screenActionHandler", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenActionHandler;", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/DineUiSeatingAreaFragmentBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSeatingAreaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeatingAreaFragment.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,160:1\n41#2,2:161\n29#2:163\n43#2:164\n41#2,2:165\n29#2:167\n43#2:168\n41#2,2:169\n29#2:171\n43#2:172\n41#2,2:173\n29#2:175\n43#2:176\n13#2,3:177\n16#2:181\n19#2,3:182\n22#2:186\n13#3:180\n19#4:185\n*S KotlinDebug\n*F\n+ 1 SeatingAreaFragment.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaFragment\n*L\n70#1:161,2\n70#1:163\n70#1:164\n71#1:165,2\n71#1:167\n71#1:168\n72#1:169,2\n72#1:171\n72#1:172\n73#1:173,2\n73#1:175\n73#1:176\n53#1:177,3\n53#1:181\n57#1:182,3\n57#1:186\n53#1:180\n57#1:185\n*E\n"})
public final class SeatingAreaFragment extends KDineBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private DineUiSeatingAreaFragmentBinding _binding;

    @Inject
    public k<CommonActivityViewModel> commonActivityViewModelFactory;

    @Inject
    public HeaderActions headerActions;

    @Inject
    public k<SeatingAreaViewModel> mActivityViewModelFactory;
    private ScreenActionHandler screenActionHandler;

    @Inject
    public SeatingAreaAdapter seatingAreaAdapter;

    /* JADX INFO: renamed from: seatingAreaViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy seatingAreaViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.a
        public final Object invoke() {
            return SeatingAreaFragment.seatingAreaViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: commonActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy commonActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.b
        public final Object invoke() {
            return SeatingAreaFragment.commonActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaFragment$Companion;", "", "<init>", "()V", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "withAnimation", "", "noPush", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            return companion.createNavigationEntry(z, z2);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(boolean withAnimation, boolean noPush) {
            FragmentNavigationEntry.b bVar = new FragmentNavigationEntry.b(new SeatingAreaFragment());
            if (noPush) {
                bVar.m();
            }
            if (withAnimation) {
                bVar.withAnimations(new g());
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVar.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommonActivityViewModel commonActivityViewModel_delegate$lambda$0(SeatingAreaFragment seatingAreaFragment) {
        r rVarRequireActivity = seatingAreaFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (CommonActivityViewModel) v1.f(rVarRequireActivity, seatingAreaFragment.getCommonActivityViewModelFactory()).a(CommonActivityViewModel.class);
    }

    private final DineUiSeatingAreaFragmentBinding getBinding() {
        DineUiSeatingAreaFragmentBinding dineUiSeatingAreaFragmentBinding = this._binding;
        Intrinsics.checkNotNull(dineUiSeatingAreaFragmentBinding);
        return dineUiSeatingAreaFragmentBinding;
    }

    private final CommonActivityViewModel getCommonActivityViewModel() {
        return (CommonActivityViewModel) this.commonActivityViewModel.getValue();
    }

    private final SeatingAreaViewModel getSeatingAreaViewModel() {
        return (SeatingAreaViewModel) this.seatingAreaViewModel.getValue();
    }

    private final void hideLoader() {
        Loader loader = getBinding().dineSeatingAreaProgressLoader;
        Intrinsics.checkNotNullExpressionValue(loader, "dineSeatingAreaProgressLoader");
        ViewExtensionsKt.setAsGone(loader);
    }

    private final void mainRecyclerViewSetup() {
        RecyclerView recyclerView = getBinding().seatingAreaRecyclerView;
        recyclerView.setAdapter(getSeatingAreaAdapter());
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        int dimension = (int) (recyclerView.getResources().getDimension(R.dimen.margin_normal) / recyclerView.getResources().getDisplayMetrics().density);
        Drawable drawable = androidx.core.content.a.getDrawable(recyclerView.getContext(), R.drawable.line_divider);
        if (drawable != null) {
            recyclerView.addItemDecoration(new DineLineDividerItemDecoration(drawable, ViewExtensionsKt.dpToPx(dimension), ViewExtensionsKt.dpToPx(dimension), SetsKt.setOf(new Class[]{SeatingAreaChartDA.ViewHolder.class, SimpleTextDelegateAdapter.ViewHolder.class})));
            recyclerView.addItemDecoration(new HorizontalMarginItemDecoration(recyclerView.getResources().getDimensionPixelOffset(R.dimen.margin_large), HorizontalMarginItemDecoration.FilterType.EXCLUDE, null, 4, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoginResult(Integer resultCode) {
        getSeatingAreaViewModel().onLoginResult(resultCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRecyclerModelWrapperUpdated(SeatingAreaRecyclerModelWrapper modelWrapper) {
        if (modelWrapper != null) {
            getSeatingAreaAdapter().setInitialModelWrapper(modelWrapper);
        }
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStateChanged(SeatingAreaState state) {
        if (state instanceof SeatingAreaState.Loading) {
            showLoader();
            return;
        }
        if (state instanceof SeatingAreaState.FetchSeatingAreaDetailsSuccess) {
            hideLoader();
            return;
        }
        if (state instanceof SeatingAreaState.FetchSeatingAreaDetailsFail) {
            hideLoader();
        } else if (state instanceof SeatingAreaState.ServiceError) {
            hideLoader();
        } else if (state instanceof SeatingAreaState.CreateDineOrderSuccess) {
            hideLoader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SeatingAreaViewModel seatingAreaViewModel_delegate$lambda$0(SeatingAreaFragment seatingAreaFragment) {
        return (SeatingAreaViewModel) v1.d(seatingAreaFragment, seatingAreaFragment.getMActivityViewModelFactory()).a(SeatingAreaViewModel.class);
    }

    private final void showLoader() {
        Loader loader = getBinding().dineSeatingAreaProgressLoader;
        Intrinsics.checkNotNullExpressionValue(loader, "dineSeatingAreaProgressLoader");
        ViewExtensionsKt.setAsVisible(loader);
    }

    @NotNull
    public final k<CommonActivityViewModel> getCommonActivityViewModelFactory() {
        k<CommonActivityViewModel> kVar = this.commonActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonActivityViewModelFactory");
        return null;
    }

    @NotNull
    public final HeaderActions getHeaderActions() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    @NotNull
    public final k<SeatingAreaViewModel> getMActivityViewModelFactory() {
        k<SeatingAreaViewModel> kVar = this.mActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mActivityViewModelFactory");
        return null;
    }

    @NotNull
    public final SeatingAreaAdapter getSeatingAreaAdapter() {
        SeatingAreaAdapter seatingAreaAdapter = this.seatingAreaAdapter;
        if (seatingAreaAdapter != null) {
            return seatingAreaAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("seatingAreaAdapter");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        this.screenActionHandler = new ScreenActionHandler(this, null, null);
        m0<SeatingAreaRecyclerModelWrapper> recyclerModelWrapperLiveData = getSeatingAreaViewModel().getRecyclerModelWrapperLiveData();
        ViewModelExtKt.unObserve(this, recyclerModelWrapperLiveData);
        recyclerModelWrapperLiveData.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onRecyclerModelWrapperUpdated((SeatingAreaRecyclerModelWrapper) t);
            }
        });
        SingleLiveEventMediator<SeatingAreaState> seatingAreaStateLiveData$dine_ui_release = getSeatingAreaViewModel().getSeatingAreaStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, seatingAreaStateLiveData$dine_ui_release);
        seatingAreaStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaFragment$onActivityCreated$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onStateChanged((SeatingAreaState) t);
            }
        });
        m0<ScreenAction> screenActionsLiveData = getSeatingAreaViewModel().getScreenActionsLiveData();
        ViewModelExtKt.unObserve(this, screenActionsLiveData);
        screenActionsLiveData.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaFragment$onActivityCreated$$inlined$reObserve$3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) throws NoWhenBranchMatchedException {
                this.$receiver$inlined.onScreenAction((ScreenAction) t);
            }
        });
        m0<Integer> loginResultLiveData$dine_ui_release = getCommonActivityViewModel().getLoginResultLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, loginResultLiveData$dine_ui_release);
        loginResultLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaFragment$onActivityCreated$$inlined$reObserve$4
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onLoginResult((Integer) t);
            }
        });
        mainRecyclerViewSetup();
        getSeatingAreaViewModel().startFlow();
        getSeatingAreaViewModel().trackSeatSelectState();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DineUiSeatingAreaFragmentBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        getHeaderActions().updateTitle(getString(R.string.dine_seating_area_title));
    }

    public final void setCommonActivityViewModelFactory(@NotNull k<CommonActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.commonActivityViewModelFactory = kVar;
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setMActivityViewModelFactory(@NotNull k<SeatingAreaViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.mActivityViewModelFactory = kVar;
    }

    public final void setSeatingAreaAdapter(@NotNull SeatingAreaAdapter seatingAreaAdapter) {
        Intrinsics.checkNotNullParameter(seatingAreaAdapter, "<set-?>");
        this.seatingAreaAdapter = seatingAreaAdapter;
    }
}
