package com.amplitude.core;

import com.amplitude.core.platform.ObservePlugin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fR(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR(\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/amplitude/core/State;", "", "()V", "value", "", "deviceId", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "plugins", "", "Lcom/amplitude/core/platform/ObservePlugin;", "getPlugins", "()Ljava/util/List;", "userId", "getUserId", "setUserId", "add", "", "plugin", "amplitude", "Lcom/amplitude/core/Amplitude;", "remove", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 State.kt\ncom/amplitude/core/State\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,33:1\n1855#2,2:34\n1855#2,2:36\n*S KotlinDebug\n*F\n+ 1 State.kt\ncom/amplitude/core/State\n*L\n9#1:34,2\n17#1:36,2\n*E\n"})
public final class State {
    private String deviceId;
    private final List plugins = new ArrayList();
    private String userId;

    @Nullable
    public final String getUserId() {
        return this.userId;
    }

    public final void setUserId(@Nullable String str) {
        this.userId = str;
        Iterator it = this.plugins.iterator();
        while (it.hasNext()) {
            ((ObservePlugin) it.next()).onUserIdChanged(str);
        }
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    public final void setDeviceId(@Nullable String str) {
        this.deviceId = str;
        Iterator it = this.plugins.iterator();
        while (it.hasNext()) {
            ((ObservePlugin) it.next()).onDeviceIdChanged(str);
        }
    }

    @NotNull
    public final List<ObservePlugin> getPlugins() {
        return this.plugins;
    }

    public final boolean add(@NotNull ObservePlugin plugin, @NotNull Amplitude amplitude) {
        boolean zAdd;
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        synchronized (this.plugins) {
            plugin.setup(amplitude);
            zAdd = this.plugins.add(plugin);
        }
        return zAdd;
    }

    public final boolean remove(@NotNull final ObservePlugin plugin) {
        boolean zRemoveAll;
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        synchronized (this.plugins) {
            zRemoveAll = CollectionsKt.removeAll(this.plugins, new Function1() { // from class: com.amplitude.core.State$remove$1$1
                {
                    super(1);
                }

                public final Boolean invoke(ObservePlugin observePlugin) {
                    Intrinsics.checkNotNullParameter(observePlugin, "it");
                    return Boolean.valueOf(observePlugin == plugin);
                }
            });
        }
        return zRemoveAll;
    }
}
