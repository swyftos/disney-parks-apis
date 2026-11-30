package com.disney.wdpro.facilityui.fragments.navigation;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.route.BikingRouteResult;
import com.baidu.mapapi.search.route.DrivingRouteResult;
import com.baidu.mapapi.search.route.IndoorRouteResult;
import com.baidu.mapapi.search.route.IntegralRouteResult;
import com.baidu.mapapi.search.route.MassTransitRouteResult;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.mapapi.search.route.RoutePlanSearch;
import com.baidu.mapapi.search.route.TransitRouteResult;
import com.baidu.mapapi.search.route.WalkingRouteLine;
import com.baidu.mapapi.search.route.WalkingRoutePlanOption;
import com.baidu.mapapi.search.route.WalkingRouteResult;
import com.disney.wdpro.commons.navigation.BackPressHandler;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.analytics.FinderNaviAnalyticsTracker;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import com.disney.wdpro.facilityui.maps.DisneyMapFragment;
import com.disney.wdpro.facilityui.maps.overlayutil.DisneyWalkingRouteOverlay;
import com.disney.wdpro.facilityui.maps.overlayutil.OverlayManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.disney.wdpro.facilityui.util.FinderDistanceUtil;
import com.disney.wdpro.facilityui.util.MapTypeEnum;
import com.disney.wdpro.facilityui.util.NavigationSelectTypeEnum;
import com.disney.wdpro.facilityui.viewmodels.AcpAlertData;
import com.disney.wdpro.facilityui.viewmodels.NavigationInputState;
import com.disney.wdpro.facilityui.viewmodels.NavigationPage;
import com.disney.wdpro.facilityui.viewmodels.NavigationViewModel;
import com.disney.wdpro.facilityui.views.TrackeableEditText;
import com.disney.wdpro.support.acp.model.navigation.NavigationCoordinate;
import com.disney.wdpro.support.acp.model.navigation.NavigationLocationItem;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBottomDialog;
import com.disney.wdpro.support.util.LocationManager;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.disney.wdpro.support.views.ExpandableTextView;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.android.material.textview.MaterialTextView;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimaps;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 k2\u00020\u00012\u00020\u0002:\u0001kB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J&\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010C2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u001a\u0010D\u001a\u00020;2\u0006\u0010E\u001a\u00020?2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\b\u0010F\u001a\u00020;H\u0016J\b\u0010G\u001a\u00020HH\u0014J\b\u0010I\u001a\u00020JH\u0016J\b\u0010K\u001a\u00020;H\u0002J\u0010\u0010L\u001a\u00020;2\u0006\u0010E\u001a\u00020?H\u0002J\b\u0010M\u001a\u00020;H\u0002J\b\u0010N\u001a\u00020;H\u0002J\u001c\u0010O\u001a\u00020;2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010QH\u0002J\u0018\u0010S\u001a\u00020;2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020UH\u0002J\b\u0010W\u001a\u00020;H\u0002J\u0010\u0010X\u001a\u00020;2\u0006\u0010Y\u001a\u00020ZH\u0002J\b\u0010[\u001a\u00020;H\u0002J\b\u0010\\\u001a\u00020;H\u0002J\b\u0010]\u001a\u00020;H\u0002J\b\u0010^\u001a\u00020;H\u0002J\b\u0010_\u001a\u00020;H\u0002J\u0012\u0010`\u001a\u00020;2\b\u0010a\u001a\u0004\u0018\u00010bH\u0007J\u000e\u0010c\u001a\u00020U*\u0004\u0018\u00010QH\u0002J\u000e\u0010d\u001a\u00020U*\u0004\u0018\u00010QH\u0002J\u0012\u0010e\u001a\u00020;2\b\u0010f\u001a\u0004\u0018\u00010'H\u0002J\b\u0010g\u001a\u00020;H\u0002J\u0006\u0010h\u001a\u00020;J\b\u0010i\u001a\u00020;H\u0002J\b\u0010j\u001a\u00020;H\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010(\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020'\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082.¢\u0006\u0002\n\u0000¨\u0006l"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationMapFragment;", "Lcom/disney/wdpro/facilityui/maps/DisneyMapFragment;", "Lcom/disney/wdpro/commons/navigation/BackPressHandler;", "<init>", "()V", "facilityConfig", "Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;", "getFacilityConfig", "()Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;", "setFacilityConfig", "(Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;)V", "naviAnalyticsTracker", "Lcom/disney/wdpro/facilityui/analytics/FinderNaviAnalyticsTracker;", "getNaviAnalyticsTracker", "()Lcom/disney/wdpro/facilityui/analytics/FinderNaviAnalyticsTracker;", "setNaviAnalyticsTracker", "(Lcom/disney/wdpro/facilityui/analytics/FinderNaviAnalyticsTracker;)V", "navigationViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;", "getNavigationViewModel", "()Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;", "setNavigationViewModel", "(Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;)V", "routePlanSearch", "Lcom/baidu/mapapi/search/route/RoutePlanSearch;", "mRouteOverlay", "Lcom/disney/wdpro/facilityui/maps/overlayutil/OverlayManager;", "getRoutePlanResultListener", "Lcom/baidu/mapapi/search/route/OnGetRoutePlanResultListener;", "walkingRouteLine", "Lcom/baidu/mapapi/search/route/WalkingRouteLine;", "locationLayout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "locationDescriptionText", "Lcom/google/android/material/textview/MaterialTextView;", "locationRouteDesLayout", "locationTimeText", "locationLengthText", "finderItemParam", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "groupedFacilities", "Lcom/google/common/collect/ImmutableListMultimap;", "Lcom/disney/wdpro/commons/utils/LatitudeLongitude;", "selectDialogFragment", "Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectDialogFragment;", "exitTitle", "Landroid/widget/TextView;", "locationSelectStart", "Lcom/disney/wdpro/facilityui/views/TrackeableEditText;", "locationSelectEnd", "navigationNotificationLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "title", "content", "Lcom/disney/wdpro/support/views/ExpandableTextView;", "viewMapButtons", "closeNotificationBt", "Landroid/widget/ImageView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onResume", "layoutId", "", "onBackPressed", "", "initUIComponents", "initViews", "observeLiveData", "initViewModel", "drawWalkingRoute", "startSelectBean", "Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectBean;", "endSelectBean", "toWalkSearch", "start", "Lcom/baidu/mapapi/search/route/PlanNode;", "end", "initClickListener", "showSelectDialogFragment", "selectType", "Lcom/disney/wdpro/facilityui/util/NavigationSelectTypeEnum;", "initLocationLayout", "showSuccessRouteDescriptionLayout", "showFailedRouteDescriptionLayout", "showNotInParkRouteDescriptionLayout", "showGeneratingRouteDescriptionLayout", "onWaitTime", "waitTime", "Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "toStartPlanNode", "toEndPlanNode", "initPins", "finderItem", "initBoundsByPins", "zoomBoundsByRoute", "findMe", "showLocationPermissionDialog", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationMapFragment extends DisneyMapFragment implements BackPressHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String FINDER_NAVIGATION_PARAM = "finder_navigation_param";
    private ImageView closeNotificationBt;
    private ExpandableTextView content;
    private TextView exitTitle;

    @Inject
    public FacilityConfig facilityConfig;
    private FinderItem finderItemParam;
    private OnGetRoutePlanResultListener getRoutePlanResultListener;
    private ImmutableListMultimap<LatitudeLongitude, FinderItem> groupedFacilities;
    private MaterialTextView locationDescriptionText;
    private LinearLayoutCompat locationLayout;
    private MaterialTextView locationLengthText;
    private LinearLayoutCompat locationRouteDesLayout;
    private TrackeableEditText locationSelectEnd;
    private TrackeableEditText locationSelectStart;
    private MaterialTextView locationTimeText;
    private OverlayManager mRouteOverlay;

    @Inject
    public FinderNaviAnalyticsTracker naviAnalyticsTracker;
    private ConstraintLayout navigationNotificationLayout;
    public NavigationViewModel navigationViewModel;
    private RoutePlanSearch routePlanSearch;
    private NavigationSelectDialogFragment selectDialogFragment;
    private MaterialTextView title;
    private LinearLayoutCompat viewMapButtons;
    private WalkingRouteLine walkingRouteLine;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationMapFragment$Companion;", "", "<init>", "()V", "FINDER_NAVIGATION_PARAM", "", "newInstance", "Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationMapFragment;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NavigationMapFragment newInstance(FinderItem finderItem) {
            NavigationMapFragment navigationMapFragment = new NavigationMapFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(NavigationMapFragment.FINDER_NAVIGATION_PARAM, finderItem);
            navigationMapFragment.setArguments(bundle);
            return navigationMapFragment;
        }
    }

    private final void drawWalkingRoute(final NavigationSelectBean startSelectBean, final NavigationSelectBean endSelectBean) {
        this.getRoutePlanResultListener = new OnGetRoutePlanResultListener() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationMapFragment.drawWalkingRoute.1
            @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
            public void onGetBikingRouteResult(BikingRouteResult result) {
            }

            @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
            public void onGetDrivingRouteResult(DrivingRouteResult result) {
            }

            @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
            public void onGetIndoorRouteResult(IndoorRouteResult result) {
            }

            @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
            public void onGetIntegralRouteResult(IntegralRouteResult p0) {
            }

            @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
            public void onGetMassTransitRouteResult(MassTransitRouteResult result) {
            }

            @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
            public void onGetTransitRouteResult(TransitRouteResult result) {
            }

            @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
            public void onGetWalkingRouteResult(WalkingRouteResult result) {
                String string;
                List<WalkingRouteLine> routeLines;
                FinderItem finderItem;
                String id;
                FinderItem finderItem2;
                String id2;
                if (NavigationMapFragment.this.isDetached()) {
                    return;
                }
                WalkingRouteLine walkingRouteLine = null;
                if (result == null || result.error != SearchResult.ERRORNO.NO_ERROR || (routeLines = result.getRouteLines()) == null || routeLines.isEmpty() || result.getRouteLines().get(0) == null) {
                    string = NavigationMapFragment.this.requireContext().getString(R.string.navigation_map_location_description_error);
                } else {
                    NavigationMapFragment.this.walkingRouteLine = result.getRouteLines().get(0);
                    string = null;
                }
                String str = "";
                if (string == null || string.length() <= 0) {
                    NavigationMapFragment navigationMapFragment = NavigationMapFragment.this;
                    Intrinsics.checkNotNull(result);
                    navigationMapFragment.walkingRouteLine = result.getRouteLines().get(0);
                    NavigationMapFragment.this.showSuccessRouteDescriptionLayout();
                    FinderNaviAnalyticsTracker naviAnalyticsTracker = NavigationMapFragment.this.getNaviAnalyticsTracker();
                    String startPointName = NavigationMapFragment.this.getNaviAnalyticsTracker().getStartPointName(startSelectBean);
                    NavigationSelectBean navigationSelectBean = endSelectBean;
                    if (navigationSelectBean != null && (finderItem = navigationSelectBean.getFinderItem()) != null && (id = finderItem.getId()) != null) {
                        str = id;
                    }
                    naviAnalyticsTracker.trackMapRouteView("succeed", startPointName, FacilityAnalyticsHelperUtilsKt.splitFacilityId(str));
                } else {
                    NavigationMapFragment navigationMapFragment2 = NavigationMapFragment.this;
                    WalkingRouteLine walkingRouteLine2 = new WalkingRouteLine();
                    NavigationMapFragment navigationMapFragment3 = NavigationMapFragment.this;
                    NavigationSelectBean navigationSelectBean2 = startSelectBean;
                    NavigationSelectBean navigationSelectBean3 = endSelectBean;
                    RouteNode routeNode = new RouteNode();
                    routeNode.setLocation(navigationMapFragment3.toStartPlanNode(navigationSelectBean2).getLocation());
                    walkingRouteLine2.setStarting(routeNode);
                    RouteNode routeNode2 = new RouteNode();
                    routeNode2.setLocation(navigationMapFragment3.toEndPlanNode(navigationSelectBean3).getLocation());
                    walkingRouteLine2.setTerminal(routeNode2);
                    navigationMapFragment2.walkingRouteLine = walkingRouteLine2;
                    NavigationMapFragment.this.showFailedRouteDescriptionLayout();
                    MulanBanner.from(string, "navigation_error", NavigationMapFragment.this.requireActivity()).setAutoCancelTime(2000).show();
                    NavigationMapFragment.this.getNaviAnalyticsTracker().trackMapRouteAlertView(FinderAnalyticsConstants.FINDER_NAVI_VALUE_ALERT_GENERATE_ROUTE_ERROR);
                    FinderNaviAnalyticsTracker naviAnalyticsTracker2 = NavigationMapFragment.this.getNaviAnalyticsTracker();
                    String startPointName2 = NavigationMapFragment.this.getNaviAnalyticsTracker().getStartPointName(startSelectBean);
                    NavigationSelectBean navigationSelectBean4 = endSelectBean;
                    if (navigationSelectBean4 != null && (finderItem2 = navigationSelectBean4.getFinderItem()) != null && (id2 = finderItem2.getId()) != null) {
                        str = id2;
                    }
                    naviAnalyticsTracker2.trackMapRouteView("fail", startPointName2, FacilityAnalyticsHelperUtilsKt.splitFacilityId(str));
                }
                DisneyWalkingRouteOverlay disneyWalkingRouteOverlay = new DisneyWalkingRouteOverlay(NavigationMapFragment.this.getMapProvider().getBaiduMap());
                NavigationMapFragment.this.mRouteOverlay = disneyWalkingRouteOverlay;
                WalkingRouteLine walkingRouteLine3 = NavigationMapFragment.this.walkingRouteLine;
                if (walkingRouteLine3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("walkingRouteLine");
                } else {
                    walkingRouteLine = walkingRouteLine3;
                }
                disneyWalkingRouteOverlay.setData(walkingRouteLine);
                disneyWalkingRouteOverlay.addToMap();
                NavigationMapFragment.this.zoomBoundsByRoute();
            }
        };
        RoutePlanSearch routePlanSearchNewInstance = RoutePlanSearch.newInstance();
        this.routePlanSearch = routePlanSearchNewInstance;
        if (routePlanSearchNewInstance != null) {
            routePlanSearchNewInstance.setOnGetRoutePlanResultListener(this.getRoutePlanResultListener);
        }
        toWalkSearch(toStartPlanNode(startSelectBean), toEndPlanNode(endSelectBean));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void findMe() {
        if (!FinderDistanceUtil.isLocationPermissionGranted(requireContext())) {
            showLocationPermissionDialog();
        } else if (LocationManager.INSTANCE.getInstance().getInPark()) {
            getMapProvider().centerOnUserLocation();
        } else {
            MulanBanner.from(requireContext().getString(R.string.finder_map_not_in_park), FacilityConstantsKt.FACILITY_LOCATION_NOTICE, requireActivity()).setBannerType(MulanBanner.BannerType.WARNING).setAutoCancelTime(2000).show();
        }
    }

    private final void initBoundsByPins() {
        ImmutableListMultimap<LatitudeLongitude, FinderItem> immutableListMultimap = this.groupedFacilities;
        ImmutableCollection<FinderItem> immutableCollectionValues = immutableListMultimap != null ? immutableListMultimap.values() : null;
        if (immutableCollectionValues == null || immutableCollectionValues.isEmpty() || immutableCollectionValues.size() != 1) {
            return;
        }
        FinderItem next = immutableCollectionValues.iterator().next();
        if (next.getLatitude() == TangramUtils.DEFAULT_ZERO_MARGIN || next.getLongitude() == TangramUtils.DEFAULT_ZERO_MARGIN) {
            return;
        }
        getMapProvider().moveCamera(new LatitudeLongitude(next.getLatitude(), next.getLongitude()), getMapConfiguration().getDefZoom());
    }

    private final void initClickListener() {
        DebouncedOnClickListener debouncedOnClickListener = new DebouncedOnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationMapFragment.initClickListener.1
            {
                super(1500L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                TextView textView = NavigationMapFragment.this.exitTitle;
                ImageView imageView = null;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("exitTitle");
                    textView = null;
                }
                if (Intrinsics.areEqual(view, textView)) {
                    NavigationMapFragment.this.getNaviAnalyticsTracker().trackMapRouteExitClick();
                    NavigationMapFragment.this.requireActivity().finish();
                    return;
                }
                LinearLayoutCompat linearLayoutCompat = NavigationMapFragment.this.viewMapButtons;
                if (linearLayoutCompat == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewMapButtons");
                    linearLayoutCompat = null;
                }
                if (Intrinsics.areEqual(view, linearLayoutCompat)) {
                    NavigationMapFragment.this.findMe();
                    return;
                }
                TrackeableEditText trackeableEditText = NavigationMapFragment.this.locationSelectStart;
                if (trackeableEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                    trackeableEditText = null;
                }
                if (Intrinsics.areEqual(view, trackeableEditText)) {
                    NavigationMapFragment.this.showSelectDialogFragment(NavigationSelectTypeEnum.START);
                    return;
                }
                TrackeableEditText trackeableEditText2 = NavigationMapFragment.this.locationSelectEnd;
                if (trackeableEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
                    trackeableEditText2 = null;
                }
                if (Intrinsics.areEqual(view, trackeableEditText2)) {
                    NavigationMapFragment.this.showSelectDialogFragment(NavigationSelectTypeEnum.END);
                    return;
                }
                ImageView imageView2 = NavigationMapFragment.this.closeNotificationBt;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("closeNotificationBt");
                } else {
                    imageView = imageView2;
                }
                if (Intrinsics.areEqual(view, imageView)) {
                    NavigationMapFragment.this.getParadeRouteViewModel().onCloseAlert();
                }
            }
        };
        TextView textView = this.exitTitle;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitTitle");
            textView = null;
        }
        textView.setOnClickListener(debouncedOnClickListener);
        LinearLayoutCompat linearLayoutCompat = this.viewMapButtons;
        if (linearLayoutCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMapButtons");
            linearLayoutCompat = null;
        }
        linearLayoutCompat.setOnClickListener(debouncedOnClickListener);
        TrackeableEditText trackeableEditText = this.locationSelectStart;
        if (trackeableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
            trackeableEditText = null;
        }
        trackeableEditText.setOnClickListener(debouncedOnClickListener);
        TrackeableEditText trackeableEditText2 = this.locationSelectEnd;
        if (trackeableEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
            trackeableEditText2 = null;
        }
        trackeableEditText2.setOnClickListener(debouncedOnClickListener);
        ImageView imageView2 = this.closeNotificationBt;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeNotificationBt");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(debouncedOnClickListener);
    }

    private final void initLocationLayout() {
        TrackeableEditText trackeableEditText = this.locationSelectStart;
        TrackeableEditText trackeableEditText2 = null;
        if (trackeableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
            trackeableEditText = null;
        }
        trackeableEditText.setFocusable(false);
        TrackeableEditText trackeableEditText3 = this.locationSelectEnd;
        if (trackeableEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
        } else {
            trackeableEditText2 = trackeableEditText3;
        }
        trackeableEditText2.setFocusable(false);
    }

    private final void initPins(FinderItem finderItem) {
        if (finderItem == null) {
            return;
        }
        ArrayList arrayListNewArrayList = Lists.newArrayList(finderItem);
        Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "newArrayList(...)");
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationMapFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationMapFragment.initPins$lambda$9((FinderItem) obj);
            }
        };
        this.groupedFacilities = Multimaps.index(arrayListNewArrayList, new Function() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationMapFragment$$ExternalSyntheticLambda1
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return NavigationMapFragment.initPins$lambda$10(function1, obj);
            }
        });
        getMapProvider().setFacilities(this.groupedFacilities, finderItem);
        getMapProvider().reloadWaitTimes();
        initBoundsByPins();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LatitudeLongitude initPins$lambda$10(Function1 function1, Object obj) {
        return (LatitudeLongitude) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LatitudeLongitude initPins$lambda$9(FinderItem finderItem) {
        if (finderItem != null) {
            return new LatitudeLongitude(finderItem.getLatitude(), finderItem.getLongitude());
        }
        return null;
    }

    private final void initUIComponents() {
        observeLiveData();
        initViewModel();
        initClickListener();
        initLocationLayout();
    }

    private final void initViewModel() {
        getNavigationViewModel().onNewInputNavigationSelect(new NavigationInputState(getFacilityNavigationManager().isInPark() ? new NavigationSelectBean(getFacilityNavigationManager().getCurrentLocation(), null, null, 6, null) : null, new NavigationSelectBean(null, null, this.finderItemParam, 3, null)));
    }

    private final void initViews(View view) {
        this.exitTitle = (TextView) view.findViewById(R.id.exitTitle);
        this.locationSelectStart = (TrackeableEditText) view.findViewById(R.id.locationSelectStart);
        this.locationSelectEnd = (TrackeableEditText) view.findViewById(R.id.locationSelectEnd);
        this.navigationNotificationLayout = (ConstraintLayout) view.findViewById(R.id.navigationNotificationLayout);
        this.title = (MaterialTextView) view.findViewById(R.id.title);
        this.content = (ExpandableTextView) view.findViewById(R.id.content);
        this.viewMapButtons = (LinearLayoutCompat) view.findViewById(R.id.viewMapButtons);
        this.closeNotificationBt = (ImageView) view.findViewById(R.id.closeNotificationBt);
    }

    private final void observeLiveData() {
        getNavigationViewModel().getCurrentNavigationPage().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationMapFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NavigationMapFragment.observeLiveData$lambda$0(this.f$0, (NavigationPage) obj);
            }
        });
        getNavigationViewModel().getInputState().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationMapFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NavigationMapFragment.observeLiveData$lambda$1(this.f$0, (NavigationInputState) obj);
            }
        });
        getParadeRouteViewModel().getAlert().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationMapFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NavigationMapFragment.observeLiveData$lambda$2(this.f$0, (AcpAlertData) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$0(NavigationMapFragment navigationMapFragment, NavigationPage navigationPage) {
        if (navigationPage == null) {
            return;
        }
        TextView textView = null;
        if (navigationPage != NavigationPage.Map) {
            if (navigationPage == NavigationPage.Select || navigationPage == NavigationPage.SelectList) {
                TextView textView2 = navigationMapFragment.exitTitle;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("exitTitle");
                } else {
                    textView = textView2;
                }
                textView.setVisibility(4);
                return;
            }
            return;
        }
        TextView textView3 = navigationMapFragment.exitTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitTitle");
        } else {
            textView = textView3;
        }
        textView.setVisibility(0);
        NavigationSelectDialogFragment navigationSelectDialogFragment = navigationMapFragment.selectDialogFragment;
        if (navigationSelectDialogFragment != null) {
            navigationSelectDialogFragment.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:61:0x0104  */
    /* JADX WARN: Code duplicated, block: B:63:0x010a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0115  */
    /* JADX WARN: Code duplicated, block: B:70:0x011e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    public static final void observeLiveData$lambda$1(NavigationMapFragment navigationMapFragment, NavigationInputState navigationInputState) {
        NavigationSelectBean startSelectBean;
        NavigationSelectBean startSelectBean2;
        String name;
        CharSequence charSequenceFromHtml;
        FinderItem finderItem;
        TrackeableEditText trackeableEditText;
        TrackeableEditText trackeableEditText2;
        NavigationLocationItem suggestionItem;
        FinderItem finderItem2;
        FinderItem finderItem3;
        FinderItem finderItem4;
        String id;
        FinderItem finderItem5;
        TrackeableEditText trackeableEditText3 = navigationMapFragment.locationSelectStart;
        if (trackeableEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
            trackeableEditText3 = null;
        }
        trackeableEditText3.setCompoundDrawables(null, null, null, null);
        TrackeableEditText trackeableEditText4 = navigationMapFragment.locationSelectStart;
        if (trackeableEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
            trackeableEditText4 = null;
        }
        trackeableEditText4.setLayoutParams(new LinearLayoutCompat.LayoutParams(-1, -2));
        NavigationSelectBean startSelectBean3 = navigationInputState.getStartSelectBean();
        if ((startSelectBean3 != null ? startSelectBean3.getSuggestionItem() : null) != null) {
            startSelectBean = navigationInputState.getStartSelectBean();
            if (startSelectBean != null || (suggestionItem = startSelectBean.getSuggestionItem()) == null || (charSequenceFromHtml = suggestionItem.getName()) == null) {
                startSelectBean2 = navigationInputState.getStartSelectBean();
                if (startSelectBean2 != null || (finderItem = startSelectBean2.getFinderItem()) == null) {
                    name = null;
                } else {
                    name = finderItem.getName();
                }
                charSequenceFromHtml = Html.fromHtml(name);
            }
            trackeableEditText = navigationMapFragment.locationSelectStart;
            if (trackeableEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                trackeableEditText = null;
            }
            trackeableEditText.setText(charSequenceFromHtml);
            trackeableEditText2 = navigationMapFragment.locationSelectStart;
            if (trackeableEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                trackeableEditText2 = null;
            }
            trackeableEditText2.setTextColor(navigationMapFragment.getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_eighty));
        } else {
            NavigationSelectBean startSelectBean4 = navigationInputState.getStartSelectBean();
            if ((startSelectBean4 != null ? startSelectBean4.getFinderItem() : null) != null) {
                startSelectBean = navigationInputState.getStartSelectBean();
                if (startSelectBean != null) {
                    startSelectBean2 = navigationInputState.getStartSelectBean();
                    if (startSelectBean2 != null) {
                        name = null;
                    } else {
                        name = null;
                    }
                    charSequenceFromHtml = Html.fromHtml(name);
                } else {
                    startSelectBean2 = navigationInputState.getStartSelectBean();
                    if (startSelectBean2 != null) {
                        name = null;
                    } else {
                        name = null;
                    }
                    charSequenceFromHtml = Html.fromHtml(name);
                }
                trackeableEditText = navigationMapFragment.locationSelectStart;
                if (trackeableEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                    trackeableEditText = null;
                }
                trackeableEditText.setText(charSequenceFromHtml);
                trackeableEditText2 = navigationMapFragment.locationSelectStart;
                if (trackeableEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                    trackeableEditText2 = null;
                }
                trackeableEditText2.setTextColor(navigationMapFragment.getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_eighty));
            } else {
                NavigationSelectBean startSelectBean5 = navigationInputState.getStartSelectBean();
                if ((startSelectBean5 != null ? startSelectBean5.getMyLocationItem() : null) != null) {
                    TrackeableEditText trackeableEditText5 = navigationMapFragment.locationSelectStart;
                    if (trackeableEditText5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                        trackeableEditText5 = null;
                    }
                    trackeableEditText5.setText(navigationMapFragment.getString(R.string.navigation_map_location_my_location));
                    TrackeableEditText trackeableEditText6 = navigationMapFragment.locationSelectStart;
                    if (trackeableEditText6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                        trackeableEditText6 = null;
                    }
                    trackeableEditText6.setTextColor(navigationMapFragment.getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_eighty));
                } else {
                    TrackeableEditText trackeableEditText7 = navigationMapFragment.locationSelectStart;
                    if (trackeableEditText7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                        trackeableEditText7 = null;
                    }
                    trackeableEditText7.setText(navigationMapFragment.getString(R.string.navigation_map_location_start_select));
                    TrackeableEditText trackeableEditText8 = navigationMapFragment.locationSelectStart;
                    if (trackeableEditText8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                        trackeableEditText8 = null;
                    }
                    trackeableEditText8.setTextColor(navigationMapFragment.getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_red));
                    Drawable drawable = navigationMapFragment.requireContext().getDrawable(R.drawable.ic_map_navigation_arrow_red);
                    if (drawable != null) {
                        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                    }
                    TrackeableEditText trackeableEditText9 = navigationMapFragment.locationSelectStart;
                    if (trackeableEditText9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                        trackeableEditText9 = null;
                    }
                    trackeableEditText9.setCompoundDrawables(null, null, drawable, null);
                    TrackeableEditText trackeableEditText10 = navigationMapFragment.locationSelectStart;
                    if (trackeableEditText10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                        trackeableEditText10 = null;
                    }
                    trackeableEditText10.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -2));
                    FinderNaviAnalyticsTracker naviAnalyticsTracker = navigationMapFragment.getNaviAnalyticsTracker();
                    NavigationSelectBean endSelectBean = navigationInputState.getEndSelectBean();
                    if (endSelectBean == null || (finderItem5 = endSelectBean.getFinderItem()) == null || (id = finderItem5.getId()) == null) {
                        id = "";
                    }
                    naviAnalyticsTracker.trackMapRouteView(FinderAnalyticsConstants.FINDER_NAVI_VALUE_SELECT_START_POINT, FinderAnalyticsConstants.FINDER_NAVI_VALUE_OUTSIDE_PARK, id);
                }
            }
        }
        TrackeableEditText trackeableEditText11 = navigationMapFragment.locationSelectEnd;
        if (trackeableEditText11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
            trackeableEditText11 = null;
        }
        NavigationSelectBean endSelectBean2 = navigationInputState.getEndSelectBean();
        trackeableEditText11.setText(Html.fromHtml((endSelectBean2 == null || (finderItem4 = endSelectBean2.getFinderItem()) == null) ? null : finderItem4.getName()));
        NavigationSelectBean endSelectBean3 = navigationInputState.getEndSelectBean();
        String strValueOf = String.valueOf((endSelectBean3 == null || (finderItem3 = endSelectBean3.getFinderItem()) == null) ? null : finderItem3.getId());
        NavigationSelectBean startSelectBean6 = navigationInputState.getStartSelectBean();
        String strValueOf2 = String.valueOf((startSelectBean6 == null || (finderItem2 = startSelectBean6.getFinderItem()) == null) ? null : finderItem2.getId());
        NavigationSelectBean endSelectBean4 = navigationInputState.getEndSelectBean();
        navigationMapFragment.initPins(endSelectBean4 != null ? endSelectBean4.getFinderItem() : null);
        navigationMapFragment.getParadeRouteViewModel().onMapFacilityIdChange(strValueOf2, strValueOf);
        navigationMapFragment.getParadeRouteViewModel().onDisplayParadeRoutes();
        if (!navigationMapFragment.getFacilityNavigationManager().isInPark()) {
            navigationMapFragment.showNotInParkRouteDescriptionLayout();
        }
        if (navigationInputState.getStartSelectBean() == null || navigationInputState.getEndSelectBean() == null) {
            return;
        }
        navigationMapFragment.drawWalkingRoute(navigationInputState.getStartSelectBean(), navigationInputState.getEndSelectBean());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$2(NavigationMapFragment navigationMapFragment, AcpAlertData acpAlertData) {
        ConstraintLayout constraintLayout = null;
        ExpandableTextView expandableTextView = null;
        if (acpAlertData == null) {
            ConstraintLayout constraintLayout2 = navigationMapFragment.navigationNotificationLayout;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigationNotificationLayout");
            } else {
                constraintLayout = constraintLayout2;
            }
            constraintLayout.setVisibility(8);
            return;
        }
        ConstraintLayout constraintLayout3 = navigationMapFragment.navigationNotificationLayout;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationNotificationLayout");
            constraintLayout3 = null;
        }
        constraintLayout3.setVisibility(0);
        MaterialTextView materialTextView = navigationMapFragment.title;
        if (materialTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title");
            materialTextView = null;
        }
        materialTextView.setText(acpAlertData.getTitle());
        ExpandableTextView expandableTextView2 = navigationMapFragment.content;
        if (expandableTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("content");
        } else {
            expandableTextView = expandableTextView2;
        }
        expandableTextView.setContent(StringsKt.trim(acpAlertData.getContent()).toString());
        navigationMapFragment.getNaviAnalyticsTracker().trackMapRouteAlertView(FinderAnalyticsConstants.FINDER_NAVI_VALUE_ALERT_PARADE_GOING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFailedRouteDescriptionLayout() {
        MaterialTextView materialTextView = this.locationDescriptionText;
        if (materialTextView != null) {
            materialTextView.setVisibility(0);
        }
        LinearLayoutCompat linearLayoutCompat = this.locationRouteDesLayout;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setVisibility(8);
        }
        MaterialTextView materialTextView2 = this.locationDescriptionText;
        if (materialTextView2 != null) {
            materialTextView2.setText(getString(R.string.navigation_map_location_description_failed));
        }
        LinearLayoutCompat linearLayoutCompat2 = this.locationLayout;
        if (linearLayoutCompat2 != null) {
            linearLayoutCompat2.setBackgroundResource(com.disney.wdpro.support.R.drawable.shdr_mulan_bg_red_corner_8);
        }
    }

    private final void showGeneratingRouteDescriptionLayout() {
        MaterialTextView materialTextView = this.locationDescriptionText;
        if (materialTextView != null) {
            materialTextView.setVisibility(0);
        }
        LinearLayoutCompat linearLayoutCompat = this.locationRouteDesLayout;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setVisibility(8);
        }
        MaterialTextView materialTextView2 = this.locationDescriptionText;
        if (materialTextView2 != null) {
            materialTextView2.setText(getString(R.string.navigation_map_location_description_generating));
        }
        LinearLayoutCompat linearLayoutCompat2 = this.locationLayout;
        if (linearLayoutCompat2 != null) {
            linearLayoutCompat2.setBackgroundResource(com.disney.wdpro.support.R.drawable.shdr_mulan_bg_blue_gradient_corner_8);
        }
    }

    private final void showLocationPermissionDialog() {
        SpannableString spannableString = new SpannableString(Html.fromHtml(requireContext().getString(R.string.location_permission_des), 0));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        new MulanBottomDialog.Builder(contextRequireContext).setMulanTitle(requireContext().getString(R.string.location_permission_title)).setMulanSpanMessage(spannableString).setCloseButtonVisibility(0).setMulanDynamicHeight(true).setMulanDialogDimAmount(0.6f).setPositiveButton(requireContext().getString(R.string.location_permission_positive)).setMulanButtonClickListener(new MulanBottomDialog.ClickButtonListener() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationMapFragment.showLocationPermissionDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onCloseButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                Utils.goToSettingPage(NavigationMapFragment.this.requireActivity());
            }
        }).show();
    }

    private final void showNotInParkRouteDescriptionLayout() {
        MaterialTextView materialTextView = this.locationDescriptionText;
        if (materialTextView != null) {
            materialTextView.setVisibility(0);
        }
        LinearLayoutCompat linearLayoutCompat = this.locationRouteDesLayout;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setVisibility(8);
        }
        MaterialTextView materialTextView2 = this.locationDescriptionText;
        if (materialTextView2 != null) {
            materialTextView2.setText(getString(R.string.navigation_map_location_description));
        }
        LinearLayoutCompat linearLayoutCompat2 = this.locationLayout;
        if (linearLayoutCompat2 != null) {
            linearLayoutCompat2.setBackgroundResource(com.disney.wdpro.support.R.drawable.shdr_mulan_bg_gray_corner_8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSelectDialogFragment(NavigationSelectTypeEnum selectType) {
        getNavigationViewModel().setSelectType(selectType);
        NavigationSelectDialogFragment navigationSelectDialogFragmentNewInstance = NavigationSelectDialogFragment.INSTANCE.newInstance();
        this.selectDialogFragment = navigationSelectDialogFragmentNewInstance;
        if (navigationSelectDialogFragmentNewInstance != null) {
            navigationSelectDialogFragmentNewInstance.show(getChildFragmentManager(), "select_dialog");
        }
        getNavigationViewModel().navigateTo(NavigationPage.Select);
        getNaviAnalyticsTracker().trackMapRouteEditView(selectType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSuccessRouteDescriptionLayout() {
        LinearLayoutCompat linearLayoutCompat = this.locationLayout;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setBackgroundResource(com.disney.wdpro.support.R.drawable.shdr_mulan_bg_blue_gradient_corner_8);
        }
        MaterialTextView materialTextView = this.locationDescriptionText;
        if (materialTextView != null) {
            materialTextView.setVisibility(8);
        }
        LinearLayoutCompat linearLayoutCompat2 = this.locationRouteDesLayout;
        if (linearLayoutCompat2 != null) {
            linearLayoutCompat2.setVisibility(0);
        }
        WalkingRouteLine walkingRouteLine = this.walkingRouteLine;
        WalkingRouteLine walkingRouteLine2 = null;
        if (walkingRouteLine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walkingRouteLine");
            walkingRouteLine = null;
        }
        int duration = walkingRouteLine.getDuration();
        int i = (duration / 60) + (duration % 60 != 0 ? 1 : 0);
        MaterialTextView materialTextView2 = this.locationTimeText;
        if (materialTextView2 != null) {
            materialTextView2.setText(i + getString(R.string.unit_minute));
        }
        WalkingRouteLine walkingRouteLine3 = this.walkingRouteLine;
        if (walkingRouteLine3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walkingRouteLine");
        } else {
            walkingRouteLine2 = walkingRouteLine3;
        }
        int distance = walkingRouteLine2.getDistance();
        MaterialTextView materialTextView3 = this.locationLengthText;
        if (materialTextView3 != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            materialTextView3.setText(FinderDistanceUtil.getFormatDistance(contextRequireContext, distance));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlanNode toEndPlanNode(NavigationSelectBean navigationSelectBean) {
        FinderItem finderItem;
        PlanNode planNodeWithLocation = PlanNode.withLocation((navigationSelectBean == null || (finderItem = navigationSelectBean.getFinderItem()) == null) ? null : new LatLng(finderItem.getLatitude(), finderItem.getLongitude()));
        Intrinsics.checkNotNullExpressionValue(planNodeWithLocation, "withLocation(...)");
        return planNodeWithLocation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x001f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0025  */
    /* JADX WARN: Code duplicated, block: B:21:0x0035  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0041  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    public final PlanNode toStartPlanNode(NavigationSelectBean navigationSelectBean) {
        NavigationLocationItem suggestionItem;
        FinderItem finderItem;
        LatLng myLocationItem;
        NavigationCoordinate coordinate;
        Double latitude;
        double dDoubleValue;
        double dDoubleValue2;
        Double longitude;
        LatLng latLng = null;
        if ((navigationSelectBean != null ? navigationSelectBean.getSuggestionItem() : null) != null) {
            suggestionItem = navigationSelectBean.getSuggestionItem();
            if (suggestionItem != null && (coordinate = suggestionItem.getCoordinate()) != null) {
                latitude = coordinate.getLatitude();
                dDoubleValue = TangramUtils.DEFAULT_ZERO_MARGIN;
                if (latitude != null) {
                    dDoubleValue2 = latitude.doubleValue();
                } else {
                    dDoubleValue2 = 0.0d;
                }
                longitude = coordinate.getLongitude();
                if (longitude != null) {
                    dDoubleValue = longitude.doubleValue();
                }
                latLng = new LatLng(dDoubleValue2, dDoubleValue);
            }
            finderItem = navigationSelectBean.getFinderItem();
            if (finderItem != null) {
                latLng = new LatLng(finderItem.getLatitude(), finderItem.getLongitude());
            }
            myLocationItem = navigationSelectBean.getMyLocationItem();
            if (myLocationItem != null) {
                latLng = myLocationItem;
            }
        } else {
            if ((navigationSelectBean != null ? navigationSelectBean.getFinderItem() : null) != null) {
                suggestionItem = navigationSelectBean.getSuggestionItem();
                if (suggestionItem != null) {
                    latitude = coordinate.getLatitude();
                    dDoubleValue = TangramUtils.DEFAULT_ZERO_MARGIN;
                    if (latitude != null) {
                        dDoubleValue2 = latitude.doubleValue();
                    } else {
                        dDoubleValue2 = 0.0d;
                    }
                    longitude = coordinate.getLongitude();
                    if (longitude != null) {
                        dDoubleValue = longitude.doubleValue();
                    }
                    latLng = new LatLng(dDoubleValue2, dDoubleValue);
                }
                finderItem = navigationSelectBean.getFinderItem();
                if (finderItem != null) {
                    latLng = new LatLng(finderItem.getLatitude(), finderItem.getLongitude());
                }
                myLocationItem = navigationSelectBean.getMyLocationItem();
                if (myLocationItem != null) {
                    latLng = myLocationItem;
                }
            } else {
                if ((navigationSelectBean != null ? navigationSelectBean.getMyLocationItem() : null) != null) {
                    suggestionItem = navigationSelectBean.getSuggestionItem();
                    if (suggestionItem != null) {
                        latitude = coordinate.getLatitude();
                        dDoubleValue = TangramUtils.DEFAULT_ZERO_MARGIN;
                        if (latitude != null) {
                            dDoubleValue2 = latitude.doubleValue();
                        } else {
                            dDoubleValue2 = 0.0d;
                        }
                        longitude = coordinate.getLongitude();
                        if (longitude != null) {
                            dDoubleValue = longitude.doubleValue();
                        }
                        latLng = new LatLng(dDoubleValue2, dDoubleValue);
                    }
                    finderItem = navigationSelectBean.getFinderItem();
                    if (finderItem != null) {
                        latLng = new LatLng(finderItem.getLatitude(), finderItem.getLongitude());
                    }
                    myLocationItem = navigationSelectBean.getMyLocationItem();
                    if (myLocationItem != null) {
                        latLng = myLocationItem;
                    }
                }
            }
        }
        PlanNode planNodeWithLocation = PlanNode.withLocation(latLng);
        Intrinsics.checkNotNullExpressionValue(planNodeWithLocation, "withLocation(...)");
        return planNodeWithLocation;
    }

    private final void toWalkSearch(PlanNode start, PlanNode end) {
        OverlayManager overlayManager = this.mRouteOverlay;
        if (overlayManager != null) {
            overlayManager.removeOverlayFromMap();
        }
        OverlayManager overlayManager2 = this.mRouteOverlay;
        if (overlayManager2 != null) {
            overlayManager2.removeFromMap();
        }
        WalkingRoutePlanOption walkingRoutePlanOption = new WalkingRoutePlanOption().from(start).to(end);
        RoutePlanSearch routePlanSearch = this.routePlanSearch;
        if (routePlanSearch != null) {
            routePlanSearch.walkingSearch(walkingRoutePlanOption);
        }
        showGeneratingRouteDescriptionLayout();
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final FacilityConfig getFacilityConfig() {
        FacilityConfig facilityConfig = this.facilityConfig;
        if (facilityConfig != null) {
            return facilityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityConfig");
        return null;
    }

    public final FinderNaviAnalyticsTracker getNaviAnalyticsTracker() {
        FinderNaviAnalyticsTracker finderNaviAnalyticsTracker = this.naviAnalyticsTracker;
        if (finderNaviAnalyticsTracker != null) {
            return finderNaviAnalyticsTracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("naviAnalyticsTracker");
        return null;
    }

    public final NavigationViewModel getNavigationViewModel() {
        NavigationViewModel navigationViewModel = this.navigationViewModel;
        if (navigationViewModel != null) {
            return navigationViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
        return null;
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment
    protected int layoutId() {
        return R.layout.fragment_navigation_map;
    }

    @Override // com.disney.wdpro.commons.navigation.BackPressHandler
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Object applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((FacilityUIComponentProvider) applicationContext).getFacilityUiComponent().inject(this);
        setNavigationViewModel((NavigationViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(NavigationViewModel.class));
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        this.locationLayout = viewOnCreateView != null ? (LinearLayoutCompat) viewOnCreateView.findViewById(R.id.navigationLocationLayout) : null;
        this.locationDescriptionText = viewOnCreateView != null ? (MaterialTextView) viewOnCreateView.findViewById(R.id.locationDescriptionText) : null;
        this.locationRouteDesLayout = viewOnCreateView != null ? (LinearLayoutCompat) viewOnCreateView.findViewById(R.id.locationRouteDesLayout) : null;
        this.locationTimeText = viewOnCreateView != null ? (MaterialTextView) viewOnCreateView.findViewById(R.id.locationTimeText) : null;
        this.locationLengthText = viewOnCreateView != null ? (MaterialTextView) viewOnCreateView.findViewById(R.id.locationLengthText) : null;
        getMapProvider().setPadding(0, 0, 0, (int) getResources().getDimension(R.dimen.maps_logo_bottom_padding));
        Bundle arguments = getArguments();
        FinderItem finderItem = (FinderItem) (arguments != null ? arguments.getSerializable(FINDER_NAVIGATION_PARAM) : null);
        this.finderItemParam = finderItem;
        if (viewOnCreateView != null) {
            initPins(finderItem);
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        getNaviAnalyticsTracker().trackMapRoutePageView(FinderAnalyticsConstants.FINDER_NAVI_CONTENT_MAP_FRAGMENT);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getParadeRouteViewModel().onMapTypeEnumChange(MapTypeEnum.NAVIGATION);
        initViews(view);
        initUIComponents();
    }

    @Subscribe
    public final void onWaitTime(WaitTimesEvent waitTime) {
        getMapProvider().reloadWaitTimes();
    }

    public final void setFacilityConfig(FacilityConfig facilityConfig) {
        Intrinsics.checkNotNullParameter(facilityConfig, "<set-?>");
        this.facilityConfig = facilityConfig;
    }

    public final void setNaviAnalyticsTracker(FinderNaviAnalyticsTracker finderNaviAnalyticsTracker) {
        Intrinsics.checkNotNullParameter(finderNaviAnalyticsTracker, "<set-?>");
        this.naviAnalyticsTracker = finderNaviAnalyticsTracker;
    }

    public final void setNavigationViewModel(NavigationViewModel navigationViewModel) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "<set-?>");
        this.navigationViewModel = navigationViewModel;
    }

    public final void zoomBoundsByRoute() {
        LatitudeLongitudeBounds.Builder builder = new LatitudeLongitudeBounds.Builder();
        WalkingRouteLine walkingRouteLine = this.walkingRouteLine;
        WalkingRouteLine walkingRouteLine2 = null;
        if (walkingRouteLine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walkingRouteLine");
            walkingRouteLine = null;
        }
        LatLng location = walkingRouteLine.getStarting().getLocation();
        if (location.latitude != TangramUtils.DEFAULT_ZERO_MARGIN && location.longitude != TangramUtils.DEFAULT_ZERO_MARGIN) {
            builder.include(new LatitudeLongitude(location.latitude, location.longitude));
        }
        WalkingRouteLine walkingRouteLine3 = this.walkingRouteLine;
        if (walkingRouteLine3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walkingRouteLine");
            walkingRouteLine3 = null;
        }
        LatLng location2 = walkingRouteLine3.getTerminal().getLocation();
        if (location2.latitude != TangramUtils.DEFAULT_ZERO_MARGIN && location2.longitude != TangramUtils.DEFAULT_ZERO_MARGIN) {
            builder.include(new LatitudeLongitude(location2.latitude, location2.longitude));
        }
        WalkingRouteLine walkingRouteLine4 = this.walkingRouteLine;
        if (walkingRouteLine4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walkingRouteLine");
        } else {
            walkingRouteLine2 = walkingRouteLine4;
        }
        List<WalkingRouteLine.WalkingStep> allStep = walkingRouteLine2.getAllStep();
        if (allStep != null) {
            Iterator<T> it = allStep.iterator();
            while (it.hasNext()) {
                LatLng location3 = ((WalkingRouteLine.WalkingStep) it.next()).getExit().getLocation();
                if (location3.latitude != TangramUtils.DEFAULT_ZERO_MARGIN && location3.longitude != TangramUtils.DEFAULT_ZERO_MARGIN) {
                    builder.include(new LatitudeLongitude(location3.latitude, location3.longitude));
                }
            }
        }
        getMapProvider().moveCamera(builder.build(), 500);
    }
}
