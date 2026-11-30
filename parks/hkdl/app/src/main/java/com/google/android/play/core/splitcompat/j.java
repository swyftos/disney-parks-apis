package com.google.android.play.core.splitcompat;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class j implements m {
    final /* synthetic */ v a;
    final /* synthetic */ Set b;
    final /* synthetic */ AtomicBoolean c;
    final /* synthetic */ p d;

    j(p pVar, v vVar, Set set, AtomicBoolean atomicBoolean) {
        this.d = pVar;
        this.a = vVar;
        this.b = set;
        this.c = atomicBoolean;
    }

    @Override // com.google.android.play.core.splitcompat.m
    public final void a(ZipFile zipFile, Set set) throws IOException {
        this.d.f(this.a, set, new i(this));
    }
}
