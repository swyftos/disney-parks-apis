package com.disney.wdpro.commons.utils;

import android.webkit.WebView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/commons/utils/b0;", "", "<init>", "()V", "", "a", "()Z", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b0 {

    @NotNull
    public static final b0 INSTANCE = new b0();

    private b0() {
    }

    public final boolean a() {
        return WebView.getCurrentWebViewPackage() != null;
    }
}
