package com.braze.requests.util;

import android.net.Uri;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c {
    public final String a;
    public final Uri b;
    public final URL c;
    public final boolean d;

    public c(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.b = uri;
        String string = uri.toString();
        this.a = string;
        this.c = new URL(string);
        this.d = false;
    }

    public final String a() {
        return this.a;
    }

    public final String toString() {
        return this.a;
    }

    public /* synthetic */ c(String str) {
        this(str, false);
    }

    public c(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "urlString");
        this.b = Uri.parse(str);
        this.a = str;
        this.c = new URL(str);
        this.d = z;
    }
}
