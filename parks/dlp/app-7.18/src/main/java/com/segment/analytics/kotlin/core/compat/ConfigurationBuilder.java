package com.segment.analytics.kotlin.core.compat;

import com.segment.analytics.kotlin.core.Configuration;
import com.segment.analytics.kotlin.core.RequestFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u000eJ\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u000eJ\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/segment/analytics/kotlin/core/compat/ConfigurationBuilder;", "", "writeKey", "", "(Ljava/lang/String;)V", "configuration", "Lcom/segment/analytics/kotlin/core/Configuration;", "build", "setApiHost", "apiHost", "setApplication", "application", "setAutoAddSegmentDestination", "autoAddSegmentDestination", "", "setCdnHost", "cdnHost", "setCollectDeviceId", "collectDeviceId", "setFlushAt", "flushAt", "", "setFlushInterval", "flushInterval", "setRequestFactory", "requestFactory", "Lcom/segment/analytics/kotlin/core/RequestFactory;", "setTrackApplicationLifecycleEvents", "trackApplicationLifecycleEvents", "setTrackDeepLinks", "trackDeepLinks", "setUseLifecycleObserver", "useLifecycleObserver", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConfigurationBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigurationBuilder.kt\ncom/segment/analytics/kotlin/core/compat/ConfigurationBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
public final class ConfigurationBuilder {
    private final Configuration configuration;

    public ConfigurationBuilder(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "writeKey");
        this.configuration = new Configuration(str, null, null, false, false, false, false, 0, 0, null, null, false, null, null, null, null, 65534, null);
    }

    @NotNull
    public final ConfigurationBuilder setApplication(@Nullable Object application) {
        this.configuration.setApplication(application);
        return this;
    }

    @NotNull
    public final ConfigurationBuilder setCollectDeviceId(boolean collectDeviceId) {
        this.configuration.setCollectDeviceId(collectDeviceId);
        return this;
    }

    @NotNull
    public final ConfigurationBuilder setTrackApplicationLifecycleEvents(boolean trackApplicationLifecycleEvents) {
        this.configuration.setTrackApplicationLifecycleEvents(trackApplicationLifecycleEvents);
        return this;
    }

    @NotNull
    public final ConfigurationBuilder setUseLifecycleObserver(boolean useLifecycleObserver) {
        this.configuration.setUseLifecycleObserver(useLifecycleObserver);
        return this;
    }

    @NotNull
    public final ConfigurationBuilder setTrackDeepLinks(boolean trackDeepLinks) {
        this.configuration.setTrackDeepLinks(trackDeepLinks);
        return this;
    }

    @NotNull
    public final ConfigurationBuilder setFlushAt(int flushAt) {
        this.configuration.setFlushAt(flushAt);
        return this;
    }

    @NotNull
    public final ConfigurationBuilder setFlushInterval(int flushInterval) {
        this.configuration.setFlushInterval(flushInterval);
        return this;
    }

    @NotNull
    public final ConfigurationBuilder setAutoAddSegmentDestination(boolean autoAddSegmentDestination) {
        this.configuration.setAutoAddSegmentDestination(autoAddSegmentDestination);
        return this;
    }

    @NotNull
    public final ConfigurationBuilder setApiHost(@NotNull String apiHost) {
        Intrinsics.checkNotNullParameter(apiHost, "apiHost");
        this.configuration.setApiHost(apiHost);
        return this;
    }

    @NotNull
    public final ConfigurationBuilder setCdnHost(@NotNull String cdnHost) {
        Intrinsics.checkNotNullParameter(cdnHost, "cdnHost");
        this.configuration.setCdnHost(cdnHost);
        return this;
    }

    @NotNull
    public final ConfigurationBuilder setRequestFactory(@NotNull RequestFactory requestFactory) {
        Intrinsics.checkNotNullParameter(requestFactory, "requestFactory");
        this.configuration.setRequestFactory(requestFactory);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: build, reason: from getter */
    public final Configuration getConfiguration() {
        return this.configuration;
    }
}
