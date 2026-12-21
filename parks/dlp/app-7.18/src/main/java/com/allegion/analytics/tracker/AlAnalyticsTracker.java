package com.allegion.analytics.tracker;

import android.util.Log;
import com.allegion.analytics.config.AlAmplitudeAnalyticsConfig;
import com.allegion.analytics.config.AlAnalyticsInstanceProvider;
import com.allegion.analytics.config.IAlAnalyticsConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\u0000J\u0010\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u0006\u0010\u000b\u001a\u00020\u0000J\u0006\u0010\f\u001a\u00020\u0000J\b\u0010\r\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/allegion/analytics/tracker/AlAnalyticsTracker;", "Lcom/allegion/analytics/tracker/IAlAnalyticsProvider;", "config", "Lcom/allegion/analytics/config/IAlAnalyticsConfig;", "(Lcom/allegion/analytics/config/IAlAnalyticsConfig;)V", "compositeEventTracker", "Lcom/allegion/analytics/tracker/AlCompositeEventTracker;", "addAmplitudeAnalyticsEventTracker", "addEventTracker", "eventTracker", "Lcom/allegion/analytics/tracker/IAlEventTracker;", "addLoggingEventTracker", "addSegmentAnalyticsEventTracker", "track", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlAnalyticsTracker implements IAlAnalyticsProvider {

    @NotNull
    private final AlCompositeEventTracker compositeEventTracker;

    @NotNull
    private final IAlAnalyticsConfig config;

    public AlAnalyticsTracker(@NotNull IAlAnalyticsConfig iAlAnalyticsConfig) {
        Intrinsics.checkNotNullParameter(iAlAnalyticsConfig, "config");
        this.config = iAlAnalyticsConfig;
        this.compositeEventTracker = new AlCompositeEventTracker();
    }

    @NotNull
    public final AlAnalyticsTracker addLoggingEventTracker() {
        addEventTracker((IAlEventTracker) AlLoggingEventTracker.INSTANCE.instance(this.config));
        return this;
    }

    @NotNull
    public final AlAnalyticsTracker addSegmentAnalyticsEventTracker() {
        addEventTracker((IAlEventTracker) AlSegmentEventTracker.INSTANCE.instance(this.config));
        return this;
    }

    @NotNull
    public final AlAnalyticsTracker addAmplitudeAnalyticsEventTracker() {
        IAlAnalyticsConfig iAlAnalyticsConfig = this.config;
        if ((iAlAnalyticsConfig instanceof AlAmplitudeAnalyticsConfig) && AlAnalyticsInstanceProvider.INSTANCE.checkForSampleRate(((AlAmplitudeAnalyticsConfig) iAlAnalyticsConfig).getSampleRate())) {
            Log.d("Amplitude initialize: ", "sample rate exceeded!");
        } else {
            addEventTracker((IAlEventTracker) AlAmplitudeEventTracker.INSTANCE.instance(this.config));
        }
        return this;
    }

    @Override // com.allegion.analytics.tracker.IAlAnalyticsProvider
    @NotNull
    public AlAnalyticsTracker addEventTracker(@NotNull IAlEventTracker eventTracker) {
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        this.compositeEventTracker.add(eventTracker);
        return this;
    }

    @Override // com.allegion.analytics.tracker.IAlAnalyticsProvider
    @NotNull
    public IAlEventTracker track() {
        return this.compositeEventTracker;
    }
}
