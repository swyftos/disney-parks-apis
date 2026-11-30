package com.disney.wdpro.ma.orion.ui.jam.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.analytics.maps.OrionJAMAnalyticsContinueContextMap;
import com.disney.wdpro.ma.orion.ui.jam.analytics.maps.OrionJAMAnalyticsRemoveGuestContextMap;
import com.disney.wdpro.ma.orion.ui.jam.analytics.maps.OrionJAMAnalyticsScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamNavData;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0014\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015JK\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/analytics/OrionJamAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;", "initData", "", "trackStateJAMScreenLoad", "(Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;)V", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "partyMembers", "pageDetailName", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "productId", "trackActionContinue", "(Ljava/util/Set;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;)V", "alertMessage", "alertTitle", "conflictMessage", "trackActionRemoveGuest", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V", "Ljava/lang/String;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionJamAnalyticsHelper extends OrionCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionJamAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
    }

    public final void trackActionContinue(@NotNull Set<OrionGuestModel> partyMembers, @NotNull String pageDetailName, @NotNull OrionFacilityInfo facilityInfo, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(partyMembers, "partyMembers");
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(productId, "productId");
        trackAction(OrionJamAnalyticsConstants.ACTION_NSF_CONTINUE, new OrionJAMAnalyticsContinueContextMap(String.valueOf(partyMembers.size()), pageDetailName, facilityInfo.getId(), partyMembers, productId, facilityInfo).build());
    }

    public final void trackActionRemoveGuest(@NotNull String pageDetailName, @NotNull String productId, @NotNull OrionFacilityInfo facilityInfo, @NotNull String alertMessage, @NotNull String alertTitle, @NotNull String conflictMessage, @NotNull Set<OrionGuestModel> partyMembers) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(partyMembers, "partyMembers");
        trackAction(OrionJamAnalyticsConstants.ACTION_NSF_REMOVE_GUEST, new OrionJAMAnalyticsRemoveGuestContextMap(alertTitle, pageDetailName, alertMessage, conflictMessage, facilityInfo.getId(), partyMembers, productId, facilityInfo.getType()).build());
    }

    public final void trackStateJAMScreenLoad(@NotNull OrionJamNavData initData) {
        Intrinsics.checkNotNullParameter(initData, "initData");
        getAnalyticsHelper().d(OrionJamAnalyticsConstants.VALUE_PAGE_NAME, this.callingClass, new OrionJAMAnalyticsScreenLoadContextMap(initData).build());
    }
}
