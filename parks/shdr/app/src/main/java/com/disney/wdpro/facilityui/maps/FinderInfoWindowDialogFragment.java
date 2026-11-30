package com.disney.wdpro.facilityui.maps;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderListAdapter;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.FinderItemSorter;
import com.disney.wdpro.facilityui.model.Property;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.views.RecyclerItemClickListener;
import com.disney.wdpro.support.widget.LineDividerItemDecoration;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import dagger.Lazy;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FinderInfoWindowDialogFragment extends DialogFragment {
    public static final String ANCESTORS = "ancestors";
    public static final String CLUSTER_ITEM = "clusterItem";
    public static final String FACILITY_FACETS = "facilityFacets";
    private static final int MARGIN_LINE_DIVIDER = 16;
    public static final String SCHEDULES_VIEW_MODEL = "SchedulesViewModel";
    public static final String WAIT_TIME_VIEW_MODEL = "waitTimeViewModel";

    @Inject
    protected ACPUtils acpUtils;

    @Inject
    protected AnalyticsHelper analyticsHelper;

    @Inject
    protected AuthenticationManager authenticationManager;
    protected StickyEventBus bus;

    @Inject
    protected FacetCategoryConfig facetCategoryConfig;
    private List<FinderItem> facilities;

    @Inject
    protected FacilityConfig facilityConfig;

    @Inject
    protected FacilityDAO facilityDao;

    @Inject
    protected FacilityLocationRule facilityLocationRule;

    @Inject
    protected FacilityStatusRule facilityStatusRule;

    @Inject
    protected FacilityUIManager facilityUIManager;
    private FinderListAdapter finderListAdapter;
    private FinderInfoWindowDialogListener finderListener;
    private Bundle fragmentArguments;
    private RecyclerView infoWindowList;

    @Inject
    protected List<Property> properties;

    @Inject
    protected Lazy sorterLazy;

    @Inject
    protected Time time;

    public interface FinderInfoWindowDialogListener {
        void onNavigateToDetails(FinderItem finderItem);

        void onPinStackDetailTrackAction(String str, FinderItem finderItem);

        void onShowControls();
    }

    public static FinderInfoWindowDialogFragment newInstance(FinderClusterItem finderClusterItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, ArrayListMultimap<String, FacilityFacet> arrayListMultimap, ImmutableMap<String, FinderItem> immutableMap) {
        FinderInfoWindowDialogFragment finderInfoWindowDialogFragment = new FinderInfoWindowDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(CLUSTER_ITEM, finderClusterItem);
        bundle.putSerializable(WAIT_TIME_VIEW_MODEL, waitTimesEvent);
        bundle.putSerializable(SCHEDULES_VIEW_MODEL, schedulesEvent);
        bundle.putSerializable(FACILITY_FACETS, arrayListMultimap);
        bundle.putSerializable(ANCESTORS, immutableMap);
        finderInfoWindowDialogFragment.fragmentArguments = bundle;
        return finderInfoWindowDialogFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.finderListener = (FinderInfoWindowDialogListener) activity;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ((FacilityUIComponentProvider) getActivity().getApplication()).getFacilityUiComponent().inject(this);
        this.bus = ((CommonsComponentProvider) getActivity().getApplication()).getCommonsComponent().getStickyEventBus();
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        final View viewInflate = layoutInflater.inflate(R.layout.fragment_finder_info_window_dialog, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.info_window_list);
        this.infoWindowList = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(viewInflate.getContext(), 1, false));
        this.infoWindowList.addItemDecoration(new LineDividerItemDecoration(getContext(), 16, 16));
        this.infoWindowList.addOnItemTouchListener(new RecyclerItemClickListener((Context) getActivity(), new RecyclerItemClickListener.OnItemClickListener() { // from class: com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment.1
            @Override // com.disney.wdpro.support.views.RecyclerItemClickListener.OnItemClickListener
            public void onItemClick(View view, int i) {
                FinderItem finderItem = FinderInfoWindowDialogFragment.this.finderListAdapter.getFacilities().get(i);
                FinderInfoWindowDialogFragment.this.analyticsHelper.trackAction(FinderAnalyticsConstants.FINDER_MAP_OPEN_PIN_STACK_TRACK_ACTION, AnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT_ENTRY, Maps.immutableEntry(AnalyticsConstants.PAGE_DETAIL_NAME, finderItem.getName()), Maps.immutableEntry("entity.type", finderItem.getFacilityType().name()), Maps.immutableEntry(AnalyticsConstants.ONE_SOURCE_ID, finderItem.getId().split(Constants.SEMICOLON_STRING)[0]), Maps.immutableEntry("view.type", "Map"));
                if (FinderInfoWindowDialogFragment.this.finderListener != null) {
                    FinderInfoWindowDialogFragment.this.finderListener.onPinStackDetailTrackAction(FinderAnalyticsConstants.FINDER_MAP_OPEN_PIN_STACK_TRACK_ACTION, finderItem);
                    if (finderItem.getType() == Facility.FacilityDataType.POINT_OF_INTEREST && finderItem.getFacilityType().getType() == FacilityType.FacilityTypes.ENTERTAINMENT) {
                        FinderInfoWindowDialogFragment.this.facilityUIManager.getFinderItemByFacilityId(finderItem.getAncestorFacilityId());
                    } else {
                        FinderInfoWindowDialogFragment.this.finderListener.onNavigateToDetails(finderItem);
                    }
                }
            }
        }));
        Bundle bundle2 = this.fragmentArguments;
        if (bundle2 != null) {
            FinderClusterItem finderClusterItem = (FinderClusterItem) bundle2.getSerializable(CLUSTER_ITEM);
            WaitTimesEvent waitTimesEvent = (WaitTimesEvent) this.fragmentArguments.getSerializable(WAIT_TIME_VIEW_MODEL);
            SchedulesEvent schedulesEvent = (SchedulesEvent) this.fragmentArguments.getSerializable(SCHEDULES_VIEW_MODEL);
            ArrayListMultimap<String, FacilityFacet> arrayListMultimap = (ArrayListMultimap) this.fragmentArguments.getSerializable(FACILITY_FACETS);
            ImmutableMap<String, FinderItem> immutableMap = (ImmutableMap) this.fragmentArguments.getSerializable(ANCESTORS);
            this.finderListAdapter = new FinderListAdapter(getContext(), this.facilityLocationRule, this.facilityStatusRule, this.facilityDao, this.facilityUIManager, this.authenticationManager, this.acpUtils);
            List<FinderItem> listSort = ((FinderItemSorter) this.sorterLazy.get()).sort(finderClusterItem.getFacilities());
            this.facilities = listSort;
            this.finderListAdapter.setFacilities(listSort, immutableMap);
            this.finderListAdapter.setWaitTimes(waitTimesEvent);
            this.finderListAdapter.setSchedules(schedulesEvent);
            this.finderListAdapter.setFacets(arrayListMultimap);
            this.finderListAdapter.showLocationOnMaker(true);
            this.infoWindowList.setAdapter(this.finderListAdapter);
            viewInflate.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment.2
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    int height = 0;
                    for (int i = 0; i < Math.min(FinderInfoWindowDialogFragment.this.infoWindowList.getChildCount(), 5); i++) {
                        height += FinderInfoWindowDialogFragment.this.infoWindowList.getChildAt(i).getHeight();
                    }
                    if (viewInflate.getHeight() < height) {
                        return true;
                    }
                    ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
                    layoutParams.height = height;
                    viewInflate.setLayoutParams(layoutParams);
                    viewInflate.getViewTreeObserver().removeOnPreDrawListener(this);
                    return true;
                }
            });
        }
        getDialog().getWindow().requestFeature(1);
        getDialog().getWindow().setDimAmount(0.0f);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.finderListener = null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        FinderInfoWindowDialogListener finderInfoWindowDialogListener = this.finderListener;
        if (finderInfoWindowDialogListener != null) {
            finderInfoWindowDialogListener.onShowControls();
        }
    }

    @Subscribe
    public void onFinderItemRetrived(FacilityUIManager.FindFacilityByIdEvent findFacilityByIdEvent) {
        FinderItem payload;
        if (!findFacilityByIdEvent.isSuccess() || (payload = findFacilityByIdEvent.getPayload()) == null) {
            return;
        }
        this.finderListener.onNavigateToDetails(payload);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onPause() {
        super.onPause();
        this.bus.unregister(this);
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.trackFragmentPause(this);
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.bus.register(this);
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.trackFragmentResume(this);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        boolean z = false;
        for (int i = 0; i < this.facilities.size(); i++) {
            if (PropertyUtil.isStandbyPassFacility(this.facilities.get(i).getId(), getContext())) {
                z = true;
            }
        }
        Dialog dialog = getDialog();
        if (dialog != null && z && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -2);
        }
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }
}
