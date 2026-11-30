package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderPreArrivalReminderCardAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.maps.RecommenderReminderCardPressedContextMap;
import com.disney.wdpro.recommender.core.extensions.DateExtensionsKt;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.services.model.VQTypeEnum;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPreArrivalReminderCardAnalyticsHelper;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderGpPurchaseReminderAnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/commons/x;)V", "", "productContentId", "selectedPark", "getAnalyticParkName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "trackingContent", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "clickTypeInfo", "", "trackDayOfArrivalReminderCardClick", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;)V", RecommenderThemerConstants.TYPE, "getAnalyticsType", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "getEventString", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;)Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "analyticsEvents", "getProductString", "(Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;)Ljava/lang/String;", "getAnalyticsSection", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/commons/x;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPreArrivalCardAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPreArrivalCardAnalyticsHelper.kt\ncom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPreArrivalReminderCardAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n1#2:138\n*E\n"})
public final class RecommenderPreArrivalReminderCardAnalyticsHelper implements RecommenderGpPurchaseReminderAnalyticsUtils {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final x time;

    @Inject
    public RecommenderPreArrivalReminderCardAnalyticsHelper(@NotNull k kVar, @NotNull RecommenderThemer recommenderThemer, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.analyticsHelper = kVar;
        this.recommenderThemer = recommenderThemer;
        this.time = xVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0040 A[RETURN] */
    private final String getAnalyticParkName(String productContentId, String selectedPark) {
        String strAppendIfNotPresent;
        if (productContentId == null || (strAppendIfNotPresent = StringExtensionsKt.appendIfNotPresent(productContentId, RecommenderConstants.THEME_PARK_FACILITY_SUFFIX)) == null) {
            strAppendIfNotPresent = "";
        }
        switch (strAppendIfNotPresent) {
            case "80007944;entityType=theme-park":
                return "Magic Kingdom Park";
            case "80007998;entityType=theme-park":
                return "Disney's Hollywood Studios";
            case "80007823;entityType=theme-park":
                return "Disney's Animal Kingdom Theme Park";
            case "80007838;entityType=theme-park":
                return "EPCOT";
            default:
                return selectedPark;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getEventString$lambda$0(boolean z, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (z) {
            builder.addEvent("event209", StringUtils.STRING_ONE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getProductString$lambda$0(MAAnalyticsEventString mAAnalyticsEventString, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString != null) {
            builder.addEvents(mAAnalyticsEventString);
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderGpPurchaseReminderAnalyticsUtils, com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public /* bridge */ SList1 getAnalyticsSList(@Nullable RecommenderTrackingContent recommenderTrackingContent, @Nullable Integer num) {
        return super.getAnalyticsSList(recommenderTrackingContent, num);
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderGpPurchaseReminderAnalyticsUtils
    @NotNull
    public String getAnalyticsSection(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        switch (type.hashCode()) {
            case -359214091:
                return !type.equals("ON_DAY_OF_WINDOW") ? "" : RecommenderReminderCardAnalyticsConstants.SLIST_SECTION_TODAY;
            case 530362430:
                return !type.equals("NO_INVENTORY") ? "" : RecommenderReminderCardAnalyticsConstants.SLIST_SECTION_YOU_CAN_DO_THIS_NOW;
            case 695630880:
                return !type.equals("AVAILABLE_NOW") ? "" : RecommenderReminderCardAnalyticsConstants.SLIST_SECTION_YOU_CAN_DO_THIS_NOW;
            case 1636269232:
                return !type.equals("BEFORE_WINDOW") ? "" : RecommenderReminderCardAnalyticsConstants.SLIST_SECTION_IN_COUNTDOWN_DAYS;
            case 1808528567:
                return !type.equals("LIMITED_INVENTORY") ? "" : RecommenderReminderCardAnalyticsConstants.SLIST_SECTION_YOU_CAN_DO_THIS_NOW;
            default:
                return "";
        }
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderGpPurchaseReminderAnalyticsUtils
    @NotNull
    public String getAnalyticsType(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        switch (type.hashCode()) {
            case -359214091:
                return !type.equals("ON_DAY_OF_WINDOW") ? "" : RecommenderReminderCardAnalyticsConstants.REMINDER_CARD_PURCHASE_PRE_AVAIL;
            case 530362430:
                return !type.equals("NO_INVENTORY") ? "" : RecommenderReminderCardAnalyticsConstants.REMINDER_CARD_PURCHASE_SOLDOUT;
            case 695630880:
                return !type.equals("AVAILABLE_NOW") ? "" : RecommenderReminderCardAnalyticsConstants.REMINDER_CARD_PURCHASE_AVAILABLE;
            case 1636269232:
                return !type.equals("BEFORE_WINDOW") ? "" : RecommenderReminderCardAnalyticsConstants.REMINDER_CARD_PURCHASE_PREARRIVAL;
            case 1808528567:
                return !type.equals("LIMITED_INVENTORY") ? "" : RecommenderReminderCardAnalyticsConstants.REMINDER_CARD_PURCHASE_PARTIAL_AVAIL;
            default:
                return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002a  */
    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public MAAnalyticsEventString getEventString(@Nullable RecommenderTrackingContent trackingContent) {
        final boolean z;
        RecommenderTrackingContent.ReminderCardTrackingContent reminderCardTrackingContent = trackingContent instanceof RecommenderTrackingContent.ReminderCardTrackingContent ? (RecommenderTrackingContent.ReminderCardTrackingContent) trackingContent : null;
        if (Intrinsics.areEqual(reminderCardTrackingContent != null ? reminderCardTrackingContent.getType() : null, "AVAILABLE_NOW")) {
            z = true;
        } else {
            if (Intrinsics.areEqual(reminderCardTrackingContent != null ? reminderCardTrackingContent.getType() : null, "LIMITED_INVENTORY")) {
                z = true;
            } else {
                z = false;
            }
        }
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: l50.d
            public final Object invoke(Object obj) {
                return RecommenderPreArrivalReminderCardAnalyticsHelper.getEventString$lambda$0(z, (MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public String getProductString(@Nullable final MAAnalyticsEventString analyticsEvents) {
        Map events;
        String str = MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", "entitlementpurchase", 0, (String) null, new Function1() { // from class: l50.c
            public final Object invoke(Object obj) {
                return RecommenderPreArrivalReminderCardAnalyticsHelper.getProductString$lambda$0(analyticsEvents, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null) + RecommenderConstants.SEMI_COLON;
        if (analyticsEvents == null || (events = analyticsEvents.getEvents()) == null || !events.isEmpty()) {
            return str;
        }
        return str + RecommenderConstants.SEMI_COLON;
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public /* bridge */ String getStatus(@NotNull RecommenderThemer recommenderThemer, @Nullable Boolean bool, @Nullable VQTypeEnum vQTypeEnum) {
        return super.getStatus(recommenderThemer, bool, vQTypeEnum);
    }

    public final void trackDayOfArrivalReminderCardClick(@Nullable RecommenderTrackingContent trackingContent, @NotNull RecommenderAnalyticsCardClickTypeInfo clickTypeInfo) {
        Date selectedDate;
        Date selectedDate2;
        Intrinsics.checkNotNullParameter(clickTypeInfo, "clickTypeInfo");
        LocalDate localDate = null;
        RecommenderTrackingContent.ReminderCardTrackingContent reminderCardTrackingContent = trackingContent instanceof RecommenderTrackingContent.ReminderCardTrackingContent ? (RecommenderTrackingContent.ReminderCardTrackingContent) trackingContent : null;
        SList1 analyticsSList$default = RecommenderCardAnalyticsUtils.getAnalyticsSList$default(this, trackingContent, null, 2, null);
        String status = getStatus(this.recommenderThemer, reminderCardTrackingContent != null ? Boolean.valueOf(reminderCardTrackingContent.isOnboarded()) : null, reminderCardTrackingContent != null ? reminderCardTrackingContent.getVqTypeEnum() : null);
        String analyticParkName = getAnalyticParkName(reminderCardTrackingContent != null ? reminderCardTrackingContent.getProductContentId() : null, reminderCardTrackingContent != null ? reminderCardTrackingContent.getSelectedPark() : null);
        String strValueOf = String.valueOf(ChronoUnit.DAYS.between(TimeExtensionsKt.toLocalDate(this.time), (reminderCardTrackingContent == null || (selectedDate2 = reminderCardTrackingContent.getSelectedDate()) == null) ? null : DateExtensionsKt.toLocalDate(selectedDate2, this.time)));
        MAAnalyticsEventString eventString = getEventString(trackingContent);
        String productString = getProductString(eventString);
        String string = eventString.toString();
        if (reminderCardTrackingContent != null && (selectedDate = reminderCardTrackingContent.getSelectedDate()) != null) {
            localDate = DateExtensionsKt.toLocalDate(selectedDate, this.time);
        }
        this.analyticsHelper.b("ItineraryCardClick", new RecommenderReminderCardPressedContextMap(string, productString, localDate, clickTypeInfo.toAnalyticsLinkTypeString(), analyticParkName, analyticsSList$default.toString(), status, strValueOf).build());
    }
}
