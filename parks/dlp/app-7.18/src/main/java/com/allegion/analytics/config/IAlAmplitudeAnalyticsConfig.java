package com.allegion.analytics.config;

import com.amplitude.android.AutocaptureOption;
import com.amplitude.common.Logger;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/allegion/analytics/config/IAlAmplitudeAnalyticsConfig;", "Lcom/allegion/analytics/config/IAlAnalyticsConfig;", "autoCaptureOption", "", "Lcom/amplitude/android/AutocaptureOption;", "getAutoCaptureOption", "()Ljava/util/Set;", "logLevel", "Lcom/amplitude/common/Logger$LogMode;", "getLogLevel", "()Lcom/amplitude/common/Logger$LogMode;", "sampleRate", "", "getSampleRate", "()D", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface IAlAmplitudeAnalyticsConfig extends IAlAnalyticsConfig {
    @NotNull
    Set<AutocaptureOption> getAutoCaptureOption();

    @NotNull
    Logger.LogMode getLogLevel();

    double getSampleRate();
}
