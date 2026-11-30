package com.go.disney.disneycruise.di.video;

import com.disney.wdpro.analytics.AnalyticsHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmptyAnalyticsHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010'\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJI\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042.\u0010\r\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f0\u000b\"\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\t\u0010\u000eJ;\u0010\u0011\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/di/video/EmptyAnalyticsHelper;", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "()V", "", "action", "", "analyticsContext", "", "trackAction", "(Ljava/lang/String;Ljava/util/Map;)V", "", "", "contextEntries", "(Ljava/lang/String;[Ljava/util/Map$Entry;)V", "state", "callingName", "trackStateWithSTEM", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getDefaultContext", "()Ljava/util/Map;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmptyAnalyticsHelper implements AnalyticsHelper {
    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public void trackAction(String action, Map<String, String> analyticsContext) {
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public void trackAction(String action, Map.Entry<String, String>... contextEntries) {
        Intrinsics.checkNotNullParameter(contextEntries, "contextEntries");
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public void trackStateWithSTEM(String state, String callingName, Map<String, String> analyticsContext) {
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public Map<String, String> getDefaultContext() {
        return new LinkedHashMap();
    }
}
