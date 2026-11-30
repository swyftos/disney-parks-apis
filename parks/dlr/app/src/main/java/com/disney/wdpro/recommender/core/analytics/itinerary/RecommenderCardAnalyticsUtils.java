package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.VQTypeEnum;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0003H&J#\u0010\t\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH&¢\u0006\u0002\u0010\rJ)\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderCardAnalyticsUtils;", "", "getEventString", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "trackingContent", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "getProductString", "", "analyticsEvents", "getAnalyticsSList", "Lcom/disney/wdpro/recommender/core/model/SList1;", RecommenderThemerConstants.ORDER, "", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/core/model/SList1;", "getStatus", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "isOnboarded", "", "vqTypeEnum", "Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;)Ljava/lang/String;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderCardAnalyticsUtils {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static String getStatus(@NotNull RecommenderCardAnalyticsUtils recommenderCardAnalyticsUtils, @NotNull RecommenderThemer recommenderThemer, @Nullable Boolean bool, @Nullable VQTypeEnum vQTypeEnum) {
            Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
            return RecommenderCardAnalyticsUtils.super.getStatus(recommenderThemer, bool, vQTypeEnum);
        }
    }

    static /* synthetic */ SList1 getAnalyticsSList$default(RecommenderCardAnalyticsUtils recommenderCardAnalyticsUtils, RecommenderTrackingContent recommenderTrackingContent, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAnalyticsSList");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        return recommenderCardAnalyticsUtils.getAnalyticsSList(recommenderTrackingContent, num);
    }

    @NotNull
    SList1 getAnalyticsSList(@Nullable RecommenderTrackingContent trackingContent, @Nullable Integer order);

    @NotNull
    MAAnalyticsEventString getEventString(@Nullable RecommenderTrackingContent trackingContent);

    @NotNull
    String getProductString(@Nullable MAAnalyticsEventString analyticsEvents);

    @NotNull
    default String getStatus(@NotNull RecommenderThemer recommenderThemer, @Nullable Boolean isOnboarded, @Nullable VQTypeEnum vqTypeEnum) {
        String string;
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        String str = Intrinsics.areEqual(isOnboarded, Boolean.TRUE) ? "GEXP:Onboarded|" : "GEXP:NotOnboarded|";
        if (vqTypeEnum == null || (string = recommenderThemer.getString(MerlinStringType.DashboardNextPlansVQStatusFormat, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.VQ_STATUS, vqTypeEnum)))) == null) {
            string = "";
        }
        return str + string;
    }
}
