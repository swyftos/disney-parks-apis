package com.braze.lrucache;

import java.io.File;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f24033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f24035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f24036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f24037f;

    public g(String str, int i10, File file) {
        this.f24032a = str;
        this.f24036e = i10;
        this.f24037f = file;
        this.f24033b = new long[i10];
    }

    public final File a(int i10) {
        return new File(this.f24037f, this.f24032a + "." + i10 + ".tmp");
    }
}
