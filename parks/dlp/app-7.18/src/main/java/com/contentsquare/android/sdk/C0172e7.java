package com.contentsquare.android.sdk;

import com.amplitude.android.migration.DatabaseConstants;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0172e7<T extends com.contentsquare.android.internal.core.telemetry.event.a> {

    @NotNull
    public final Channel<T> a;

    @NotNull
    public final Flow<T> b;

    public C0172e7() {
        Channel<T> channelChannel$default = ChannelKt.Channel$default(10, BufferOverflow.DROP_LATEST, (Function1) null, 4, (Object) null);
        this.a = channelChannel$default;
        this.b = FlowKt.receiveAsFlow(channelChannel$default);
    }

    public final void a(@NotNull T t) {
        Intrinsics.checkNotNullParameter(t, DatabaseConstants.EVENT_FIELD);
        this.a.trySend-JP2dKIU(t);
    }

    @NotNull
    public final Flow<T> a() {
        return this.b;
    }
}
