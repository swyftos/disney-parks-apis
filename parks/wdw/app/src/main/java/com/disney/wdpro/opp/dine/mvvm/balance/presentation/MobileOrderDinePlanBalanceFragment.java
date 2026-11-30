package com.disney.wdpro.opp.dine.mvvm.balance.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.databinding.OppDinePlanBalanceFragmentBinding;
import com.disney.wdpro.opp.dine.mvvm.balance.di.MobileOrderDinePlanBalanceComponent;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.DinePlanBalanceFaqDA;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.DinePlanBalanceViewAdapter;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.model.DinePlanBalanceRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuFragment;
import com.disney.wdpro.support.anim.g;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0002HIB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J\u0019\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0004R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R(\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001b\u0010G\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqDA$DinePlanBalanceFaqViewActions;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceState;", "state", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleScreenStates", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceState;)V", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceEvent;", "event", "handleScreenEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceEvent;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "header", "initSettingUpUI", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/DinePlanBalanceRecyclerModelWrapper;", "dinePlanBalanceRecyclerModelWrapper", "showDiningPlans", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/DinePlanBalanceRecyclerModelWrapper;)V", "faqUrl", "openFaq", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onBackPressed", "onFaqClick", "Landroidx/recyclerview/widget/RecyclerView;", "dinePlanBalanceRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceViewAdapter;", "adapter", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceViewAdapter;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/di/MobileOrderDinePlanBalanceComponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/balance/di/MobileOrderDinePlanBalanceComponent;", "Lcom/disney/wdpro/opp/dine/databinding/OppDinePlanBalanceFragmentBinding;", "binding", "Lcom/disney/wdpro/opp/dine/databinding/OppDinePlanBalanceFragmentBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel;", "viewModel", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderDinePlanBalanceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderDinePlanBalanceFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n*L\n1#1,159:1\n65#2,2:160\n50#2:162\n67#2:163\n65#2,2:164\n50#2:166\n67#2:167\n34#2,3:168\n37#2:172\n34#3:171\n*S KotlinDebug\n*F\n+ 1 MobileOrderDinePlanBalanceFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceFragment\n*L\n81#1:160,2\n81#1:162\n81#1:163\n82#1:164,2\n82#1:166\n82#1:167\n46#1:168,3\n46#1:172\n46#1:171\n*E\n"})
public final class MobileOrderDinePlanBalanceFragment extends MobileOrderBaseFragment implements DinePlanBalanceFaqDA.DinePlanBalanceFaqViewActions {

    @Nullable
    private DinePlanBalanceViewAdapter adapter;
    private OppDinePlanBalanceFragmentBinding binding;
    private MobileOrderDinePlanBalanceComponent component;

    @Nullable
    private RecyclerView dinePlanBalanceRecyclerView;
    private Listener listener;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.balance.presentation.a
        public final Object invoke() {
            return MobileOrderDinePlanBalanceFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderDinePlanBalanceViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(new MobileOrderDinePlanBalanceFragment()).withAnimations(new g()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getDinePlanBalanceSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/balance/di/MobileOrderDinePlanBalanceComponent;", "openWebPage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "url", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @NotNull
        MobileOrderDinePlanBalanceComponent getDinePlanBalanceSubComponent();

        void openWebPage(@Nullable String url);
    }

    private final MobileOrderDinePlanBalanceViewModel getViewModel() {
        return (MobileOrderDinePlanBalanceViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenEvents(MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceEvent event) {
        if (event instanceof MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceEvent.OpenFaq) {
            openFaq(((MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceEvent.OpenFaq) event).getFaqUrl());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenStates(MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceState state) {
        if (state instanceof MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceState.Init) {
            MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceState.Init init = (MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceState.Init) state;
            initSettingUpUI(init.getTitle());
            showDiningPlans(init.getDinePlanBalanceRecyclerModelWrapper());
        }
    }

    private final void initSettingUpUI(String header) {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.setHeaderTitle(header);
        }
    }

    private final void openFaq(String faqUrl) {
        Listener listener = this.listener;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        listener.openWebPage(faqUrl);
    }

    private final void showDiningPlans(DinePlanBalanceRecyclerModelWrapper dinePlanBalanceRecyclerModelWrapper) {
        DinePlanBalanceViewAdapter dinePlanBalanceViewAdapter = new DinePlanBalanceViewAdapter(getContext(), this);
        this.adapter = dinePlanBalanceViewAdapter;
        RecyclerView recyclerView = this.dinePlanBalanceRecyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(dinePlanBalanceViewAdapter);
        }
        DinePlanBalanceViewAdapter dinePlanBalanceViewAdapter2 = this.adapter;
        if (dinePlanBalanceViewAdapter2 != null) {
            dinePlanBalanceViewAdapter2.showBalance(dinePlanBalanceRecyclerModelWrapper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderDinePlanBalanceViewModel viewModel_delegate$lambda$0(MobileOrderDinePlanBalanceFragment mobileOrderDinePlanBalanceFragment) {
        return (MobileOrderDinePlanBalanceViewModel) v1.d(mobileOrderDinePlanBalanceFragment, mobileOrderDinePlanBalanceFragment.getViewModelFactory()).a(MobileOrderDinePlanBalanceViewModel.class);
    }

    @NotNull
    public final k<MobileOrderDinePlanBalanceViewModel> getViewModelFactory() {
        k<MobileOrderDinePlanBalanceViewModel> kVar = this.viewModelFactory;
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
        if (!(context instanceof MobileOrderMenuFragment.Listener)) {
            throw new IllegalStateException("Activity must implement MobileOrderDinePlanBalanceFragment.Listener");
        }
        this.listener = (Listener) context;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onBackPressed() {
        super.onBackPressed();
        getViewModel().onBackPressed();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderDinePlanBalanceComponent mobileOrderDinePlanBalanceComponent = null;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        MobileOrderDinePlanBalanceComponent dinePlanBalanceSubComponent = listener.getDinePlanBalanceSubComponent();
        this.component = dinePlanBalanceSubComponent;
        if (dinePlanBalanceSubComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("component");
        } else {
            mobileOrderDinePlanBalanceComponent = dinePlanBalanceSubComponent;
        }
        mobileOrderDinePlanBalanceComponent.inject(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OppDinePlanBalanceFragmentBinding oppDinePlanBalanceFragmentBindingInflate = OppDinePlanBalanceFragmentBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(oppDinePlanBalanceFragmentBindingInflate, "inflate(...)");
        this.binding = oppDinePlanBalanceFragmentBindingInflate;
        if (oppDinePlanBalanceFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDinePlanBalanceFragmentBindingInflate = null;
        }
        return oppDinePlanBalanceFragmentBindingInflate.getRoot();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.DinePlanBalanceFaqDA.DinePlanBalanceFaqViewActions
    public void onFaqClick() {
        getViewModel().onFaqClick();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OppDinePlanBalanceFragmentBinding oppDinePlanBalanceFragmentBinding = this.binding;
        if (oppDinePlanBalanceFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDinePlanBalanceFragmentBinding = null;
        }
        RecyclerView recyclerView = oppDinePlanBalanceFragmentBinding.oppDinePlanBalanceRecyclerView;
        this.dinePlanBalanceRecyclerView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = this.dinePlanBalanceRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
        }
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.removeAllHeaderRightViews();
        }
        m0<MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceEvent> dinePlanBalanceEvents = getViewModel().getDinePlanBalanceEvents();
        ViewModelExtKt.a(this, dinePlanBalanceEvents);
        dinePlanBalanceEvents.observe(this, new MobileOrderDinePlanBalanceFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.balance.presentation.MobileOrderDinePlanBalanceFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m30invoke((MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m30invoke(MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceEvent mobileOrderDinePlanBalanceEvent) {
                this.$receiver$inlined.handleScreenEvents(mobileOrderDinePlanBalanceEvent);
            }
        }));
        m0<MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceState> dinePlanBalanceState = getViewModel().getDinePlanBalanceState();
        ViewModelExtKt.a(this, dinePlanBalanceState);
        dinePlanBalanceState.observe(this, new MobileOrderDinePlanBalanceFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceState, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.balance.presentation.MobileOrderDinePlanBalanceFragment$onViewCreated$$inlined$reObserve$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m31invoke((MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceState) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m31invoke(MobileOrderDinePlanBalanceViewModel.MobileOrderDinePlanBalanceState mobileOrderDinePlanBalanceState) {
                this.$receiver$inlined.handleScreenStates(mobileOrderDinePlanBalanceState);
            }
        }));
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderDinePlanBalanceViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
