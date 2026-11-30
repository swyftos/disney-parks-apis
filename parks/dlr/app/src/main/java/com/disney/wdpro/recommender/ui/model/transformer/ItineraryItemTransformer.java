package com.disney.wdpro.recommender.ui.model.transformer;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.Int64Range;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.l;
import yn.m;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000 I*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001IB\u0019\u0012\u0010\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007JA\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J%\u0010#\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b%\u0010 J\u0015\u0010&\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b&\u0010 J\u0011\u0010(\u001a\u00020\n*\u00020'¢\u0006\u0004\b(\u0010)R!\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemTransformer;", "S", "T", "", "Ljava/lang/Class;", "classTarget", "<init>", "(Ljava/lang/Class;)V", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "itineraryItem", "", "forDashboard", "isFuturePlan", "", "itineraryCacheItems", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "transform", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;ZZLjava/util/List;)Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Lcom/disney/wdpro/recommender/services/model/Int64Range;", "range", "", "intRangeString", "(Lcom/disney/wdpro/recommender/services/model/Int64Range;)Ljava/lang/String;", "", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "linkedGuests", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "buildGuestList", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/facility/model/Facility;", ScanAndGoApiPathConstants.PATH_FACILITY, "accessibilityString", "(Lcom/disney/wdpro/facility/model/Facility;)Ljava/lang/String;", "category", "separator", "multiFacetCategoryString", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "cuisineString", "diningPriceString", "Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "isEmpty", "(Lcom/disney/wdpro/recommender/services/model/DateTimeRange;)Z", "Ljava/lang/Class;", "getClassTarget", "()Ljava/lang/Class;", "Lyn/l;", "facilityRepository", "Lyn/l;", "getFacilityRepository", "()Lyn/l;", "setFacilityRepository", "(Lyn/l;)V", "Lyn/m;", "facilityStatusRepository", "Lyn/m;", "getFacilityStatusRepository", "()Lyn/m;", "setFacilityStatusRepository", "(Lyn/m;)V", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryItemTransformer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryItemTransformer.kt\ncom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemTransformer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,188:1\n13805#2:189\n13806#2:193\n774#3:190\n865#3,2:191\n*S KotlinDebug\n*F\n+ 1 ItineraryItemTransformer.kt\ncom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemTransformer\n*L\n59#1:189\n59#1:193\n60#1:190\n60#1:191,2\n*E\n"})
public abstract class ItineraryItemTransformer<S, T> {

    @NotNull
    private final Class<? extends T> classTarget;

    @Inject
    public l facilityRepository;

    @Inject
    public m facilityStatusRepository;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;

    @Inject
    public x time;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J,\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemTransformer$Companion;", "", "<init>", "()V", "timeRangeString", "", "timeRange", "Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "dateRangeString", "timeAtDateString", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", RecommenderServiceConstants.DATE, "time", "shortenDate", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ String timeAtDateString$default(Companion companion, RecommenderThemer recommenderThemer, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            return companion.timeAtDateString(recommenderThemer, str, str2, z);
        }

        @NotNull
        public final String dateRangeString(@Nullable DateTimeRange timeRange) throws ParseException {
            String startDate;
            String endDate;
            Date date;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderServiceConstants.ITINERARY_DATE_FORMAT, Locale.getDefault());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("MMM d, yyyy", Locale.getDefault());
            String str = "";
            if (timeRange == null || (startDate = timeRange.getStartDate()) == null) {
                startDate = "";
            }
            Date date2 = simpleDateFormat.parse(startDate);
            if (date2 != null) {
                str = ((Object) "") + simpleDateFormat2.format(date2);
            }
            if (timeRange != null && (endDate = timeRange.getEndDate()) != null && (date = simpleDateFormat.parse(endDate)) != null) {
                String str2 = simpleDateFormat2.format(date);
                if (!str2.equals(str)) {
                    return ((Object) str) + " - " + str2;
                }
            }
            return str;
        }

        @NotNull
        public final String timeAtDateString(@NotNull RecommenderThemer recommenderThemer, @Nullable String date, @Nullable String time, boolean shortenDate) {
            Date catching$default;
            Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderServiceConstants.ITINERARY_DATE_FORMAT, Locale.getDefault());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(shortenDate ? "MMM d" : "MMM d, yyyy", Locale.getDefault());
            if (date == null || (catching$default = DateTimeUtilsKt.parseCatching$default(simpleDateFormat, date, (String) null, 2, (Object) null)) == null) {
                return "";
            }
            String str = simpleDateFormat2.format(catching$default);
            return time != null ? recommenderThemer.getString(MerlinStringType.ItineraryReservationDateDescription, MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderServiceConstants.DATE, str), TuplesKt.to("time", time)})) : ((Object) "") + str;
        }

        @NotNull
        public final String timeRangeString(@Nullable DateTimeRange timeRange) {
            String startTime;
            String endTime;
            if (timeRange == null || (startTime = timeRange.getStartTime()) == null) {
                startTime = "";
            }
            if (timeRange == null || (endTime = timeRange.getEndTime()) == null || Intrinsics.areEqual(endTime, startTime)) {
                return startTime;
            }
            return ((Object) startTime) + " - " + endTime;
        }

        private Companion() {
        }
    }

    public ItineraryItemTransformer(@NotNull Class<? extends T> cls) {
        Intrinsics.checkNotNullParameter(cls, "classTarget");
        this.classTarget = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UIRecommenderItem transform$default(ItineraryItemTransformer itineraryItemTransformer, ItineraryItem itineraryItem, boolean z, boolean z2, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transform");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            list = null;
        }
        return itineraryItemTransformer.transform(itineraryItem, z, z2, list);
    }

    @NotNull
    public final String accessibilityString(@NotNull Facility facility) {
        T next;
        String value;
        Intrinsics.checkNotNullParameter(facility, ScanAndGoApiPathConstants.PATH_FACILITY);
        String str = "";
        for (String str2 : CollectionsKt.listOf(new String[]{"serviceAnimals", "physicalConsiderations", "mobilityDisabilities", "hearingandVisualDisability"})) {
            List facets = facility.getFacets();
            Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
            Iterator<T> it = facets.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((FacilityFacet) next).getCategory(), str2));
            FacilityFacet facilityFacet = (FacilityFacet) next;
            if (facilityFacet != null && (value = facilityFacet.getValue()) != null) {
                if (str.length() > 0) {
                    str = ((Object) str) + ", ";
                }
                str = ((Object) str) + value;
            }
        }
        return str;
    }

    @NotNull
    public final List<Guest> buildGuestList(@NotNull ItineraryItem itineraryItem, @Nullable List<? extends ILinkedGuest> linkedGuests) {
        ArrayList arrayList;
        ILinkedGuest iLinkedGuest;
        Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
        ArrayList arrayList2 = new ArrayList();
        String[] guestIds = itineraryItem.getGuestIds();
        if (guestIds != null) {
            for (String str : guestIds) {
                if (linkedGuests != null) {
                    arrayList = new ArrayList();
                    for (T t : linkedGuests) {
                        if (Intrinsics.areEqual(((ILinkedGuest) t).getGuestId(), str)) {
                            arrayList.add(t);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null && (iLinkedGuest = (ILinkedGuest) CollectionsKt.firstOrNull(arrayList)) != null) {
                    arrayList2.add(getLinkedGuestUtils().toGuest(iLinkedGuest));
                }
            }
        }
        return arrayList2;
    }

    @NotNull
    public final String cuisineString(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, ScanAndGoApiPathConstants.PATH_FACILITY);
        return multiFacetCategoryString(facility, "cuisine", " / ");
    }

    @NotNull
    public final String diningPriceString(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, ScanAndGoApiPathConstants.PATH_FACILITY);
        return multiFacetCategoryString(facility, "priceRangeDining", " - ");
    }

    @NotNull
    public final Class<? extends T> getClassTarget() {
        return this.classTarget;
    }

    @NotNull
    public final l getFacilityRepository() {
        l lVar = this.facilityRepository;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityRepository");
        return null;
    }

    @NotNull
    public final m getFacilityStatusRepository() {
        m mVar = this.facilityStatusRepository;
        if (mVar != null) {
            return mVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityStatusRepository");
        return null;
    }

    @NotNull
    public final LinkedGuestUtils getLinkedGuestUtils() {
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        if (linkedGuestUtils != null) {
            return linkedGuestUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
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

    @NotNull
    public final String intRangeString(@NotNull Int64Range range) {
        Intrinsics.checkNotNullParameter(range, "range");
        String strValueOf = String.valueOf(range.getMinimum());
        Long maximum = range.getMaximum();
        if (maximum == null) {
            return strValueOf;
        }
        return ((Object) strValueOf) + " - " + maximum.longValue();
    }

    public final boolean isEmpty(@NotNull DateTimeRange dateTimeRange) {
        Intrinsics.checkNotNullParameter(dateTimeRange, "<this>");
        return dateTimeRange.getStartTime() == null && dateTimeRange.getStartDate() == null && dateTimeRange.getEndDate() == null && dateTimeRange.getEndTime() == null;
    }

    @NotNull
    public final String multiFacetCategoryString(@NotNull Facility facility, @NotNull String category, @NotNull String separator) {
        String value;
        Intrinsics.checkNotNullParameter(facility, ScanAndGoApiPathConstants.PATH_FACILITY);
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(separator, "separator");
        String str = "";
        for (FacilityFacet facilityFacet : facility.getFacets()) {
            if (Intrinsics.areEqual(facilityFacet.getCategory(), category) && (value = facilityFacet.getValue()) != null) {
                if (str.length() > 0) {
                    str = ((Object) str) + separator;
                }
                str = ((Object) str) + value;
            }
        }
        return str;
    }

    public final void setFacilityRepository(@NotNull l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.facilityRepository = lVar;
    }

    public final void setFacilityStatusRepository(@NotNull m mVar) {
        Intrinsics.checkNotNullParameter(mVar, "<set-?>");
        this.facilityStatusRepository = mVar;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    @Nullable
    public abstract UIRecommenderItem transform(@Nullable ItineraryItem itineraryItem, boolean forDashboard, boolean isFuturePlan, @Nullable List<ItineraryItem> itineraryCacheItems);
}
