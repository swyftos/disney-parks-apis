package com.braze.requests.util;

import android.net.Uri;
import java.net.URL;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f24555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final URL f24556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f24557d;

    public d(Uri uri) {
        C4448t.f(uri, "uri");
        this.f24555b = uri;
        String string = uri.toString();
        this.f24554a = string;
        this.f24556c = new URL(string);
        this.f24557d = false;
    }

    public final String toString() {
        return this.f24554a;
    }

    public /* synthetic */ d(String str) {
        this(str, false);
    }

    public d(String urlString, boolean z10) {
        C4448t.f(urlString, "urlString");
        this.f24555b = Uri.parse(urlString);
        this.f24554a = urlString;
        this.f24556c = new URL(urlString);
        this.f24557d = z10;
    }
}
