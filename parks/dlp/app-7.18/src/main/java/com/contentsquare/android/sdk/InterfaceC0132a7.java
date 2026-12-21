package com.contentsquare.android.sdk;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.a7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public interface InterfaceC0132a7 {
    @NotNull
    int a();

    @Nullable
    Object a(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    EnumC0194h b();

    @Nullable
    Object b(@NotNull Continuation<? super JSONObject> continuation);

    void c();

    void start();
}
