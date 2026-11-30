package com.disney.wdpro.recommender.ui.itinerary;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.MerlinBooleanType;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinImageType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.DateTimeUtilsKt;
import com.disney.wdpro.recommender.core.utils.RecommenderImageUtils;
import com.disney.wdpro.recommender.databinding.ItinerarySummaryParkBinding;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.business.DestinationCode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 J2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003KLJB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006M"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItinerarySummaryParkAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItinerarySummaryParkAdapter$ItinerarySummaryParkAdapterViewHolder;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItinerarySummaryParkAdapter$ItinerarySummaryParkAdapterViewType;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "recommenderItemActions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;)V", "", "facilityId", "holder", "", "hasOnboarded", "", "setupParkSummaryHeader", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/ui/itinerary/ItinerarySummaryParkAdapter$ItinerarySummaryParkAdapterViewHolder;Ljava/lang/Boolean;)V", ScanAndGoApiPathConstants.PATH_ITEM, "Ljava/util/Date;", "itineraryDate", "setupHours", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItinerarySummaryParkAdapter$ItinerarySummaryParkAdapterViewType;Lcom/disney/wdpro/recommender/ui/itinerary/ItinerarySummaryParkAdapter$ItinerarySummaryParkAdapterViewHolder;Ljava/util/Date;Ljava/lang/Boolean;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/itinerary/ItinerarySummaryParkAdapter$ItinerarySummaryParkAdapterViewHolder;", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItinerarySummaryParkAdapter$ItinerarySummaryParkAdapterViewHolder;Lcom/disney/wdpro/recommender/ui/itinerary/ItinerarySummaryParkAdapter$ItinerarySummaryParkAdapterViewType;)V", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "getRecommenderItemActions", "()Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "itineraryAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "getItineraryAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "setItineraryAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;)V", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "setDestinationCode", "(Lcom/disney/wdpro/service/business/DestinationCode;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Companion", "ItinerarySummaryParkAdapterViewType", "ItinerarySummaryParkAdapterViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ItinerarySummaryParkAdapter implements com.disney.wdpro.commons.adapter.c<ItinerarySummaryParkAdapterViewHolder, ItinerarySummaryParkAdapterViewType> {

    @NotNull
    private static final String ITINERARY_SUMMARY_HOURS_UNAVAILABLE = "Currently Unavailable";
    public static final int ITINERARY_SUMMARY_PARK_VIEW_TYPE = 1024;

    @Inject
    public DestinationCode destinationCode;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public ItineraryAnalytics itineraryAnalytics;

    @Inject
    public PicassoUtils picassoUtils;

    @NotNull
    private final RecommenderItemActions recommenderItemActions;

    @Inject
    public RecommenderThemer recommenderThemer;

    @Inject
    public x time;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItinerarySummaryParkAdapter$ItinerarySummaryParkAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItinerarySummaryParkBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItinerarySummaryParkBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItinerarySummaryParkBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItinerarySummaryParkBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ItinerarySummaryParkAdapterViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItinerarySummaryParkBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItinerarySummaryParkAdapterViewHolder(@NotNull ItinerarySummaryParkBinding itinerarySummaryParkBinding) {
            super(itinerarySummaryParkBinding.getRoot());
            Intrinsics.checkNotNullParameter(itinerarySummaryParkBinding, "binding");
            this.binding = itinerarySummaryParkBinding;
        }

        @NotNull
        public final ItinerarySummaryParkBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0001H\u0016J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0001H\u0016J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ^\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0019HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0017\u0010\u000e¨\u0006*"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItinerarySummaryParkAdapter$ItinerarySummaryParkAdapterViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "hasOnboarded", "", "selectedParkId", "", "itineraryDate", "itineraryErrored", "hideParkSummaryImage", "editSelectionsParkId", "mapAvailablePlan", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/Boolean;)V", "getHasOnboarded", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSelectedParkId", "()Ljava/lang/String;", "getItineraryDate", "getItineraryErrored", "getHideParkSummaryImage", "()Z", "getEditSelectionsParkId", "getMapAvailablePlan", "getViewType", "", "compareContentTo", "other", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/ui/itinerary/ItinerarySummaryParkAdapter$ItinerarySummaryParkAdapterViewType;", "equals", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ItinerarySummaryParkAdapterViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 0;

        @Nullable
        private final String editSelectionsParkId;

        @Nullable
        private final Boolean hasOnboarded;
        private final boolean hideParkSummaryImage;

        @NotNull
        private final String itineraryDate;

        @Nullable
        private final Boolean itineraryErrored;

        @Nullable
        private final Boolean mapAvailablePlan;

        @Nullable
        private final String selectedParkId;

        public ItinerarySummaryParkAdapterViewType(@Nullable Boolean bool, @Nullable String str, @NotNull String str2, @Nullable Boolean bool2, boolean z, @Nullable String str3, @Nullable Boolean bool3) {
            Intrinsics.checkNotNullParameter(str2, "itineraryDate");
            this.hasOnboarded = bool;
            this.selectedParkId = str;
            this.itineraryDate = str2;
            this.itineraryErrored = bool2;
            this.hideParkSummaryImage = z;
            this.editSelectionsParkId = str3;
            this.mapAvailablePlan = bool3;
        }

        public static /* synthetic */ ItinerarySummaryParkAdapterViewType copy$default(ItinerarySummaryParkAdapterViewType itinerarySummaryParkAdapterViewType, Boolean bool, String str, String str2, Boolean bool2, boolean z, String str3, Boolean bool3, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = itinerarySummaryParkAdapterViewType.hasOnboarded;
            }
            if ((i & 2) != 0) {
                str = itinerarySummaryParkAdapterViewType.selectedParkId;
            }
            if ((i & 4) != 0) {
                str2 = itinerarySummaryParkAdapterViewType.itineraryDate;
            }
            if ((i & 8) != 0) {
                bool2 = itinerarySummaryParkAdapterViewType.itineraryErrored;
            }
            if ((i & 16) != 0) {
                z = itinerarySummaryParkAdapterViewType.hideParkSummaryImage;
            }
            if ((i & 32) != 0) {
                str3 = itinerarySummaryParkAdapterViewType.editSelectionsParkId;
            }
            if ((i & 64) != 0) {
                bool3 = itinerarySummaryParkAdapterViewType.mapAvailablePlan;
            }
            String str4 = str3;
            Boolean bool4 = bool3;
            boolean z2 = z;
            String str5 = str2;
            return itinerarySummaryParkAdapterViewType.copy(bool, str, str5, bool2, z2, str4, bool4);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof ItinerarySummaryParkAdapterViewType) && Intrinsics.areEqual(this, other);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getHasOnboarded() {
            return this.hasOnboarded;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSelectedParkId() {
            return this.selectedParkId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getItineraryDate() {
            return this.itineraryDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Boolean getItineraryErrored() {
            return this.itineraryErrored;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getHideParkSummaryImage() {
            return this.hideParkSummaryImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getEditSelectionsParkId() {
            return this.editSelectionsParkId;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Boolean getMapAvailablePlan() {
            return this.mapAvailablePlan;
        }

        @NotNull
        public final ItinerarySummaryParkAdapterViewType copy(@Nullable Boolean hasOnboarded, @Nullable String selectedParkId, @NotNull String itineraryDate, @Nullable Boolean itineraryErrored, boolean hideParkSummaryImage, @Nullable String editSelectionsParkId, @Nullable Boolean mapAvailablePlan) {
            Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
            return new ItinerarySummaryParkAdapterViewType(hasOnboarded, selectedParkId, itineraryDate, itineraryErrored, hideParkSummaryImage, editSelectionsParkId, mapAvailablePlan);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItinerarySummaryParkAdapterViewType)) {
                return false;
            }
            ItinerarySummaryParkAdapterViewType itinerarySummaryParkAdapterViewType = (ItinerarySummaryParkAdapterViewType) other;
            return Intrinsics.areEqual(this.hasOnboarded, itinerarySummaryParkAdapterViewType.hasOnboarded) && Intrinsics.areEqual(this.selectedParkId, itinerarySummaryParkAdapterViewType.selectedParkId) && Intrinsics.areEqual(this.itineraryDate, itinerarySummaryParkAdapterViewType.itineraryDate) && Intrinsics.areEqual(this.itineraryErrored, itinerarySummaryParkAdapterViewType.itineraryErrored) && this.hideParkSummaryImage == itinerarySummaryParkAdapterViewType.hideParkSummaryImage && Intrinsics.areEqual(this.editSelectionsParkId, itinerarySummaryParkAdapterViewType.editSelectionsParkId) && Intrinsics.areEqual(this.mapAvailablePlan, itinerarySummaryParkAdapterViewType.mapAvailablePlan);
        }

        @Nullable
        public final String getEditSelectionsParkId() {
            return this.editSelectionsParkId;
        }

        @Nullable
        public final Boolean getHasOnboarded() {
            return this.hasOnboarded;
        }

        public final boolean getHideParkSummaryImage() {
            return this.hideParkSummaryImage;
        }

        @NotNull
        public final String getItineraryDate() {
            return this.itineraryDate;
        }

        @Nullable
        public final Boolean getItineraryErrored() {
            return this.itineraryErrored;
        }

        @Nullable
        public final Boolean getMapAvailablePlan() {
            return this.mapAvailablePlan;
        }

        @Nullable
        public final String getSelectedParkId() {
            return this.selectedParkId;
        }

        public int getViewType() {
            return ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE;
        }

        public int hashCode() {
            Boolean bool = this.hasOnboarded;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            String str = this.selectedParkId;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.itineraryDate.hashCode()) * 31;
            Boolean bool2 = this.itineraryErrored;
            int iHashCode3 = (((iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + Boolean.hashCode(this.hideParkSummaryImage)) * 31;
            String str2 = this.editSelectionsParkId;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool3 = this.mapAvailablePlan;
            return iHashCode4 + (bool3 != null ? bool3.hashCode() : 0);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof ItinerarySummaryParkAdapterViewType;
        }

        @NotNull
        public String toString() {
            return "ItinerarySummaryParkAdapterViewType(hasOnboarded=" + this.hasOnboarded + ", selectedParkId=" + this.selectedParkId + ", itineraryDate=" + this.itineraryDate + ", itineraryErrored=" + this.itineraryErrored + ", hideParkSummaryImage=" + this.hideParkSummaryImage + ", editSelectionsParkId=" + this.editSelectionsParkId + ", mapAvailablePlan=" + this.mapAvailablePlan + ")";
        }
    }

    public ItinerarySummaryParkAdapter(@NotNull Context context, @NotNull RecommenderItemActions recommenderItemActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recommenderItemActions, "recommenderItemActions");
        this.recommenderItemActions = recommenderItemActions;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(ItinerarySummaryParkAdapter itinerarySummaryParkAdapter, View view) {
        itinerarySummaryParkAdapter.getItineraryAnalytics().trackItineraryChangeDate();
        itinerarySummaryParkAdapter.recommenderItemActions.displayDatePicker();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$1(ItinerarySummaryParkAdapter itinerarySummaryParkAdapter, View view) {
        itinerarySummaryParkAdapter.getItineraryAnalytics().trackItineraryViewMap();
        itinerarySummaryParkAdapter.recommenderItemActions.viewMyMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$2(ItinerarySummaryParkAdapter itinerarySummaryParkAdapter, ItinerarySummaryParkAdapterViewType itinerarySummaryParkAdapterViewType, View view) {
        itinerarySummaryParkAdapter.getItineraryAnalytics().trackItineraryEditPreferences();
        RecommenderItemActions recommenderItemActions = itinerarySummaryParkAdapter.recommenderItemActions;
        String editSelectionsParkId = itinerarySummaryParkAdapterViewType.getEditSelectionsParkId();
        if (editSelectionsParkId == null) {
            editSelectionsParkId = itinerarySummaryParkAdapterViewType.getSelectedParkId();
        }
        recommenderItemActions.editPreferences(editSelectionsParkId, itinerarySummaryParkAdapterViewType.getItineraryDate());
    }

    private final void setupHours(ItinerarySummaryParkAdapterViewType item, ItinerarySummaryParkAdapterViewHolder holder, Date itineraryDate, Boolean hasOnboarded) {
        holder.getBinding().itinSummaryExtraMagicHoursTitle.setVisibility(8);
        holder.getBinding().itinSummaryExtraMagicHoursHours.setVisibility(8);
        holder.getBinding().itinSummaryExtraMagicHoursAccessibility.setVisibility(8);
        String selectedParkId = item.getSelectedParkId();
        if (selectedParkId == null || StringsKt.isBlank(selectedParkId) || !Intrinsics.areEqual(hasOnboarded, Boolean.TRUE)) {
            holder.getBinding().itinSummaryHoursTitle.setVisibility(8);
            holder.getBinding().itinSummaryHours.setVisibility(8);
            return;
        }
        holder.getBinding().itinSummaryHoursTitle.setVisibility(0);
        holder.getBinding().itinSummaryHours.setVisibility(0);
        holder.getBinding().itinSummaryHoursTitle.setText(getRecommenderThemer().getString(MerlinStringType.ItineraryParkHoursDescription));
        holder.getBinding().itinSummaryHours.setText(ITINERARY_SUMMARY_HOURS_UNAVAILABLE);
        FacilityManager facilityManager = getFacilityManager();
        String selectedParkId2 = item.getSelectedParkId();
        HashMap parkStartAndEndTimesByFacilityAndScheduleType$default = FacilityManager.getParkStartAndEndTimesByFacilityAndScheduleType$default(facilityManager, itineraryDate, selectedParkId2 == null ? "" : selectedParkId2, (Schedule.ScheduleType) null, 4, (Object) null);
        if (parkStartAndEndTimesByFacilityAndScheduleType$default != null) {
            holder.getBinding().itinSummaryHours.setText(String.valueOf(parkStartAndEndTimesByFacilityAndScheduleType$default.get("parkHours")));
            ConstraintLayout constraintLayout = holder.getBinding().itinSummaryHoursAccessibility;
            CharSequence text = holder.getBinding().itinSummaryHoursTitle.getText();
            constraintLayout.setContentDescription(((Object) text) + ", " + StringsKt.replace$default(holder.getBinding().itinSummaryHours.getText().toString(), " - ", " to ", false, 4, (Object) null));
        }
        FacilityManager facilityManager2 = getFacilityManager();
        String selectedParkId3 = item.getSelectedParkId();
        HashMap parkStartAndEndTimesByFacilityAndScheduleType = facilityManager2.getParkStartAndEndTimesByFacilityAndScheduleType(itineraryDate, selectedParkId3 != null ? selectedParkId3 : "", Schedule.ScheduleType.EXTRA_MAGIC_HOURS);
        if (parkStartAndEndTimesByFacilityAndScheduleType != null) {
            holder.getBinding().itinSummaryExtraMagicHoursTitle.setText(getRecommenderThemer().getString(MerlinStringType.ItineraryExtraMagicHoursDescription));
            holder.getBinding().itinSummaryExtraMagicHoursHours.setText(String.valueOf(parkStartAndEndTimesByFacilityAndScheduleType.get("parkHours")));
            holder.getBinding().itinSummaryExtraMagicHoursTitle.setVisibility(0);
            holder.getBinding().itinSummaryExtraMagicHoursHours.setVisibility(0);
            holder.getBinding().itinSummaryExtraMagicHoursAccessibility.setVisibility(0);
            ConstraintLayout constraintLayout2 = holder.getBinding().itinSummaryExtraMagicHoursAccessibility;
            CharSequence text2 = holder.getBinding().itinSummaryExtraMagicHoursTitle.getText();
            constraintLayout2.setContentDescription(((Object) text2) + ", " + StringsKt.replace$default(holder.getBinding().itinSummaryExtraMagicHoursHours.getText().toString(), " - ", " to ", false, 4, (Object) null));
        }
    }

    private final void setupParkSummaryHeader(String facilityId, final ItinerarySummaryParkAdapterViewHolder holder, Boolean hasOnboarded) {
        String parkName;
        ItineraryParkHeaderData itineraryParkHeader;
        String string = getRecommenderThemer().getString(MerlinStringType.ItineraryGenericParkStartGradientColor);
        String string2 = getRecommenderThemer().getString(MerlinStringType.ItineraryGenericParkEndGradientColor);
        String string3 = getRecommenderThemer().getString(MerlinStringType.ItineraryGenericParkBGStartGradientColor);
        String string4 = getRecommenderThemer().getString(MerlinStringType.ItineraryGenericParkBGEndGradientColor);
        RecommenderImageUtils.Companion companion = RecommenderImageUtils.Companion;
        String strValueOf = String.valueOf(companion.getImageUrl(getRecommenderThemer().getImage(MerlinImageType.ItineraryGenericParkHeaderImage), ((RecyclerView.g0) holder).itemView.getContext()));
        String strValueOf2 = String.valueOf(companion.getImageUrl(getRecommenderThemer().getImage(MerlinImageType.ItineraryGenericParkHeaderGraphic), ((RecyclerView.g0) holder).itemView.getContext()));
        final float dimension = ((RecyclerView.g0) holder).itemView.getResources().getDimension(R.dimen.recommender_summary_park_header_background_corner_radius);
        if (facilityId == null || StringsKt.isBlank(facilityId) || !Intrinsics.areEqual(hasOnboarded, Boolean.TRUE) || (itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader(facilityId)) == null) {
            parkName = "";
        } else {
            string = itineraryParkHeader.getStartGradientColor();
            string2 = itineraryParkHeader.getEndGradientColor();
            string3 = itineraryParkHeader.getBgStartGradientColor();
            string4 = itineraryParkHeader.getBgEndGradientColor();
            parkName = itineraryParkHeader.getParkName();
            strValueOf2 = String.valueOf(companion.getImageUrl(itineraryParkHeader.getHeaderGraphic(), ((RecyclerView.g0) holder).itemView.getContext()));
            strValueOf = String.valueOf(companion.getImageUrl(itineraryParkHeader.getHeaderImage(), ((RecyclerView.g0) holder).itemView.getContext()));
        }
        if (!StringsKt.isBlank(string) && !StringsKt.isBlank(string2)) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColors(new int[]{Color.parseColor(string), Color.parseColor(string2)});
            gradientDrawable.setGradientType(0);
            gradientDrawable.setShape(0);
            holder.getBinding().itinSummaryParkContainer.setBackground(gradientDrawable);
        }
        if (!StringsKt.isBlank(string3) && !StringsKt.isBlank(string4)) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColors(new int[]{Color.parseColor(string3), Color.parseColor(string4)});
            gradientDrawable2.setGradientType(0);
            gradientDrawable2.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            gradientDrawable2.setShape(0);
            gradientDrawable2.setCornerRadius(dimension);
            holder.getBinding().itinSummaryParkInfoContainer.setBackground(gradientDrawable2);
        }
        if (!StringsKt.isBlank(strValueOf2)) {
            PicassoUtils picassoUtils = getPicassoUtils();
            int i = R.drawable.generic_park;
            ImageView imageView = holder.getBinding().itinSummaryParkHeaderParkImage;
            Intrinsics.checkNotNullExpressionValue(imageView, "itinSummaryParkHeaderParkImage");
            picassoUtils.loadImage(strValueOf2, i, imageView, new com.squareup.picasso.e() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter.setupParkSummaryHeader.2
                public void onError(Exception e) {
                }

                public void onSuccess() {
                    Drawable drawable = holder.getBinding().itinSummaryParkHeaderParkImage.getDrawable();
                    Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                    Drawable drawableA = n4.e.a(Resources.getSystem(), ((BitmapDrawable) drawable).getBitmap());
                    Intrinsics.checkNotNullExpressionValue(drawableA, "create(...)");
                    drawableA.f(dimension);
                    holder.getBinding().itinSummaryParkHeaderParkImage.setImageDrawable(drawableA);
                }
            });
            holder.getBinding().itinSummaryParkHeaderParkImage.setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityImage, MapsKt.mapOf(TuplesKt.to("text", parkName))));
        }
        if (StringsKt.isBlank(strValueOf)) {
            return;
        }
        int i2 = getDestinationCode() == DestinationCode.WDW ? R.drawable.wdw_generic_park_title : R.drawable.dlr_generic_park_title;
        PicassoUtils picassoUtils2 = getPicassoUtils();
        ImageView imageView2 = holder.getBinding().itinSummaryParkHeaderTitleImage;
        Intrinsics.checkNotNullExpressionValue(imageView2, "itinSummaryParkHeaderTitleImage");
        picassoUtils2.loadImage(strValueOf, i2, imageView2, null);
        holder.getBinding().itinSummaryParkHeaderTitleImage.setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityImage, MapsKt.mapOf(TuplesKt.to("text", parkName))));
    }

    @NotNull
    public final DestinationCode getDestinationCode() {
        DestinationCode destinationCode = this.destinationCode;
        if (destinationCode != null) {
            return destinationCode;
        }
        Intrinsics.throwUninitializedPropertyAccessException("destinationCode");
        return null;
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
    public final ItineraryAnalytics getItineraryAnalytics() {
        ItineraryAnalytics itineraryAnalytics = this.itineraryAnalytics;
        if (itineraryAnalytics != null) {
            return itineraryAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itineraryAnalytics");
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
    public final RecommenderItemActions getRecommenderItemActions() {
        return this.recommenderItemActions;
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

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setDestinationCode(@NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "<set-?>");
        this.destinationCode = destinationCode;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setItineraryAnalytics(@NotNull ItineraryAnalytics itineraryAnalytics) {
        Intrinsics.checkNotNullParameter(itineraryAnalytics, "<set-?>");
        this.itineraryAnalytics = itineraryAnalytics;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    @NotNull
    public ItinerarySummaryParkAdapterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItinerarySummaryParkBinding itinerarySummaryParkBindingInflate = ItinerarySummaryParkBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itinerarySummaryParkBindingInflate, "inflate(...)");
        return new ItinerarySummaryParkAdapterViewHolder(itinerarySummaryParkBindingInflate);
    }

    public void onBindViewHolder(@NotNull ItinerarySummaryParkAdapterViewHolder holder, @NotNull final ItinerarySummaryParkAdapterViewType item) throws ParseException {
        Date dateApplyDefaultTimeZoneTo;
        List listSplit$default;
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        ItinerarySummaryParkBinding binding = holder.getBinding();
        boolean z = getRecommenderThemer().getBoolean(MerlinBooleanType.IsDownForMaintenance);
        String str2 = "";
        binding.itinSummaryParkDate.setText("");
        Date date = new SimpleDateFormat(RecommenderServiceConstants.ITINERARY_DATE_FORMAT, Locale.getDefault()).parse(item.getItineraryDate());
        if (date != null) {
            TimeZone timeZoneF = getTime().F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
            dateApplyDefaultTimeZoneTo = DateTimeUtilsKt.applyDefaultTimeZoneTo(date, timeZoneF);
        } else {
            dateApplyDefaultTimeZoneTo = null;
        }
        Long lValueOf = dateApplyDefaultTimeZoneTo != null ? Long.valueOf(dateApplyDefaultTimeZoneTo.getTime()) : null;
        if (lValueOf != null) {
            Calendar calendarI = getTime().i();
            calendarI.setTimeInMillis(lValueOf.longValue());
            Locale locale = Locale.ENGLISH;
            String displayName = calendarI.getDisplayName(7, 2, locale);
            String displayName2 = calendarI.getDisplayName(2, 2, locale);
            int i = calendarI.get(5);
            binding.itinSummaryParkWeekday.setText(displayName + ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE);
            binding.itinSummaryParkDate.setText(displayName2 + " " + i);
            binding.itinSummaryParkTotaldateAccessibility.setContentDescription(displayName + ", " + displayName2 + " " + i);
        }
        binding.itinSummaryParkChangeDate.setText(getRecommenderThemer().getString(MerlinStringType.ItinerarySummaryChangeDateLink));
        TextView textView = binding.itinSummaryParkChangeDate;
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        MerlinStringType merlinStringType = MerlinStringType.CommonAccessibilityButton;
        textView.setContentDescription(recommenderThemer.getString(merlinStringType, MapsKt.mapOf(TuplesKt.to("text", holder.getBinding().itinSummaryParkChangeDate.getText()))));
        binding.itinSummaryParkChangeDate.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.itinerary.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItinerarySummaryParkAdapter.onBindViewHolder$lambda$0$0(this.a, view);
            }
        });
        Boolean itineraryErrored = item.getItineraryErrored();
        Boolean bool = Boolean.TRUE;
        int i2 = 0;
        if (Intrinsics.areEqual(itineraryErrored, bool)) {
            binding.itinSummaryParkContainer.setBackground(l4.h.f(((RecyclerView.g0) holder).itemView.getResources(), R.drawable.summary_park_adapter_empty_bg, (Resources.Theme) null));
            binding.itinSummaryParkInfoContainer.setVisibility(8);
            binding.viewMapContainer.setVisibility(8);
            binding.edtPreferencesContainer.setVisibility(8);
        } else {
            String selectedParkId = item.getSelectedParkId();
            if (selectedParkId != null && (listSplit$default = StringsKt.split$default(selectedParkId, new String[]{ScanAndGoConstantsKt.SEMI_COLON_CHARACTER}, false, 0, 6, (Object) null)) != null && (str = (String) CollectionsKt.firstOrNull(listSplit$default)) != null) {
                str2 = str;
            }
            if (!item.getHideParkSummaryImage()) {
                binding.itinSummaryParkInfoContainer.setVisibility(0);
                setupParkSummaryHeader(str2, holder, item.getHasOnboarded());
                Intrinsics.checkNotNull(dateApplyDefaultTimeZoneTo);
                setupHours(item, holder, dateApplyDefaultTimeZoneTo, item.getHasOnboarded());
            } else {
                binding.itinSummaryParkContainer.setBackground(l4.h.f(((RecyclerView.g0) holder).itemView.getResources(), R.drawable.summary_park_adapter_empty_bg, (Resources.Theme) null));
                binding.itinSummaryParkInfoContainer.setVisibility(8);
            }
            if (item.getItineraryDate().length() > 0 && Intrinsics.areEqual(item.getMapAvailablePlan(), bool)) {
                binding.viewMapContainer.setVisibility(0);
                binding.itinViewMapIcon.setText(getRecommenderThemer().getPeptasiaIcon(MerlinIconType.ItineraryViewMapIcon));
                binding.itinViewMapCta.setText(getRecommenderThemer().getString(MerlinStringType.ItineraryViewMapCta));
                binding.viewMapContainer.setContentDescription(getRecommenderThemer().getString(merlinStringType, MapsKt.mapOf(TuplesKt.to("text", holder.getBinding().itinViewMapCta.getText()))));
                binding.viewMapContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.itinerary.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ItinerarySummaryParkAdapter.onBindViewHolder$lambda$0$1(this.a, view);
                    }
                });
            } else {
                binding.viewMapContainer.setVisibility(8);
            }
            if (Intrinsics.areEqual(item.getHasOnboarded(), bool) && !z) {
                binding.edtPreferencesContainer.setVisibility(0);
                binding.itinEditPreferencesIcon.setText(getRecommenderThemer().getPeptasiaIcon(MerlinIconType.ItineraryEditPreferencesIcon));
                binding.itinEditPreferencesCta.setText(getRecommenderThemer().getString(MerlinStringType.ItineraryEditPreferencesCta));
                binding.edtPreferencesContainer.setContentDescription(getRecommenderThemer().getString(merlinStringType, MapsKt.mapOf(TuplesKt.to("text", holder.getBinding().itinEditPreferencesCta.getText()))));
                binding.edtPreferencesContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.itinerary.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ItinerarySummaryParkAdapter.onBindViewHolder$lambda$0$2(this.a, item, view);
                    }
                });
                if (getRecommenderThemer().getBoolean(MerlinBooleanType.DisableOnboarding) && getDestinationCode() == DestinationCode.DLR) {
                    binding.edtPreferencesContainer.setVisibility(8);
                }
            } else {
                binding.edtPreferencesContainer.setVisibility(8);
            }
            if ((item.getSelectedParkId() == null && !Intrinsics.areEqual(item.getHasOnboarded(), bool)) || item.getHideParkSummaryImage()) {
                binding.edtPreferencesContainer.setVisibility(8);
            }
        }
        ConstraintLayout constraintLayout = binding.itinSummaryFooterContainer;
        if (holder.getBinding().viewMapContainer.getVisibility() != 0 && holder.getBinding().edtPreferencesContainer.getVisibility() != 0) {
            i2 = 8;
        }
        constraintLayout.setVisibility(i2);
    }
}
