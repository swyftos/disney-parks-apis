package com.google.android.play.core.assetpacks;

import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class g1 extends j2 {
    final int c;
    final long d;
    final String e;
    final String f;
    final int g;
    final int h;
    final int i;
    final long j;
    final int k;
    final InputStream l;

    g1(int i, String str, int i2, long j, String str2, String str3, int i3, int i4, int i5, long j2, int i6, InputStream inputStream) {
        super(i, str);
        this.c = i2;
        this.d = j;
        this.e = str2;
        this.f = str3;
        this.g = i3;
        this.h = i4;
        this.i = i5;
        this.j = j2;
        this.k = i6;
        this.l = inputStream;
    }

    final boolean a() {
        return this.h + 1 == this.i;
    }
}
