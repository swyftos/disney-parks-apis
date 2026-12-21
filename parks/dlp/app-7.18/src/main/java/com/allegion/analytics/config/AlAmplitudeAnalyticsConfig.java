package com.allegion.analytics.config;

import android.app.Application;
import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.amplitude.android.AutocaptureOption;
import com.amplitude.common.Logger;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003JU\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020\tHÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\n\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00060"}, d2 = {"Lcom/allegion/analytics/config/AlAmplitudeAnalyticsConfig;", "Lcom/allegion/analytics/config/IAlAmplitudeAnalyticsConfig;", "application", "Landroid/app/Application;", "appSecretKey", "", "logLevel", "Lcom/amplitude/common/Logger$LogMode;", "flushAt", "", "flushInterval", "autoCaptureOption", "", "Lcom/amplitude/android/AutocaptureOption;", "sampleRate", "", "(Landroid/app/Application;Ljava/lang/String;Lcom/amplitude/common/Logger$LogMode;IILjava/util/Set;D)V", "getAppSecretKey", "()Ljava/lang/String;", "getApplication", "()Landroid/app/Application;", "getAutoCaptureOption", "()Ljava/util/Set;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "getFlushAt", "()I", "getFlushInterval", "getLogLevel", "()Lcom/amplitude/common/Logger$LogMode;", "getSampleRate", "()D", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AlAmplitudeAnalyticsConfig implements IAlAmplitudeAnalyticsConfig {

    @NotNull
    private final String appSecretKey;

    @NotNull
    private final Application application;

    @NotNull
    private final Set<AutocaptureOption> autoCaptureOption;
    private final int flushAt;
    private final int flushInterval;

    @NotNull
    private final Logger.LogMode logLevel;
    private final double sampleRate;

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Application getApplication() {
        return this.application;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppSecretKey() {
        return this.appSecretKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Logger.LogMode getLogLevel() {
        return this.logLevel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFlushAt() {
        return this.flushAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getFlushInterval() {
        return this.flushInterval;
    }

    @NotNull
    public final Set<AutocaptureOption> component6() {
        return this.autoCaptureOption;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getSampleRate() {
        return this.sampleRate;
    }

    @NotNull
    public final AlAmplitudeAnalyticsConfig copy(@NotNull Application application, @NotNull String appSecretKey, @NotNull Logger.LogMode logLevel, int flushAt, int flushInterval, @NotNull Set<? extends AutocaptureOption> autoCaptureOption, double sampleRate) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(appSecretKey, "appSecretKey");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(autoCaptureOption, "autoCaptureOption");
        return new AlAmplitudeAnalyticsConfig(application, appSecretKey, logLevel, flushAt, flushInterval, autoCaptureOption, sampleRate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlAmplitudeAnalyticsConfig)) {
            return false;
        }
        AlAmplitudeAnalyticsConfig alAmplitudeAnalyticsConfig = (AlAmplitudeAnalyticsConfig) other;
        return Intrinsics.areEqual(this.application, alAmplitudeAnalyticsConfig.application) && Intrinsics.areEqual(this.appSecretKey, alAmplitudeAnalyticsConfig.appSecretKey) && this.logLevel == alAmplitudeAnalyticsConfig.logLevel && this.flushAt == alAmplitudeAnalyticsConfig.flushAt && this.flushInterval == alAmplitudeAnalyticsConfig.flushInterval && Intrinsics.areEqual(this.autoCaptureOption, alAmplitudeAnalyticsConfig.autoCaptureOption) && Double.compare(this.sampleRate, alAmplitudeAnalyticsConfig.sampleRate) == 0;
    }

    public int hashCode() {
        return (((((((((((this.application.hashCode() * 31) + this.appSecretKey.hashCode()) * 31) + this.logLevel.hashCode()) * 31) + Integer.hashCode(this.flushAt)) * 31) + Integer.hashCode(this.flushInterval)) * 31) + this.autoCaptureOption.hashCode()) * 31) + Double.hashCode(this.sampleRate);
    }

    @NotNull
    public String toString() {
        return "AlAmplitudeAnalyticsConfig(application=" + this.application + ", appSecretKey=" + this.appSecretKey + ", logLevel=" + this.logLevel + ", flushAt=" + this.flushAt + ", flushInterval=" + this.flushInterval + ", autoCaptureOption=" + this.autoCaptureOption + ", sampleRate=" + this.sampleRate + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AlAmplitudeAnalyticsConfig(@NotNull Application application, @NotNull String str, @NotNull Logger.LogMode logMode, int i, int i2, @NotNull Set<? extends AutocaptureOption> set, double d) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(str, "appSecretKey");
        Intrinsics.checkNotNullParameter(logMode, "logLevel");
        Intrinsics.checkNotNullParameter(set, "autoCaptureOption");
        this.application = application;
        this.appSecretKey = str;
        this.logLevel = logMode;
        this.flushAt = i;
        this.flushInterval = i2;
        this.autoCaptureOption = set;
        this.sampleRate = d;
    }

    @Override // com.allegion.analytics.config.IAlAnalyticsConfig
    @NotNull
    public Application getApplication() {
        return this.application;
    }

    @Override // com.allegion.analytics.config.IAlAnalyticsConfig
    @NotNull
    public String getAppSecretKey() {
        return this.appSecretKey;
    }

    public /* synthetic */ AlAmplitudeAnalyticsConfig(Application application, String str, Logger.LogMode logMode, int i, int i2, Set set, double d, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, str, (i3 & 4) != 0 ? Logger.LogMode.OFF : logMode, (i3 & 8) != 0 ? 20 : i, (i3 & 16) != 0 ? 30 : i2, (i3 & 32) != 0 ? SetsKt.emptySet() : set, (i3 & 64) != 0 ? 1.0d : d);
    }

    @Override // com.allegion.analytics.config.IAlAmplitudeAnalyticsConfig
    @NotNull
    public Logger.LogMode getLogLevel() {
        return this.logLevel;
    }

    @Override // com.allegion.analytics.config.IAlAnalyticsConfig
    public int getFlushAt() {
        return this.flushAt;
    }

    @Override // com.allegion.analytics.config.IAlAnalyticsConfig
    public int getFlushInterval() {
        return this.flushInterval;
    }

    @Override // com.allegion.analytics.config.IAlAmplitudeAnalyticsConfig
    @NotNull
    public Set<AutocaptureOption> getAutoCaptureOption() {
        return this.autoCaptureOption;
    }

    @Override // com.allegion.analytics.config.IAlAmplitudeAnalyticsConfig
    public double getSampleRate() {
        return this.sampleRate;
    }

    @NotNull
    public final Context getContext() {
        Context applicationContext = getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }
}
