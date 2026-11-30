package com.disney.wdpro.ma.orion.ui.dead_end.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.dead_end.analytics.maps.OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J_\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/dead_end/analytics/OrionDeadEndAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "alertTitle", "conflictMessage", "parkName", "", "searchWindowDays", "searchDate", "currentAttraction", "facilityId", "eVar36", "impactedUsers", "", "trackStateDeadEndScreenLoadIndividualRouting", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Ljava/lang/String;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDeadEndAnalyticsHelper extends OrionCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionDeadEndAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
    }

    public static /* synthetic */ void trackStateDeadEndScreenLoadIndividualRouting$default(OrionDeadEndAnalyticsHelper orionDeadEndAnalyticsHelper, String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i = 0;
        }
        orionDeadEndAnalyticsHelper.trackStateDeadEndScreenLoadIndividualRouting(str, str2, str3, i, str4, str5, str6, str7, i2);
    }

    public final void trackStateDeadEndScreenLoadIndividualRouting(@NotNull String alertTitle, @NotNull String conflictMessage, @Nullable String parkName, int searchWindowDays, @Nullable String searchDate, @Nullable String currentAttraction, @Nullable String facilityId, @NotNull String eVar36, int impactedUsers) {
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(eVar36, "eVar36");
        getAnalyticsHelper().d("commerce/experience/expeditedaccess/book/nsf_gate", this.callingClass, new OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap(alertTitle, "Gate:" + impactedUsers, conflictMessage, parkName, searchWindowDays, searchDate, currentAttraction, facilityId, eVar36).build());
    }
}
