package com.disney.wdpro.ma.orion.ui.hub.analytics.maps;

import com.disney.wdpro.ma.orion.hub.OrionHubTabType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/hub/analytics/maps/OrionHubTabClickContextMap;", "", ServicesConstants.TYPE, "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;", "<init>", "(Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;)V", "getType", "()Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;", "build", "", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionHubTabClickContextMap {
    public static final int $stable = 0;

    @NotNull
    private final OrionHubTabType type;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionHubTabType.values().length];
            try {
                iArr[OrionHubTabType.DAY_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionHubTabType.TIP_BOARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OrionHubTabClickContextMap(@NotNull OrionHubTabType orionHubTabType) {
        Intrinsics.checkNotNullParameter(orionHubTabType, ServicesConstants.TYPE);
        this.type = orionHubTabType;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Map<String, String> build() throws NoWhenBranchMatchedException {
        String str;
        int i = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i == 1) {
            str = "TipBoard";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = OrionCommonAnalyticsConstants.VALUE_DAY_VIEW_LINK_CATEGORY;
        }
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", str), TuplesKt.to("flow.name", "Genie_TipBoard")});
    }

    @NotNull
    public final OrionHubTabType getType() {
        return this.type;
    }
}
