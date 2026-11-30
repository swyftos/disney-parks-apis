package com.disney.wdpro.facilityui.maps;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.TextureMapView;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facilityui.FacilityUIComponent;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.manager.FacilityNavigationManager;
import com.disney.wdpro.facilityui.maps.provider.BaseMapProvider;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.PinStackDialogData;
import com.disney.wdpro.facilityui.viewmodels.AcpAlertData;
import com.disney.wdpro.facilityui.viewmodels.ParadeRouteViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.navigation.NavigationRouteItem;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableMap;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J&\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010C2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\b\u0010D\u001a\u00020;H\u0002J\u0018\u0010E\u001a\u00020;2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0002J\u0010\u0010J\u001a\u00020;2\u0006\u0010K\u001a\u00020IH\u0016J\u0010\u0010L\u001a\u00020;2\u0006\u0010M\u001a\u00020=H\u0016J\b\u0010N\u001a\u00020;H\u0016J\b\u0010O\u001a\u00020;H\u0016J\b\u0010P\u001a\u00020;H\u0016J\b\u0010Q\u001a\u00020;H\u0016J\u000e\u0010R\u001a\u00020;2\u0006\u0010S\u001a\u00020TJ\b\u0010U\u001a\u00020VH\u0015J\b\u0010W\u001a\u00020XH\u0016J,\u0010Y\u001a\u00020;2\u0006\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010X2\u0006\u0010]\u001a\u00020I2\b\u0010^\u001a\u0004\u0018\u00010_H\u0004R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020/X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u00104\u001a\u0004\u0018\u000105X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006`"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/DisneyMapFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "facilityNavigationManager", "Lcom/disney/wdpro/facilityui/manager/FacilityNavigationManager;", "getFacilityNavigationManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityNavigationManager;", "setFacilityNavigationManager", "(Lcom/disney/wdpro/facilityui/manager/FacilityNavigationManager;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "paradeRouteViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/ParadeRouteViewModel;", "getParadeRouteViewModel", "()Lcom/disney/wdpro/facilityui/viewmodels/ParadeRouteViewModel;", "setParadeRouteViewModel", "(Lcom/disney/wdpro/facilityui/viewmodels/ParadeRouteViewModel;)V", "mapConfiguration", "Lcom/disney/wdpro/facilityui/maps/MapConfiguration;", "getMapConfiguration", "()Lcom/disney/wdpro/facilityui/maps/MapConfiguration;", "setMapConfiguration", "(Lcom/disney/wdpro/facilityui/maps/MapConfiguration;)V", "mapProvider", "Lcom/disney/wdpro/facilityui/maps/provider/BaseMapProvider;", "getMapProvider", "()Lcom/disney/wdpro/facilityui/maps/provider/BaseMapProvider;", "setMapProvider", "(Lcom/disney/wdpro/facilityui/maps/provider/BaseMapProvider;)V", "mapView", "Lcom/baidu/mapapi/map/MapView;", "getMapView", "()Lcom/baidu/mapapi/map/MapView;", "setMapView", "(Lcom/baidu/mapapi/map/MapView;)V", "textureMapView", "Lcom/baidu/mapapi/map/TextureMapView;", "getTextureMapView", "()Lcom/baidu/mapapi/map/TextureMapView;", "setTextureMapView", "(Lcom/baidu/mapapi/map/TextureMapView;)V", "mapBottomDetailDialogFragment", "Lcom/disney/wdpro/facilityui/maps/MapBottomDetailDialogFragment;", "getMapBottomDetailDialogFragment", "()Lcom/disney/wdpro/facilityui/maps/MapBottomDetailDialogFragment;", "setMapBottomDetailDialogFragment", "(Lcom/disney/wdpro/facilityui/maps/MapBottomDetailDialogFragment;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initLiveData", "showAlert", "routeItem", "Lcom/disney/wdpro/support/acp/model/navigation/NavigationRouteItem;", "isBlockRoot", "", "onHiddenChanged", "hidden", "onSaveInstanceState", "outState", "onPause", "onResume", "onDestroy", "onLowMemory", "displayBounds", "bounds", "Lcom/disney/wdpro/commons/utils/LatitudeLongitudeBounds;", "layoutId", "", "getAnalyticsPageName", "", "showPinStackDialog", "pinStackDialogData", "Lcom/disney/wdpro/facilityui/model/PinStackDialogData;", "dummyType", "canNavigateToDetails", "navigator", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DisneyMapFragment extends BaseFragment {

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public FacilityNavigationManager facilityNavigationManager;
    private MapBottomDetailDialogFragment mapBottomDetailDialogFragment;
    protected MapConfiguration mapConfiguration;
    protected BaseMapProvider mapProvider;
    protected MapView mapView;
    public ParadeRouteViewModel paradeRouteViewModel;
    protected TextureMapView textureMapView;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    private final void initLiveData() {
        getParadeRouteViewModel().getParadeRoutes().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.maps.DisneyMapFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DisneyMapFragment.initLiveData$lambda$0(this.f$0, (Pair) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initLiveData$lambda$0(DisneyMapFragment disneyMapFragment, Pair pair) {
        disneyMapFragment.getMapProvider().cleanOverlays();
        disneyMapFragment.getMapProvider().setMapTypeEnum(disneyMapFragment.getParadeRouteViewModel().getMapTypeEnum());
        List list = (List) pair.getFirst();
        List<NavigationRouteItem> list2 = (List) pair.getSecond();
        boolean z = false;
        if (!list.isEmpty()) {
            boolean z2 = false;
            for (NavigationRouteItem navigationRouteItem : CollectionsKt.asReversed(list)) {
                if (navigationRouteItem.getIsParadeGoing() && !navigationRouteItem.getBlockToggleOff() && !disneyMapFragment.getParadeRouteViewModel().isFacilityAlertShowed(false, String.valueOf(navigationRouteItem.getFacilityId()))) {
                    disneyMapFragment.showAlert(navigationRouteItem, false);
                    z2 = true;
                }
                LifecycleOwnerKt.getLifecycleScope(disneyMapFragment).launchWhenStarted(new DisneyMapFragment$initLiveData$1$1(disneyMapFragment, navigationRouteItem, null));
            }
            z = z2;
        }
        if (!list2.isEmpty()) {
            for (NavigationRouteItem navigationRouteItem2 : list2) {
                if (!navigationRouteItem2.getBlockToggleOff() && !disneyMapFragment.getParadeRouteViewModel().isFacilityAlertShowed(true, "")) {
                    disneyMapFragment.showAlert(navigationRouteItem2, true);
                    z = true;
                }
            }
        }
        if (z) {
            return;
        }
        disneyMapFragment.getParadeRouteViewModel().onCloseAlert();
    }

    private final void showAlert(NavigationRouteItem routeItem, boolean isBlockRoot) {
        String blockPromptTitleString = routeItem.getBlockPromptTitleString();
        if (blockPromptTitleString == null) {
            blockPromptTitleString = "";
        }
        String blockPromptString = routeItem.getBlockPromptString();
        getParadeRouteViewModel().onAlert(new AcpAlertData(blockPromptTitleString, blockPromptString != null ? blockPromptString : "", isBlockRoot));
    }

    public final void displayBounds(LatitudeLongitudeBounds bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        getMapProvider().displayBounds(bounds);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final FacilityNavigationManager getFacilityNavigationManager() {
        FacilityNavigationManager facilityNavigationManager = this.facilityNavigationManager;
        if (facilityNavigationManager != null) {
            return facilityNavigationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityNavigationManager");
        return null;
    }

    protected final MapBottomDetailDialogFragment getMapBottomDetailDialogFragment() {
        return this.mapBottomDetailDialogFragment;
    }

    protected final MapConfiguration getMapConfiguration() {
        MapConfiguration mapConfiguration = this.mapConfiguration;
        if (mapConfiguration != null) {
            return mapConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapConfiguration");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final BaseMapProvider getMapProvider() {
        BaseMapProvider baseMapProvider = this.mapProvider;
        if (baseMapProvider != null) {
            return baseMapProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapProvider");
        return null;
    }

    protected final MapView getMapView() {
        MapView mapView = this.mapView;
        if (mapView != null) {
            return mapView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapView");
        return null;
    }

    public final ParadeRouteViewModel getParadeRouteViewModel() {
        ParadeRouteViewModel paradeRouteViewModel = this.paradeRouteViewModel;
        if (paradeRouteViewModel != null) {
            return paradeRouteViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paradeRouteViewModel");
        return null;
    }

    protected final TextureMapView getTextureMapView() {
        TextureMapView textureMapView = this.textureMapView;
        if (textureMapView != null) {
            return textureMapView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("textureMapView");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    protected int layoutId() {
        return getMapProvider().mapLayoutResourceId();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        FacilityUIComponent facilityUiComponent = ((FacilityUIComponentProvider) application).getFacilityUiComponent();
        facilityUiComponent.inject(this);
        setParadeRouteViewModel((ParadeRouteViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(ParadeRouteViewModel.class));
        setMapConfiguration(facilityUiComponent.getMapConfiguration());
        setMapProvider(facilityUiComponent.getDisneyMapProvider());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(layoutId(), container, false);
        getMapProvider().onCreate(savedInstanceState, viewInflate);
        setMapView((MapView) viewInflate.findViewById(R.id.map_view));
        setTextureMapView((TextureMapView) viewInflate.findViewById(R.id.textureMapView));
        initLiveData();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getMapProvider().onDestroy();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        getMapProvider().onHiddenChanged(hidden);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        getMapProvider().onLowMemory();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        getMapProvider().onPause();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        getMapProvider().onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        getMapProvider().onSaveInstanceState(outState);
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setFacilityNavigationManager(FacilityNavigationManager facilityNavigationManager) {
        Intrinsics.checkNotNullParameter(facilityNavigationManager, "<set-?>");
        this.facilityNavigationManager = facilityNavigationManager;
    }

    protected final void setMapBottomDetailDialogFragment(MapBottomDetailDialogFragment mapBottomDetailDialogFragment) {
        this.mapBottomDetailDialogFragment = mapBottomDetailDialogFragment;
    }

    protected final void setMapConfiguration(MapConfiguration mapConfiguration) {
        Intrinsics.checkNotNullParameter(mapConfiguration, "<set-?>");
        this.mapConfiguration = mapConfiguration;
    }

    protected final void setMapProvider(BaseMapProvider baseMapProvider) {
        Intrinsics.checkNotNullParameter(baseMapProvider, "<set-?>");
        this.mapProvider = baseMapProvider;
    }

    protected final void setMapView(MapView mapView) {
        Intrinsics.checkNotNullParameter(mapView, "<set-?>");
        this.mapView = mapView;
    }

    public final void setParadeRouteViewModel(ParadeRouteViewModel paradeRouteViewModel) {
        Intrinsics.checkNotNullParameter(paradeRouteViewModel, "<set-?>");
        this.paradeRouteViewModel = paradeRouteViewModel;
    }

    protected final void setTextureMapView(TextureMapView textureMapView) {
        Intrinsics.checkNotNullParameter(textureMapView, "<set-?>");
        this.textureMapView = textureMapView;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    protected final void showPinStackDialog(PinStackDialogData pinStackDialogData, String dummyType, boolean canNavigateToDetails, NavigationExecutor navigator) {
        Intrinsics.checkNotNullParameter(pinStackDialogData, "pinStackDialogData");
        List<FinderItem> facilities = pinStackDialogData.getFacilities();
        WaitTimesEvent waitTimesEvent = pinStackDialogData.getWaitTimesEvent();
        SchedulesEvent schedulesEvent = pinStackDialogData.getSchedulesEvent();
        ImmutableMap<String, FinderItem> ancestors = pinStackDialogData.getAncestors();
        ArrayListMultimap<String, FacilityFacet> facilityFacets = pinStackDialogData.getFacilityFacets();
        ArrayListMultimap<String, FacilityFacet> listFacets = pinStackDialogData.getListFacets();
        ArrayListMultimap<String, FacilityFacet> detailFacets = pinStackDialogData.getDetailFacets();
        ArrayListMultimap<String, RelatedTickets> facilityTickets = pinStackDialogData.getFacilityTickets();
        ArrayListMultimap<String, String> facilityCoupons = pinStackDialogData.getFacilityCoupons();
        if (!isAdded() || !isVisible() || facilities == null || facilities.size() <= 0) {
            return;
        }
        FinderItem finderItem = facilities.get(0);
        if (this.mapBottomDetailDialogFragment == null) {
            this.mapBottomDetailDialogFragment = new MapBottomDetailDialogFragment();
        }
        MapBottomDetailDialogFragment mapBottomDetailDialogFragment = this.mapBottomDetailDialogFragment;
        Intrinsics.checkNotNull(mapBottomDetailDialogFragment);
        mapBottomDetailDialogFragment.setData(finderItem, navigator, waitTimesEvent, schedulesEvent, facilityFacets, listFacets, detailFacets, facilityTickets, facilityCoupons, ancestors, dummyType);
        MapBottomDetailDialogFragment mapBottomDetailDialogFragment2 = this.mapBottomDetailDialogFragment;
        Intrinsics.checkNotNull(mapBottomDetailDialogFragment2);
        if (mapBottomDetailDialogFragment2.isShowing()) {
            return;
        }
        MapBottomDetailDialogFragment mapBottomDetailDialogFragment3 = this.mapBottomDetailDialogFragment;
        Intrinsics.checkNotNull(mapBottomDetailDialogFragment3);
        mapBottomDetailDialogFragment3.show(getParentFragmentManager(), "dialog");
    }
}
