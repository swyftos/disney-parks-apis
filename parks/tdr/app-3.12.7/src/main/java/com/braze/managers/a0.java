package com.braze.managers;

import android.net.Uri;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a0 {
    public static String a(String host, String mite, String auth, String str, int i10) {
        C4448t.f(host, "host");
        C4448t.f(mite, "mite");
        C4448t.f(auth, "auth");
        if (!Ua.s.N(host, "http://", false, 2, null) && !Ua.s.N(host, "https://", false, 2, null)) {
            host = "https://" + host;
        }
        Uri.Builder builderBuildUpon = Uri.parse(host).buildUpon();
        builderBuildUpon.appendPath("sse");
        builderBuildUpon.appendQueryParameter("mite", mite);
        builderBuildUpon.appendQueryParameter("auth", auth);
        builderBuildUpon.appendQueryParameter("attempts", String.valueOf(i10));
        if (str != null) {
            builderBuildUpon.appendQueryParameter("rcs", str);
        }
        String string = builderBuildUpon.build().toString();
        C4448t.e(string, "toString(...)");
        return string;
    }
}
