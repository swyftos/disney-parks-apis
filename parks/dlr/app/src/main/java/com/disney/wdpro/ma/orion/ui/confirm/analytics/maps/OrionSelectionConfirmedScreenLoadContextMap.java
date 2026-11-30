package com.disney.wdpro.ma.orion.ui.confirm.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.confirm.analytics.maps.OrionSelectionConfirmedScreenLoadContextMap;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030&J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u007f\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00069"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirm/analytics/maps/OrionSelectionConfirmedScreenLoadContextMap;", "", "attractionName", "", "parkName", "onBoardingStatus", MooPath.PATH_GUESTS, "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "bookingData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "minutesWindow", "confirmationNumber", "bookingTime", "currentDayToBookingDaysDuration", "reservationTime", "Ljava/time/LocalTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;)V", "getAttractionName", "()Ljava/lang/String;", "getParkName", "getOnBoardingStatus", "getGuests", "()Ljava/util/Set;", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getBookingData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getMinutesWindow", "getConfirmationNumber", "getBookingTime", "getCurrentDayToBookingDaysDuration", "getReservationTime", "()Ljava/time/LocalTime;", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSelectionConfirmedScreenLoadContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectionConfirmedScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/confirm/analytics/maps/OrionSelectionConfirmedScreenLoadContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1761#2,3:82\n*S KotlinDebug\n*F\n+ 1 OrionSelectionConfirmedScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/confirm/analytics/maps/OrionSelectionConfirmedScreenLoadContextMap\n*L\n38#1:82,3\n*E\n"})
public final /* data */ class OrionSelectionConfirmedScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String attractionName;

    @NotNull
    private final MAAnalyticsSearchData bookingData;

    @NotNull
    private final String bookingTime;

    @NotNull
    private final String confirmationNumber;

    @NotNull
    private final String currentDayToBookingDaysDuration;

    @NotNull
    private final Set<OrionGuestModel> guests;

    @NotNull
    private final String minutesWindow;

    @NotNull
    private final String onBoardingStatus;

    @NotNull
    private final OrionFacilityInfo orionFacilityInfo;

    @NotNull
    private final String parkName;

    @Nullable
    private final LocalTime reservationTime;

    public OrionSelectionConfirmedScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Set<OrionGuestModel> set, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @Nullable LocalTime localTime) {
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(str3, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(set, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "bookingData");
        Intrinsics.checkNotNullParameter(str4, "minutesWindow");
        Intrinsics.checkNotNullParameter(str5, "confirmationNumber");
        Intrinsics.checkNotNullParameter(str6, "bookingTime");
        Intrinsics.checkNotNullParameter(str7, "currentDayToBookingDaysDuration");
        this.attractionName = str;
        this.parkName = str2;
        this.onBoardingStatus = str3;
        this.guests = set;
        this.orionFacilityInfo = orionFacilityInfo;
        this.bookingData = mAAnalyticsSearchData;
        this.minutesWindow = str4;
        this.confirmationNumber = str5;
        this.bookingTime = str6;
        this.currentDayToBookingDaysDuration = str7;
        this.reservationTime = localTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionSelectionConfirmedScreenLoadContextMap orionSelectionConfirmedScreenLoadContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        Set<OrionGuestModel> set = orionSelectionConfirmedScreenLoadContextMap.guests;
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
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionSelectionConfirmedScreenLoadContextMap orionSelectionConfirmedScreenLoadContextMap, MAAnalyticsProductString.Builder builder) {
        String str;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar(OrionCommonAnalyticsKt.getEVar36(orionSelectionConfirmedScreenLoadContextMap.orionFacilityInfo));
        builder.addConversionVar("eVar104=" + orionSelectionConfirmedScreenLoadContextMap.guests.size());
        LocalTime localTime = orionSelectionConfirmedScreenLoadContextMap.reservationTime;
        if (localTime == null || (str = localTime.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern())) == null) {
            str = "";
        }
        builder.addConversionVar("eVar101=:" + str);
        builder.addConversionVar("eVar15=:" + orionSelectionConfirmedScreenLoadContextMap.confirmationNumber);
        builder.addConversionVar("eVar17=" + orionSelectionConfirmedScreenLoadContextMap.currentDayToBookingDaysDuration);
        builder.addConversionVar("eVar18=" + orionSelectionConfirmedScreenLoadContextMap.bookingData.getSearchDate());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionSelectionConfirmedScreenLoadContextMap copy$default(OrionSelectionConfirmedScreenLoadContextMap orionSelectionConfirmedScreenLoadContextMap, String str, String str2, String str3, Set set, OrionFacilityInfo orionFacilityInfo, MAAnalyticsSearchData mAAnalyticsSearchData, String str4, String str5, String str6, String str7, LocalTime localTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionSelectionConfirmedScreenLoadContextMap.attractionName;
        }
        if ((i & 2) != 0) {
            str2 = orionSelectionConfirmedScreenLoadContextMap.parkName;
        }
        if ((i & 4) != 0) {
            str3 = orionSelectionConfirmedScreenLoadContextMap.onBoardingStatus;
        }
        if ((i & 8) != 0) {
            set = orionSelectionConfirmedScreenLoadContextMap.guests;
        }
        if ((i & 16) != 0) {
            orionFacilityInfo = orionSelectionConfirmedScreenLoadContextMap.orionFacilityInfo;
        }
        if ((i & 32) != 0) {
            mAAnalyticsSearchData = orionSelectionConfirmedScreenLoadContextMap.bookingData;
        }
        if ((i & 64) != 0) {
            str4 = orionSelectionConfirmedScreenLoadContextMap.minutesWindow;
        }
        if ((i & 128) != 0) {
            str5 = orionSelectionConfirmedScreenLoadContextMap.confirmationNumber;
        }
        if ((i & 256) != 0) {
            str6 = orionSelectionConfirmedScreenLoadContextMap.bookingTime;
        }
        if ((i & 512) != 0) {
            str7 = orionSelectionConfirmedScreenLoadContextMap.currentDayToBookingDaysDuration;
        }
        if ((i & 1024) != 0) {
            localTime = orionSelectionConfirmedScreenLoadContextMap.reservationTime;
        }
        String str8 = str7;
        LocalTime localTime2 = localTime;
        String str9 = str5;
        String str10 = str6;
        MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
        String str11 = str4;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        String str12 = str3;
        return orionSelectionConfirmedScreenLoadContextMap.copy(str, str2, str12, set, orionFacilityInfo2, mAAnalyticsSearchData2, str11, str9, str10, str8, localTime2);
    }

    @NotNull
    public final Map<String, String> build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: w00.a
            public final Object invoke(Object obj) {
                return OrionSelectionConfirmedScreenLoadContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.onBoardingStatus), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.orionFacilityInfo.getId()), TuplesKt.to("store", "Experience"), TuplesKt.to("location", this.parkName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_BOOKING_WINDOW, this.currentDayToBookingDaysDuration), TuplesKt.to("booking.date", this.bookingData.getSearchDate()), TuplesKt.to("booking.time", this.bookingTime), TuplesKt.to("search.partysize", String.valueOf(this.guests.size())), TuplesKt.to("flex.reservation", "1"), TuplesKt.to("flexres.units", String.valueOf(this.guests.size())), TuplesKt.to("booking.minuteswindow", this.minutesWindow), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", this.orionFacilityInfo.getId(), this.guests.size(), (String) null, new Function1() { // from class: w00.b
            public final Object invoke(Object obj) {
                return OrionSelectionConfirmedScreenLoadContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to("confirmation", this.confirmationNumber), TuplesKt.to("flow.name", "Genie_Plus_Reservation")});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCurrentDayToBookingDaysDuration() {
        return this.currentDayToBookingDaysDuration;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final LocalTime getReservationTime() {
        return this.reservationTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOnBoardingStatus() {
        return this.onBoardingStatus;
    }

    @NotNull
    public final Set<OrionGuestModel> component4() {
        return this.guests;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MAAnalyticsSearchData getBookingData() {
        return this.bookingData;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMinutesWindow() {
        return this.minutesWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBookingTime() {
        return this.bookingTime;
    }

    @NotNull
    public final OrionSelectionConfirmedScreenLoadContextMap copy(@NotNull String attractionName, @NotNull String parkName, @NotNull String onBoardingStatus, @NotNull Set<OrionGuestModel> guests, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull MAAnalyticsSearchData bookingData, @NotNull String minutesWindow, @NotNull String confirmationNumber, @NotNull String bookingTime, @NotNull String currentDayToBookingDaysDuration, @Nullable LocalTime reservationTime) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(onBoardingStatus, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(bookingData, "bookingData");
        Intrinsics.checkNotNullParameter(minutesWindow, "minutesWindow");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(bookingTime, "bookingTime");
        Intrinsics.checkNotNullParameter(currentDayToBookingDaysDuration, "currentDayToBookingDaysDuration");
        return new OrionSelectionConfirmedScreenLoadContextMap(attractionName, parkName, onBoardingStatus, guests, orionFacilityInfo, bookingData, minutesWindow, confirmationNumber, bookingTime, currentDayToBookingDaysDuration, reservationTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectionConfirmedScreenLoadContextMap)) {
            return false;
        }
        OrionSelectionConfirmedScreenLoadContextMap orionSelectionConfirmedScreenLoadContextMap = (OrionSelectionConfirmedScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.attractionName, orionSelectionConfirmedScreenLoadContextMap.attractionName) && Intrinsics.areEqual(this.parkName, orionSelectionConfirmedScreenLoadContextMap.parkName) && Intrinsics.areEqual(this.onBoardingStatus, orionSelectionConfirmedScreenLoadContextMap.onBoardingStatus) && Intrinsics.areEqual(this.guests, orionSelectionConfirmedScreenLoadContextMap.guests) && Intrinsics.areEqual(this.orionFacilityInfo, orionSelectionConfirmedScreenLoadContextMap.orionFacilityInfo) && Intrinsics.areEqual(this.bookingData, orionSelectionConfirmedScreenLoadContextMap.bookingData) && Intrinsics.areEqual(this.minutesWindow, orionSelectionConfirmedScreenLoadContextMap.minutesWindow) && Intrinsics.areEqual(this.confirmationNumber, orionSelectionConfirmedScreenLoadContextMap.confirmationNumber) && Intrinsics.areEqual(this.bookingTime, orionSelectionConfirmedScreenLoadContextMap.bookingTime) && Intrinsics.areEqual(this.currentDayToBookingDaysDuration, orionSelectionConfirmedScreenLoadContextMap.currentDayToBookingDaysDuration) && Intrinsics.areEqual(this.reservationTime, orionSelectionConfirmedScreenLoadContextMap.reservationTime);
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final MAAnalyticsSearchData getBookingData() {
        return this.bookingData;
    }

    @NotNull
    public final String getBookingTime() {
        return this.bookingTime;
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    public final String getCurrentDayToBookingDaysDuration() {
        return this.currentDayToBookingDaysDuration;
    }

    @NotNull
    public final Set<OrionGuestModel> getGuests() {
        return this.guests;
    }

    @NotNull
    public final String getMinutesWindow() {
        return this.minutesWindow;
    }

    @NotNull
    public final String getOnBoardingStatus() {
        return this.onBoardingStatus;
    }

    @NotNull
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @Nullable
    public final LocalTime getReservationTime() {
        return this.reservationTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.attractionName.hashCode() * 31) + this.parkName.hashCode()) * 31) + this.onBoardingStatus.hashCode()) * 31) + this.guests.hashCode()) * 31) + this.orionFacilityInfo.hashCode()) * 31) + this.bookingData.hashCode()) * 31) + this.minutesWindow.hashCode()) * 31) + this.confirmationNumber.hashCode()) * 31) + this.bookingTime.hashCode()) * 31) + this.currentDayToBookingDaysDuration.hashCode()) * 31;
        LocalTime localTime = this.reservationTime;
        return iHashCode + (localTime == null ? 0 : localTime.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionSelectionConfirmedScreenLoadContextMap(attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", onBoardingStatus=" + this.onBoardingStatus + ", guests=" + this.guests + ", orionFacilityInfo=" + this.orionFacilityInfo + ", bookingData=" + this.bookingData + ", minutesWindow=" + this.minutesWindow + ", confirmationNumber=" + this.confirmationNumber + ", bookingTime=" + this.bookingTime + ", currentDayToBookingDaysDuration=" + this.currentDayToBookingDaysDuration + ", reservationTime=" + this.reservationTime + ")";
    }
}
