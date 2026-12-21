package com.amplitude.core.platform;

import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.core.Amplitude;
import com.amplitude.core.events.BaseEvent;
import com.amplitude.core.events.GroupIdentifyEvent;
import com.amplitude.core.events.IdentifyEvent;
import com.amplitude.core.events.RevenueEvent;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/amplitude/core/platform/DestinationPlugin;", "Lcom/amplitude/core/platform/EventPlugin;", "()V", "amplitude", "Lcom/amplitude/core/Amplitude;", "getAmplitude", "()Lcom/amplitude/core/Amplitude;", "setAmplitude", "(Lcom/amplitude/core/Amplitude;)V", "enabled", "", "getEnabled$core", "()Z", "setEnabled$core", "(Z)V", "timeline", "Lcom/amplitude/core/platform/Timeline;", LiveUpdateRequest.TYPE, "Lcom/amplitude/core/platform/Plugin$Type;", "getType", "()Lcom/amplitude/core/platform/Plugin$Type;", "add", "", "plugin", "Lcom/amplitude/core/platform/Plugin;", "execute", "Lcom/amplitude/core/events/BaseEvent;", DatabaseConstants.EVENT_FIELD, "process", "remove", "setup", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class DestinationPlugin implements EventPlugin {
    public Amplitude amplitude;
    private final Plugin.Type type = Plugin.Type.Destination;
    private final Timeline timeline = new Timeline();
    private boolean enabled = true;

    @Override // com.amplitude.core.platform.Plugin
    @Nullable
    public final BaseEvent execute(@NotNull BaseEvent event) {
        Intrinsics.checkNotNullParameter(event, DatabaseConstants.EVENT_FIELD);
        return null;
    }

    @Override // com.amplitude.core.platform.Plugin
    @NotNull
    public Plugin.Type getType() {
        return this.type;
    }

    @Override // com.amplitude.core.platform.Plugin
    @NotNull
    public Amplitude getAmplitude() {
        Amplitude amplitude = this.amplitude;
        if (amplitude != null) {
            return amplitude;
        }
        Intrinsics.throwUninitializedPropertyAccessException("amplitude");
        return null;
    }

    @Override // com.amplitude.core.platform.Plugin
    public void setAmplitude(@NotNull Amplitude amplitude) {
        Intrinsics.checkNotNullParameter(amplitude, "<set-?>");
        this.amplitude = amplitude;
    }

    /* JADX INFO: renamed from: getEnabled$core, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public final void setEnabled$core(boolean z) {
        this.enabled = z;
    }

    @Override // com.amplitude.core.platform.Plugin
    public void setup(@NotNull Amplitude amplitude) {
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        super.setup(amplitude);
        this.timeline.setAmplitude(amplitude);
    }

    public final void add(@NotNull Plugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        plugin.setAmplitude(getAmplitude());
        this.timeline.add(plugin);
    }

    public final void remove(@NotNull Plugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        this.timeline.remove(plugin);
    }

    @Nullable
    public final BaseEvent process(@Nullable BaseEvent event) {
        BaseEvent baseEventTrack;
        if (!this.enabled) {
            return null;
        }
        BaseEvent baseEventApplyPlugins = this.timeline.applyPlugins(Plugin.Type.Enrichment, this.timeline.applyPlugins(Plugin.Type.Before, event));
        if (baseEventApplyPlugins == null) {
            return null;
        }
        if (baseEventApplyPlugins instanceof IdentifyEvent) {
            baseEventTrack = identify((IdentifyEvent) baseEventApplyPlugins);
        } else if (baseEventApplyPlugins instanceof GroupIdentifyEvent) {
            baseEventTrack = groupIdentify((GroupIdentifyEvent) baseEventApplyPlugins);
        } else if (baseEventApplyPlugins instanceof RevenueEvent) {
            baseEventTrack = revenue((RevenueEvent) baseEventApplyPlugins);
        } else {
            baseEventTrack = track(baseEventApplyPlugins);
        }
        return baseEventTrack;
    }
}
