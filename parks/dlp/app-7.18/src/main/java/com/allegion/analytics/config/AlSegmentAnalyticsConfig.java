package com.allegion.analytics.config;

import android.app.Application;
import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n¢\u0006\u0002\u0010\u000eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003JY\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\nHÆ\u0001J\u0013\u0010(\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\u0007HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\r\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0014\u0010\f\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014¨\u0006-"}, d2 = {"Lcom/allegion/analytics/config/AlSegmentAnalyticsConfig;", "Lcom/allegion/analytics/config/IAlSegmentAnalyticsConfig;", "application", "Landroid/app/Application;", "appSecretKey", "", "flushAt", "", "flushInterval", "trackDeepLinks", "", "collectDeviceId", "trackApplicationLifecycleEvents", "debugLogsEnabled", "(Landroid/app/Application;Ljava/lang/String;IIZZZZ)V", "getAppSecretKey", "()Ljava/lang/String;", "getApplication", "()Landroid/app/Application;", "getCollectDeviceId", "()Z", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "getDebugLogsEnabled", "getFlushAt", "()I", "getFlushInterval", "getTrackApplicationLifecycleEvents", "getTrackDeepLinks", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", "Analytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AlSegmentAnalyticsConfig implements IAlSegmentAnalyticsConfig {

    @NotNull
    private final String appSecretKey;

    @NotNull
    private final Application application;
    private final boolean collectDeviceId;
    private final boolean debugLogsEnabled;
    private final int flushAt;
    private final int flushInterval;
    private final boolean trackApplicationLifecycleEvents;
    private final boolean trackDeepLinks;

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

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFlushAt() {
        return this.flushAt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFlushInterval() {
        return this.flushInterval;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getTrackDeepLinks() {
        return this.trackDeepLinks;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getCollectDeviceId() {
        return this.collectDeviceId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getTrackApplicationLifecycleEvents() {
        return this.trackApplicationLifecycleEvents;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getDebugLogsEnabled() {
        return this.debugLogsEnabled;
    }

    @NotNull
    public final AlSegmentAnalyticsConfig copy(@NotNull Application application, @NotNull String appSecretKey, int flushAt, int flushInterval, boolean trackDeepLinks, boolean collectDeviceId, boolean trackApplicationLifecycleEvents, boolean debugLogsEnabled) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(appSecretKey, "appSecretKey");
        return new AlSegmentAnalyticsConfig(application, appSecretKey, flushAt, flushInterval, trackDeepLinks, collectDeviceId, trackApplicationLifecycleEvents, debugLogsEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlSegmentAnalyticsConfig)) {
            return false;
        }
        AlSegmentAnalyticsConfig alSegmentAnalyticsConfig = (AlSegmentAnalyticsConfig) other;
        return Intrinsics.areEqual(this.application, alSegmentAnalyticsConfig.application) && Intrinsics.areEqual(this.appSecretKey, alSegmentAnalyticsConfig.appSecretKey) && this.flushAt == alSegmentAnalyticsConfig.flushAt && this.flushInterval == alSegmentAnalyticsConfig.flushInterval && this.trackDeepLinks == alSegmentAnalyticsConfig.trackDeepLinks && this.collectDeviceId == alSegmentAnalyticsConfig.collectDeviceId && this.trackApplicationLifecycleEvents == alSegmentAnalyticsConfig.trackApplicationLifecycleEvents && this.debugLogsEnabled == alSegmentAnalyticsConfig.debugLogsEnabled;
    }

    public int hashCode() {
        return (((((((((((((this.application.hashCode() * 31) + this.appSecretKey.hashCode()) * 31) + Integer.hashCode(this.flushAt)) * 31) + Integer.hashCode(this.flushInterval)) * 31) + Boolean.hashCode(this.trackDeepLinks)) * 31) + Boolean.hashCode(this.collectDeviceId)) * 31) + Boolean.hashCode(this.trackApplicationLifecycleEvents)) * 31) + Boolean.hashCode(this.debugLogsEnabled);
    }

    @NotNull
    public String toString() {
        return "AlSegmentAnalyticsConfig(application=" + this.application + ", appSecretKey=" + this.appSecretKey + ", flushAt=" + this.flushAt + ", flushInterval=" + this.flushInterval + ", trackDeepLinks=" + this.trackDeepLinks + ", collectDeviceId=" + this.collectDeviceId + ", trackApplicationLifecycleEvents=" + this.trackApplicationLifecycleEvents + ", debugLogsEnabled=" + this.debugLogsEnabled + ")";
    }

    public AlSegmentAnalyticsConfig(@NotNull Application application, @NotNull String str, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(str, "appSecretKey");
        this.application = application;
        this.appSecretKey = str;
        this.flushAt = i;
        this.flushInterval = i2;
        this.trackDeepLinks = z;
        this.collectDeviceId = z2;
        this.trackApplicationLifecycleEvents = z3;
        this.debugLogsEnabled = z4;
    }

    public /* synthetic */ AlSegmentAnalyticsConfig(Application application, String str, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, str, (i3 & 4) != 0 ? 20 : i, (i3 & 8) != 0 ? 30 : i2, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? false : z2, (i3 & 64) != 0 ? false : z3, (i3 & 128) != 0 ? false : z4);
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

    @Override // com.allegion.analytics.config.IAlAnalyticsConfig
    public int getFlushAt() {
        return this.flushAt;
    }

    @Override // com.allegion.analytics.config.IAlAnalyticsConfig
    public int getFlushInterval() {
        return this.flushInterval;
    }

    @Override // com.allegion.analytics.config.IAlSegmentAnalyticsConfig
    public boolean getTrackDeepLinks() {
        return this.trackDeepLinks;
    }

    @Override // com.allegion.analytics.config.IAlSegmentAnalyticsConfig
    public boolean getCollectDeviceId() {
        return this.collectDeviceId;
    }

    @Override // com.allegion.analytics.config.IAlSegmentAnalyticsConfig
    public boolean getTrackApplicationLifecycleEvents() {
        return this.trackApplicationLifecycleEvents;
    }

    @Override // com.allegion.analytics.config.IAlSegmentAnalyticsConfig
    public boolean getDebugLogsEnabled() {
        return this.debugLogsEnabled;
    }

    @NotNull
    public final Context getContext() {
        Context applicationContext = getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }
}
