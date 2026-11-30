package com.disney.wdpro.ma.das.ui.cancel.party_cancel.analytics.maps;

import com.disney.wdpro.ma.das.ui.cancel.party_cancel.analytics.DasPartyCancelAnalyticsConstants;
import com.disney.wdpro.ma.das.ui.common.analytics.DasCommonAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/analytics/maps/DasPartyCancelDefaultContextMap;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "build", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasPartyCancelDefaultContextMap {
    public static final int $stable = 0;

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mapOf(TuplesKt.to(DasCommonAnalyticsConstants.KEY_LINK_CATEGORY, DasPartyCancelAnalyticsConstants.VALUE_CANCEL_LINK_CATEGORY));
    }
}
