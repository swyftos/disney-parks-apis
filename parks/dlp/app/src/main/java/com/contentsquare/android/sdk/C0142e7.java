package com.contentsquare.android.sdk;

import com.contentsquare.android.internal.core.telemetry.event.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.e7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0142e7<T extends com.contentsquare.android.internal.core.telemetry.event.a> {

    @NotNull
    public final Channel<T> a;

    @NotNull
    public final Flow<T> b;

    public C0142e7() {
        Channel<T> channelChannel$default = ChannelKt.Channel$default(10, BufferOverflow.DROP_LATEST, (Function1) null, 4, (Object) null);
        this.a = channelChannel$default;
        this.b = FlowKt.receiveAsFlow(channelChannel$default);
    }

    public final void a(@NotNull T t) {
        Intrinsics.checkNotNullParameter(t, "event");
        this.a.trySend-JP2dKIU(t);
    }

    @NotNull
    public final Flow<T> a() {
        return this.b;
    }
}
