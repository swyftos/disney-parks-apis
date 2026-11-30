package com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/OrionNewRelicReporter;", "", "reportCustomEvent", "", "moduleName", "", ServicesConstants.TYPE, "message", "attributes", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionNewRelicReporter {
    void reportCustomEvent(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull Map<String, String> attributes);
}
