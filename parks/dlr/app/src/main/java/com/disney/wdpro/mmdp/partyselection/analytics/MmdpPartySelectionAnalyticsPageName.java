package com.disney.wdpro.mmdp.partyselection.analytics;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/analytics/MmdpPartySelectionAnalyticsPageName;", "", "<init>", "()V", "ENROLLMENT_PAGE", "", "ADD_FLOW", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpPartySelectionAnalyticsPageName {

    @NotNull
    public static final String ADD_FLOW = "tools/digitalpass/modify/selectguests";

    @NotNull
    public static final String ENROLLMENT_PAGE = "tools/digitalpass/enrollment/selectguests";

    @NotNull
    public static final MmdpPartySelectionAnalyticsPageName INSTANCE = new MmdpPartySelectionAnalyticsPageName();

    private MmdpPartySelectionAnalyticsPageName() {
    }
}
