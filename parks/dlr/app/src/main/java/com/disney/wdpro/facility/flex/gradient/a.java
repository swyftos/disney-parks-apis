package com.disney.wdpro.facility.flex.gradient;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/util/gradient/a;", "", "", "", "", "tabGradientDefaults", "()Ljava/util/Map;", "Lcom/disney/wdpro/support/util/gradient/b;", "getGradientVisibilityState", "()Lcom/disney/wdpro/support/util/gradient/b;", "gradientVisibilityState", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @NotNull
    b getGradientVisibilityState();

    @NotNull
    default Map<String, Boolean> tabGradientDefaults() {
        return MapsKt.emptyMap();
    }
}
