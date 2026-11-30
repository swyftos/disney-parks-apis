package com.disney.wdpro.ma.orion.ui.select_time.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.select_time.analytics.maps.OrionSelectTimeSoldOutStateContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003JY\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/analytics/maps/OrionSelectTimeSoldOutStateContextMap;", "", "parkName", "", "productId", "alertMessage", "searchTime", "Ljava/time/LocalTime;", "searchDate", "Ljava/time/LocalDate;", MooPath.PATH_GUESTS, "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Ljava/time/LocalDate;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "getParkName", "()Ljava/lang/String;", "getProductId", "getAlertMessage", "getSearchTime", "()Ljava/time/LocalTime;", "getSearchDate", "()Ljava/time/LocalDate;", "getGuests", "()Ljava/util/Set;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSelectTimeSoldOutStateContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectTimeSoldOutStateContextMap.kt\ncom/disney/wdpro/ma/orion/ui/select_time/analytics/maps/OrionSelectTimeSoldOutStateContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1761#2,3:71\n*S KotlinDebug\n*F\n+ 1 OrionSelectTimeSoldOutStateContextMap.kt\ncom/disney/wdpro/ma/orion/ui/select_time/analytics/maps/OrionSelectTimeSoldOutStateContextMap\n*L\n38#1:71,3\n*E\n"})
public final /* data */ class OrionSelectTimeSoldOutStateContextMap {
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
    private final String productId;

    @NotNull
    private final LocalDate searchDate;

    @Nullable
    private final LocalTime searchTime;

    public OrionSelectTimeSoldOutStateContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable LocalTime localTime, @NotNull LocalDate localDate, @NotNull Set<OrionGuestModel> set, @Nullable OrionFacilityInfo orionFacilityInfo) {
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "productId");
        Intrinsics.checkNotNullParameter(str3, "alertMessage");
        Intrinsics.checkNotNullParameter(localDate, "searchDate");
        Intrinsics.checkNotNullParameter(set, MooPath.PATH_GUESTS);
        this.parkName = str;
        this.productId = str2;
        this.alertMessage = str3;
        this.searchTime = localTime;
        this.searchDate = localDate;
        this.guests = set;
        this.facilityInfo = orionFacilityInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionSelectTimeSoldOutStateContextMap orionSelectTimeSoldOutStateContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        Set<OrionGuestModel> set = orionSelectTimeSoldOutStateContextMap.guests;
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
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionSelectTimeSoldOutStateContextMap orionSelectTimeSoldOutStateContextMap, MAAnalyticsProductString.Builder builder) {
        String type;
        String str;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        OrionFacilityInfo orionFacilityInfo = orionSelectTimeSoldOutStateContextMap.facilityInfo;
        String str2 = "";
        if (orionFacilityInfo == null || (type = orionFacilityInfo.getType()) == null) {
            type = "";
        }
        builder.addConversionVar("eVar36=:" + type);
        builder.addConversionVar("eVar104=" + orionSelectTimeSoldOutStateContextMap.guests.size());
        LocalTime localTime = orionSelectTimeSoldOutStateContextMap.searchTime;
        if (localTime != null && (str = localTime.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern())) != null) {
            str2 = str;
        }
        builder.addConversionVar("eVar101=:" + str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionSelectTimeSoldOutStateContextMap copy$default(OrionSelectTimeSoldOutStateContextMap orionSelectTimeSoldOutStateContextMap, String str, String str2, String str3, LocalTime localTime, LocalDate localDate, Set set, OrionFacilityInfo orionFacilityInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionSelectTimeSoldOutStateContextMap.parkName;
        }
        if ((i & 2) != 0) {
            str2 = orionSelectTimeSoldOutStateContextMap.productId;
        }
        if ((i & 4) != 0) {
            str3 = orionSelectTimeSoldOutStateContextMap.alertMessage;
        }
        if ((i & 8) != 0) {
            localTime = orionSelectTimeSoldOutStateContextMap.searchTime;
        }
        if ((i & 16) != 0) {
            localDate = orionSelectTimeSoldOutStateContextMap.searchDate;
        }
        if ((i & 32) != 0) {
            set = orionSelectTimeSoldOutStateContextMap.guests;
        }
        if ((i & 64) != 0) {
            orionFacilityInfo = orionSelectTimeSoldOutStateContextMap.facilityInfo;
        }
        Set set2 = set;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        LocalDate localDate2 = localDate;
        String str4 = str3;
        return orionSelectTimeSoldOutStateContextMap.copy(str, str2, str4, localTime, localDate2, set2, orionFacilityInfo2);
    }

    @NotNull
    public final Map<String, String> build() {
        String str = this.searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: d20.c
            public final Object invoke(Object obj) {
                return OrionSelectTimeSoldOutStateContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("location", this.parkName), TuplesKt.to("alert.message", this.alertMessage), TuplesKt.to("search.date", str), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, this.guests.size(), (String) null, new Function1() { // from class: d20.d
            public final Object invoke(Object obj) {
                return OrionSelectTimeSoldOutStateContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to("store", "Experience"), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.partysize", String.valueOf(this.guests.size())), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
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
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final Set<OrionGuestModel> component6() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final OrionSelectTimeSoldOutStateContextMap copy(@NotNull String parkName, @NotNull String productId, @NotNull String alertMessage, @Nullable LocalTime searchTime, @NotNull LocalDate searchDate, @NotNull Set<OrionGuestModel> guests, @Nullable OrionFacilityInfo facilityInfo) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        return new OrionSelectTimeSoldOutStateContextMap(parkName, productId, alertMessage, searchTime, searchDate, guests, facilityInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectTimeSoldOutStateContextMap)) {
            return false;
        }
        OrionSelectTimeSoldOutStateContextMap orionSelectTimeSoldOutStateContextMap = (OrionSelectTimeSoldOutStateContextMap) other;
        return Intrinsics.areEqual(this.parkName, orionSelectTimeSoldOutStateContextMap.parkName) && Intrinsics.areEqual(this.productId, orionSelectTimeSoldOutStateContextMap.productId) && Intrinsics.areEqual(this.alertMessage, orionSelectTimeSoldOutStateContextMap.alertMessage) && Intrinsics.areEqual(this.searchTime, orionSelectTimeSoldOutStateContextMap.searchTime) && Intrinsics.areEqual(this.searchDate, orionSelectTimeSoldOutStateContextMap.searchDate) && Intrinsics.areEqual(this.guests, orionSelectTimeSoldOutStateContextMap.guests) && Intrinsics.areEqual(this.facilityInfo, orionSelectTimeSoldOutStateContextMap.facilityInfo);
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
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    @Nullable
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    public int hashCode() {
        int iHashCode = ((((this.parkName.hashCode() * 31) + this.productId.hashCode()) * 31) + this.alertMessage.hashCode()) * 31;
        LocalTime localTime = this.searchTime;
        int iHashCode2 = (((((iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31) + this.searchDate.hashCode()) * 31) + this.guests.hashCode()) * 31;
        OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
        return iHashCode2 + (orionFacilityInfo != null ? orionFacilityInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionSelectTimeSoldOutStateContextMap(parkName=" + this.parkName + ", productId=" + this.productId + ", alertMessage=" + this.alertMessage + ", searchTime=" + this.searchTime + ", searchDate=" + this.searchDate + ", guests=" + this.guests + ", facilityInfo=" + this.facilityInfo + ")";
    }
}
