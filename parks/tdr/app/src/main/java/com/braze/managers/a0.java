package com.braze.managers;

import android.net.Uri;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a0 {
    public static String a(String str, String str2, String str3, String str4, int i5) {
        kotlin.jvm.internal.t.f(str, "host");
        kotlin.jvm.internal.t.f(str2, "mite");
        kotlin.jvm.internal.t.f(str3, "auth");
        if (!Ua.s.N(str, "http://", false, 2, (Object) null) && !Ua.s.N(str, "https://", false, 2, (Object) null)) {
            str = "https://" + str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendPath("sse");
        builderBuildUpon.appendQueryParameter("mite", str2);
        builderBuildUpon.appendQueryParameter("auth", str3);
        builderBuildUpon.appendQueryParameter("attempts", String.valueOf(i5));
        if (str4 != null) {
            builderBuildUpon.appendQueryParameter("rcs", str4);
        }
        String string = builderBuildUpon.build().toString();
        kotlin.jvm.internal.t.e(string, "toString(...)");
        return string;
    }
}
