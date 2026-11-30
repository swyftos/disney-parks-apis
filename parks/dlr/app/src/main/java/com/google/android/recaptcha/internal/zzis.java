package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzis {

    @NotNull
    private final WebView zza;

    @NotNull
    private final p0 zzb;

    public zzis(@NotNull WebView webView, @NotNull p0 p0Var) {
        this.zza = webView;
        this.zzb = p0Var;
    }

    public final void zzb(@NotNull String str, @NotNull String... strArr) {
        i.d(this.zzb, (CoroutineContext) null, (r0) null, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null), 3, (Object) null);
    }
}
