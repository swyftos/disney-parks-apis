package com.disney.wdpro.recommender.ui.itinerary;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.ItineraryActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.ItineraryParkHeaderBinding;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 A2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003BCAB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006D"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryParkHeaderAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryParkHeaderAdapter$ItineraryParkHeaderAdapterViewHolder;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryParkHeaderAdapter$ItineraryParkHeaderAdapterViewType;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "itineraryActions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;)V", "holder", "", "fullFacilityId", "Ljava/util/Date;", "selectedDate", "", "setHours", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryParkHeaderAdapter$ItineraryParkHeaderAdapterViewHolder;Ljava/lang/String;Ljava/util/Date;)V", ScanAndGoApiPathConstants.PATH_ITEM, "setDirections", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryParkHeaderAdapter$ItineraryParkHeaderAdapterViewHolder;Ljava/lang/String;Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryParkHeaderAdapter$ItineraryParkHeaderAdapterViewType;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryParkHeaderAdapter$ItineraryParkHeaderAdapterViewHolder;", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryParkHeaderAdapter$ItineraryParkHeaderAdapterViewHolder;Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryParkHeaderAdapter$ItineraryParkHeaderAdapterViewType;)V", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "getItineraryActions", "()Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "itineraryAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "getItineraryAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "setItineraryAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "onboardingViewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "getOnboardingViewModel$recommender_lib_release", "()Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "setOnboardingViewModel$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;)V", "Companion", "ItineraryParkHeaderAdapterViewType", "ItineraryParkHeaderAdapterViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ItineraryParkHeaderAdapter implements com.disney.wdpro.commons.adapter.c<ItineraryParkHeaderAdapterViewHolder, ItineraryParkHeaderAdapterViewType> {

    @NotNull
    private static final String ENTITY_THEME_PARK_SUFFIX = "entityType=theme-park";
    public static final int ITINERARY_PARK_HEADER_VIEW_TYPE = 1030;

    @NotNull
    private static final String ITINERARY_SUMMARY_HOURS_UNAVAILABLE = "Currently Unavailable";

    @Inject
    public FacilityManager facilityManager;

    @NotNull
    private final ItineraryActions itineraryActions;

    @Inject
    public ItineraryAnalytics itineraryAnalytics;

    @Inject
    public OldOnboardingViewModel onboardingViewModel;

    @Inject
    public PicassoUtils picassoUtils;

    @Inject
    public RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryParkHeaderAdapter$ItineraryParkHeaderAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItineraryParkHeaderBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryParkHeaderBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryParkHeaderBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryParkHeaderBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ItineraryParkHeaderAdapterViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryParkHeaderBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItineraryParkHeaderAdapterViewHolder(@NotNull ItineraryParkHeaderBinding itineraryParkHeaderBinding) {
            super(itineraryParkHeaderBinding.getRoot());
            Intrinsics.checkNotNullParameter(itineraryParkHeaderBinding, "binding");
            this.binding = itineraryParkHeaderBinding;
        }

        @NotNull
        public final ItineraryParkHeaderBinding getBinding() {
            return this.binding;
        }
    }

    public ItineraryParkHeaderAdapter(@NotNull Context context, @NotNull ItineraryActions itineraryActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itineraryActions, "itineraryActions");
        this.itineraryActions = itineraryActions;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    private final void setDirections(ItineraryParkHeaderAdapterViewHolder holder, final String fullFacilityId, final ItineraryParkHeaderAdapterViewType item) {
        holder.getBinding().itinParkHeaderGetDirections.setText(getRecommenderThemer().getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription));
        holder.getBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.itinerary.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItineraryParkHeaderAdapter.setDirections$lambda$0(this.a, fullFacilityId, item, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDirections$lambda$0(ItineraryParkHeaderAdapter itineraryParkHeaderAdapter, String str, ItineraryParkHeaderAdapterViewType itineraryParkHeaderAdapterViewType, View view) {
        itineraryParkHeaderAdapter.itineraryActions.getDirectionsTo(str);
        Facility planFacility = itineraryParkHeaderAdapterViewType.getPlanFacility();
        if (planFacility != null) {
            Integer slist1Order = itineraryParkHeaderAdapterViewType.getSlist1Order();
            if (slist1Order != null) {
                int iIntValue = slist1Order.intValue();
                SList1.Builder builder = itineraryParkHeaderAdapterViewType.get_analyticsSList1Builder();
                if (builder != null) {
                    builder.order(Integer.valueOf(iIntValue));
                }
            }
            itineraryParkHeaderAdapter.getItineraryAnalytics().trackLocationChangeGetDirections(str, planFacility, itineraryParkHeaderAdapterViewType.get_analyticsSList1Builder(), itineraryParkHeaderAdapterViewType.get_analyticsProductString());
        }
    }

    private final void setHours(ItineraryParkHeaderAdapterViewHolder holder, String fullFacilityId, Date selectedDate) {
        HashMap parkStartAndEndTimesByFacilityAndScheduleType$default;
        if (!StringsKt.contains(fullFacilityId, ENTITY_THEME_PARK_SUFFIX, true)) {
            holder.getBinding().itinParkHeaderHoursTitle.setVisibility(8);
            holder.getBinding().itinParkHeaderHours.setVisibility(8);
            return;
        }
        holder.getBinding().itinParkHeaderHoursTitle.setText(getRecommenderThemer().getString(MerlinStringType.ItineraryParkHoursDescription));
        holder.getBinding().itinParkHeaderHours.setText(ITINERARY_SUMMARY_HOURS_UNAVAILABLE);
        if (selectedDate == null || (parkStartAndEndTimesByFacilityAndScheduleType$default = FacilityManager.getParkStartAndEndTimesByFacilityAndScheduleType$default(getFacilityManager(), selectedDate, fullFacilityId, (Schedule.ScheduleType) null, 4, (Object) null)) == null) {
            return;
        }
        holder.getBinding().itinParkHeaderHours.setText(StringsKt.replace$default(String.valueOf(parkStartAndEndTimesByFacilityAndScheduleType$default.get("parkHours")), " - ", " to ", false, 4, (Object) null));
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    @NotNull
    public final ItineraryActions getItineraryActions() {
        return this.itineraryActions;
    }

    @NotNull
    public final ItineraryAnalytics getItineraryAnalytics() {
        ItineraryAnalytics itineraryAnalytics = this.itineraryAnalytics;
        if (itineraryAnalytics != null) {
            return itineraryAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itineraryAnalytics");
        return null;
    }

    @NotNull
    public final OldOnboardingViewModel getOnboardingViewModel$recommender_lib_release() {
        OldOnboardingViewModel oldOnboardingViewModel = this.onboardingViewModel;
        if (oldOnboardingViewModel != null) {
            return oldOnboardingViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onboardingViewModel");
        return null;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        PicassoUtils picassoUtils = this.picassoUtils;
        if (picassoUtils != null) {
            return picassoUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
        return null;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setItineraryAnalytics(@NotNull ItineraryAnalytics itineraryAnalytics) {
        Intrinsics.checkNotNullParameter(itineraryAnalytics, "<set-?>");
        this.itineraryAnalytics = itineraryAnalytics;
    }

    public final void setOnboardingViewModel$recommender_lib_release(@NotNull OldOnboardingViewModel oldOnboardingViewModel) {
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "<set-?>");
        this.onboardingViewModel = oldOnboardingViewModel;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    @NotNull
    public ItineraryParkHeaderAdapterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItineraryParkHeaderBinding itineraryParkHeaderBindingInflate = ItineraryParkHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itineraryParkHeaderBindingInflate, "inflate(...)");
        return new ItineraryParkHeaderAdapterViewHolder(itineraryParkHeaderBindingInflate);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0136  */
    public void onBindViewHolder(@NotNull ItineraryParkHeaderAdapterViewHolder holder, @NotNull ItineraryParkHeaderAdapterViewType item) {
        String string;
        String locationId;
        String ancestorName;
        List listSplit$default;
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        String locationId2 = item.getLocationId();
        String str2 = null;
        ItineraryParkHeaderData itineraryParkHeader = (locationId2 == null || (listSplit$default = StringsKt.split$default(locationId2, new String[]{ScanAndGoConstantsKt.SEMI_COLON_CHARACTER}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt.firstOrNull(listSplit$default)) == null) ? null : getRecommenderThemer().getItineraryParkHeader(str);
        if (itineraryParkHeader == null) {
            itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader("resorts");
        }
        holder.getBinding().itinParkDate.setText(getRecommenderThemer().getString(MerlinStringType.ItinerarySwitchParkDescription));
        if (itineraryParkHeader != null) {
            TextView textView = holder.getBinding().itinParkHeaderParkName;
            String parkName = itineraryParkHeader.getParkName();
            if (parkName != null && parkName.length() != 0) {
                ancestorName = itineraryParkHeader.getParkName();
            } else {
                ancestorName = item.getAncestorName();
            }
            textView.setText(ancestorName);
            PicassoUtils picassoUtils = getPicassoUtils();
            String imageUrl = getRecommenderThemer().getImageUrl(itineraryParkHeader.getLocationIcon());
            ImageView imageView = holder.getBinding().itinParkHeaderImage;
            Intrinsics.checkNotNullExpressionValue(imageView, "itinParkHeaderImage");
            picassoUtils.loadImage(imageUrl, imageView, null);
        }
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("text", ((Object) holder.getBinding().itinParkDate.getText()) + " " + ((Object) holder.getBinding().itinParkHeaderParkName.getText())), TuplesKt.to("numPlans", Integer.valueOf(item.getPlanCount()))});
        if (item.getPlanCount() == 1) {
            string = getRecommenderThemer().getString(MerlinStringType.ItineraryAccessibilityTransitionHeaderSingle, mapMapOf);
        } else {
            string = getRecommenderThemer().getString(MerlinStringType.ItineraryAccessibilityTransitionHeader, mapMapOf);
        }
        holder.getBinding().getRoot().setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityHeading, MapsKt.mapOf(TuplesKt.to("text", string))));
        Facility planFacility = item.getPlanFacility();
        if (planFacility != null) {
            locationId = planFacility.getAncestorThemeParkId();
            if (locationId == null && (locationId = planFacility.getAncestorEntertainmentVenueId()) == null) {
                locationId = planFacility.getAncestorResortId();
            }
            if (locationId != null) {
                if (!StringsKt.contains$default(locationId, "resorts", false, 2, (Object) null)) {
                    setHours(holder, locationId, item.getSelectedDate());
                }
            } else {
                locationId = item.getLocationId();
                Intrinsics.checkNotNull(locationId);
            }
        } else {
            locationId = item.getLocationId();
            Intrinsics.checkNotNull(locationId);
        }
        if (item.getDestinationCode() == DestinationCode.WDW) {
            if (locationId == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fullFacilityId");
            } else {
                str2 = locationId;
            }
            setDirections(holder, str2, item);
        }
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\n\u0010<\u001a\u0004\u0018\u00010.H\u0002J\n\u0010=\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010>\u001a\u00020\u0006H\u0016J\u0010\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0001H\u0016J\u0010\u0010B\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0001H\u0016J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0006HÆ\u0003J\t\u0010F\u001a\u00020\bHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0017\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\t\u0010J\u001a\u00020\u0010HÆ\u0003J\t\u0010K\u001a\u00020\u0012HÆ\u0003J\t\u0010L\u001a\u00020\u0014HÆ\u0003J\u0083\u0001\u0010M\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0013\u0010N\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010OHÖ\u0003J\t\u0010P\u001a\u00020\u0006HÖ\u0001J\t\u0010Q\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00101\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0013\u00107\u001a\u0004\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b8\u00109R\u0013\u0010:\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b;\u0010\u0018¨\u0006R"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryParkHeaderAdapter$ItineraryParkHeaderAdapterViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "locationId", "", "ancestorName", "planCount", "", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "planFacility", "Lcom/disney/wdpro/facility/model/Facility;", "selectedDate", "Ljava/util/Date;", "locationDestinationItemAnalytics", "", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "onboardingViewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "analyticsUtils", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Date;Ljava/util/Map;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;)V", "getLocationId", "()Ljava/lang/String;", "setLocationId", "(Ljava/lang/String;)V", "getAncestorName", "setAncestorName", "getPlanCount", "()I", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "getPlanFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "getSelectedDate", "()Ljava/util/Date;", "getLocationDestinationItemAnalytics", "()Ljava/util/Map;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getOnboardingViewModel", "()Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "getAnalyticsUtils", "()Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "_analyticsSList1Builder", "Lcom/disney/wdpro/recommender/core/model/SList1$Builder;", "_analyticsProductString", "partyMakeup", "slist1Order", "getSlist1Order", "()Ljava/lang/Integer;", "setSlist1Order", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "analyticsSList1Builder", "getAnalyticsSList1Builder", "()Lcom/disney/wdpro/recommender/core/model/SList1$Builder;", "analyticsProductString", "getAnalyticsProductString", "generateSList1Builder", "generateProductString", "getViewType", "compareContentTo", "", "other", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ItineraryParkHeaderAdapterViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @Nullable
        private String _analyticsProductString;

        @Nullable
        private SList1.Builder _analyticsSList1Builder;

        @NotNull
        private final AnalyticsUtils analyticsUtils;

        @Nullable
        private String ancestorName;

        @NotNull
        private final DestinationCode destinationCode;

        @Nullable
        private final Map<String, String> locationDestinationItemAnalytics;

        @Nullable
        private String locationId;

        @NotNull
        private final OldOnboardingViewModel onboardingViewModel;

        @Nullable
        private String partyMakeup;
        private final int planCount;

        @Nullable
        private final Facility planFacility;

        @NotNull
        private final RecommenderThemer recommenderThemer;

        @Nullable
        private final Date selectedDate;

        @Nullable
        private Integer slist1Order;

        public ItineraryParkHeaderAdapterViewType(@Nullable String str, @Nullable String str2, int i, @NotNull DestinationCode destinationCode, @Nullable Facility facility, @Nullable Date date, @Nullable Map<String, String> map, @NotNull RecommenderThemer recommenderThemer, @NotNull OldOnboardingViewModel oldOnboardingViewModel, @NotNull AnalyticsUtils analyticsUtils) {
            Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
            Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
            Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "onboardingViewModel");
            Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
            this.locationId = str;
            this.ancestorName = str2;
            this.planCount = i;
            this.destinationCode = destinationCode;
            this.planFacility = facility;
            this.selectedDate = date;
            this.locationDestinationItemAnalytics = map;
            this.recommenderThemer = recommenderThemer;
            this.onboardingViewModel = oldOnboardingViewModel;
            this.analyticsUtils = analyticsUtils;
            this._analyticsSList1Builder = generateSList1Builder();
            this._analyticsProductString = generateProductString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ItineraryParkHeaderAdapterViewType copy$default(ItineraryParkHeaderAdapterViewType itineraryParkHeaderAdapterViewType, String str, String str2, int i, DestinationCode destinationCode, Facility facility, Date date, Map map, RecommenderThemer recommenderThemer, OldOnboardingViewModel oldOnboardingViewModel, AnalyticsUtils analyticsUtils, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = itineraryParkHeaderAdapterViewType.locationId;
            }
            if ((i2 & 2) != 0) {
                str2 = itineraryParkHeaderAdapterViewType.ancestorName;
            }
            if ((i2 & 4) != 0) {
                i = itineraryParkHeaderAdapterViewType.planCount;
            }
            if ((i2 & 8) != 0) {
                destinationCode = itineraryParkHeaderAdapterViewType.destinationCode;
            }
            if ((i2 & 16) != 0) {
                facility = itineraryParkHeaderAdapterViewType.planFacility;
            }
            if ((i2 & 32) != 0) {
                date = itineraryParkHeaderAdapterViewType.selectedDate;
            }
            if ((i2 & 64) != 0) {
                map = itineraryParkHeaderAdapterViewType.locationDestinationItemAnalytics;
            }
            if ((i2 & 128) != 0) {
                recommenderThemer = itineraryParkHeaderAdapterViewType.recommenderThemer;
            }
            if ((i2 & 256) != 0) {
                oldOnboardingViewModel = itineraryParkHeaderAdapterViewType.onboardingViewModel;
            }
            if ((i2 & 512) != 0) {
                analyticsUtils = itineraryParkHeaderAdapterViewType.analyticsUtils;
            }
            OldOnboardingViewModel oldOnboardingViewModel2 = oldOnboardingViewModel;
            AnalyticsUtils analyticsUtils2 = analyticsUtils;
            Map map2 = map;
            RecommenderThemer recommenderThemer2 = recommenderThemer;
            Facility facility2 = facility;
            Date date2 = date;
            return itineraryParkHeaderAdapterViewType.copy(str, str2, i, destinationCode, facility2, date2, map2, recommenderThemer2, oldOnboardingViewModel2, analyticsUtils2);
        }

        private final String generateProductString() {
            List listSplit$default;
            String str = this.partyMakeup;
            Object obj = (str == null || (listSplit$default = StringsKt.split$default(str, new char[]{'|'}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.firstOrNull(listSplit$default);
            String str2 = this.locationId;
            if (obj == null) {
                obj = 0;
            }
            return "loc;" + str2 + ScanAndGoConstantsKt.SEMI_COLON_CHARACTER + obj + ";0;event140=1";
        }

        private final SList1.Builder generateSList1Builder() {
            String str;
            List listSplit$default;
            String str2;
            String str3 = this.locationId;
            if (((str3 == null || (listSplit$default = StringsKt.split$default(str3, new String[]{ScanAndGoConstantsKt.SEMI_COLON_CHARACTER}, false, 0, 6, (Object) null)) == null || (str2 = (String) CollectionsKt.firstOrNull(listSplit$default)) == null) ? null : this.recommenderThemer.getItineraryParkHeader(str2)) == null) {
                this.recommenderThemer.getItineraryParkHeader("resorts");
            }
            SList1.Builder builderSection = new SList1.Builder().type(SList1.ItinerarySListType.LOC.getValue()).moduleTitle(this.recommenderThemer.getString(MerlinStringType.ItinerarySwitchParkDescription)).subOrder(1).oneSourceId(this.locationId).section("Location");
            Map<String, String> map = this.locationDestinationItemAnalytics;
            SList1.Builder builderSearchTime = builderSection.searchTime(map != null ? map.get("search.time") : null);
            Map<String, String> map2 = this.locationDestinationItemAnalytics;
            SList1.Builder builderBookedEntitlementStatus = builderSearchTime.timeWindow((map2 == null || (str = map2.get("search.window")) == null) ? null : StringsKt.toIntOrNull(str)).mustDo("N").bookedEntitlementStatus("N");
            String sListPartyInfo = this.analyticsUtils.formatSListPartyInfo(this.onboardingViewModel.getCurrentGuestsForAnalytics$recommender_lib_release(), OldOnboardingViewModel.getPrimaryGuestId$default(this.onboardingViewModel, (List) null, 1, (Object) null));
            this.partyMakeup = sListPartyInfo;
            builderBookedEntitlementStatus.partySizeMakeupData(sListPartyInfo);
            return builderBookedEntitlementStatus;
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof ItineraryParkHeaderAdapterViewType) && Intrinsics.areEqual(this, other);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLocationId() {
            return this.locationId;
        }

        @NotNull
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final AnalyticsUtils getAnalyticsUtils() {
            return this.analyticsUtils;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAncestorName() {
            return this.ancestorName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getPlanCount() {
            return this.planCount;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final DestinationCode getDestinationCode() {
            return this.destinationCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Facility getPlanFacility() {
            return this.planFacility;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Date getSelectedDate() {
            return this.selectedDate;
        }

        @Nullable
        public final Map<String, String> component7() {
            return this.locationDestinationItemAnalytics;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final RecommenderThemer getRecommenderThemer() {
            return this.recommenderThemer;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final OldOnboardingViewModel getOnboardingViewModel() {
            return this.onboardingViewModel;
        }

        @NotNull
        public final ItineraryParkHeaderAdapterViewType copy(@Nullable String locationId, @Nullable String ancestorName, int planCount, @NotNull DestinationCode destinationCode, @Nullable Facility planFacility, @Nullable Date selectedDate, @Nullable Map<String, String> locationDestinationItemAnalytics, @NotNull RecommenderThemer recommenderThemer, @NotNull OldOnboardingViewModel onboardingViewModel, @NotNull AnalyticsUtils analyticsUtils) {
            Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
            Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
            Intrinsics.checkNotNullParameter(onboardingViewModel, "onboardingViewModel");
            Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
            return new ItineraryParkHeaderAdapterViewType(locationId, ancestorName, planCount, destinationCode, planFacility, selectedDate, locationDestinationItemAnalytics, recommenderThemer, onboardingViewModel, analyticsUtils);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItineraryParkHeaderAdapterViewType)) {
                return false;
            }
            ItineraryParkHeaderAdapterViewType itineraryParkHeaderAdapterViewType = (ItineraryParkHeaderAdapterViewType) other;
            return Intrinsics.areEqual(this.locationId, itineraryParkHeaderAdapterViewType.locationId) && Intrinsics.areEqual(this.ancestorName, itineraryParkHeaderAdapterViewType.ancestorName) && this.planCount == itineraryParkHeaderAdapterViewType.planCount && this.destinationCode == itineraryParkHeaderAdapterViewType.destinationCode && Intrinsics.areEqual(this.planFacility, itineraryParkHeaderAdapterViewType.planFacility) && Intrinsics.areEqual(this.selectedDate, itineraryParkHeaderAdapterViewType.selectedDate) && Intrinsics.areEqual(this.locationDestinationItemAnalytics, itineraryParkHeaderAdapterViewType.locationDestinationItemAnalytics) && Intrinsics.areEqual(this.recommenderThemer, itineraryParkHeaderAdapterViewType.recommenderThemer) && Intrinsics.areEqual(this.onboardingViewModel, itineraryParkHeaderAdapterViewType.onboardingViewModel) && Intrinsics.areEqual(this.analyticsUtils, itineraryParkHeaderAdapterViewType.analyticsUtils);
        }

        @Nullable
        /* JADX INFO: renamed from: getAnalyticsProductString, reason: from getter */
        public final String get_analyticsProductString() {
            return this._analyticsProductString;
        }

        @Nullable
        /* JADX INFO: renamed from: getAnalyticsSList1Builder, reason: from getter */
        public final SList1.Builder get_analyticsSList1Builder() {
            return this._analyticsSList1Builder;
        }

        @NotNull
        public final AnalyticsUtils getAnalyticsUtils() {
            return this.analyticsUtils;
        }

        @Nullable
        public final String getAncestorName() {
            return this.ancestorName;
        }

        @NotNull
        public final DestinationCode getDestinationCode() {
            return this.destinationCode;
        }

        @Nullable
        public final Map<String, String> getLocationDestinationItemAnalytics() {
            return this.locationDestinationItemAnalytics;
        }

        @Nullable
        public final String getLocationId() {
            return this.locationId;
        }

        @NotNull
        public final OldOnboardingViewModel getOnboardingViewModel() {
            return this.onboardingViewModel;
        }

        public final int getPlanCount() {
            return this.planCount;
        }

        @Nullable
        public final Facility getPlanFacility() {
            return this.planFacility;
        }

        @NotNull
        public final RecommenderThemer getRecommenderThemer() {
            return this.recommenderThemer;
        }

        @Nullable
        public final Date getSelectedDate() {
            return this.selectedDate;
        }

        @Nullable
        public final Integer getSlist1Order() {
            return this.slist1Order;
        }

        public int getViewType() {
            return ItineraryParkHeaderAdapter.ITINERARY_PARK_HEADER_VIEW_TYPE;
        }

        public int hashCode() {
            String str = this.locationId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.ancestorName;
            int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.planCount)) * 31) + this.destinationCode.hashCode()) * 31;
            Facility facility = this.planFacility;
            int iHashCode3 = (iHashCode2 + (facility == null ? 0 : facility.hashCode())) * 31;
            Date date = this.selectedDate;
            int iHashCode4 = (iHashCode3 + (date == null ? 0 : date.hashCode())) * 31;
            Map<String, String> map = this.locationDestinationItemAnalytics;
            return ((((((iHashCode4 + (map != null ? map.hashCode() : 0)) * 31) + this.recommenderThemer.hashCode()) * 31) + this.onboardingViewModel.hashCode()) * 31) + this.analyticsUtils.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof ItineraryParkHeaderAdapterViewType;
        }

        public final void setAncestorName(@Nullable String str) {
            this.ancestorName = str;
        }

        public final void setLocationId(@Nullable String str) {
            this.locationId = str;
        }

        public final void setSlist1Order(@Nullable Integer num) {
            this.slist1Order = num;
        }

        @NotNull
        public String toString() {
            return "ItineraryParkHeaderAdapterViewType(locationId=" + this.locationId + ", ancestorName=" + this.ancestorName + ", planCount=" + this.planCount + ", destinationCode=" + this.destinationCode + ", planFacility=" + this.planFacility + ", selectedDate=" + this.selectedDate + ", locationDestinationItemAnalytics=" + this.locationDestinationItemAnalytics + ", recommenderThemer=" + this.recommenderThemer + ", onboardingViewModel=" + this.onboardingViewModel + ", analyticsUtils=" + this.analyticsUtils + ")";
        }

        public /* synthetic */ ItineraryParkHeaderAdapterViewType(String str, String str2, int i, DestinationCode destinationCode, Facility facility, Date date, Map map, RecommenderThemer recommenderThemer, OldOnboardingViewModel oldOnboardingViewModel, AnalyticsUtils analyticsUtils, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, i, destinationCode, (i2 & 16) != 0 ? null : facility, (i2 & 32) != 0 ? null : date, (i2 & 64) != 0 ? null : map, recommenderThemer, oldOnboardingViewModel, analyticsUtils);
        }
    }
}
