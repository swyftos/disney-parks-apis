package com.disney.wdpro.facilityui.fragments.hotPage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.CommonsMapConfiguration;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.views.WrapContentLinearLayoutManager;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 92\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J&\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020.H\u0002J\"\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010,H\u0002J\"\u00105\u001a\u0002062\u0006\u00100\u001a\u0002012\u0006\u00107\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u00010,H\u0002J\u0010\u00108\u001a\u00020\"2\u0006\u00107\u001a\u00020 H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/hotPage/HotPageListFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "setFacilityUIManager", "(Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;)V", "geoLocationUtil", "Lcom/disney/shdr/geo_location/GeoLocationUtil;", "getGeoLocationUtil", "()Lcom/disney/shdr/geo_location/GeoLocationUtil;", "setGeoLocationUtil", "(Lcom/disney/shdr/geo_location/GeoLocationUtil;)V", "mapConfiguration", "Lcom/disney/wdpro/commons/CommonsMapConfiguration;", "getMapConfiguration", "()Lcom/disney/wdpro/commons/CommonsMapConfiguration;", "setMapConfiguration", "(Lcom/disney/wdpro/commons/CommonsMapConfiguration;)V", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/LocationMonitor;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/LocationMonitor;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/LocationMonitor;)V", "facilityCategoryDTO", "Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;", "finderItemList", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "getAnalyticsPageName", "", "getFinderItems", "", "navigatorToFinderDetailActivity", "context", "Landroid/content/Context;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "categoryKey", "buildFinderDetailIntentNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "finderItem", "trackRecycleViewItemClickEvent", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HotPageListFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FacilityCategoryDTO facilityCategoryDTO;

    @Inject
    public FacilityUIManager facilityUIManager;
    private List<FinderItem> finderItemList;

    @Inject
    public GeoLocationUtil geoLocationUtil;

    @Inject
    public LocationMonitor locationMonitor;

    @Inject
    public CommonsMapConfiguration mapConfiguration;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/hotPage/HotPageListFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/facilityui/fragments/hotPage/HotPageListFragment;", "facilityCategoryDTO", "Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HotPageListFragment newInstance(FacilityCategoryDTO facilityCategoryDTO) {
            HotPageListFragment hotPageListFragment = new HotPageListFragment();
            hotPageListFragment.facilityCategoryDTO = facilityCategoryDTO;
            return hotPageListFragment;
        }
    }

    private final IntentNavigationEntry buildFinderDetailIntentNavigationEntry(Context context, FinderItem finderItem, String categoryKey) {
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailsActivity.createDummyTypeIntentForFacility(context, finderItem, categoryKey, FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, FinderAnalyticsConstants.NAVIGATION_PROMO_TO_FINDER_DETAIL, true)).withAnimations(new SlidingFromRightAnimation())).build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
        return intentNavigationEntryBuild;
    }

    private final boolean getFinderItems() {
        List<FinderItem> finderItemsFacilityTypeByFacilityIds;
        FacilityCategoryDTO facilityCategoryDTO = this.facilityCategoryDTO;
        if (facilityCategoryDTO != null) {
            if (!TextUtils.isEmpty(facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null)) {
                FacilityCategoryDTO facilityCategoryDTO2 = this.facilityCategoryDTO;
                if (StringsKt.equals(facilityCategoryDTO2 != null ? facilityCategoryDTO2.getKey() : null, FacilityConstantsKt.PHOTO_PASS, true)) {
                    finderItemsFacilityTypeByFacilityIds = getFacilityUIManager().lookupPhotoPassesFacilityType(null);
                } else {
                    FacilityCategoryDTO facilityCategoryDTO3 = this.facilityCategoryDTO;
                    if (StringsKt.equals(facilityCategoryDTO3 != null ? facilityCategoryDTO3.getKey() : null, FacilityConstantsKt.REST_ROOM, true)) {
                        finderItemsFacilityTypeByFacilityIds = getFacilityUIManager().lookupRestroomsFacilityType(null);
                    } else {
                        FacilityUIManager facilityUIManager = getFacilityUIManager();
                        FacilityCategoryDTO facilityCategoryDTO4 = this.facilityCategoryDTO;
                        finderItemsFacilityTypeByFacilityIds = facilityUIManager.getFinderItemsFacilityTypeByFacilityIds(facilityCategoryDTO4 != null ? facilityCategoryDTO4.getKey() : null);
                    }
                }
                this.finderItemList = finderItemsFacilityTypeByFacilityIds;
                return finderItemsFacilityTypeByFacilityIds == null || !finderItemsFacilityTypeByFacilityIds.isEmpty();
            }
        }
        return false;
    }

    private final void navigatorToFinderDetailActivity(Context context, int position, String categoryKey) {
        FinderItem finderItem;
        List<FinderItem> list = this.finderItemList;
        if (list == null || (finderItem = list.get(position)) == null) {
            return;
        }
        trackRecycleViewItemClickEvent(finderItem);
        ComponentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
        ((NavigationExecutor) activity).navigate(null, buildFinderDetailIntentNavigationEntry(context, finderItem, categoryKey));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateView$lambda$3$lambda$0(int i) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$3$lambda$2(final HotPageListFragment hotPageListFragment, final int i) {
        if (AccessibilityUtil.getInstance(hotPageListFragment.requireContext()).isAccessibilityService()) {
            AccessibilityUtil.getInstance(hotPageListFragment.requireContext()).showAccessibilityDialog(hotPageListFragment.requireContext(), new AccessibilityUtil.DialogButtonCallback() { // from class: com.disney.wdpro.facilityui.fragments.hotPage.HotPageListFragment$$ExternalSyntheticLambda2
                @Override // com.disney.wdpro.support.util.AccessibilityUtil.DialogButtonCallback
                public final void onNegativeButtonClick() {
                    HotPageListFragment.onCreateView$lambda$3$lambda$2$lambda$1(this.f$0, i);
                }
            });
        } else {
            Context contextRequireContext = hotPageListFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            FacilityCategoryDTO facilityCategoryDTO = hotPageListFragment.facilityCategoryDTO;
            hotPageListFragment.navigatorToFinderDetailActivity(contextRequireContext, i, facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$3$lambda$2$lambda$1(HotPageListFragment hotPageListFragment, int i) {
        Context contextRequireContext = hotPageListFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FacilityCategoryDTO facilityCategoryDTO = hotPageListFragment.facilityCategoryDTO;
        hotPageListFragment.navigatorToFinderDetailActivity(contextRequireContext, i, facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null);
    }

    private final void trackRecycleViewItemClickEvent(FinderItem finderItem) {
        String name;
        String strSplitFacilityId;
        HashMap map = new HashMap();
        map.put("screen_type", FinderAnalyticsConstants.FINDER_BEST_SELLER_SCREEN_TYPE);
        map.put("page_name", FinderAnalyticsConstants.FINDER_BEST_SELLER_PAGE_NAME);
        FacilityCategoryDTO facilityCategoryDTO = this.facilityCategoryDTO;
        if (facilityCategoryDTO == null || (name = facilityCategoryDTO.getName()) == null) {
            name = "";
        }
        map.put(FinderAnalyticsConstants.FINDER_BEST_SELLER_KEY_CATEGORY, name);
        if (TextUtils.isEmpty(finderItem.getId())) {
            strSplitFacilityId = "";
        } else {
            String id = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            strSplitFacilityId = FacilityAnalyticsHelperUtilsKt.splitFacilityId(id);
        }
        map.put("facility_id", strSplitFacilityId);
        map.put("entity_type", FacilityAnalyticsHelperUtilsKt.formatEntityType(finderItem.getType().getType()));
        map.put("product_name", TextUtils.isEmpty(finderItem.getFacility().getName()) ? "" : finderItem.getFacility().getName());
        this.analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_BEST_SELLER_EVENT_CLICK, map);
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final FacilityUIManager getFacilityUIManager() {
        FacilityUIManager facilityUIManager = this.facilityUIManager;
        if (facilityUIManager != null) {
            return facilityUIManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityUIManager");
        return null;
    }

    public final GeoLocationUtil getGeoLocationUtil() {
        GeoLocationUtil geoLocationUtil = this.geoLocationUtil;
        if (geoLocationUtil != null) {
            return geoLocationUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("geoLocationUtil");
        return null;
    }

    public final LocationMonitor getLocationMonitor() {
        LocationMonitor locationMonitor = this.locationMonitor;
        if (locationMonitor != null) {
            return locationMonitor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
        return null;
    }

    public final CommonsMapConfiguration getMapConfiguration() {
        CommonsMapConfiguration commonsMapConfiguration = this.mapConfiguration;
        if (commonsMapConfiguration != null) {
            return commonsMapConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapConfiguration");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((FacilityUIComponentProvider) application).getFacilityUiComponent().inject(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_hot_page_list, container, false);
        if (!getFinderItems()) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.hotPageListRecycleView);
        recyclerView.setLayoutManager(new WrapContentLinearLayoutManager(inflater.getContext()));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        int i = R.layout.item_hot_page_list;
        List<FinderItem> list = this.finderItemList;
        Intrinsics.checkNotNull(list);
        HotPageListAdapter hotPageListAdapter = new HotPageListAdapter(contextRequireContext, i, list, getFacilityUIManager(), getGeoLocationUtil(), getMapConfiguration(), getLocationMonitor());
        recyclerView.setAdapter(hotPageListAdapter);
        hotPageListAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.hotPage.HotPageListFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(HotPageListFragment.onCreateView$lambda$3$lambda$0(((Integer) obj).intValue()));
            }
        });
        hotPageListAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.hotPage.HotPageListFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotPageListFragment.onCreateView$lambda$3$lambda$2(this.f$0, ((Integer) obj).intValue());
            }
        });
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    public final void setFacilityUIManager(FacilityUIManager facilityUIManager) {
        Intrinsics.checkNotNullParameter(facilityUIManager, "<set-?>");
        this.facilityUIManager = facilityUIManager;
    }

    public final void setGeoLocationUtil(GeoLocationUtil geoLocationUtil) {
        Intrinsics.checkNotNullParameter(geoLocationUtil, "<set-?>");
        this.geoLocationUtil = geoLocationUtil;
    }

    public final void setLocationMonitor(LocationMonitor locationMonitor) {
        Intrinsics.checkNotNullParameter(locationMonitor, "<set-?>");
        this.locationMonitor = locationMonitor;
    }

    public final void setMapConfiguration(CommonsMapConfiguration commonsMapConfiguration) {
        Intrinsics.checkNotNullParameter(commonsMapConfiguration, "<set-?>");
        this.mapConfiguration = commonsMapConfiguration;
    }
}
