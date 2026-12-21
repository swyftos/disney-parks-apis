package com.amplitude.analytics.connector;

import com.amplitude.android.migration.DatabaseConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J$\u0010\u0006\u001a\u00020\u00032\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bj\u0004\u0018\u0001`\tH&¨\u0006\n"}, d2 = {"Lcom/amplitude/analytics/connector/EventBridge;", "", "logEvent", "", DatabaseConstants.EVENT_FIELD, "Lcom/amplitude/analytics/connector/AnalyticsEvent;", "setEventReceiver", "receiver", "Lkotlin/Function1;", "Lcom/amplitude/analytics/connector/AnalyticsEventReceiver;", "analytics-connector_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface EventBridge {
    void logEvent(@NotNull AnalyticsEvent event);

    void setEventReceiver(@Nullable Function1<? super AnalyticsEvent, Unit> receiver);
}
