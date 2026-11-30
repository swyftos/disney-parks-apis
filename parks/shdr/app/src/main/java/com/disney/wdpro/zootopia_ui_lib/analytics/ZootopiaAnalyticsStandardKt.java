package com.disney.wdpro.zootopia_ui_lib.analytics;

import com.disney.wdpro.analytics.AnalyticsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"createAnalyticsBuilder", "Lcom/disney/wdpro/zootopia_ui_lib/analytics/ZootopiaAnalyticsBuilder;", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "zootopia-ui-lib_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaAnalyticsStandardKt {
    public static final ZootopiaAnalyticsBuilder createAnalyticsBuilder(String str, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new ZootopiaAnalyticsBuilder(analyticsHelper).setEventName(str);
    }
}
