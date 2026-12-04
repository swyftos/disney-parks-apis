package com.contentsquare.android.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class R8 implements Y6 {

    @Nullable
    public final String a;

    @NotNull
    public final String b;

    public R8(@NotNull Y6 y6, @NotNull String str) {
        Intrinsics.checkNotNullParameter(y6, "descriptor");
        Intrinsics.checkNotNullParameter(str, "eventWebViewTargetPath");
        this.a = y6.b();
        this.b = y6.a() + "|webview|" + str;
    }

    @Override // com.contentsquare.android.sdk.Y6
    @NotNull
    public final String a() {
        return this.b;
    }

    @Override // com.contentsquare.android.sdk.Y6
    @Nullable
    public final String b() {
        return this.a;
    }
}
