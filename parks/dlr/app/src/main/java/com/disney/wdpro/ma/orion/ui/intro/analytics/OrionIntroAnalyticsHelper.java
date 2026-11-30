package com.disney.wdpro.ma.orion.ui.intro.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.intro.analytics.maps.OrionIntroContinueContextMap;
import com.disney.wdpro.ma.orion.ui.intro.analytics.maps.OrionIntroLandingContextMap;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J=\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/analytics/OrionIntroAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "attractionName", "parkName", "", "isOnboarded", "productId", "Ljava/time/LocalDate;", "searchDate", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "orionFacilityInfo", "", "trackStateIntroScreenLoad", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "trackStateContinuePressed", "()V", "Ljava/lang/String;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionIntroAnalyticsHelper extends OrionCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionIntroAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
    }

    public final void trackStateContinuePressed() {
        getAnalyticsHelper().b(OrionIntroAnalyticsConstants.ACTION_INTRO_CONTINUE, OrionIntroContinueContextMap.INSTANCE.build());
    }

    public final void trackStateIntroScreenLoad(@NotNull String attractionName, @NotNull String parkName, boolean isOnboarded, @NotNull String productId, @NotNull LocalDate searchDate, @NotNull OrionFacilityInfo orionFacilityInfo) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        String analyticsOnboardingStatus = getAnalyticsOnboardingStatus(isOnboarded);
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().d(OrionIntroAnalyticsConstants.VALUE_PAGE_NAME, this.callingClass, new OrionIntroLandingContextMap(productId, orionFacilityInfo, analyticsOnboardingStatus, attractionName, parkName, str).build());
    }
}
