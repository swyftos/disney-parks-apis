package com.segment.analytics.kotlin.core.platform;

import com.segment.analytics.kotlin.core.AliasEvent;
import com.segment.analytics.kotlin.core.Analytics;
import com.segment.analytics.kotlin.core.BaseEvent;
import com.segment.analytics.kotlin.core.GroupEvent;
import com.segment.analytics.kotlin.core.IdentifyEvent;
import com.segment.analytics.kotlin.core.ScreenEvent;
import com.segment.analytics.kotlin.core.Settings;
import com.segment.analytics.kotlin.core.TrackEvent;
import com.urbanairship.AirshipConfigOptions;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0012H\u0016¨\u0006\u0013"}, d2 = {"Lcom/segment/analytics/kotlin/core/platform/EventPlugin;", "Lcom/segment/analytics/kotlin/core/platform/Plugin;", "alias", "Lcom/segment/analytics/kotlin/core/BaseEvent;", "payload", "Lcom/segment/analytics/kotlin/core/AliasEvent;", "execute", "event", "flush", "", "group", "Lcom/segment/analytics/kotlin/core/GroupEvent;", "identify", "Lcom/segment/analytics/kotlin/core/IdentifyEvent;", "reset", "screen", "Lcom/segment/analytics/kotlin/core/ScreenEvent;", "track", "Lcom/segment/analytics/kotlin/core/TrackEvent;", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface EventPlugin extends Plugin {
    @Nullable
    BaseEvent alias(@NotNull AliasEvent payload);

    @Override // com.segment.analytics.kotlin.core.platform.Plugin
    @Nullable
    BaseEvent execute(@NotNull BaseEvent event);

    void flush();

    @Nullable
    BaseEvent group(@NotNull GroupEvent payload);

    @Nullable
    BaseEvent identify(@NotNull IdentifyEvent payload);

    void reset();

    @Nullable
    BaseEvent screen(@NotNull ScreenEvent payload);

    @Nullable
    BaseEvent track(@NotNull TrackEvent payload);

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        @Nullable
        public static BaseEvent alias(@NotNull EventPlugin eventPlugin, @NotNull AliasEvent aliasEvent) {
            Intrinsics.checkNotNullParameter(aliasEvent, "payload");
            return aliasEvent;
        }

        public static void flush(@NotNull EventPlugin eventPlugin) {
        }

        @Nullable
        public static BaseEvent group(@NotNull EventPlugin eventPlugin, @NotNull GroupEvent groupEvent) {
            Intrinsics.checkNotNullParameter(groupEvent, "payload");
            return groupEvent;
        }

        @Nullable
        public static BaseEvent identify(@NotNull EventPlugin eventPlugin, @NotNull IdentifyEvent identifyEvent) {
            Intrinsics.checkNotNullParameter(identifyEvent, "payload");
            return identifyEvent;
        }

        public static void reset(@NotNull EventPlugin eventPlugin) {
        }

        @Nullable
        public static BaseEvent screen(@NotNull EventPlugin eventPlugin, @NotNull ScreenEvent screenEvent) {
            Intrinsics.checkNotNullParameter(screenEvent, "payload");
            return screenEvent;
        }

        @Nullable
        public static BaseEvent track(@NotNull EventPlugin eventPlugin, @NotNull TrackEvent trackEvent) {
            Intrinsics.checkNotNullParameter(trackEvent, "payload");
            return trackEvent;
        }

        public static void setup(@NotNull EventPlugin eventPlugin, @NotNull Analytics analytics) {
            Intrinsics.checkNotNullParameter(analytics, AirshipConfigOptions.FEATURE_ANALYTICS);
            Plugin.DefaultImpls.setup(eventPlugin, analytics);
        }

        public static void update(@NotNull EventPlugin eventPlugin, @NotNull Settings settings, @NotNull Plugin.UpdateType updateType) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            Intrinsics.checkNotNullParameter(updateType, "type");
            Plugin.DefaultImpls.update(eventPlugin, settings, updateType);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Nullable
        public static BaseEvent execute(@NotNull EventPlugin eventPlugin, @NotNull BaseEvent baseEvent) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(baseEvent, "event");
            if (baseEvent instanceof IdentifyEvent) {
                return eventPlugin.identify((IdentifyEvent) baseEvent);
            }
            if (baseEvent instanceof TrackEvent) {
                return eventPlugin.track((TrackEvent) baseEvent);
            }
            if (baseEvent instanceof GroupEvent) {
                return eventPlugin.group((GroupEvent) baseEvent);
            }
            if (baseEvent instanceof ScreenEvent) {
                return eventPlugin.screen((ScreenEvent) baseEvent);
            }
            if (baseEvent instanceof AliasEvent) {
                return eventPlugin.alias((AliasEvent) baseEvent);
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
