package com.allegion.analytics.appcenter;

import com.allegion.analytics.appcenter.config.AlAppCenterAnalyticsConfig;
import com.allegion.analytics.appcenter.tracker.AlAppCenterEventTracker;
import com.allegion.analytics.appcenter.tracker.AlCompositeEventTracker;
import com.allegion.analytics.appcenter.tracker.AlLoggingEventTracker;
import com.allegion.analytics.appcenter.tracker.IAlEventTracker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\u0000J\u0010\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u0006\u0010\u000b\u001a\u00020\u0000J\b\u0010\f\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/allegion/analytics/appcenter/AlAppCenterAnalytics;", "Lcom/allegion/analytics/appcenter/IAlAnalyticsProvider;", "config", "Lcom/allegion/analytics/appcenter/config/AlAppCenterAnalyticsConfig;", "(Lcom/allegion/analytics/appcenter/config/AlAppCenterAnalyticsConfig;)V", "compositeEventTracker", "Lcom/allegion/analytics/appcenter/tracker/AlCompositeEventTracker;", "addAppCenterEventTracker", "addEventTracker", "eventTracker", "Lcom/allegion/analytics/appcenter/tracker/IAlEventTracker;", "addLoggingEventTracker", "track", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlAppCenterAnalytics implements IAlAnalyticsProvider {

    @NotNull
    private final AlCompositeEventTracker compositeEventTracker;

    @NotNull
    private final AlAppCenterAnalyticsConfig config;

    public AlAppCenterAnalytics(@NotNull AlAppCenterAnalyticsConfig alAppCenterAnalyticsConfig) {
        Intrinsics.checkNotNullParameter(alAppCenterAnalyticsConfig, "config");
        this.config = alAppCenterAnalyticsConfig;
        this.compositeEventTracker = new AlCompositeEventTracker();
    }

    @NotNull
    public final AlAppCenterAnalytics addLoggingEventTracker() {
        addEventTracker((IAlEventTracker) AlLoggingEventTracker.INSTANCE.instance(this.config));
        return this;
    }

    @Override // com.allegion.analytics.appcenter.IAlAnalyticsProvider
    @NotNull
    public AlAppCenterAnalytics addEventTracker(@NotNull IAlEventTracker eventTracker) {
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        this.compositeEventTracker.add(eventTracker);
        return this;
    }

    @Override // com.allegion.analytics.appcenter.IAlAnalyticsProvider
    @NotNull
    public IAlEventTracker track() {
        return this.compositeEventTracker;
    }

    @NotNull
    public final AlAppCenterAnalytics addAppCenterEventTracker() {
        addEventTracker((IAlEventTracker) AlAppCenterEventTracker.INSTANCE.instance(this.config));
        return this;
    }
}
