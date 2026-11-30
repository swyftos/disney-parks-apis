package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter;
import com.disney.wdpro.facilityui.adapters.FacilityBaseHolder;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.databinding.FinderDetailHorizontalListItemBinding;
import com.disney.wdpro.facilityui.fragments.detail.analytics.FinderDetailTrackingParam;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.NearbyFacility;
import com.disney.wdpro.facilityui.model.NearbyInfo;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.views.NearbyItemView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002./BI\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001c\u0010\u0019\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0003H\u0016J(\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%H\u0002J\u001c\u0010&\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010'\u001a\u00020\u0003H\u0016J(\u0010(\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010+\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\u0006\u0010,\u001a\u00020-H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityNearbyDelegateAdapter;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityNearbyDelegateAdapter$HotMerchandiseViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "schedulesAndWaitTimesWrapper", "Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "facetCategoryConfig", "Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;", "time", "Lcom/disney/wdpro/commons/Time;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "geoLocationUtil", "Lcom/disney/shdr/geo_location/GeoLocationUtil;", "<init>", "(Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/shdr/geo_location/GeoLocationUtil;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "viewModel", "buildFinderDetailIntentNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "nearbyFinderItem", FinderDetailFragment.TRACKING_PARAM, "Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailTrackingParam;", "onBindStickyHeaderViewHolder", MapController.ITEM_LAYER_TAG, "navigatorToFinderDetailActivity", "getDescriptionListener", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDescriptionDelegateAdapter$DescriptionWebClickListener;", "analyticsNearbyFacilityEvent", "nearbyFacilityId", "", "HotMerchandiseViewHolder", "FacilityNearbySubListAdapter", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityNearbyDelegateAdapter implements StickyHeaderDelegateAdapter<HotMerchandiseViewHolder, FinderDetailViewModel> {
    private final AnalyticsHelper analyticsHelper;
    private final FacetCategoryConfig facetCategoryConfig;
    private final FacilityLocationRule facilityLocationRule;
    private final FacilityStatusRule facilityStatusRule;
    private final FacilityUIManager facilityUIManager;
    private final GeoLocationUtil geoLocationUtil;
    private final SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;
    private final Time time;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B_\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0006H\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006,"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityNearbyDelegateAdapter$FacilityNearbySubListAdapter;", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseAdapter;", "Lcom/disney/wdpro/facilityui/model/NearbyFacility;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "schedulesAndWaitTimesWrapper", "Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;", "facetCategoryConfig", "Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;", "time", "Lcom/disney/wdpro/commons/Time;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "geoLocationUtil", "Lcom/disney/shdr/geo_location/GeoLocationUtil;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/FacilityNearbyDelegateAdapter;Landroid/content/Context;ILjava/util/List;Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/shdr/geo_location/GeoLocationUtil;)V", "getFacilityLocationRule", "()Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "getFacilityStatusRule", "()Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "getSchedulesAndWaitTimesWrapper", "()Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;", "getFacetCategoryConfig", "()Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;", "getTime", "()Lcom/disney/wdpro/commons/Time;", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "getGeoLocationUtil", "()Lcom/disney/shdr/geo_location/GeoLocationUtil;", "convert", "", "holderFacility", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    final class FacilityNearbySubListAdapter extends FacilityBaseAdapter<NearbyFacility> {
        private final FacetCategoryConfig facetCategoryConfig;
        private final FacilityLocationRule facilityLocationRule;
        private final FacilityStatusRule facilityStatusRule;
        private final FacilityUIManager facilityUIManager;
        private final GeoLocationUtil geoLocationUtil;
        private final SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;
        final /* synthetic */ FacilityNearbyDelegateAdapter this$0;
        private final Time time;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityNearbySubListAdapter(FacilityNearbyDelegateAdapter facilityNearbyDelegateAdapter, Context context, int i, List<NearbyFacility> data, FacilityLocationRule facilityLocationRule, FacilityStatusRule facilityStatusRule, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacetCategoryConfig facetCategoryConfig, Time time, FacilityUIManager facilityUIManager, GeoLocationUtil geoLocationUtil) {
            super(context, i, data);
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(facilityLocationRule, "facilityLocationRule");
            Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
            Intrinsics.checkNotNullParameter(schedulesAndWaitTimesWrapper, "schedulesAndWaitTimesWrapper");
            Intrinsics.checkNotNullParameter(facetCategoryConfig, "facetCategoryConfig");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
            Intrinsics.checkNotNullParameter(geoLocationUtil, "geoLocationUtil");
            this.this$0 = facilityNearbyDelegateAdapter;
            Intrinsics.checkNotNull(context);
            this.facilityLocationRule = facilityLocationRule;
            this.facilityStatusRule = facilityStatusRule;
            this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
            this.facetCategoryConfig = facetCategoryConfig;
            this.time = time;
            this.facilityUIManager = facilityUIManager;
            this.geoLocationUtil = geoLocationUtil;
        }

        @Override // com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter
        public void convert(FacilityBaseHolder holderFacility, int position) {
            Intrinsics.checkNotNullParameter(holderFacility, "holderFacility");
            ((NearbyItemView) holderFacility.itemView.findViewById(R.id.nearbyItemView)).initDataBindingView(getData().get(position), this.facetCategoryConfig, this.facilityLocationRule, this.facilityStatusRule, this.time, this.schedulesAndWaitTimesWrapper, this.facilityUIManager, true, this.geoLocationUtil);
        }

        public final FacetCategoryConfig getFacetCategoryConfig() {
            return this.facetCategoryConfig;
        }

        public final FacilityLocationRule getFacilityLocationRule() {
            return this.facilityLocationRule;
        }

        public final FacilityStatusRule getFacilityStatusRule() {
            return this.facilityStatusRule;
        }

        public final FacilityUIManager getFacilityUIManager() {
            return this.facilityUIManager;
        }

        public final GeoLocationUtil getGeoLocationUtil() {
            return this.geoLocationUtil;
        }

        public final SchedulesAndWaitTimesWrapper getSchedulesAndWaitTimesWrapper() {
            return this.schedulesAndWaitTimesWrapper;
        }

        public final Time getTime() {
            return this.time;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityNearbyDelegateAdapter$HotMerchandiseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailHorizontalListItemBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/FacilityNearbyDelegateAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderDetailHorizontalListItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderDetailHorizontalListItemBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class HotMerchandiseViewHolder extends RecyclerView.ViewHolder {
        private final FinderDetailHorizontalListItemBinding binding;
        final /* synthetic */ FacilityNearbyDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HotMerchandiseViewHolder(FacilityNearbyDelegateAdapter facilityNearbyDelegateAdapter, FinderDetailHorizontalListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = facilityNearbyDelegateAdapter;
            this.binding = binding;
        }

        public final FinderDetailHorizontalListItemBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public FacilityNearbyDelegateAdapter(FacilityLocationRule facilityLocationRule, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityStatusRule facilityStatusRule, FacetCategoryConfig facetCategoryConfig, Time time, FacilityUIManager facilityUIManager, AnalyticsHelper analyticsHelper, GeoLocationUtil geoLocationUtil) {
        Intrinsics.checkNotNullParameter(facilityLocationRule, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(schedulesAndWaitTimesWrapper, "schedulesAndWaitTimesWrapper");
        Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(facetCategoryConfig, "facetCategoryConfig");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(geoLocationUtil, "geoLocationUtil");
        this.facilityLocationRule = facilityLocationRule;
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
        this.facilityStatusRule = facilityStatusRule;
        this.facetCategoryConfig = facetCategoryConfig;
        this.time = time;
        this.facilityUIManager = facilityUIManager;
        this.analyticsHelper = analyticsHelper;
        this.geoLocationUtil = geoLocationUtil;
    }

    private final void analyticsNearbyFacilityEvent(FinderItem finderItem, String nearbyFacilityId) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type));
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type2, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_DETAIL_NEARBY_FACILITY_EVENT, entryImmutableEntry, entryImmutableEntry2, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2)), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getType().getType())), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_CLICKED_FACILITY_ID, FacilityAnalyticsHelperUtilsKt.splitFacilityId(nearbyFacilityId)));
    }

    private final IntentNavigationEntry buildFinderDetailIntentNavigationEntry(Context context, FinderItem finderItem, FinderItem nearbyFinderItem, FinderDetailTrackingParam trackingParam) {
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailsActivity.createDummyTypeIntentForFacility(context, nearbyFinderItem, null, FinderAnalyticsConstants.NAVIGATION_NEARBY_TO_FINDER_DETAIL, FinderAnalyticsConstants.NAVIGATION_NEARBY_TO_FINDER_DETAIL, false)).withAnimations(new SlidingFromRightAnimation())).build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
        return intentNavigationEntryBuild;
    }

    private final FacilityDescriptionDelegateAdapter.DescriptionWebClickListener getDescriptionListener(Context context) {
        boolean z = context instanceof FacilityDescriptionDelegateAdapter.DescriptionWebClickListener;
        Object baseContext = context;
        if (!z && (context instanceof ContextWrapper)) {
            baseContext = context;
            baseContext = ((ContextWrapper) context).getBaseContext();
        }
        baseContext = context;
        return (FacilityDescriptionDelegateAdapter.DescriptionWebClickListener) baseContext;
    }

    private final void navigatorToFinderDetailActivity(Context context, FinderItem finderItem, FinderItem nearbyFinderItem, FinderDetailTrackingParam trackingParam) {
        FacilityDescriptionDelegateAdapter.DescriptionWebClickListener descriptionListener = getDescriptionListener(context);
        if (descriptionListener != null) {
            descriptionListener.onDescriptionClicked(buildFinderDetailIntentNavigationEntry(context, finderItem, nearbyFinderItem, trackingParam));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$4$lambda$2(int i) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$4$lambda$3(FacilityNearbySubListAdapter facilityNearbySubListAdapter, List list, FacilityNearbyDelegateAdapter facilityNearbyDelegateAdapter, HotMerchandiseViewHolder hotMerchandiseViewHolder, FinderDetailViewModel finderDetailViewModel, int i) {
        FinderItem finderItem = facilityNearbySubListAdapter.getFacilityUIManager().getFinderItem(((NearbyFacility) list.get(i)).getFacilityId());
        if (finderItem != null) {
            Context context = hotMerchandiseViewHolder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FinderItem finderItem2 = finderDetailViewModel.getFinderItem();
            Intrinsics.checkNotNullExpressionValue(finderItem2, "getFinderItem(...)");
            FinderDetailTrackingParam finderDetailTrackingParam = finderDetailViewModel.getFinderDetailTrackingParam();
            Intrinsics.checkNotNullExpressionValue(finderDetailTrackingParam, "getFinderDetailTrackingParam(...)");
            facilityNearbyDelegateAdapter.navigatorToFinderDetailActivity(context, finderItem2, finderItem, finderDetailTrackingParam);
            FinderItem finderItem3 = finderDetailViewModel.getFinderItem();
            Intrinsics.checkNotNullExpressionValue(finderItem3, "getFinderItem(...)");
            String id = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            facilityNearbyDelegateAdapter.analyticsNearbyFacilityEvent(finderItem3, id);
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(HotMerchandiseViewHolder holder, FinderDetailViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        onBindViewHolder(holder, item);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(final HotMerchandiseViewHolder holder, final FinderDetailViewModel viewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (viewModel.getFinderDetailModel().getNearbyInfo() == null || CollectionsUtils.isNullOrEmpty(viewModel.getFinderDetailModel().getNearbyInfo().getFacilities())) {
            return;
        }
        NearbyInfo nearbyInfo = viewModel.getFinderDetailModel().getNearbyInfo();
        Intrinsics.checkNotNullExpressionValue(nearbyInfo, "getNearbyInfo(...)");
        String title = nearbyInfo.getTitle();
        if (title != null) {
            holder.getBinding().titleBar.setTitleText(title);
        }
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        List<NearbyFacility> facilities = nearbyInfo.getFacilities();
        Intrinsics.checkNotNull(facilities);
        List<NearbyFacility> listFilterNearbyFacilitiesWithRemoteConfig = finderUtils.filterNearbyFacilitiesWithRemoteConfig(context, facilities);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNearbyFacilitiesWithRemoteConfig) {
            if (this.facilityUIManager.getFinderItem(((NearbyFacility) obj).getFacilityId()) != null) {
                arrayList.add(obj);
            }
        }
        final List listAsMutableList = TypeIntrinsics.asMutableList(arrayList);
        final FacilityNearbySubListAdapter facilityNearbySubListAdapter = new FacilityNearbySubListAdapter(this, holder.itemView.getContext(), R.layout.finder_detail_nearby_item_layout, listAsMutableList, this.facilityLocationRule, this.facilityStatusRule, this.schedulesAndWaitTimesWrapper, this.facetCategoryConfig, this.time, this.facilityUIManager, this.geoLocationUtil);
        holder.getBinding().recyclerView.setAdapter(facilityNearbySubListAdapter);
        holder.getBinding().recyclerView.setNestedScrollingEnabled(false);
        facilityNearbySubListAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityNearbyDelegateAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(FacilityNearbyDelegateAdapter.onBindViewHolder$lambda$4$lambda$2(((Integer) obj2).intValue()));
            }
        });
        facilityNearbySubListAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityNearbyDelegateAdapter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return FacilityNearbyDelegateAdapter.onBindViewHolder$lambda$4$lambda$3(facilityNearbySubListAdapter, listAsMutableList, this, holder, viewModel, ((Integer) obj2).intValue());
            }
        });
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public HotMerchandiseViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderDetailHorizontalListItemBinding finderDetailHorizontalListItemBindingInflate = FinderDetailHorizontalListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderDetailHorizontalListItemBindingInflate, "inflate(...)");
        return new HotMerchandiseViewHolder(this, finderDetailHorizontalListItemBindingInflate);
    }
}
