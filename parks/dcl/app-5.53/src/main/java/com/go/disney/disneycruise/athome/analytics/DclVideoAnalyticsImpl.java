package com.go.disney.disneycruise.athome.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.video.VideoPlayerAnalytics;
import java.util.Map;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclVideoAnalyticsImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\fH\u0016J$\u0010\r\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/athome/analytics/DclVideoAnalyticsImpl;", "Lcom/go/disney/disneycruise/video/VideoPlayerAnalytics;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "getAtHomeAnalytics", "()Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "trackAction", "", "", "analyticsContext", "", "trackState", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DclVideoAnalyticsImpl implements VideoPlayerAnalytics {
    public static final int $stable = 8;
    private final AtHomeAnalytics atHomeAnalytics;

    public DclVideoAnalyticsImpl(AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public final AtHomeAnalytics getAtHomeAnalytics() {
        return this.atHomeAnalytics;
    }

    @Override // com.go.disney.disneycruise.video.VideoPlayerAnalytics
    public void trackAction(String trackAction, Map<String, String> analyticsContext) {
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        this.atHomeAnalytics.createBasicAnalytics().addContextData(analyticsContext).trackAction(trackAction);
    }

    @Override // com.go.disney.disneycruise.video.VideoPlayerAnalytics
    public void trackState(String trackState, Map<String, String> analyticsContext) {
        Intrinsics.checkNotNullParameter(trackState, "trackState");
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        this.atHomeAnalytics.createBasicAnalytics().addContextData(analyticsContext).trackState(trackState);
    }
}
