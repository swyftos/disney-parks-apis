package com.disney.wdpro.ma.orion.ui.party.change.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/maps/OrionIndividualChangeParySelectionOrUnSelectionContextMap;", "", "<init>", "()V", "build", "", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionIndividualChangeParySelectionOrUnSelectionContextMap {
    public static final int $stable = 0;

    @NotNull
    public static final OrionIndividualChangeParySelectionOrUnSelectionContextMap INSTANCE = new OrionIndividualChangeParySelectionOrUnSelectionContextMap();

    private OrionIndividualChangeParySelectionOrUnSelectionContextMap() {
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
    }
}
