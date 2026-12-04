package com.contentsquare.android.sdk;

import com.contentsquare.android.internal.core.telemetry.event.StatisticRecord;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.r7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface InterfaceC0271r7<T> {
    @Nullable
    Object a(StatisticRecord statisticRecord, @NotNull O3.e eVar);

    @Nullable
    Object a(@NotNull Continuation<? super T> continuation);

    @Nullable
    Unit clear();
}
