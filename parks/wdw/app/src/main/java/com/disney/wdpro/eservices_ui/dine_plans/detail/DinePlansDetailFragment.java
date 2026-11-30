package com.disney.wdpro.eservices_ui.dine_plans.detail;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.d0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners.DismissFragmentListener;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansDetails;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.Entitlement;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.GeneralInfo;
import com.disney.wdpro.eservices_ui.dine_plans.databinding.FragmentDinePlansDetailBinding;
import com.disney.wdpro.eservices_ui.dine_plans.detail.views.EntitlementsLayout;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 O2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002POB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0006J\u0019\u0010\u001c\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u0019\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010\u0006J\u0017\u0010)\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J+\u00104\u001a\u0002032\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001012\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\u00072\u0006\u00106\u001a\u0002032\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010\u0006J\u000f\u0010:\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010\u0006J\u000f\u0010;\u001a\u00020\u0007H\u0016¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\u0011H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00072\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0007H\u0016¢\u0006\u0004\bB\u0010\u0006J\u000f\u0010C\u001a\u00020\u0007H\u0016¢\u0006\u0004\bC\u0010\u0006R\u0018\u0010D\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010N\u001a\u00020F8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansDetailFragment;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel;", "Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/DismissFragmentListener;", "Landroidx/lifecycle/d0;", "<init>", "()V", "", "loadObservers", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$Events;", "events", "handleEvents", "(Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$Events;)V", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States;", "state", "handleStateChange", "(Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States;)V", "", "lastUpdateTimeStamp", "hideLoadingAndShowLastUpdate", "(Ljava/lang/String;)V", "", "type", "handleError", "(Ljava/lang/Integer;)V", "showErrorScreen", "showErrorBanner", "showEmptyScreen", "setLastUpdatedDate", "showLoadingMessage", "hideLoadingMessage", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;", "dinePlansDetails", "showDetails", "(Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;)V", "showNetworkError", "setDiningPlanHistoryCTAVisible", "onDinePlansHistoryPressed", "focusHeader", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel;", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onResume", "onPause", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDismiss", "onBackPressed", "reservationNumber", "Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/FragmentDinePlansDetailBinding;", "_binding", "Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/FragmentDinePlansDetailBinding;", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansDetailFragment$DiningPlansHistoryCTAListener;", "diningPlansHistoryCTAListener", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansDetailFragment$DiningPlansHistoryCTAListener;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/FragmentDinePlansDetailBinding;", "binding", "Companion", "DiningPlansHistoryCTAListener", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlansDetailFragment extends com.disney.wdpro.commons.viewmodels.b<DinePlansViewModel> implements DismissFragmentListener, d0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private FragmentDinePlansDetailBinding _binding;

    @Nullable
    private DiningPlansHistoryCTAListener diningPlansHistoryCTAListener;

    @Nullable
    private String reservationNumber;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansDetailFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansDetailFragment;", "reservationNumber", "", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final DinePlansDetailFragment newInstance(@Nullable String reservationNumber) {
            DinePlansDetailFragment dinePlansDetailFragment = new DinePlansDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putString("RESERVATION_PARAM", reservationNumber);
            dinePlansDetailFragment.setArguments(bundle);
            return dinePlansDetailFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansDetailFragment$DiningPlansHistoryCTAListener;", "", "onDinePlansHistoryCTAPressed", "", "reservationNumber", "", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DiningPlansHistoryCTAListener {
        void onDinePlansHistoryCTAPressed(@Nullable String reservationNumber);
    }

    public static final /* synthetic */ DinePlansViewModel access$getViewModel(DinePlansDetailFragment dinePlansDetailFragment) {
        return (DinePlansViewModel) dinePlansDetailFragment.getViewModel();
    }

    private final void focusHeader() {
        TextSwitcher headerViewTitle = getBinding().snowballHeader.getHeaderViewTitle();
        headerViewTitle.sendAccessibilityEvent(8);
        headerViewTitle.requestFocus();
    }

    private final FragmentDinePlansDetailBinding getBinding() {
        FragmentDinePlansDetailBinding fragmentDinePlansDetailBinding = this._binding;
        Intrinsics.checkNotNull(fragmentDinePlansDetailBinding);
        return fragmentDinePlansDetailBinding;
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
    private final void handleEvents(DinePlansViewModel.Events events) throws NoWhenBranchMatchedException {
        if (!(events instanceof DinePlansViewModel.Events.GoToDinePlanHistory)) {
            throw new NoWhenBranchMatchedException();
        }
        onDinePlansHistoryPressed();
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
            showDetails(loadedState.getDinePlansDetails());
            if (Intrinsics.areEqual(loadedState.getShouldDisplayHistoryCTA(), Boolean.TRUE)) {
                setDiningPlanHistoryCTAVisible();
            }
        }
    }

    private final void hideLoadingAndShowLastUpdate(String lastUpdateTimeStamp) {
        hideLoadingMessage();
        setLastUpdatedDate(lastUpdateTimeStamp);
    }

    private final void hideLoadingMessage() {
        getBinding().dinePlansLoader.stop();
        getBinding().dinePlansLoader.setVisibility(8);
        getBinding().lastUpdatedContainer.setVisibility(0);
    }

    private final void loadObservers() {
        ((DinePlansViewModel) getViewModel()).getDineStatesLiveData().removeObservers(getViewLifecycleOwner());
        ((DinePlansViewModel) getViewModel()).getDineEventsLiveData().removeObservers(getViewLifecycleOwner());
        ((DinePlansViewModel) getViewModel()).getDineStatesLiveData().observe(getViewLifecycleOwner(), new DinePlansDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.dine_plans.detail.a
            public final Object invoke(Object obj) {
                return DinePlansDetailFragment.loadObservers$lambda$0(this.a, (DinePlansViewModel.States) obj);
            }
        }));
        ((DinePlansViewModel) getViewModel()).getDineEventsLiveData().observe(getViewLifecycleOwner(), new DinePlansDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.dine_plans.detail.b
            public final Object invoke(Object obj) {
                return DinePlansDetailFragment.loadObservers$lambda$1(this.a, (DinePlansViewModel.Events) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit loadObservers$lambda$0(DinePlansDetailFragment dinePlansDetailFragment, DinePlansViewModel.States states) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(states);
        dinePlansDetailFragment.handleStateChange(states);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit loadObservers$lambda$1(DinePlansDetailFragment dinePlansDetailFragment, DinePlansViewModel.Events events) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(events);
        dinePlansDetailFragment.handleEvents(events);
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final DinePlansDetailFragment newInstance(@Nullable String str) {
        return INSTANCE.newInstance(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1(DinePlansDetailFragment dinePlansDetailFragment, View view) {
        ((DinePlansViewModel) dinePlansDetailFragment.getViewModel()).onDiningPlansHistoryCTAPressed();
    }

    private final void onDinePlansHistoryPressed() {
        DiningPlansHistoryCTAListener diningPlansHistoryCTAListener = this.diningPlansHistoryCTAListener;
        if (diningPlansHistoryCTAListener == null || diningPlansHistoryCTAListener == null) {
            return;
        }
        diningPlansHistoryCTAListener.onDinePlansHistoryCTAPressed(this.reservationNumber);
    }

    private final void setDiningPlanHistoryCTAVisible() {
        getBinding().dinePlansHistoryCta.setVisibility(0);
    }

    private final void setLastUpdatedDate(String lastUpdateTimeStamp) {
        getBinding().dinePlansLastUpdated.setText(lastUpdateTimeStamp);
    }

    private final void showDetails(DinePlansDetails dinePlansDetails) {
        List<Entitlement> listEmptyList;
        GeneralInfo generalInfo;
        getBinding().dinePlansActiveData.setVisibility(0);
        Banner.dismissCurrentBanner();
        EntitlementsLayout entitlementsLayout = getBinding().dinePlansEntitlements;
        if (dinePlansDetails == null || (listEmptyList = dinePlansDetails.getEntitlementsWithNoZeroIssuedValue()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        entitlementsLayout.setEntitlements(listEmptyList);
        getBinding().dinePlansDescription.setText((dinePlansDetails == null || (generalInfo = dinePlansDetails.getGeneralInfo()) == null) ? null : generalInfo.getDisclaimerText());
    }

    private final void showEmptyScreen() {
        getBinding().emptyDinePlans.setVisibility(0);
        Banner.dismissCurrentBanner();
    }

    private final void showErrorBanner() {
        Banner.b bVar = new Banner.b(GlueTextUtilKt.asEServicesGlueText(getString(R.string.resort_error_banner_message)), DinePlansDetailFragment.class.getSimpleName(), getActivity());
        bVar.B().g().c(new p.d() { // from class: com.disney.wdpro.eservices_ui.dine_plans.detail.DinePlansDetailFragment.showErrorBanner.1
            public void onErrorBannerDismiss(String tag) {
                View viewFindViewById = DinePlansDetailFragment.this.requireActivity().findViewById(R.id.img_pulldown_button);
                if (viewFindViewById != null) {
                    viewFindViewById.sendAccessibilityEvent(4);
                    viewFindViewById.sendAccessibilityEvent(8);
                }
            }

            public void onErrorBannerRetry(String tag) {
                DinePlansDetailFragment.access$getViewModel(DinePlansDetailFragment.this).loadData(DinePlansDetailFragment.this.reservationNumber);
            }
        }).C(GlueTextUtilKt.asEServicesGlueText(getString(R.string.resort_error_banner_title))).w(Banner.a.ERROR);
        Banner.showBanner(bVar, getParentFragmentManager(), DinePlansDetailFragment.class.getSimpleName());
    }

    private final void showErrorScreen() {
        getBinding().errorDinePlans.setVisibility(0);
        showErrorBanner();
    }

    private final void showLoadingMessage() {
        getBinding().errorDinePlans.setVisibility(8);
        getBinding().emptyDinePlans.setVisibility(8);
        getBinding().dinePlansLoader.setVisibility(0);
        getBinding().dinePlansLoader.u();
        getBinding().lastUpdatedContainer.setVisibility(8);
        getBinding().dinePlansActiveData.setVisibility(8);
        getBinding().dinePlansHistoryCta.setVisibility(8);
    }

    private final void showNetworkError() {
        getBinding().errorDinePlans.setVisibility(0);
        new Banner.b(GlueTextUtilKt.asEServicesGlueText(getString(R.string.common_no_internet_connection)), DinePlansDetailFragment.class.getSimpleName(), getActivity()).A().y();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        this.reservationNumber = arguments != null ? arguments.getString("RESERVATION_PARAM") : null;
        SnowballHeader snowballHeader = getBinding().snowballHeader;
        snowballHeader.setHeaderTitle(GlueTextUtilKt.asEServicesGlueText(getString(R.string.dine_plans_fragment_title)));
        snowballHeader.setTitleContentDescription(GlueTextUtilKt.asEServicesGlueText(getString(R.string.dine_plans_fragment_title)));
        loadObservers();
        getBinding().diningPlanHistoryCta.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.dine_plans.detail.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DinePlansDetailFragment.onActivityCreated$lambda$1(this.a, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.diningPlansHistoryCTAListener = (DiningPlansHistoryCTAListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException("Activity must implement dining plans history CTA listener interface");
        }
    }

    public void onBackPressed() {
        ((DinePlansViewModel) getViewModel()).onBackPressed();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentDinePlansDetailBinding.inflate(inflater, container, false);
        NestedScrollView root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onDestroyView() {
        VistaRadialLoader vistaRadialLoader;
        FragmentDinePlansDetailBinding fragmentDinePlansDetailBinding = this._binding;
        if (fragmentDinePlansDetailBinding != null && (vistaRadialLoader = fragmentDinePlansDetailBinding.dinePlansLoader) != null) {
            vistaRadialLoader.stop();
        }
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        this._binding = null;
    }

    public void onDismiss() {
        ((DinePlansViewModel) getViewModel()).onDismiss();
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
        VistaRadialLoader vistaRadialLoader = getBinding().dinePlansLoader;
        vistaRadialLoader.i(new g((String) null, new i(GlueTextUtilKt.asEServicesGlueText(getString(R.string.resort_loading_message)), (String) null, (Integer) null, 6, (DefaultConstructorMarker) null), h.LARGE, f.STACKED, d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("ResortDinePlansDetailScreen", DinePlansDetailFragment.class.getName(), t.c.ESERVICES, t.b.FULL, MapsKt.emptyMap()));
        if (vistaRadialLoader.getVisibility() == 0) {
            vistaRadialLoader.u();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public DinePlansViewModel m13getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (DinePlansViewModel) v1.f(requireActivity(), factory).a(DinePlansViewModel.class);
    }
}
