package com.disney.wdpro.ma.orion.ui.common.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\t2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0014H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics$OrionLinkCategory;", "linkCategory", "", "", "getDefaultAnalyticsMap", "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics$OrionLinkCategory;)Ljava/util/Map;", "", "isOnboarded", "getAnalyticsOnboardingStatus", "(Z)Ljava/lang/String;", "action", "", "trackActionWithDefaultMap", "(Ljava/lang/String;)V", "", "contextMap", "trackAction", "(Ljava/lang/String;Ljava/util/Map;)V", "Ljava/time/LocalDateTime;", "current", "selectedTime", "getSearchWindow", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "OrionLinkCategory", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class OrionCommonAnalytics implements MAAnalyticsDurationExtensions {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics$OrionLinkCategory;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ORION", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OrionLinkCategory {
        ORION(OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        OrionLinkCategory(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<OrionLinkCategory> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.value;
        }
    }

    public OrionCommonAnalytics(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    private final Map<String, String> getDefaultAnalyticsMap(OrionLinkCategory linkCategory) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", linkCategory.toString());
        return linkedHashMap;
    }

    static /* synthetic */ Map getDefaultAnalyticsMap$default(OrionCommonAnalytics orionCommonAnalytics, OrionLinkCategory orionLinkCategory, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDefaultAnalyticsMap");
        }
        if ((i & 1) != 0) {
            orionLinkCategory = OrionLinkCategory.ORION;
        }
        return orionCommonAnalytics.getDefaultAnalyticsMap(orionLinkCategory);
    }

    @NotNull
    protected final k getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    @NotNull
    protected final String getAnalyticsOnboardingStatus(boolean isOnboarded) {
        return isOnboarded ? OrionExperienceAnalyticsConstants.VALUE_ONBOARDING_EXPERIENCES_STATUS_COMPLETE : OrionExperienceAnalyticsConstants.VALUE_ONBOARDING_EXPERIENCES_STATUS_NOT_COMPLETE;
    }

    @NotNull
    public /* bridge */ String getDurationInMinutesFrom(@Nullable LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
        return super.getDurationInMinutesFrom(localDateTime, localDateTime2);
    }

    @NotNull
    public final String getSearchWindow(@NotNull LocalDateTime current, @NotNull LocalDateTime selectedTime) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(selectedTime, "selectedTime");
        if (current.compareTo((ChronoLocalDateTime<?>) selectedTime) >= 0) {
            return "0";
        }
        Duration durationBetween = Duration.between(current.withSecond(0), selectedTime);
        Intrinsics.checkNotNullExpressionValue(durationBetween, "between(...)");
        return String.valueOf(toAtLeastOneMinute(durationBetween));
    }

    public /* bridge */ long toAtLeastOneMinute(@NotNull Duration duration) {
        return super.toAtLeastOneMinute(duration);
    }

    protected final void trackAction(@NotNull String action, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        this.analyticsHelper.b(action, contextMap);
    }

    protected final void trackActionWithDefaultMap(@NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.analyticsHelper.b(action, getDefaultAnalyticsMap$default(this, null, 1, null));
    }
}
