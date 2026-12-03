package com.braze.lrucache;

import java.io.File;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f14555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f14557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f14559f;

    public g(String str, int i5, File file) {
        this.f14554a = str;
        this.f14558e = i5;
        this.f14559f = file;
        this.f14555b = new long[i5];
    }

    public final File a(int i5) {
        return new File(this.f14559f, this.f14554a + "." + i5 + ".tmp");
    }
}
