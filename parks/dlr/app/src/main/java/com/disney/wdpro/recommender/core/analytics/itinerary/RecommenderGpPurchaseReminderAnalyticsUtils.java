package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.VQTypeEnum;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J!\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderGpPurchaseReminderAnalyticsUtils;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderCardAnalyticsUtils;", "getAnalyticsSection", "", RecommenderThemerConstants.TYPE, "getAnalyticsType", "getAnalyticsSList", "Lcom/disney/wdpro/recommender/core/model/SList1;", "trackingContent", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", RecommenderThemerConstants.ORDER, "", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/core/model/SList1;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderGpPurchaseReminderAnalyticsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGpPurchaseReminderAnalyticsUtils.kt\ncom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderGpPurchaseReminderAnalyticsUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public interface RecommenderGpPurchaseReminderAnalyticsUtils extends RecommenderCardAnalyticsUtils {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static SList1 getAnalyticsSList(@NotNull RecommenderGpPurchaseReminderAnalyticsUtils recommenderGpPurchaseReminderAnalyticsUtils, @Nullable RecommenderTrackingContent recommenderTrackingContent, @Nullable Integer num) {
            return RecommenderGpPurchaseReminderAnalyticsUtils.super.getAnalyticsSList(recommenderTrackingContent, num);
        }

        @Deprecated
        @NotNull
        public static String getStatus(@NotNull RecommenderGpPurchaseReminderAnalyticsUtils recommenderGpPurchaseReminderAnalyticsUtils, @NotNull RecommenderThemer recommenderThemer, @Nullable Boolean bool, @Nullable VQTypeEnum vQTypeEnum) {
            Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
            return RecommenderGpPurchaseReminderAnalyticsUtils.super.getStatus(recommenderThemer, bool, vQTypeEnum);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x009d  */
    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    default SList1 getAnalyticsSList(@Nullable RecommenderTrackingContent trackingContent, @Nullable Integer order) {
        String analyticsType;
        String analyticsSection;
        String type;
        String type2;
        Integer numValueOf = 0;
        RecommenderTrackingContent.ReminderCardTrackingContent reminderCardTrackingContent = trackingContent instanceof RecommenderTrackingContent.ReminderCardTrackingContent ? (RecommenderTrackingContent.ReminderCardTrackingContent) trackingContent : null;
        String str = "";
        if (reminderCardTrackingContent == null || (type2 = reminderCardTrackingContent.getType()) == null || (analyticsType = getAnalyticsType(type2)) == null) {
            analyticsType = "";
        }
        if (reminderCardTrackingContent == null || (type = reminderCardTrackingContent.getType()) == null || (analyticsSection = getAnalyticsSection(type)) == null) {
            analyticsSection = "";
        }
        if (Intrinsics.areEqual(reminderCardTrackingContent != null ? reminderCardTrackingContent.getType() : null, "ON_DAY_OF_WINDOW")) {
            LocalDateTime time = reminderCardTrackingContent.getTime();
            str = time != null ? time.format(DateTimeFormatter.ofPattern("HHmm")) : null;
        }
        String type3 = reminderCardTrackingContent != null ? reminderCardTrackingContent.getType() : null;
        if (type3 == null) {
            numValueOf = null;
        } else {
            int iHashCode = type3.hashCode();
            if (iHashCode != -359214091) {
                if (iHashCode != 695630880) {
                }
            } else if (type3.equals("ON_DAY_OF_WINDOW")) {
                LocalDateTime time2 = reminderCardTrackingContent.getTime();
                numValueOf = Integer.valueOf(time2 != null ? (int) ChronoUnit.MINUTES.between(LocalDateTime.now(), time2) : 0);
            } else {
                numValueOf = null;
            }
        }
        return new SList1.Builder().order(reminderCardTrackingContent != null ? Integer.valueOf(reminderCardTrackingContent.getOrderIndex()) : null).type(analyticsType).moduleTitle("Reminder").subOrder(reminderCardTrackingContent != null ? Integer.valueOf(reminderCardTrackingContent.getSubOrderIndex()) : null).section(analyticsSection).searchTime(str).timeWindow(numValueOf).pricePer(null).build();
    }

    @NotNull
    String getAnalyticsSection(@NotNull String type);

    @NotNull
    String getAnalyticsType(@NotNull String type);
}
