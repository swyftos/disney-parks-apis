package com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.maps.OrionFlexReviewBookingAnalyticsContinueContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001cJ\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003JM\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/maps/OrionFlexReviewBookingAnalyticsContinueContextMap;", "", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "searchDate", "Ljava/time/LocalDate;", "searchWindow", "", "searchTime", "Ljava/time/LocalTime;", "parkName", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "<init>", "(Ljava/util/Set;Ljava/time/LocalDate;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "getEligibleGuests", "()Ljava/util/Set;", "getSearchDate", "()Ljava/time/LocalDate;", "getSearchWindow", "()Ljava/lang/String;", "getSearchTime", "()Ljava/time/LocalTime;", "getParkName", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexReviewBookingAnalyticsContinueContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexReviewBookingAnalyticsContinueContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/maps/OrionFlexReviewBookingAnalyticsContinueContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n1761#2,3:72\n*S KotlinDebug\n*F\n+ 1 OrionFlexReviewBookingAnalyticsContinueContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/maps/OrionFlexReviewBookingAnalyticsContinueContextMap\n*L\n36#1:72,3\n*E\n"})
public final /* data */ class OrionFlexReviewBookingAnalyticsContinueContextMap {
    public static final int $stable = 8;

    @NotNull
    private final Set<OrionGuestModel> eligibleGuests;

    @NotNull
    private final OrionFacilityInfo orionFacilityInfo;

    @NotNull
    private final String parkName;

    @NotNull
    private final LocalDate searchDate;

    @Nullable
    private final LocalTime searchTime;

    @NotNull
    private final String searchWindow;

    public OrionFlexReviewBookingAnalyticsContinueContextMap(@NotNull Set<OrionGuestModel> set, @NotNull LocalDate localDate, @NotNull String str, @Nullable LocalTime localTime, @NotNull String str2, @NotNull OrionFacilityInfo orionFacilityInfo) {
        Intrinsics.checkNotNullParameter(set, "eligibleGuests");
        Intrinsics.checkNotNullParameter(localDate, "searchDate");
        Intrinsics.checkNotNullParameter(str, "searchWindow");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        this.eligibleGuests = set;
        this.searchDate = localDate;
        this.searchWindow = str;
        this.searchTime = localTime;
        this.parkName = str2;
        this.orionFacilityInfo = orionFacilityInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionFlexReviewBookingAnalyticsContinueContextMap orionFlexReviewBookingAnalyticsContinueContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        Set<OrionGuestModel> set = orionFlexReviewBookingAnalyticsContinueContextMap.eligibleGuests;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (((OrionGuestModel) it.next()).isAccountHolder()) {
                    builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
                    break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionFlexReviewBookingAnalyticsContinueContextMap orionFlexReviewBookingAnalyticsContinueContextMap, MAAnalyticsProductString.Builder builder) {
        String str;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar36=:" + orionFlexReviewBookingAnalyticsContinueContextMap.orionFacilityInfo.getType());
        builder.addConversionVar("eVar104=" + orionFlexReviewBookingAnalyticsContinueContextMap.eligibleGuests.size());
        LocalTime localTime = orionFlexReviewBookingAnalyticsContinueContextMap.searchTime;
        if (localTime == null || (str = localTime.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern())) == null) {
            str = "";
        }
        builder.addConversionVar("eVar101=:" + str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionFlexReviewBookingAnalyticsContinueContextMap copy$default(OrionFlexReviewBookingAnalyticsContinueContextMap orionFlexReviewBookingAnalyticsContinueContextMap, Set set, LocalDate localDate, String str, LocalTime localTime, String str2, OrionFacilityInfo orionFacilityInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            set = orionFlexReviewBookingAnalyticsContinueContextMap.eligibleGuests;
        }
        if ((i & 2) != 0) {
            localDate = orionFlexReviewBookingAnalyticsContinueContextMap.searchDate;
        }
        if ((i & 4) != 0) {
            str = orionFlexReviewBookingAnalyticsContinueContextMap.searchWindow;
        }
        if ((i & 8) != 0) {
            localTime = orionFlexReviewBookingAnalyticsContinueContextMap.searchTime;
        }
        if ((i & 16) != 0) {
            str2 = orionFlexReviewBookingAnalyticsContinueContextMap.parkName;
        }
        if ((i & 32) != 0) {
            orionFacilityInfo = orionFlexReviewBookingAnalyticsContinueContextMap.orionFacilityInfo;
        }
        String str3 = str2;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        return orionFlexReviewBookingAnalyticsContinueContextMap.copy(set, localDate, str, localTime, str3, orionFacilityInfo2);
    }

    @NotNull
    public final Map<String, String> build() {
        String str;
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: z10.a
            public final Object invoke(Object obj) {
                return OrionFlexReviewBookingAnalyticsContinueContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        String string = MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", this.orionFacilityInfo.getId(), this.eligibleGuests.size(), (String) null, new Function1() { // from class: z10.b
            public final Object invoke(Object obj) {
                return OrionFlexReviewBookingAnalyticsContinueContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
        LocalDate localDate = this.searchDate;
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str2 = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        LocalTime localTime = this.searchTime;
        if (localTime == null || (str = localTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern())) == null) {
            str = "";
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusReserve"), TuplesKt.to("search.partysize", String.valueOf(this.eligibleGuests.size())), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", str2), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, str), TuplesKt.to("location", this.parkName), TuplesKt.to("&&products", string), TuplesKt.to("flow.name", "Genie_Plus_Reservation")});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        return mapMutableMapOf;
    }

    @NotNull
    public final Set<OrionGuestModel> component1() {
        return this.eligibleGuests;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    public final OrionFlexReviewBookingAnalyticsContinueContextMap copy(@NotNull Set<OrionGuestModel> eligibleGuests, @NotNull LocalDate searchDate, @NotNull String searchWindow, @Nullable LocalTime searchTime, @NotNull String parkName, @NotNull OrionFacilityInfo orionFacilityInfo) {
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        return new OrionFlexReviewBookingAnalyticsContinueContextMap(eligibleGuests, searchDate, searchWindow, searchTime, parkName, orionFacilityInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexReviewBookingAnalyticsContinueContextMap)) {
            return false;
        }
        OrionFlexReviewBookingAnalyticsContinueContextMap orionFlexReviewBookingAnalyticsContinueContextMap = (OrionFlexReviewBookingAnalyticsContinueContextMap) other;
        return Intrinsics.areEqual(this.eligibleGuests, orionFlexReviewBookingAnalyticsContinueContextMap.eligibleGuests) && Intrinsics.areEqual(this.searchDate, orionFlexReviewBookingAnalyticsContinueContextMap.searchDate) && Intrinsics.areEqual(this.searchWindow, orionFlexReviewBookingAnalyticsContinueContextMap.searchWindow) && Intrinsics.areEqual(this.searchTime, orionFlexReviewBookingAnalyticsContinueContextMap.searchTime) && Intrinsics.areEqual(this.parkName, orionFlexReviewBookingAnalyticsContinueContextMap.parkName) && Intrinsics.areEqual(this.orionFacilityInfo, orionFlexReviewBookingAnalyticsContinueContextMap.orionFacilityInfo);
    }

    @NotNull
    public final Set<OrionGuestModel> getEligibleGuests() {
        return this.eligibleGuests;
    }

    @NotNull
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    @Nullable
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    public int hashCode() {
        int iHashCode = ((((this.eligibleGuests.hashCode() * 31) + this.searchDate.hashCode()) * 31) + this.searchWindow.hashCode()) * 31;
        LocalTime localTime = this.searchTime;
        return ((((iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31) + this.parkName.hashCode()) * 31) + this.orionFacilityInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionFlexReviewBookingAnalyticsContinueContextMap(eligibleGuests=" + this.eligibleGuests + ", searchDate=" + this.searchDate + ", searchWindow=" + this.searchWindow + ", searchTime=" + this.searchTime + ", parkName=" + this.parkName + ", orionFacilityInfo=" + this.orionFacilityInfo + ")";
    }
}
