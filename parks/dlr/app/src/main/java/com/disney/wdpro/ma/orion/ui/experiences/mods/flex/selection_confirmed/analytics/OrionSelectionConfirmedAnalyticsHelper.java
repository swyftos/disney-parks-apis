package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.services.ea.models.CreateFlexModificationOfferRequestBody;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics.OrionFlexModsReviewDetailsAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.analytics.maps.OrionSelectionConfirmedActionCTAContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.analytics.maps.OrionSelectionConfirmedScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.analytics.maps.OrionSelectionDoneActionCTAContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 02\u00020\u0001:\u00010B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001bJg\u0010)\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\"\u001a\u00020\u00022\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u0002¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0019¢\u0006\u0004\b+\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/analytics/OrionSelectionConfirmedAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "dataFactory", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/analytics/OrionSelectionConfirmedProductStringHelper;", "productStringHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/analytics/OrionSelectionConfirmedProductStringHelper;Lcom/disney/wdpro/analytics/k;)V", "Ljava/time/LocalTime;", ServicesConstants.URL_PARAM_MENU_START_TIME, ServicesConstants.URL_PARAM_MENU_END_TIME, "getAnalyticsTimeString", "(Ljava/time/LocalTime;Ljava/time/LocalTime;)Ljava/lang/String;", "getReservationTime", "(Ljava/time/LocalTime;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody$ModificationType;", "changeIndicator", "getChangeIndicator", "(Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody$ModificationType;)Ljava/lang/String;", "", "trackStateImportantDetailAction", "()V", "trackStateOrionPartyExpandAction", "trackStateOrionPartyCloseAction", "attractionName", "parkName", "Ljava/time/LocalDate;", "bookingDate", "confirmationNumber", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", MooPath.PATH_GUESTS, "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "orionFacilityInfo", "changeDetail", "trackStateConfirmationScreenLoad", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/String;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody$ModificationType;Ljava/lang/String;)V", "trackActionViewMyDay", "Ljava/lang/String;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/analytics/OrionSelectionConfirmedProductStringHelper;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSelectionConfirmedAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectionConfirmedAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/analytics/OrionSelectionConfirmedAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
public final class OrionSelectionConfirmedAnalyticsHelper extends OrionCommonAnalytics {

    @NotNull
    public static final String FLEX_MODIFICATION_EXPERIENCE = "Experience";

    @NotNull
    public static final String FLEX_MODIFICATION_TIME = "Time";

    @NotNull
    private final String callingClass;

    @NotNull
    private final MAAnalyticsSearchDataFactory dataFactory;

    @NotNull
    private final OrionSelectionConfirmedProductStringHelper productStringHelper;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CreateFlexModificationOfferRequestBody.ModificationType.values().length];
            try {
                iArr[CreateFlexModificationOfferRequestBody.ModificationType.TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CreateFlexModificationOfferRequestBody.ModificationType.EXPERIENCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionSelectionConfirmedAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull x xVar, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull OrionSelectionConfirmedProductStringHelper orionSelectionConfirmedProductStringHelper, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "dataFactory");
        Intrinsics.checkNotNullParameter(orionSelectionConfirmedProductStringHelper, "productStringHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.time = xVar;
        this.dataFactory = mAAnalyticsSearchDataFactory;
        this.productStringHelper = orionSelectionConfirmedProductStringHelper;
    }

    private final String getAnalyticsTimeString(LocalTime startTime, LocalTime endTime) {
        DateTimeFormatter hourMinsAMPMPattern = DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern();
        String str = startTime != null ? startTime.format(hourMinsAMPMPattern) : null;
        String str2 = endTime != null ? endTime.format(hourMinsAMPMPattern) : null;
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + " - " + str2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getChangeIndicator(CreateFlexModificationOfferRequestBody.ModificationType changeIndicator) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[changeIndicator.ordinal()];
        if (i == 1) {
            return FLEX_MODIFICATION_TIME;
        }
        if (i == 2) {
            return "Experience";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String getReservationTime(LocalTime startTime) {
        String strReplace;
        String str = startTime != null ? startTime.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern()) : null;
        return (str == null || (strReplace = new Regex("\\s").replace(str, "")) == null) ? "" : strReplace;
    }

    public final void trackActionViewMyDay() {
        getAnalyticsHelper().b(OrionSelectionConfirmedAnalyticsConstants.VALUE_SELECTION_CONFIRMED_CONFIRM_DONE, new OrionSelectionDoneActionCTAContextMap().build());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackStateConfirmationScreenLoad(@NotNull String attractionName, @NotNull String parkName, @NotNull LocalDate bookingDate, @Nullable LocalTime startTime, @Nullable LocalTime endTime, @NotNull String confirmationNumber, @NotNull Set<OrionGuestModel> guests, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull CreateFlexModificationOfferRequestBody.ModificationType changeIndicator, @NotNull String changeDetail) throws NoWhenBranchMatchedException {
        String str;
        String strValueOf;
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(bookingDate, "bookingDate");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(changeIndicator, "changeIndicator");
        Intrinsics.checkNotNullParameter(changeDetail, "changeDetail");
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate = this.dataFactory.create(startTime, endTime, bookingDate);
        String str2 = (startTime == null || (strValueOf = String.valueOf(Duration.between(TimeExtensionsKt.toLocalDateTime(this.time), LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), startTime)).toDays())) == null) ? "0" : strValueOf;
        String id = orionFacilityInfo.getId();
        String strValueOf2 = String.valueOf(guests.size());
        if (startTime != null) {
            LocalDateTime localDateTime = TimeExtensionsKt.toLocalDateTime(this.time);
            LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), startTime);
            Intrinsics.checkNotNullExpressionValue(localDateTimeOf, "of(...)");
            String searchWindow = getSearchWindow(localDateTime, localDateTimeOf);
            if (searchWindow != null) {
                str = searchWindow;
            }
            getAnalyticsHelper().d(OrionSelectionConfirmedAnalyticsConstants.VALUE_SELECTION_CONFIRMED_PAGE_NAME, this.callingClass, new OrionSelectionConfirmedScreenLoadContextMap(attractionName, parkName, id, strValueOf2, mAAnalyticsSearchDataCreate, str, confirmationNumber, getAnalyticsTimeString(startTime, endTime), str2, OrionFlexModsReviewDetailsAnalyticsConstants.VALUE_LINK_TYPE + getChangeIndicator(changeIndicator), changeDetail, this.productStringHelper.getConfirmationScreenLoadEvent(guests).toString(), this.productStringHelper.getConfirmationScreenLoadProductString(guests, orionFacilityInfo, getReservationTime(startTime))).build());
        }
        str = "0";
        getAnalyticsHelper().d(OrionSelectionConfirmedAnalyticsConstants.VALUE_SELECTION_CONFIRMED_PAGE_NAME, this.callingClass, new OrionSelectionConfirmedScreenLoadContextMap(attractionName, parkName, id, strValueOf2, mAAnalyticsSearchDataCreate, str, confirmationNumber, getAnalyticsTimeString(startTime, endTime), str2, OrionFlexModsReviewDetailsAnalyticsConstants.VALUE_LINK_TYPE + getChangeIndicator(changeIndicator), changeDetail, this.productStringHelper.getConfirmationScreenLoadEvent(guests).toString(), this.productStringHelper.getConfirmationScreenLoadProductString(guests, orionFacilityInfo, getReservationTime(startTime))).build());
    }

    public final void trackStateImportantDetailAction() {
        getAnalyticsHelper().b(OrionSelectionConfirmedAnalyticsConstants.VALUE_SELECTION_CONFIRMED_IMPORTANT_DETAILS, new OrionSelectionConfirmedActionCTAContextMap().build());
    }

    public final void trackStateOrionPartyCloseAction() {
        getAnalyticsHelper().b(OrionSelectionConfirmedAnalyticsConstants.VALUE_SELECTION_CONFIRMED_PARTY_CLOSE, new OrionSelectionConfirmedActionCTAContextMap().build());
    }

    public final void trackStateOrionPartyExpandAction() {
        getAnalyticsHelper().b(OrionSelectionConfirmedAnalyticsConstants.VALUE_SELECTION_CONFIRMED_PARTY_EXPAND, new OrionSelectionConfirmedActionCTAContextMap().build());
    }
}
