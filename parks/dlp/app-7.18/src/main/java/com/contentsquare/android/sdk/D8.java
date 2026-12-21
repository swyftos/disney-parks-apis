package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nWebViewDomUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewDomUpdater.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/WebViewDomUpdater\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n819#2:56\n847#2,2:57\n*S KotlinDebug\n*F\n+ 1 WebViewDomUpdater.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/WebViewDomUpdater\n*L\n35#1:56\n35#1:57,2\n*E\n"})
public final class D8 {

    @NotNull
    public final K a;
    public int b;

    @NotNull
    public final Logger c;

    public D8(@NotNull K k) {
        Intrinsics.checkNotNullParameter(k, "webViewAssetCache");
        this.a = k;
        this.c = new Logger("WebViewDomUpdater");
    }
}
