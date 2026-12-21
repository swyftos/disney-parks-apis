package com.contentsquare.android.sdk;

import com.contentsquare.android.internal.core.telemetry.event.StatisticRecord;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.r7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public interface InterfaceC0301r7<T> {
    @Nullable
    Object a(StatisticRecord statisticRecord, @NotNull O3.e eVar);

    @Nullable
    Object a(@NotNull Continuation<? super T> continuation);

    @Nullable
    Unit clear();
}
