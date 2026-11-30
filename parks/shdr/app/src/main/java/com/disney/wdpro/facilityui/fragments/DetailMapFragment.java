package com.disney.wdpro.facilityui.fragments;

import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailModel;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.maps.DisneyMapFragment;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.disney.wdpro.facilityui.maps.pins.OnFinderClusterItemSelectedListener;
import com.disney.wdpro.facilityui.maps.pins.baidu.BaiduFinderClusterItem;
import com.disney.wdpro.facilityui.maps.provider.BaseMapProvider;
import com.disney.wdpro.facilityui.maps.provider.MapProvider;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.disney.wdpro.facilityui.util.FinderDistanceUtil;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.MapTypeEnum;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBottomDialog;
import com.disney.wdpro.support.util.LocationManager;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.Multimaps;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class DetailMapFragment extends DisneyMapFragment implements OnFinderClusterItemSelectedListener {
    private static final String FINDER_DETAIL_PARAM = "finder_detail_param";
    private static final String FINDER_ITEM_PARAM = "facilities";
    private static final String FINDER_LIST_PARAM = "finder_list_param";
    private static final String SELECTED_FACILITY_ID = "selected_facility_id";
    private static final String SHOW_HEADER_PARAM = "show_header_param";
    private static final String SHOW_SELECTED_MARKER_PARAM = "show_selected_marker";
    private DetailMapCallbackListener callbackListener;

    @Inject
    FacilityUIManager facilityUIManager;
    private ImmutableListMultimap<LatitudeLongitude, FinderItem> groupedFacilities;
    private boolean isShowSelectedMarker;
    private boolean showHeader;

    public interface DetailMapCallbackListener {
        void markerOnClickListener(FinderClusterItem finderClusterItem);

        void onMapClicked(LatitudeLongitude latitudeLongitude);
    }

    /* JADX INFO: renamed from: $r8$lambda$TnUUH19_j1ZTp--xKyay1pfOCLA, reason: not valid java name */
    public static /* synthetic */ LatLng m2000$r8$lambda$TnUUH19_j1ZTpxKyay1pfOCLA(FinderItem finderItem) {
        return new LatLng(finderItem.getLatitude(), finderItem.getLongitude());
    }

    /* JADX INFO: renamed from: $r8$lambda$Y-ypdZa-0nlr-VI_eD8RMkDpl0Q, reason: not valid java name */
    public static /* synthetic */ void m2001$r8$lambda$YypdZa0nlrVI_eD8RMkDpl0Q(DetailMapFragment detailMapFragment, LatitudeLongitude latitudeLongitude) {
        DetailMapCallbackListener detailMapCallbackListener = detailMapFragment.callbackListener;
        if (detailMapCallbackListener != null) {
            detailMapCallbackListener.onMapClicked(latitudeLongitude);
        }
    }

    public static /* synthetic */ void $r8$lambda$g_w0Kn39vVgkriCILR2B1xtE2hg(DetailMapFragment detailMapFragment, LatitudeLongitude latitudeLongitude) {
        DetailMapCallbackListener detailMapCallbackListener = detailMapFragment.callbackListener;
        if (detailMapCallbackListener != null) {
            detailMapCallbackListener.onMapClicked(latitudeLongitude);
        }
    }

    public static /* synthetic */ boolean $r8$lambda$l8STkU9RQ1z5nTQ2pcoRT0OhlNQ(FinderItem finderItem) {
        return (finderItem == null || finderItem.getLatitude() == TangramUtils.DEFAULT_ZERO_MARGIN || finderItem.getLongitude() == TangramUtils.DEFAULT_ZERO_MARGIN) ? false : true;
    }

    public static /* synthetic */ boolean $r8$lambda$oZ3h96RAUs_b54HWG83UU1JGU0o(FinderItem finderItem) {
        return (finderItem == null || finderItem.getId() == null) ? false : true;
    }

    private ImmutableListMultimap<LatitudeLongitude, FinderItem> buildLatLngMaps(List<FinderItem> list) {
        if (CollectionsUtils.isNullOrEmpty(list)) {
            return null;
        }
        return Multimaps.index(list, new Function<FinderItem, LatitudeLongitude>() { // from class: com.disney.wdpro.facilityui.fragments.DetailMapFragment.2
            @Override // com.google.common.base.Function
            public LatitudeLongitude apply(FinderItem finderItem) {
                return new LatitudeLongitude(finderItem.getLatitude(), finderItem.getLongitude());
            }
        });
    }

    private FinderItem buildSelectMarkerItem(FinderDetailModel finderDetailModel, List<FinderItem> list) {
        if (!CollectionsUtils.isNullOrEmpty(list)) {
            return findMatchedFacility(list);
        }
        if (finderDetailModel != null) {
            return finderDetailModel.getFinderItem();
        }
        return null;
    }

    private FinderItem findMatchedFacility(final String str, List<FinderItem> list) {
        if (str == null || list == null) {
            return null;
        }
        return list.stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.fragments.DetailMapFragment$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DetailMapFragment.$r8$lambda$oZ3h96RAUs_b54HWG83UU1JGU0o((FinderItem) obj);
            }
        }).filter(new Predicate() { // from class: com.disney.wdpro.facilityui.fragments.DetailMapFragment$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FinderItem) obj).getId().equalsIgnoreCase(str);
            }
        }).findFirst().orElse(null);
    }

    private FinderItem findMatchedFacility(List<FinderItem> list) {
        return FinderUtils.INSTANCE.findRecentFacility(requireContext(), list);
    }

    private void initPins(FinderDetailModel finderDetailModel, View view) {
        if (finderDetailModel == null) {
            return;
        }
        List<FinderItem> listBuildFacilityPins = FinderUtils.INSTANCE.buildFacilityPins(finderDetailModel);
        ImmutableListMultimap<LatitudeLongitude, FinderItem> immutableListMultimapBuildLatLngMaps = buildLatLngMaps(listBuildFacilityPins);
        this.groupedFacilities = immutableListMultimapBuildLatLngMaps;
        if (view != null) {
            setFacilities(immutableListMultimapBuildLatLngMaps, buildSelectMarkerItem(finderDetailModel, listBuildFacilityPins));
            this.mapProvider.setOnFacilitySelectedListener(this);
            ImmutableListMultimap<LatitudeLongitude, FinderItem> immutableListMultimap = this.groupedFacilities;
            if (immutableListMultimap != null && immutableListMultimap.size() > 1) {
                this.mapProvider.setOnMapClickListener(new MapProvider.OnMapClickListener() { // from class: com.disney.wdpro.facilityui.fragments.DetailMapFragment$$ExternalSyntheticLambda3
                    @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider.OnMapClickListener
                    public final void onMapClicked(LatitudeLongitude latitudeLongitude) {
                        DetailMapFragment.m2001$r8$lambda$YypdZa0nlrVI_eD8RMkDpl0Q(this.f$0, latitudeLongitude);
                    }
                });
            }
            if (this.showHeader) {
                TextView textView = (TextView) view.findViewById(R.id.finder_detail_name);
                textView.setVisibility(0);
                textView.setText(finderDetailModel.getFinderItem().getName());
            }
        }
        refreshBounds();
    }

    private void initPins(List<FinderItem> list, String str) {
        this.groupedFacilities = buildLatLngMaps(list);
        setFacilities(this.groupedFacilities, TextUtils.isEmpty(str) ? buildSelectMarkerItem(null, list) : findMatchedFacility(str, list));
        this.mapProvider.reloadWaitTimes();
        this.mapProvider.setOnFacilitySelectedListener(this);
        ImmutableListMultimap<LatitudeLongitude, FinderItem> immutableListMultimap = this.groupedFacilities;
        if (immutableListMultimap != null && immutableListMultimap.size() > 1) {
            this.mapProvider.setOnMapClickListener(new MapProvider.OnMapClickListener() { // from class: com.disney.wdpro.facilityui.fragments.DetailMapFragment$$ExternalSyntheticLambda2
                @Override // com.disney.wdpro.facilityui.maps.provider.MapProvider.OnMapClickListener
                public final void onMapClicked(LatitudeLongitude latitudeLongitude) {
                    DetailMapFragment.$r8$lambda$g_w0Kn39vVgkriCILR2B1xtE2hg(this.f$0, latitudeLongitude);
                }
            });
        }
        refreshBounds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initView(View view) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            throw new IllegalStateException("Arguments cannot be null");
        }
        if (arguments.containsKey(FINDER_DETAIL_PARAM)) {
            FinderDetailModel finderDetailModel = (FinderDetailModel) arguments.getSerializable(FINDER_DETAIL_PARAM);
            initPins(finderDetailModel, view);
            this.paradeRouteViewModel.onMapFacilityIdChange(finderDetailModel.getFinderItem().getId());
        } else if (!arguments.containsKey(FINDER_ITEM_PARAM)) {
            if (!arguments.containsKey("finder_list_param")) {
                throw new IllegalStateException("Detail map with no facility");
            }
            initPins((List<FinderItem>) arguments.getSerializable("finder_list_param"), getArguments().getString(SELECTED_FACILITY_ID, ""));
        } else {
            FinderItem finderItem = (FinderItem) arguments.getSerializable(FINDER_ITEM_PARAM);
            if (finderItem != null) {
                this.paradeRouteViewModel.onMapFacilityIdChange(finderItem.getId());
                this.facilityUIManager.fetchFacilityInformation(finderItem);
            }
        }
    }

    public static DetailMapFragment newInstance(FinderDetailModel finderDetailModel) {
        return newInstance(finderDetailModel, true);
    }

    public static DetailMapFragment newInstance(FinderDetailModel finderDetailModel, boolean z) {
        DetailMapFragment detailMapFragment = new DetailMapFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(SHOW_HEADER_PARAM, z);
        bundle.putBoolean(SHOW_SELECTED_MARKER_PARAM, true);
        bundle.putSerializable(FINDER_DETAIL_PARAM, finderDetailModel);
        detailMapFragment.setArguments(bundle);
        return detailMapFragment;
    }

    public static DetailMapFragment newInstance(FinderItem finderItem) {
        return newInstance(finderItem, true);
    }

    public static DetailMapFragment newInstance(FinderItem finderItem, boolean z) {
        DetailMapFragment detailMapFragment = new DetailMapFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(SHOW_HEADER_PARAM, z);
        bundle.putBoolean(SHOW_SELECTED_MARKER_PARAM, true);
        bundle.putSerializable(FINDER_ITEM_PARAM, finderItem);
        detailMapFragment.setArguments(bundle);
        return detailMapFragment;
    }

    public static DetailMapFragment newInstance(List<FinderItem> list, String str, boolean z, boolean z2) {
        DetailMapFragment detailMapFragment = new DetailMapFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(SHOW_HEADER_PARAM, z);
        bundle.putBoolean(SHOW_SELECTED_MARKER_PARAM, z2);
        bundle.putString(SELECTED_FACILITY_ID, str);
        bundle.putSerializable("finder_list_param", (Serializable) list);
        detailMapFragment.setArguments(bundle);
        return detailMapFragment;
    }

    private void setFacilities(ImmutableListMultimap<LatitudeLongitude, FinderItem> immutableListMultimap, FinderItem finderItem) {
        if (!this.isShowSelectedMarker || finderItem == null) {
            this.mapProvider.setFacilities(immutableListMultimap);
        } else {
            this.mapProvider.setFacilities(immutableListMultimap, finderItem);
        }
    }

    public void findMeLocation() {
        if (!FinderDistanceUtil.isLocationPermissionGranted(requireContext())) {
            new MulanBottomDialog.Builder(requireActivity()).setMulanTitle(requireContext().getString(R.string.location_permission_title)).setCloseButtonVisibility(0).setMulanSpanMessage(new SpannableString(Html.fromHtml(requireContext().getString(R.string.location_permission_des), 0))).setPositiveButton(requireContext().getString(R.string.location_permission_positive)).setMulanDynamicHeight(true).setMulanDialogDimAmount(0.6f).setMulanButtonClickListener(new MulanBottomDialog.ClickButtonListener() { // from class: com.disney.wdpro.facilityui.fragments.DetailMapFragment.1
                @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
                public void onCancelTextClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
                public void onCloseButtonClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
                public void onPositiveButtonClick() {
                    Utils.goToSettingPage(DetailMapFragment.this.requireActivity());
                }
            }).show();
        } else if (LocationManager.INSTANCE.getInstance().getInPark()) {
            this.mapProvider.centerOnUserLocation();
        } else {
            MulanBanner.from(getString(R.string.finder_map_not_in_park), FacilityConstantsKt.FACILITY_LOCATION_NOTICE, requireActivity()).setBannerType(MulanBanner.BannerType.WARNING).setAutoCancelTime(2000).show();
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((FacilityUIComponentProvider) getContext().getApplicationContext()).getFacilityUiComponent().inject(this);
        if (getArguments() == null) {
            throw new IllegalStateException("detail map called with no args");
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.mapProvider.setPadding(0, 0, 0, (int) getResources().getDimension(R.dimen.maps_logo_bottom_padding));
        this.showHeader = getArguments().getBoolean(SHOW_HEADER_PARAM);
        this.isShowSelectedMarker = getArguments().getBoolean(SHOW_SELECTED_MARKER_PARAM);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Subscribe
    public void onFacilityInformation(FacilityUIManager.FacilityInformationEvent facilityInformationEvent) {
        if (facilityInformationEvent.isSuccess()) {
            initPins(facilityInformationEvent.getPayload(), getView());
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.pins.OnFinderClusterItemSelectedListener
    public void onFinderClusterItemSelected(BaiduFinderClusterItem baiduFinderClusterItem) {
        DetailMapCallbackListener detailMapCallbackListener = this.callbackListener;
        if (detailMapCallbackListener == null || baiduFinderClusterItem == null) {
            return;
        }
        detailMapCallbackListener.markerOnClickListener(baiduFinderClusterItem);
        this.paradeRouteViewModel.onMapFacilityIdChange(baiduFinderClusterItem.getFacility().getId());
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.paradeRouteViewModel.onMapTypeEnumChange(MapTypeEnum.DETAIL);
        this.paradeRouteViewModel.onDisplayParadeRoutes();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mapProvider.setMapLoadedListener(new BaseMapProvider.MapLoadedListener() { // from class: com.disney.wdpro.facilityui.fragments.DetailMapFragment$$ExternalSyntheticLambda4
            @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider.MapLoadedListener
            public final void onMapLoaded() {
                this.f$0.initView(view);
            }
        });
    }

    @Subscribe
    public void onWaitTime(WaitTimesEvent waitTimesEvent) {
        this.mapProvider.reloadWaitTimes();
    }

    public void refreshBounds() {
        ImmutableListMultimap<LatitudeLongitude, FinderItem> immutableListMultimap = this.groupedFacilities;
        ImmutableCollection<FinderItem> immutableCollectionValues = immutableListMultimap != null ? immutableListMultimap.values() : null;
        if (CollectionsUtils.isNullOrEmpty(immutableCollectionValues)) {
            return;
        }
        if (immutableCollectionValues.size() == 1) {
            FinderItem next = immutableCollectionValues.iterator().next();
            if (next.getLatitude() == TangramUtils.DEFAULT_ZERO_MARGIN || next.getLongitude() == TangramUtils.DEFAULT_ZERO_MARGIN) {
                return;
            }
            this.mapProvider.moveCamera(new LatitudeLongitude(next.getLatitude(), next.getLongitude()), this.mapConfiguration.getDefZoom());
            return;
        }
        List list = (List) immutableCollectionValues.stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.fragments.DetailMapFragment$$ExternalSyntheticLambda5
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DetailMapFragment.$r8$lambda$l8STkU9RQ1z5nTQ2pcoRT0OhlNQ((FinderItem) obj);
            }
        }).map(new java.util.function.Function() { // from class: com.disney.wdpro.facilityui.fragments.DetailMapFragment$$ExternalSyntheticLambda6
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DetailMapFragment.m2000$r8$lambda$TnUUH19_j1ZTpxKyay1pfOCLA((FinderItem) obj);
            }
        }).collect(Collectors.toList());
        if (list.isEmpty()) {
            return;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            builder.include((LatLng) it.next());
        }
        LatLngBounds latLngBoundsBuild = builder.build();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.padding_xlarge);
        this.mapProvider.getBaiduMap().animateMapStatus(MapStatusUpdateFactory.newLatLngBounds(latLngBoundsBuild, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize));
    }

    public void setDetailMapCallbackListener(DetailMapCallbackListener detailMapCallbackListener) {
        this.callbackListener = detailMapCallbackListener;
    }
}
