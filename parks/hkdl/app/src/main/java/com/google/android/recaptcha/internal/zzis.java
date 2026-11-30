package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class zzis {
    private final WebView zza;
    private final p0 zzb;

    public zzis(WebView webView, p0 p0Var) {
        this.zza = webView;
        this.zzb = p0Var;
    }

    public final void zzb(String str, String... strArr) {
        i.d(this.zzb, (CoroutineContext) null, (r0) null, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null), 3, (Object) null);
    }
}
