package com.disney.wdpro.ma.orion.ui.booked_experiences.analytics;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJE\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019JM\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cJE\u0010\"\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010-¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceHalfStackSListHelper;", "Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "orionStandbyTypeResolver", "<init>", "(Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;)V", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "", MooPath.PATH_PLACE_ORDER, "suborder", "", "section", "Ljava/time/LocalTime;", "searchTime", "searchWindow", "partySize", "Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "getEASList", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;IILjava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;I)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "moduleTitle", "getFlexList", "(IILjava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;ILjava/lang/String;)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "vq", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo$PreferenceStatus;", "preferenceStatus", "oneSourceId", "getVQSList", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;IILjava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo$PreferenceStatus;Ljava/lang/String;I)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "getAnalyticsSearchDataFactory", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionBookedExperienceHalfStackSListHelper implements MAAnalyticsDurationExtensions {
    public static final int $stable = 8;

    @NotNull
    private final MAAnalyticsSearchDataFactory analyticsSearchDataFactory;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionStandbyTypeResolver orionStandbyTypeResolver;

    @NotNull
    private final x time;

    @Inject
    public OrionBookedExperienceHalfStackSListHelper(@NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull o oVar, @NotNull x xVar, @NotNull OrionStandbyTypeResolver orionStandbyTypeResolver) {
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionStandbyTypeResolver, "orionStandbyTypeResolver");
        this.analyticsSearchDataFactory = mAAnalyticsSearchDataFactory;
        this.crashHelper = oVar;
        this.time = xVar;
        this.orionStandbyTypeResolver = orionStandbyTypeResolver;
    }

    @NotNull
    public final MAAnalyticsSearchDataFactory getAnalyticsSearchDataFactory() {
        return this.analyticsSearchDataFactory;
    }

    @NotNull
    public final o getCrashHelper() {
        return this.crashHelper;
    }

    @NotNull
    public /* bridge */ String getDurationInMinutesFrom(@Nullable LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
        return super.getDurationInMinutesFrom(localDateTime, localDateTime2);
    }

    @NotNull
    public final MAAnalyticsSList getEASList(@NotNull OrionFacilityInfo facilityInfo, int order, int suborder, @NotNull String section, @NotNull LocalTime searchTime, @NotNull String searchWindow, int partySize) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        return new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).suborder(suborder).section(section).mustDo(false).booked("Purchased").type(MAAnalyticsSList.Companion.Type.EA).oneSourceId(facilityInfo.getId()).partyMakeup(String.valueOf(partySize)).searchTime(searchTime).timeWindow(searchWindow).build();
    }

    @NotNull
    public final MAAnalyticsSList getFlexList(int order, int suborder, @NotNull String section, @NotNull LocalTime searchTime, @NotNull String searchWindow, @NotNull OrionFacilityInfo facilityInfo, int partySize, @NotNull String moduleTitle) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        return new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).type(MAAnalyticsSList.Companion.Type.LL).suborder(suborder).oneSourceId(facilityInfo.getId()).section(section).mustDo(true).booked("Y").partyMakeup(String.valueOf(partySize)).searchTime(searchTime).timeWindow(searchWindow).moduleTitle(moduleTitle).build();
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    @NotNull
    public final MAAnalyticsSList getVQSList(@NotNull OrionVirtualQueue vq, int order, int suborder, @NotNull String section, @NotNull OrionFacilityInfo.PreferenceStatus preferenceStatus, @NotNull String oneSourceId, int partySize) {
        Intrinsics.checkNotNullParameter(vq, "vq");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(preferenceStatus, "preferenceStatus");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        MAAnalyticsSList.Builder builderOneSourceId = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).suborder(suborder).section(section).mustDo(preferenceStatus.isPreferred()).booked("Joined").type(MAAnalyticsSList.Companion.Type.VQ).oneSourceId(oneSourceId);
        String waitTime = vq.getWaitTime();
        if (waitTime == null) {
            waitTime = "";
        }
        MAAnalyticsSList.Builder builderWaitTime = builderOneSourceId.waitTime(waitTime);
        String waitTime2 = vq.getWaitTime();
        return builderWaitTime.timeWindow(waitTime2 != null ? waitTime2 : "").partyMakeup(String.valueOf(partySize)).build();
    }

    public /* bridge */ long toAtLeastOneMinute(@NotNull Duration duration) {
        return super.toAtLeastOneMinute(duration);
    }
}
