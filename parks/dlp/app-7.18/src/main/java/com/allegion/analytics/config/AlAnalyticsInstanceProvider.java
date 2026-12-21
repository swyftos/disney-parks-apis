package com.allegion.analytics.config;

import android.content.Context;
import com.amplitude.android.Amplitude;
import com.amplitude.android.AutocaptureOption;
import com.segment.analytics.kotlin.android.AndroidAnalyticsKt;
import com.segment.analytics.kotlin.core.Analytics;
import com.segment.analytics.kotlin.core.Configuration;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/allegion/analytics/config/AlAnalyticsInstanceProvider;", "", "()V", "checkForSampleRate", "", "sampleRate", "", "initializeAmplitudeAnalytics", "Lcom/amplitude/android/Amplitude;", "config", "Lcom/allegion/analytics/config/IAlAmplitudeAnalyticsConfig;", "initializeSegmentAnalytics", "Lcom/segment/analytics/kotlin/core/Analytics;", "Lcom/allegion/analytics/config/IAlSegmentAnalyticsConfig;", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlAnalyticsInstanceProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlAnalyticsInstanceProvider.kt\ncom/allegion/analytics/config/AlAnalyticsInstanceProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
public final class AlAnalyticsInstanceProvider {

    @NotNull
    public static final AlAnalyticsInstanceProvider INSTANCE = new AlAnalyticsInstanceProvider();

    private AlAnalyticsInstanceProvider() {
    }

    @NotNull
    public final Analytics initializeSegmentAnalytics(@NotNull final IAlSegmentAnalyticsConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        String appSecretKey = config.getAppSecretKey();
        Context applicationContext = config.getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return AndroidAnalyticsKt.Analytics(appSecretKey, applicationContext, new Function1<Configuration, Unit>() { // from class: com.allegion.analytics.config.AlAnalyticsInstanceProvider.initializeSegmentAnalytics.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Configuration) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull Configuration configuration) {
                Intrinsics.checkNotNullParameter(configuration, "$this$Analytics");
                configuration.setFlushAt(config.getFlushAt());
                configuration.setFlushInterval(config.getFlushInterval());
                configuration.setTrackDeepLinks(config.getTrackDeepLinks());
                configuration.setCollectDeviceId(config.getCollectDeviceId());
                configuration.setTrackApplicationLifecycleEvents(config.getTrackApplicationLifecycleEvents());
                Analytics.Companion.setDebugLogsEnabled(config.getDebugLogsEnabled());
            }
        });
    }

    @NotNull
    public final Amplitude initializeAmplitudeAnalytics(@NotNull IAlAmplitudeAnalyticsConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        String appSecretKey = config.getAppSecretKey();
        Context applicationContext = config.getApplication().getApplicationContext();
        int flushInterval = config.getFlushInterval();
        int flushAt = config.getFlushAt();
        Set<AutocaptureOption> autoCaptureOption = config.getAutoCaptureOption();
        Intrinsics.checkNotNull(applicationContext);
        Amplitude amplitude = new Amplitude(new com.amplitude.android.Configuration(appSecretKey, applicationContext, flushAt, flushInterval, null, false, null, null, null, null, null, 0, false, null, null, null, null, false, false, false, null, false, false, false, 0L, autoCaptureOption, 0L, null, null, false, null, null, null, null, -33554448, 3, null));
        amplitude.getLogger().setLogMode(config.getLogLevel());
        return amplitude;
    }

    public final boolean checkForSampleRate(double sampleRate) {
        if (0.0d > sampleRate || sampleRate > 1.0d) {
            throw new IllegalArgumentException("Sample rate must be between 0 and 1");
        }
        return sampleRate <= Random.Default.nextDouble();
    }
}
