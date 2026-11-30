package com.disney.wdpro.commons.config;

import com.disney.wdpro.analytics.u;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commons/config/TimeTrackerConfigImpl;", "Lcom/disney/wdpro/analytics/u;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "<init>", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "", "isTimeTrackingEnabled", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getThresholdMillis", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Companion", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TimeTrackerConfigImpl implements u {
    public static final int DEFAULT_THRESHOLD_MILLIS = 0;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @Inject
    public TimeTrackerConfigImpl(@NotNull LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        this.liveConfigurations = liveConfigurations;
    }

    @Nullable
    public Object getThresholdMillis(@NotNull Continuation<? super Integer> continuation) {
        return this.liveConfigurations.awaitMinSpinnerTimeOr(0, continuation);
    }

    @Nullable
    public Object isTimeTrackingEnabled(@NotNull Continuation<? super Boolean> continuation) {
        return this.liveConfigurations.awaitIsSpinnerTrackingEnabled(continuation);
    }
}
