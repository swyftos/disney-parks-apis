package com.contentsquare.android.sdk;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.a7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface InterfaceC0102a7 {
    @NotNull
    int a();

    @Nullable
    Object a(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    EnumC0164h b();

    @Nullable
    Object b(@NotNull Continuation<? super JSONObject> continuation);

    void c();

    void start();
}
