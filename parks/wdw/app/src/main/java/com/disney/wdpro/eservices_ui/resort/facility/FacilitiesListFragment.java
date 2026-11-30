package com.disney.wdpro.eservices_ui.resort.facility;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.databinding.FragmentFacilityListBinding;
import com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider;
import com.disney.wdpro.eservices_ui.resort.config.ResortReservationTabs;
import com.disney.wdpro.eservices_ui.resort.detail.TabFragment;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.OnErrorListener;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.OnFacilityItemClickListener;
import com.disney.wdpro.facilityui.adapters.e;
import com.disney.wdpro.facilityui.event.g;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.support.views.GlueTextView;
import com.disney.wdpro.support.views.g0;
import gp.x;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u00052\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u0019\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0004J\u0017\u0010.\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0005H\u0016¢\u0006\u0004\b3\u0010\u0004R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006K"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListFragment;", "Lcom/disney/wdpro/eservices_ui/resort/detail/TabFragment;", "Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel;", "<init>", "()V", "", "loadObservers", "Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel$States;", "state", "handleStates", "(Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel$States;)V", "", "Lgp/x;", "facilities", "Lcom/disney/wdpro/facilityui/event/g;", "schedulesEvent", "showFacilities", "(Ljava/util/List;Lcom/disney/wdpro/facilityui/event/g;)V", "showLoading", "showEmptySectionMessage", "", "isFatalError", "showErrorBanner", "(Z)V", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel;", "injectThis", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "onTabSelected", "Lcom/disney/wdpro/facilityui/adapters/e;", "finderListAdapter", "Lcom/disney/wdpro/facilityui/adapters/e;", "getFinderListAdapter", "()Lcom/disney/wdpro/facilityui/adapters/e;", "setFinderListAdapter", "(Lcom/disney/wdpro/facilityui/adapters/e;)V", "finderItemId", "Ljava/lang/String;", "finderItemName", "Lcom/disney/wdpro/eservices_ui/databinding/FragmentFacilityListBinding;", "binding", "Lcom/disney/wdpro/eservices_ui/databinding/FragmentFacilityListBinding;", "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/OnFacilityItemClickListener;", "facilityItemClickListener", "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/OnFacilityItemClickListener;", "Lcom/disney/wdpro/eservices_ui/resort/config/ResortReservationTabs;", "resortReservationTab", "Lcom/disney/wdpro/eservices_ui/resort/config/ResortReservationTabs;", "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/OnErrorListener;", "onErrorListener", "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/OnErrorListener;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FacilitiesListFragment extends TabFragment<FacilitiesListViewModel> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String FINDER_ITEM_ID_PARAM = "finder_item_id";

    @NotNull
    public static final String FINDER_ITEM_NAME_PARAM = "finder_item_name";
    private static final int MARGIN_LINE_DIVIDER = 16;

    @NotNull
    public static final String RESORT_RESERVATION_TAB_NAME = "resort_reservation_tab_name";

    @Nullable
    private FragmentFacilityListBinding binding;

    @Nullable
    private OnFacilityItemClickListener facilityItemClickListener;

    @Nullable
    private String finderItemId;

    @Nullable
    private String finderItemName;

    @Inject
    public e finderListAdapter;

    @Nullable
    private OnErrorListener onErrorListener;

    @Nullable
    private ResortReservationTabs resortReservationTab;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListFragment$Companion;", "", "<init>", "()V", "FINDER_ITEM_ID_PARAM", "", "FINDER_ITEM_NAME_PARAM", "RESORT_RESERVATION_TAB_NAME", "MARGIN_LINE_DIVIDER", "", "newInstance", "Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListFragment;", "resortReservationTab", "Lcom/disney/wdpro/eservices_ui/resort/config/ResortReservationTabs;", "resortReservationModel", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FacilitiesListFragment newInstance(@Nullable ResortReservationTabs resortReservationTab, @Nullable ResortReservationModel resortReservationModel) {
            x finderItem;
            x finderItem2;
            FacilitiesListFragment facilitiesListFragment = new FacilitiesListFragment();
            Bundle bundle = new Bundle();
            bundle.putString(FacilitiesListFragment.FINDER_ITEM_ID_PARAM, (resortReservationModel == null || (finderItem2 = resortReservationModel.getFinderItem()) == null) ? null : finderItem2.getId());
            bundle.putString(FacilitiesListFragment.FINDER_ITEM_NAME_PARAM, (resortReservationModel == null || (finderItem = resortReservationModel.getFinderItem()) == null) ? null : finderItem.getName());
            bundle.putString(FacilitiesListFragment.RESORT_RESERVATION_TAB_NAME, resortReservationTab != null ? resortReservationTab.name() : null);
            facilitiesListFragment.setArguments(bundle);
            return facilitiesListFragment;
        }

        private Companion() {
        }
    }

    private final void handleStates(FacilitiesListViewModel.States state) {
        if (!(state instanceof FacilitiesListViewModel.States.OnShowFacilities)) {
            if (state instanceof FacilitiesListViewModel.States.OnShowErrorBanner) {
                showErrorBanner(((FacilitiesListViewModel.States.OnShowErrorBanner) state).getIsFatalError());
                return;
            } else {
                if (state instanceof FacilitiesListViewModel.States.OnShowLoading) {
                    showLoading();
                    return;
                }
                return;
            }
        }
        FacilitiesListViewModel.States.OnShowFacilities onShowFacilities = (FacilitiesListViewModel.States.OnShowFacilities) state;
        List<x> facilityList = onShowFacilities.getFacilityList();
        if (facilityList == null || facilityList.isEmpty()) {
            showEmptySectionMessage();
        } else {
            showFacilities(onShowFacilities.getFacilityList(), onShowFacilities.getSchedulesEvent());
        }
    }

    private final void loadObservers() {
        ((FacilitiesListViewModel) getViewModel()).getFacilitiesListStatesLiveData().removeObservers(getViewLifecycleOwner());
        ((FacilitiesListViewModel) getViewModel()).getFacilitiesListStatesLiveData().observe(getViewLifecycleOwner(), new FacilitiesListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.facility.a
            public final Object invoke(Object obj) {
                return FacilitiesListFragment.loadObservers$lambda$0(this.a, (FacilitiesListViewModel.States) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$0(FacilitiesListFragment facilitiesListFragment, FacilitiesListViewModel.States states) {
        facilitiesListFragment.handleStates(states);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1(FacilitiesListFragment facilitiesListFragment, View view, int i) {
        List<x> listG0 = facilitiesListFragment.getFinderListAdapter().g0();
        x xVar = listG0 != null ? listG0.get(i) : null;
        Context activity = facilitiesListFragment.getActivity();
        if (activity != null) {
            OnFacilityItemClickListener onFacilityItemClickListener = facilitiesListFragment.facilityItemClickListener;
            if (onFacilityItemClickListener != null) {
                ResortReservationTabs resortReservationTabs = facilitiesListFragment.resortReservationTab;
                onFacilityItemClickListener.navigateToDetails(xVar, resortReservationTabs != null ? resortReservationTabs.getTitle(activity) : null);
            }
            FacilitiesListViewModel facilitiesListViewModel = (FacilitiesListViewModel) facilitiesListFragment.getViewModel();
            ResortReservationTabs resortReservationTabs2 = facilitiesListFragment.resortReservationTab;
            facilitiesListViewModel.onFacilityListClickedAction(resortReservationTabs2 != null ? resortReservationTabs2.getTitle(activity) : null, xVar != null ? xVar.getName() : null);
        }
    }

    private final void showEmptySectionMessage() {
        GlueTextView glueTextView;
        ImageView imageView;
        ConstraintLayout constraintLayout;
        RecyclerView recyclerView;
        VistaRadialLoader vistaRadialLoader;
        VistaRadialLoader vistaRadialLoader2;
        FragmentFacilityListBinding fragmentFacilityListBinding = this.binding;
        if (fragmentFacilityListBinding != null && (vistaRadialLoader2 = fragmentFacilityListBinding.fragmentLoader) != null) {
            vistaRadialLoader2.stop();
        }
        FragmentFacilityListBinding fragmentFacilityListBinding2 = this.binding;
        if (fragmentFacilityListBinding2 != null && (vistaRadialLoader = fragmentFacilityListBinding2.fragmentLoader) != null) {
            vistaRadialLoader.setVisibility(8);
        }
        FragmentFacilityListBinding fragmentFacilityListBinding3 = this.binding;
        if (fragmentFacilityListBinding3 != null && (recyclerView = fragmentFacilityListBinding3.facilitiesList) != null) {
            recyclerView.setVisibility(8);
        }
        FragmentFacilityListBinding fragmentFacilityListBinding4 = this.binding;
        if (fragmentFacilityListBinding4 != null && (constraintLayout = fragmentFacilityListBinding4.viewNoResults) != null) {
            constraintLayout.setVisibility(0);
        }
        Context activity = getActivity();
        if (activity != null) {
            FragmentFacilityListBinding fragmentFacilityListBinding5 = this.binding;
            if (fragmentFacilityListBinding5 != null && (imageView = fragmentFacilityListBinding5.viewNoResultsImage) != null) {
                imageView.setImageDrawable(androidx.core.content.a.getDrawable(activity, R.drawable.resort_content_empty));
            }
            FragmentFacilityListBinding fragmentFacilityListBinding6 = this.binding;
            if (fragmentFacilityListBinding6 == null || (glueTextView = fragmentFacilityListBinding6.viewNoResultsTitle) == null) {
                return;
            }
            String string = getString(R.string.empty_facility_section_text);
            String str = this.finderItemName;
            ResortReservationTabs resortReservationTabs = this.resortReservationTab;
            glueTextView.setText(GlueTextUtilKt.asEServicesGlueTextFormatted(string, new Object[]{str, resortReservationTabs != null ? resortReservationTabs.getTitle(activity) : null}));
        }
    }

    private final void showErrorBanner(boolean isFatalError) {
        OnErrorListener onErrorListener = this.onErrorListener;
        if (onErrorListener != null) {
            onErrorListener.showErrorScreen(isFatalError, false, true);
        }
    }

    private final void showFacilities(List<? extends x> facilities, g schedulesEvent) {
        RecyclerView recyclerView;
        VistaRadialLoader vistaRadialLoader;
        VistaRadialLoader vistaRadialLoader2;
        e finderListAdapter = getFinderListAdapter();
        finderListAdapter.m0(facilities);
        finderListAdapter.q0(schedulesEvent);
        FragmentFacilityListBinding fragmentFacilityListBinding = this.binding;
        if (fragmentFacilityListBinding != null && (vistaRadialLoader2 = fragmentFacilityListBinding.fragmentLoader) != null) {
            vistaRadialLoader2.stop();
        }
        FragmentFacilityListBinding fragmentFacilityListBinding2 = this.binding;
        if (fragmentFacilityListBinding2 != null && (vistaRadialLoader = fragmentFacilityListBinding2.fragmentLoader) != null) {
            vistaRadialLoader.setVisibility(8);
        }
        FragmentFacilityListBinding fragmentFacilityListBinding3 = this.binding;
        if (fragmentFacilityListBinding3 == null || (recyclerView = fragmentFacilityListBinding3.facilitiesList) == null) {
            return;
        }
        recyclerView.setAdapter(getFinderListAdapter());
    }

    private final void showLoading() {
        VistaRadialLoader vistaRadialLoader;
        VistaRadialLoader vistaRadialLoader2;
        FragmentFacilityListBinding fragmentFacilityListBinding = this.binding;
        if (fragmentFacilityListBinding != null && (vistaRadialLoader2 = fragmentFacilityListBinding.fragmentLoader) != null) {
            vistaRadialLoader2.setVisibility(0);
        }
        FragmentFacilityListBinding fragmentFacilityListBinding2 = this.binding;
        if (fragmentFacilityListBinding2 == null || (vistaRadialLoader = fragmentFacilityListBinding2.fragmentLoader) == null) {
            return;
        }
        vistaRadialLoader.u();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final e getFinderListAdapter() {
        e eVar = this.finderListAdapter;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderListAdapter");
        return null;
    }

    public void injectThis() {
        r activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider");
        ((ResortUIComponentProvider) application).getResortUiComponent().inject(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.facilityItemClickListener = (OnFacilityItemClickListener) context;
            this.onErrorListener = (OnErrorListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context + " must implement OnFacilityItemClickListener");
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        String string;
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        ResortReservationTabs resortReservationTabsValueOf = null;
        this.finderItemId = arguments != null ? arguments.getString(FINDER_ITEM_ID_PARAM) : null;
        Bundle arguments2 = getArguments();
        this.finderItemName = arguments2 != null ? arguments2.getString(FINDER_ITEM_NAME_PARAM) : null;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string = arguments3.getString(RESORT_RESERVATION_TAB_NAME)) != null) {
            resortReservationTabsValueOf = ResortReservationTabs.valueOf(string);
        }
        this.resortReservationTab = resortReservationTabsValueOf;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentFacilityListBinding fragmentFacilityListBindingInflate = FragmentFacilityListBinding.inflate(inflater, container, false);
        com.disney.wdpro.support.radial_spinner.g gVar = new com.disney.wdpro.support.radial_spinner.g((String) null, new i(GlueTextUtilKt.asEServicesGlueText(getString(R.string.retrieving_reservation)), (String) null, (Integer) null, 6, (DefaultConstructorMarker) null), h.SMALL, f.STACKED, d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null);
        String name = FacilitiesListFragment.class.getName();
        t.c cVar = t.c.ESERVICES;
        t.b bVar = t.b.PARTIAL;
        ResortReservationTabs resortReservationTabs = this.resortReservationTab;
        String strName = resortReservationTabs != null ? resortReservationTabs.name() : null;
        if (strName == null) {
            strName = "";
        }
        fragmentFacilityListBindingInflate.fragmentLoader.i(gVar, new com.disney.wdpro.support.radial_spinner.a("ResortFacilitiesList", name, cVar, bVar, MapsKt.mapOf(TuplesKt.to(RESORT_RESERVATION_TAB_NAME, strName))));
        this.binding = fragmentFacilityListBindingInflate;
        FrameLayout root = fragmentFacilityListBindingInflate.getRoot();
        FragmentFacilityListBinding fragmentFacilityListBinding = this.binding;
        if (fragmentFacilityListBinding != null && (recyclerView2 = fragmentFacilityListBinding.facilitiesList) != null) {
            recyclerView2.addItemDecoration(new com.disney.wdpro.support.widget.i(getActivity(), 16, 16));
        }
        g0 g0Var = new g0(inflater.getContext(), new g0.b() { // from class: com.disney.wdpro.eservices_ui.resort.facility.b
            public final void a(View view, int i) {
                FacilitiesListFragment.onCreateView$lambda$1(this.a, view, i);
            }
        });
        FragmentFacilityListBinding fragmentFacilityListBinding2 = this.binding;
        if (fragmentFacilityListBinding2 != null && (recyclerView = fragmentFacilityListBinding2.facilitiesList) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(inflater.getContext(), 1, false));
            recyclerView.setHasFixedSize(true);
            recyclerView.addOnItemTouchListener(g0Var);
        }
        return root;
    }

    public void onDestroyView() {
        VistaRadialLoader vistaRadialLoader;
        FragmentFacilityListBinding fragmentFacilityListBinding = this.binding;
        if (fragmentFacilityListBinding != null && (vistaRadialLoader = fragmentFacilityListBinding.fragmentLoader) != null) {
            vistaRadialLoader.stop();
        }
        this.binding = null;
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
    }

    @Override // com.disney.wdpro.eservices_ui.resort.detail.TabFragment
    public void onTabSelected() {
        String title;
        FacilitiesListViewModel facilitiesListViewModel = (FacilitiesListViewModel) getViewModel();
        ResortReservationTabs resortReservationTabs = this.resortReservationTab;
        if (resortReservationTabs != null) {
            r rVarRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            title = resortReservationTabs.getTitle(rVarRequireActivity);
        } else {
            title = null;
        }
        facilitiesListViewModel.onTabSelected(title, Integer.valueOf(getFinderListAdapter().getItemCount()));
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        loadObservers();
        FacilitiesListViewModel facilitiesListViewModel = (FacilitiesListViewModel) getViewModel();
        ResortReservationTabs resortReservationTabs = this.resortReservationTab;
        facilitiesListViewModel.setFacilityDataType(resortReservationTabs != null ? resortReservationTabs.getType() : null);
        ((FacilitiesListViewModel) getViewModel()).fetchRelatedFacilities(this.finderItemId);
    }

    public final void setFinderListAdapter(@NotNull e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.finderListAdapter = eVar;
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public FacilitiesListViewModel m332getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (FacilitiesListViewModel) v1.d(this, factory).a(FacilitiesListViewModel.class);
    }
}
