package com.disney.wdpro.recommender.core.analytics.itinerary.passes;

import android.net.Uri;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJa\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001a\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPostPurchaseAnalyticsHelper;", "", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/commons/x;)V", "", "bannerDate", "buildMultiPassAnalyticsListValue", "(Ljava/lang/String;)Ljava/lang/String;", "", "isDayOf", "buildPremierAnalyticsListValue", "(Z)Ljava/lang/String;", "ctaText", "dynamicModuleId", "imageRef", "buttonType", "analyticsPageDetailName", "sListString", RecommenderPostPurchaseAnalyticsHelper.TEMPLATE, "", "buildDashboardCardAnalyticsMap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "getAssetId", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/commons/x;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPostPurchaseAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPostPurchaseAnalyticsHelper.kt\ncom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPostPurchaseAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
public final class RecommenderPostPurchaseAnalyticsHelper {

    @NotNull
    private static final String ANALYTICS_MODULE_ID = "contentid";

    @NotNull
    private static final String ANALYTICS_MULTI_PASS_CONTEXT = "LightningLane";

    @NotNull
    private static final String ANALYTICS_PREMIER_CONTEXT = "PremierPass";

    @NotNull
    private static final String ANALYTICS_SEGMENT_ID_DAY_OF = "PresentEntitlement";

    @NotNull
    private static final String ANALYTICS_SEGMENT_ID_PRE_ARRIVAL = "FutureEntitlement";

    @NotNull
    private static final String ANALYTICS_TYPE = "Contextual";

    @NotNull
    private static final String DASHBOARD_MODULE_CLICK = "ModuleClick";

    @NotNull
    private static final String LINK_CATEGORY_DASHBOARD = "Dashboard";

    @NotNull
    private static final String TEMPLATE = "templateType";

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Inject
    public RecommenderPostPurchaseAnalyticsHelper(@NotNull DateTimeUtils dateTimeUtils, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.dateTimeUtils = dateTimeUtils;
        this.time = xVar;
    }

    @NotNull
    public final Map<String, String> buildDashboardCardAnalyticsMap(@Nullable String ctaText, @Nullable String dynamicModuleId, @Nullable String imageRef, @Nullable String buttonType, @Nullable String analyticsPageDetailName, @Nullable String sListString, @Nullable String templateType) {
        Pair pair = TuplesKt.to("action", DASHBOARD_MODULE_CLICK);
        Pair pair2 = TuplesKt.to("link.category", "Dashboard");
        if (buttonType == null) {
            buttonType = "";
        }
        if (ctaText == null) {
            ctaText = "";
        }
        Pair pair3 = TuplesKt.to("link.type", buttonType + RecommenderConstants.COLON + ctaText);
        if (analyticsPageDetailName == null) {
            analyticsPageDetailName = "";
        }
        Pair pair4 = TuplesKt.to("page.detailname", analyticsPageDetailName);
        if (dynamicModuleId == null) {
            dynamicModuleId = RecommenderConstants.NONE;
        }
        Pair pair5 = TuplesKt.to("contentid", dynamicModuleId);
        if (sListString == null) {
            sListString = "";
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, TuplesKt.to("s.list1", sListString)});
        if (imageRef != null && imageRef.length() != 0) {
            mapMutableMapOf.put("assetid", getAssetId(imageRef));
        }
        if (templateType != null && templateType.length() != 0) {
            mapMutableMapOf.put(TEMPLATE, templateType);
        }
        return mapMutableMapOf;
    }

    @NotNull
    public final String buildMultiPassAnalyticsListValue(@Nullable String bannerDate) {
        return "Contextual:LightningLane:" + (bannerDate != null ? this.time.L(IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, bannerDate, (String) null, 2, (Object) null).getTime()) : true ? ANALYTICS_SEGMENT_ID_DAY_OF : ANALYTICS_SEGMENT_ID_PRE_ARRIVAL);
    }

    @NotNull
    public final String buildPremierAnalyticsListValue(boolean isDayOf) {
        return "Contextual:PremierPass:" + (isDayOf ? ANALYTICS_SEGMENT_ID_DAY_OF : ANALYTICS_SEGMENT_ID_PRE_ARRIVAL);
    }

    @NotNull
    public final String getAssetId(@Nullable String imageRef) {
        if (imageRef == null) {
            return RecommenderConstants.NONE;
        }
        Uri uri = Uri.parse(imageRef);
        String lastPathSegment = uri != null ? uri.getLastPathSegment() : null;
        return lastPathSegment == null ? RecommenderConstants.NONE : lastPathSegment;
    }
}
