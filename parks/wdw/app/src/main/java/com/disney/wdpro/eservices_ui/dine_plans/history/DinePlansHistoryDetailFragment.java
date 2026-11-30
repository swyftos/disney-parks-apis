package com.disney.wdpro.eservices_ui.dine_plans.history;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.r0;
import androidx.lifecycle.d0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.viewmodels.b;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.ui.fragments.accessibility.EservicesAccessibilityDelegate;
import com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners.DismissFragmentListener;
import com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners.ScrollableLayoutManager;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansDetails;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansHistoryDetails;
import com.disney.wdpro.eservices_ui.dine_plans.databinding.DiningPlanHistoryDetailBinding;
import com.disney.wdpro.eservices_ui.dine_plans.detail.DinePlansViewModel;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.DinePlansHistoryAdapter;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.support.sticky_header.m;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 Y2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001YB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0007J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0007J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0007J\u0019\u0010\u0019\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0011J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0007J\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0007J\u001d\u0010\u001f\u001a\u00020\b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u0007J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\u0007J+\u0010*\u001a\u00020)2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b,\u0010-J!\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0007J\u000f\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u0007J\u000f\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010\u0007J\u000f\u00104\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00022\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\b2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\bH\u0016¢\u0006\u0004\b>\u0010\u0007J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010\u0007R\u0018\u0010@\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/DinePlansHistoryDetailFragment;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel;", "Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/accessibility/EservicesAccessibilityDelegate$AccessibilityListener;", "Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/DismissFragmentListener;", "Landroidx/lifecycle/d0;", "<init>", "()V", "", "loadObservers", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States;", "state", "handleStateChange", "(Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States;)V", "", "lastUpdateTimeStamp", "hideLoadingAndShowLastUpdate", "(Ljava/lang/String;)V", "", "type", "handleError", "(Ljava/lang/Integer;)V", "showErrorScreen", "showEmptyScreen", "showErrorBanner", "setLastUpdatedDate", "showLoadingMessage", "hideLoadingMessage", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansHistoryDetails;", "historyDetails", "showHistoryDetails", "(Ljava/util/List;)V", "showNetworkError", "focusHeader", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onResume", "onPause", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel;", "", "isImportant", "setRecyclerViewAsImportantForAccessibility", "(Z)V", "onDismiss", "onBackPressed", "reservationNumber", "Ljava/lang/String;", "Lcom/google/android/material/appbar/AppBarLayout$e;", "params", "Lcom/google/android/material/appbar/AppBarLayout$e;", "Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/DiningPlanHistoryDetailBinding;", "_binding", "Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/DiningPlanHistoryDetailBinding;", "Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/ScrollableLayoutManager;", "scrollableLayoutManager", "Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/ScrollableLayoutManager;", "getScrollableLayoutManager", "()Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/ScrollableLayoutManager;", "setScrollableLayoutManager", "(Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/ScrollableLayoutManager;)V", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/DinePlansHistoryAdapter;", "adapter", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/DinePlansHistoryAdapter;", "getAdapter", "()Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/DinePlansHistoryAdapter;", "setAdapter", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/DinePlansHistoryAdapter;)V", "getBinding", "()Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/DiningPlanHistoryDetailBinding;", "binding", "Companion", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlansHistoryDetailFragment extends b<DinePlansViewModel> implements EservicesAccessibilityDelegate.AccessibilityListener, DismissFragmentListener, d0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String TAG = "DinePlansHistoryDetailFragment";

    @Nullable
    private DiningPlanHistoryDetailBinding _binding;

    @Inject
    public DinePlansHistoryAdapter adapter;
    private AppBarLayout.e params;

    @Nullable
    private String reservationNumber;

    @Inject
    public ScrollableLayoutManager scrollableLayoutManager;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/DinePlansHistoryDetailFragment$Companion;", "", "<init>", "()V", "TAG", "", "newInstance", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/DinePlansHistoryDetailFragment;", "reservationNumber", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final DinePlansHistoryDetailFragment newInstance(@Nullable String reservationNumber) {
            DinePlansHistoryDetailFragment dinePlansHistoryDetailFragment = new DinePlansHistoryDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putString("RESERVATION_PARAM", reservationNumber);
            dinePlansHistoryDetailFragment.setArguments(bundle);
            return dinePlansHistoryDetailFragment;
        }

        private Companion() {
        }
    }

    public static final /* synthetic */ DinePlansViewModel access$getViewModel(DinePlansHistoryDetailFragment dinePlansHistoryDetailFragment) {
        return (DinePlansViewModel) dinePlansHistoryDetailFragment.getViewModel();
    }

    private final void focusHeader() {
        TextSwitcher headerViewTitle = getBinding().snowballHeader.getHeaderViewTitle();
        headerViewTitle.sendAccessibilityEvent(8);
        headerViewTitle.requestFocus();
    }

    private final DiningPlanHistoryDetailBinding getBinding() {
        DiningPlanHistoryDetailBinding diningPlanHistoryDetailBinding = this._binding;
        Intrinsics.checkNotNull(diningPlanHistoryDetailBinding);
        return diningPlanHistoryDetailBinding;
    }

    private final void handleError(Integer type) {
        if (type != null && type.intValue() == 0) {
            showNetworkError();
            return;
        }
        if (type != null && type.intValue() == 1) {
            showEmptyScreen();
        } else if (type != null && type.intValue() == 2) {
            showErrorScreen();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleStateChange(DinePlansViewModel.States state) throws NoWhenBranchMatchedException {
        if (state instanceof DinePlansViewModel.States.Loading) {
            showLoadingMessage();
            return;
        }
        if (state instanceof DinePlansViewModel.States.Error) {
            DinePlansViewModel.States.Error error = (DinePlansViewModel.States.Error) state;
            hideLoadingAndShowLastUpdate(error.getLastUpdated());
            handleError(error.getType());
        } else {
            if (!(state instanceof DinePlansViewModel.States.LoadedState)) {
                throw new NoWhenBranchMatchedException();
            }
            DinePlansViewModel.States.LoadedState loadedState = (DinePlansViewModel.States.LoadedState) state;
            hideLoadingAndShowLastUpdate(loadedState.getLastUpdated());
            focusHeader();
            DinePlansDetails dinePlansDetails = loadedState.getDinePlansDetails();
            List<DinePlansHistoryDetails> historyDetails = dinePlansDetails != null ? dinePlansDetails.getHistoryDetails() : null;
            List<DinePlansHistoryDetails> list = historyDetails;
            if (list == null || list.isEmpty()) {
                showErrorScreen();
            } else {
                showHistoryDetails(historyDetails);
            }
        }
    }

    private final void hideLoadingAndShowLastUpdate(String lastUpdateTimeStamp) {
        hideLoadingMessage();
        setLastUpdatedDate(lastUpdateTimeStamp);
    }

    private final void hideLoadingMessage() {
        getBinding().diningPlanHistoryLoader.stop();
        getBinding().diningPlanHistoryLoader.setVisibility(8);
    }

    private final void loadObservers() {
        ((DinePlansViewModel) getViewModel()).getDineStatesLiveData().removeObservers(getViewLifecycleOwner());
        ((DinePlansViewModel) getViewModel()).getDineStatesLiveData().observe(getViewLifecycleOwner(), new DinePlansHistoryDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.dine_plans.history.a
            public final Object invoke(Object obj) {
                return DinePlansHistoryDetailFragment.loadObservers$lambda$0(this.a, (DinePlansViewModel.States) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit loadObservers$lambda$0(DinePlansHistoryDetailFragment dinePlansHistoryDetailFragment, DinePlansViewModel.States states) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(states);
        dinePlansHistoryDetailFragment.handleStateChange(states);
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final DinePlansHistoryDetailFragment newInstance(@Nullable String str) {
        return INSTANCE.newInstance(str);
    }

    private final void setLastUpdatedDate(String lastUpdateTimeStamp) {
        getBinding().dinePlanHistoryLastUpdated.setText(lastUpdateTimeStamp);
    }

    private final void showEmptyScreen() {
    }

    private final void showErrorBanner() {
        Banner.b bVar = new Banner.b(GlueTextUtilKt.asEServicesGlueText(getString(R.string.resort_error_banner_message)), DinePlansHistoryDetailFragment.class.getSimpleName(), getActivity());
        bVar.B().g().c(new p.d() { // from class: com.disney.wdpro.eservices_ui.dine_plans.history.DinePlansHistoryDetailFragment.showErrorBanner.1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                DinePlansHistoryDetailFragment.access$getViewModel(DinePlansHistoryDetailFragment.this).loadData(DinePlansHistoryDetailFragment.this.reservationNumber);
            }
        }).C(GlueTextUtilKt.asEServicesGlueText(getString(R.string.resort_error_banner_title))).w(Banner.a.ERROR);
        Banner.showBanner(bVar, getParentFragmentManager(), DinePlansHistoryDetailFragment.class.getSimpleName());
    }

    private final void showErrorScreen() {
        getBinding().errorDiningPlanHistory.setVisibility(0);
        getBinding().lastUpdatedContainer.setVisibility(0);
        AppBarLayout.e eVar = this.params;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            eVar = null;
        }
        eVar.g(16);
        getBinding().diningPlanHistoryTransactions.setVisibility(8);
        showErrorBanner();
    }

    private final void showHistoryDetails(List<? extends DinePlansHistoryDetails> historyDetails) {
        getBinding().diningPlanHistoryTransactions.setVisibility(0);
        Banner.dismissCurrentBanner();
        getAdapter().setHistoryDetails(historyDetails);
        getScrollableLayoutManager().setScrollEnabled(true);
        getBinding().diningPlanHistoryTransactions.setAdapter(getAdapter());
    }

    private final void showLoadingMessage() {
        getBinding().diningPlanHistoryLoader.setVisibility(0);
        getBinding().diningPlanHistoryLoader.u();
        getBinding().diningPlanHistoryTransactions.setVisibility(8);
        getBinding().errorDiningPlanHistory.setVisibility(8);
        getBinding().dinePlanHistoryLastUpdated.setVisibility(8);
    }

    private final void showNetworkError() {
        getBinding().errorDiningPlanHistory.setVisibility(0);
        getBinding().dinePlanHistoryLastUpdated.setVisibility(0);
        AppBarLayout.e eVar = this.params;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            eVar = null;
        }
        eVar.g(16);
        new Banner.b(GlueTextUtilKt.asEServicesGlueText(getString(R.string.common_no_internet_connection)), DinePlansHistoryDetailFragment.class.getSimpleName(), getActivity()).A().y();
    }

    @NotNull
    public final DinePlansHistoryAdapter getAdapter() {
        DinePlansHistoryAdapter dinePlansHistoryAdapter = this.adapter;
        if (dinePlansHistoryAdapter != null) {
            return dinePlansHistoryAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final ScrollableLayoutManager getScrollableLayoutManager() {
        ScrollableLayoutManager scrollableLayoutManager = this.scrollableLayoutManager;
        if (scrollableLayoutManager != null) {
            return scrollableLayoutManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scrollableLayoutManager");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        this.reservationNumber = arguments != null ? arguments.getString("RESERVATION_PARAM") : null;
        RecyclerView recyclerView = getBinding().diningPlanHistoryTransactions;
        recyclerView.setLayoutManager(getScrollableLayoutManager());
        recyclerView.setAdapter(getAdapter());
        recyclerView.addItemDecoration(new m(getAdapter()));
        loadObservers();
    }

    public void onBackPressed() {
        ((DinePlansViewModel) getViewModel()).onBackPressed();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DiningPlanHistoryDetailBinding.inflate(inflater, container, false);
        CoordinatorLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        AppBarLayout.e layoutParams = getBinding().containerHistoryView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        this.params = layoutParams;
        View viewFindViewById = requireActivity().findViewById(R.id.img_pulldown_button);
        if (viewFindViewById != null) {
            viewFindViewById.sendAccessibilityEvent(8);
            viewFindViewById.sendAccessibilityEvent(32768);
            r0.n0(viewFindViewById, new EservicesAccessibilityDelegate(this));
        }
        return root;
    }

    public void onDestroyView() {
        VistaRadialLoader vistaRadialLoader;
        DiningPlanHistoryDetailBinding diningPlanHistoryDetailBinding = this._binding;
        if (diningPlanHistoryDetailBinding != null && (vistaRadialLoader = diningPlanHistoryDetailBinding.diningPlanHistoryLoader) != null) {
            vistaRadialLoader.stop();
        }
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        this._binding = null;
    }

    public void onDismiss() {
    }

    public void onPause() {
        super/*com.disney.wdpro.commons.f*/.onPause();
        ((DinePlansViewModel) getViewModel()).stopNetworkMonitoring();
        ((DinePlansViewModel) getViewModel()).onPause();
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        ((DinePlansViewModel) getViewModel()).startNetworkMonitoring();
        if (getContext() != null) {
            ((DinePlansViewModel) getViewModel()).loadData(this.reservationNumber);
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        SnowballHeader snowballHeader = getBinding().snowballHeader;
        snowballHeader.setHeaderTitle(GlueTextUtilKt.asEServicesGlueText(getString(R.string.dine_plans_history_title)));
        snowballHeader.setTitleContentDescription(GlueTextUtilKt.asEServicesGlueText(getString(R.string.dine_plans_history_title)));
        VistaRadialLoader vistaRadialLoader = getBinding().diningPlanHistoryLoader;
        vistaRadialLoader.i(new g((String) null, new i(GlueTextUtilKt.asEServicesGlueText(getString(R.string.resort_loading_message)), (String) null, (Integer) null, 6, (DefaultConstructorMarker) null), h.LARGE, f.STACKED, d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("ResortDinePlansHistoryScreen", DinePlansHistoryDetailFragment.class.getName(), t.c.ESERVICES, t.b.FULL, MapsKt.emptyMap()));
        if (vistaRadialLoader.getVisibility() == 0) {
            vistaRadialLoader.u();
        }
    }

    public final void setAdapter(@NotNull DinePlansHistoryAdapter dinePlansHistoryAdapter) {
        Intrinsics.checkNotNullParameter(dinePlansHistoryAdapter, "<set-?>");
        this.adapter = dinePlansHistoryAdapter;
    }

    public void setRecyclerViewAsImportantForAccessibility(boolean isImportant) {
        getBinding().diningPlanHistoryTransactions.setImportantForAccessibility(isImportant ? 1 : 2);
    }

    public final void setScrollableLayoutManager(@NotNull ScrollableLayoutManager scrollableLayoutManager) {
        Intrinsics.checkNotNullParameter(scrollableLayoutManager, "<set-?>");
        this.scrollableLayoutManager = scrollableLayoutManager;
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public DinePlansViewModel m15getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (DinePlansViewModel) v1.f(requireActivity(), factory).a(DinePlansViewModel.class);
    }
}
