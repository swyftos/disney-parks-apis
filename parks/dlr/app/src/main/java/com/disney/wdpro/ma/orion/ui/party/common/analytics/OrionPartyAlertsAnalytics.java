package com.disney.wdpro.ma.orion.ui.party.common.analytics;

import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAlertsAnalytics;", "", "trackActionMaxPartySizeExceeded", "", "error", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "numOfSelectedGuests", "", "limit", "trackActionUserAlert", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPartyAlertsAnalytics {
    void trackActionMaxPartySizeExceeded(@NotNull OrionErrors error, int numOfSelectedGuests, int limit);

    void trackActionUserAlert(@NotNull OrionErrors error, int numOfSelectedGuests);
}
