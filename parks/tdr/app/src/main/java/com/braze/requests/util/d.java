package com.braze.requests.util;

import android.net.Uri;
import java.net.URL;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f15077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final URL f15078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15079d;

    public d(Uri uri) {
        t.f(uri, "uri");
        this.f15077b = uri;
        String string = uri.toString();
        this.f15076a = string;
        this.f15078c = new URL(string);
        this.f15079d = false;
    }

    public final String toString() {
        return this.f15076a;
    }

    public /* synthetic */ d(String str) {
        this(str, false);
    }

    public d(String str, boolean z4) {
        t.f(str, "urlString");
        this.f15077b = Uri.parse(str);
        this.f15076a = str;
        this.f15078c = new URL(str);
        this.f15079d = z4;
    }
}
