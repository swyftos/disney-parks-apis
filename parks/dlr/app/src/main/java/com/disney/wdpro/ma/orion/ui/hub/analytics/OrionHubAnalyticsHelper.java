package com.disney.wdpro.ma.orion.ui.hub.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.hub.OrionHubTabType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.hub.analytics.maps.OrionHubTabClickContextMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/hub/analytics/OrionHubAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;", "tabType", "", "trackTabClickAction", "(Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;)V", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionHubAnalyticsHelper extends OrionCommonAnalytics {

    @NotNull
    private static final String ACTION_DAY_VIEW_CLICK = "MyDayView";

    @NotNull
    private static final String ACTION_TIP_BOARD_CLICK = "TipBoard";
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionHubTabType.values().length];
            try {
                iArr[OrionHubTabType.TIP_BOARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionHubTabType.DAY_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionHubAnalyticsHelper(@NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackTabClickAction(@NotNull OrionHubTabType tabType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Map<String, String> mapBuild = new OrionHubTabClickContextMap(tabType).build();
        int i = WhenMappings.$EnumSwitchMapping$0[tabType.ordinal()];
        if (i == 1) {
            trackAction("TipBoard", mapBuild);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            trackAction(ACTION_DAY_VIEW_CLICK, mapBuild);
        }
    }
}
