package com.braze.requests.util;

import android.content.Context;
import com.braze.storage.j1;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f15068a;

    public a(Context context) {
        t.f(context, "context");
        this.f15068a = new j1(context);
    }

    public static String a(String str) {
        return "uri-at-" + str.hashCode();
    }

    public static String b(String str) {
        return "uri-" + str.hashCode();
    }
}
