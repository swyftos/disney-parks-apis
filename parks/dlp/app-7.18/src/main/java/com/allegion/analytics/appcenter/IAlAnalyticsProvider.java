package com.allegion.analytics.appcenter;

import com.allegion.analytics.appcenter.tracker.IAlEventTracker;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0004H&¨\u0006\u0006"}, d2 = {"Lcom/allegion/analytics/appcenter/IAlAnalyticsProvider;", "", "addEventTracker", "eventTracker", "Lcom/allegion/analytics/appcenter/tracker/IAlEventTracker;", "track", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface IAlAnalyticsProvider {
    @NotNull
    IAlAnalyticsProvider addEventTracker(@NotNull IAlEventTracker eventTracker);

    @NotNull
    IAlEventTracker track();
}
