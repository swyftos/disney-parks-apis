package com.google.android.play.core.splitcompat;

import java.io.IOException;
import java.util.Set;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class k implements m {
    final /* synthetic */ Set a;
    final /* synthetic */ v b;
    final /* synthetic */ p c;

    k(p pVar, Set set, v vVar) {
        this.c = pVar;
        this.a = set;
        this.b = vVar;
    }

    @Override // com.google.android.play.core.splitcompat.m
    public final void a(ZipFile zipFile, Set set) throws IOException {
        this.a.addAll(p.a(this.c, set, this.b, zipFile));
    }
}
