package com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.maps.OrionFlexReviewBookingSoldOutStateContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003JY\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/maps/OrionFlexReviewBookingSoldOutStateContextMap;", "", "parkName", "", "alertMessage", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", MooPath.PATH_GUESTS, "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "searchTime", "Ljava/time/LocalTime;", "searchWindowMinutes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Ljava/lang/String;)V", "getParkName", "()Ljava/lang/String;", "getAlertMessage", "getSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getGuests", "()Ljava/util/Set;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getSearchTime", "()Ljava/time/LocalTime;", "getSearchWindowMinutes", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexReviewBookingSoldOutStateContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexReviewBookingSoldOutStateContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/maps/OrionFlexReviewBookingSoldOutStateContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1761#2,3:71\n*S KotlinDebug\n*F\n+ 1 OrionFlexReviewBookingSoldOutStateContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/maps/OrionFlexReviewBookingSoldOutStateContextMap\n*L\n38#1:71,3\n*E\n"})
public final /* data */ class OrionFlexReviewBookingSoldOutStateContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String alertMessage;

    @Nullable
    private final OrionFacilityInfo facilityInfo;

    @NotNull
    private final Set<OrionGuestModel> guests;

    @NotNull
    private final String parkName;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    @Nullable
    private final LocalTime searchTime;

    @NotNull
    private final String searchWindowMinutes;

    public OrionFlexReviewBookingSoldOutStateContextMap(@NotNull String str, @NotNull String str2, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull Set<OrionGuestModel> set, @Nullable OrionFacilityInfo orionFacilityInfo, @Nullable LocalTime localTime, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "alertMessage");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(set, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(str3, "searchWindowMinutes");
        this.parkName = str;
        this.alertMessage = str2;
        this.searchData = mAAnalyticsSearchData;
        this.guests = set;
        this.facilityInfo = orionFacilityInfo;
        this.searchTime = localTime;
        this.searchWindowMinutes = str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionFlexReviewBookingSoldOutStateContextMap orionFlexReviewBookingSoldOutStateContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        Set<OrionGuestModel> set = orionFlexReviewBookingSoldOutStateContextMap.guests;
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
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionFlexReviewBookingSoldOutStateContextMap orionFlexReviewBookingSoldOutStateContextMap, MAAnalyticsProductString.Builder builder) {
        String str;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar("eVar104=" + orionFlexReviewBookingSoldOutStateContextMap.guests.size());
        LocalTime localTime = orionFlexReviewBookingSoldOutStateContextMap.searchTime;
        if (localTime == null || (str = localTime.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern())) == null) {
            str = "";
        }
        builder.addConversionVar("eVar101=:" + str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionFlexReviewBookingSoldOutStateContextMap copy$default(OrionFlexReviewBookingSoldOutStateContextMap orionFlexReviewBookingSoldOutStateContextMap, String str, String str2, MAAnalyticsSearchData mAAnalyticsSearchData, Set set, OrionFacilityInfo orionFacilityInfo, LocalTime localTime, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionFlexReviewBookingSoldOutStateContextMap.parkName;
        }
        if ((i & 2) != 0) {
            str2 = orionFlexReviewBookingSoldOutStateContextMap.alertMessage;
        }
        if ((i & 4) != 0) {
            mAAnalyticsSearchData = orionFlexReviewBookingSoldOutStateContextMap.searchData;
        }
        if ((i & 8) != 0) {
            set = orionFlexReviewBookingSoldOutStateContextMap.guests;
        }
        if ((i & 16) != 0) {
            orionFacilityInfo = orionFlexReviewBookingSoldOutStateContextMap.facilityInfo;
        }
        if ((i & 32) != 0) {
            localTime = orionFlexReviewBookingSoldOutStateContextMap.searchTime;
        }
        if ((i & 64) != 0) {
            str3 = orionFlexReviewBookingSoldOutStateContextMap.searchWindowMinutes;
        }
        LocalTime localTime2 = localTime;
        String str4 = str3;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
        return orionFlexReviewBookingSoldOutStateContextMap.copy(str, str2, mAAnalyticsSearchData2, set, orionFacilityInfo2, localTime2, str4);
    }

    @NotNull
    public final Map<String, String> build() {
        String id;
        String id2;
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: z10.g
            public final Object invoke(Object obj) {
                return OrionFlexReviewBookingSoldOutStateContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        MAAnalyticsProductString.Companion companion = MAAnalyticsProductString.Companion;
        OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
        String str = "";
        String string = MAAnalyticsProductString.Companion.createProductString$default(companion, "gplus", (orionFacilityInfo == null || (id2 = orionFacilityInfo.getId()) == null) ? "" : id2, this.guests.size(), (String) null, new Function1() { // from class: z10.h
            public final Object invoke(Object obj) {
                return OrionFlexReviewBookingSoldOutStateContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
        OrionFacilityInfo orionFacilityInfo2 = this.facilityInfo;
        if (orionFacilityInfo2 != null && (id = orionFacilityInfo2.getId()) != null) {
            str = id;
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, str), TuplesKt.to("store", "Experience"), TuplesKt.to("alert.message", this.alertMessage), TuplesKt.to("location", this.parkName), TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays()), TuplesKt.to("search.date", this.searchData.getSearchDate()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindowMinutes), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchData.getSearchTime()), TuplesKt.to("&&products", string), TuplesKt.to("flow.name", "Genie_Plus_Reservation")});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @NotNull
    public final Set<OrionGuestModel> component4() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSearchWindowMinutes() {
        return this.searchWindowMinutes;
    }

    @NotNull
    public final OrionFlexReviewBookingSoldOutStateContextMap copy(@NotNull String parkName, @NotNull String alertMessage, @NotNull MAAnalyticsSearchData searchData, @NotNull Set<OrionGuestModel> guests, @Nullable OrionFacilityInfo facilityInfo, @Nullable LocalTime searchTime, @NotNull String searchWindowMinutes) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(searchWindowMinutes, "searchWindowMinutes");
        return new OrionFlexReviewBookingSoldOutStateContextMap(parkName, alertMessage, searchData, guests, facilityInfo, searchTime, searchWindowMinutes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexReviewBookingSoldOutStateContextMap)) {
            return false;
        }
        OrionFlexReviewBookingSoldOutStateContextMap orionFlexReviewBookingSoldOutStateContextMap = (OrionFlexReviewBookingSoldOutStateContextMap) other;
        return Intrinsics.areEqual(this.parkName, orionFlexReviewBookingSoldOutStateContextMap.parkName) && Intrinsics.areEqual(this.alertMessage, orionFlexReviewBookingSoldOutStateContextMap.alertMessage) && Intrinsics.areEqual(this.searchData, orionFlexReviewBookingSoldOutStateContextMap.searchData) && Intrinsics.areEqual(this.guests, orionFlexReviewBookingSoldOutStateContextMap.guests) && Intrinsics.areEqual(this.facilityInfo, orionFlexReviewBookingSoldOutStateContextMap.facilityInfo) && Intrinsics.areEqual(this.searchTime, orionFlexReviewBookingSoldOutStateContextMap.searchTime) && Intrinsics.areEqual(this.searchWindowMinutes, orionFlexReviewBookingSoldOutStateContextMap.searchWindowMinutes);
    }

    @NotNull
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @Nullable
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final Set<OrionGuestModel> getGuests() {
        return this.guests;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @Nullable
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final String getSearchWindowMinutes() {
        return this.searchWindowMinutes;
    }

    public int hashCode() {
        int iHashCode = ((((((this.parkName.hashCode() * 31) + this.alertMessage.hashCode()) * 31) + this.searchData.hashCode()) * 31) + this.guests.hashCode()) * 31;
        OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
        int iHashCode2 = (iHashCode + (orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode())) * 31;
        LocalTime localTime = this.searchTime;
        return ((iHashCode2 + (localTime != null ? localTime.hashCode() : 0)) * 31) + this.searchWindowMinutes.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionFlexReviewBookingSoldOutStateContextMap(parkName=" + this.parkName + ", alertMessage=" + this.alertMessage + ", searchData=" + this.searchData + ", guests=" + this.guests + ", facilityInfo=" + this.facilityInfo + ", searchTime=" + this.searchTime + ", searchWindowMinutes=" + this.searchWindowMinutes + ")";
    }
}
