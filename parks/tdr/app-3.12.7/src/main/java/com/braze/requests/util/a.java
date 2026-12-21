package com.braze.requests.util;

import android.content.Context;
import com.braze.storage.j1;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f24546a;

    public a(Context context) {
        C4448t.f(context, "context");
        this.f24546a = new j1(context);
    }

    public static String a(String str) {
        return "uri-at-" + str.hashCode();
    }

    public static String b(String str) {
        return "uri-" + str.hashCode();
    }
}
