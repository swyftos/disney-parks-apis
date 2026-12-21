package com.allegion.analytics.appcenter;

import com.allegion.analytics.appcenter.config.AlAppCenterAnalyticsConfig;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/allegion/analytics/appcenter/AlAnalytics;", "", "()V", "initialize", "", "config", "Lcom/allegion/analytics/appcenter/AlAnalyticsConfig;", "Lcom/allegion/analytics/appcenter/AlAppCenterAnalytics;", "Lcom/allegion/analytics/appcenter/config/AlAppCenterAnalyticsConfig;", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlAnalytics {

    @NotNull
    public static final AlAnalytics INSTANCE = new AlAnalytics();

    private AlAnalytics() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This method is deprecated, use segment initialization for analytics.", replaceWith = @ReplaceWith(expression = "com.allegion.analytics.AlAnalytics.initializeAlAnalyticsTracker()", imports = {}))
    @JvmStatic
    @NotNull
    public static final AlAppCenterAnalytics initialize(@NotNull AlAppCenterAnalyticsConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new AlAppCenterAnalytics(config);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This method is deprecated, use segment initialization for analytics.", replaceWith = @ReplaceWith(expression = "com.allegion.analytics.AlAnalytics.initializeAlAnalyticsLogging()", imports = {}))
    @JvmStatic
    public static final void initialize(@NotNull AlAnalyticsConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AlAnalyticsLogging.initialize(config);
    }
}
