package com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.maps.OrionFlexReviewBookingAnalyticsScreenLoadContextMap;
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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030$J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J{\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015¨\u00066"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/maps/OrionFlexReviewBookingAnalyticsScreenLoadContextMap;", "", "onboardingStatus", "", "attractionName", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "searchWindow", "searchDate", "Ljava/time/LocalDate;", "searchTime", "Ljava/time/LocalTime;", "parkName", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "ineligibleReason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;)V", "getOnboardingStatus", "()Ljava/lang/String;", "getAttractionName", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getSearchWindow", "getSearchDate", "()Ljava/time/LocalDate;", "getSearchTime", "()Ljava/time/LocalTime;", "getParkName", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getIneligibleReason", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexReviewBookingAnalyticsScreenLoadContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexReviewBookingAnalyticsScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/maps/OrionFlexReviewBookingAnalyticsScreenLoadContextMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1#2:92\n1761#3,3:93\n*S KotlinDebug\n*F\n+ 1 OrionFlexReviewBookingAnalyticsScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/maps/OrionFlexReviewBookingAnalyticsScreenLoadContextMap\n*L\n45#1:93,3\n*E\n"})
public final /* data */ class OrionFlexReviewBookingAnalyticsScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String attractionName;

    @NotNull
    private final Set<OrionGuestModel> eligibleGuests;

    @NotNull
    private final Set<OrionGuestModel> ineligibleGuests;

    @NotNull
    private final String ineligibleReason;

    @NotNull
    private final String onboardingStatus;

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

    public OrionFlexReviewBookingAnalyticsScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str3, @NotNull LocalDate localDate, @Nullable LocalTime localTime, @NotNull String str4, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "onboardingStatus");
        Intrinsics.checkNotNullParameter(str2, "attractionName");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(str3, "searchWindow");
        Intrinsics.checkNotNullParameter(localDate, "searchDate");
        Intrinsics.checkNotNullParameter(str4, "parkName");
        Intrinsics.checkNotNullParameter(set, "eligibleGuests");
        Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(str5, "ineligibleReason");
        this.onboardingStatus = str;
        this.attractionName = str2;
        this.orionFacilityInfo = orionFacilityInfo;
        this.searchWindow = str3;
        this.searchDate = localDate;
        this.searchTime = localTime;
        this.parkName = str4;
        this.eligibleGuests = set;
        this.ineligibleGuests = set2;
        this.ineligibleReason = str5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionFlexReviewBookingAnalyticsScreenLoadContextMap orionFlexReviewBookingAnalyticsScreenLoadContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        Set<OrionGuestModel> set = orionFlexReviewBookingAnalyticsScreenLoadContextMap.eligibleGuests;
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
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionFlexReviewBookingAnalyticsScreenLoadContextMap orionFlexReviewBookingAnalyticsScreenLoadContextMap, MAAnalyticsProductString.Builder builder) {
        String str;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar36=:" + orionFlexReviewBookingAnalyticsScreenLoadContextMap.orionFacilityInfo.getType());
        builder.addConversionVar("eVar104=" + orionFlexReviewBookingAnalyticsScreenLoadContextMap.eligibleGuests.size());
        LocalTime localTime = orionFlexReviewBookingAnalyticsScreenLoadContextMap.searchTime;
        if (localTime == null || (str = localTime.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern())) == null) {
            str = "";
        }
        builder.addConversionVar("eVar101=:" + str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionFlexReviewBookingAnalyticsScreenLoadContextMap copy$default(OrionFlexReviewBookingAnalyticsScreenLoadContextMap orionFlexReviewBookingAnalyticsScreenLoadContextMap, String str, String str2, OrionFacilityInfo orionFacilityInfo, String str3, LocalDate localDate, LocalTime localTime, String str4, Set set, Set set2, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionFlexReviewBookingAnalyticsScreenLoadContextMap.onboardingStatus;
        }
        if ((i & 2) != 0) {
            str2 = orionFlexReviewBookingAnalyticsScreenLoadContextMap.attractionName;
        }
        if ((i & 4) != 0) {
            orionFacilityInfo = orionFlexReviewBookingAnalyticsScreenLoadContextMap.orionFacilityInfo;
        }
        if ((i & 8) != 0) {
            str3 = orionFlexReviewBookingAnalyticsScreenLoadContextMap.searchWindow;
        }
        if ((i & 16) != 0) {
            localDate = orionFlexReviewBookingAnalyticsScreenLoadContextMap.searchDate;
        }
        if ((i & 32) != 0) {
            localTime = orionFlexReviewBookingAnalyticsScreenLoadContextMap.searchTime;
        }
        if ((i & 64) != 0) {
            str4 = orionFlexReviewBookingAnalyticsScreenLoadContextMap.parkName;
        }
        if ((i & 128) != 0) {
            set = orionFlexReviewBookingAnalyticsScreenLoadContextMap.eligibleGuests;
        }
        if ((i & 256) != 0) {
            set2 = orionFlexReviewBookingAnalyticsScreenLoadContextMap.ineligibleGuests;
        }
        if ((i & 512) != 0) {
            str5 = orionFlexReviewBookingAnalyticsScreenLoadContextMap.ineligibleReason;
        }
        Set set3 = set2;
        String str6 = str5;
        String str7 = str4;
        Set set4 = set;
        LocalDate localDate2 = localDate;
        LocalTime localTime2 = localTime;
        return orionFlexReviewBookingAnalyticsScreenLoadContextMap.copy(str, str2, orionFacilityInfo, str3, localDate2, localTime2, str7, set4, set3, str6);
    }

    @NotNull
    public final Map<String, String> build() {
        String str;
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: z10.c
            public final Object invoke(Object obj) {
                return OrionFlexReviewBookingAnalyticsScreenLoadContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        String string = MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", this.orionFacilityInfo.getId(), this.eligibleGuests.size(), (String) null, new Function1() { // from class: z10.d
            public final Object invoke(Object obj) {
                return OrionFlexReviewBookingAnalyticsScreenLoadContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
        LocalDate localDate = this.searchDate;
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str2 = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        LocalTime localTime = this.searchTime;
        String str3 = "";
        if (localTime == null || (str = localTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern())) == null) {
            str = "";
        }
        int size = this.eligibleGuests.size();
        int size2 = this.ineligibleGuests.size();
        String str4 = this.ineligibleReason;
        if (str4.length() <= 0) {
            str4 = null;
        }
        if (str4 != null) {
            String str5 = "," + str4;
            if (str5 != null) {
                str3 = str5;
            }
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.onboardingStatus), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.orionFacilityInfo.getId()), TuplesKt.to("store", "Experience"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, "Eligible:" + size + ",Ineligible:" + size2 + str3), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", str2), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, str), TuplesKt.to("location", this.parkName), TuplesKt.to("search.partysize", String.valueOf(this.eligibleGuests.size())), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_TOTAL_PARTY_SIZE, String.valueOf(this.eligibleGuests.size() + this.ineligibleGuests.size())), TuplesKt.to("&&products", string), TuplesKt.to("flow.name", "Genie_Plus_Reservation")});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOnboardingStatus() {
        return this.onboardingStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getIneligibleReason() {
        return this.ineligibleReason;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final Set<OrionGuestModel> component8() {
        return this.eligibleGuests;
    }

    @NotNull
    public final Set<OrionGuestModel> component9() {
        return this.ineligibleGuests;
    }

    @NotNull
    public final OrionFlexReviewBookingAnalyticsScreenLoadContextMap copy(@NotNull String onboardingStatus, @NotNull String attractionName, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String searchWindow, @NotNull LocalDate searchDate, @Nullable LocalTime searchTime, @NotNull String parkName, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @NotNull String ineligibleReason) {
        Intrinsics.checkNotNullParameter(onboardingStatus, "onboardingStatus");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        return new OrionFlexReviewBookingAnalyticsScreenLoadContextMap(onboardingStatus, attractionName, orionFacilityInfo, searchWindow, searchDate, searchTime, parkName, eligibleGuests, ineligibleGuests, ineligibleReason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexReviewBookingAnalyticsScreenLoadContextMap)) {
            return false;
        }
        OrionFlexReviewBookingAnalyticsScreenLoadContextMap orionFlexReviewBookingAnalyticsScreenLoadContextMap = (OrionFlexReviewBookingAnalyticsScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.onboardingStatus, orionFlexReviewBookingAnalyticsScreenLoadContextMap.onboardingStatus) && Intrinsics.areEqual(this.attractionName, orionFlexReviewBookingAnalyticsScreenLoadContextMap.attractionName) && Intrinsics.areEqual(this.orionFacilityInfo, orionFlexReviewBookingAnalyticsScreenLoadContextMap.orionFacilityInfo) && Intrinsics.areEqual(this.searchWindow, orionFlexReviewBookingAnalyticsScreenLoadContextMap.searchWindow) && Intrinsics.areEqual(this.searchDate, orionFlexReviewBookingAnalyticsScreenLoadContextMap.searchDate) && Intrinsics.areEqual(this.searchTime, orionFlexReviewBookingAnalyticsScreenLoadContextMap.searchTime) && Intrinsics.areEqual(this.parkName, orionFlexReviewBookingAnalyticsScreenLoadContextMap.parkName) && Intrinsics.areEqual(this.eligibleGuests, orionFlexReviewBookingAnalyticsScreenLoadContextMap.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, orionFlexReviewBookingAnalyticsScreenLoadContextMap.ineligibleGuests) && Intrinsics.areEqual(this.ineligibleReason, orionFlexReviewBookingAnalyticsScreenLoadContextMap.ineligibleReason);
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final Set<OrionGuestModel> getEligibleGuests() {
        return this.eligibleGuests;
    }

    @NotNull
    public final Set<OrionGuestModel> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @NotNull
    public final String getIneligibleReason() {
        return this.ineligibleReason;
    }

    @NotNull
    public final String getOnboardingStatus() {
        return this.onboardingStatus;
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
        int iHashCode = ((((((((this.onboardingStatus.hashCode() * 31) + this.attractionName.hashCode()) * 31) + this.orionFacilityInfo.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + this.searchDate.hashCode()) * 31;
        LocalTime localTime = this.searchTime;
        return ((((((((iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31) + this.parkName.hashCode()) * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31) + this.ineligibleReason.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionFlexReviewBookingAnalyticsScreenLoadContextMap(onboardingStatus=" + this.onboardingStatus + ", attractionName=" + this.attractionName + ", orionFacilityInfo=" + this.orionFacilityInfo + ", searchWindow=" + this.searchWindow + ", searchDate=" + this.searchDate + ", searchTime=" + this.searchTime + ", parkName=" + this.parkName + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", ineligibleReason=" + this.ineligibleReason + ")";
    }
}
