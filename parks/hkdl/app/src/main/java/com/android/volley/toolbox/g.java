package com.android.volley.toolbox;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class g {
    private final int a;
    private final List<com.android.volley.g> b;
    private final int c;
    private final InputStream d;

    public g(int i, List<com.android.volley.g> list) {
        this(i, list, -1, null);
    }

    public final InputStream a() {
        return this.d;
    }

    public final int b() {
        return this.c;
    }

    public final List<com.android.volley.g> c() {
        return Collections.unmodifiableList(this.b);
    }

    public final int d() {
        return this.a;
    }

    public g(int i, List<com.android.volley.g> list, int i2, InputStream inputStream) {
        this.a = i;
        this.b = list;
        this.c = i2;
        this.d = inputStream;
    }
}
