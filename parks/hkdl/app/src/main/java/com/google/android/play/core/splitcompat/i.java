package com.google.android.play.core.splitcompat;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class i implements n {
    final /* synthetic */ j a;

    i(j jVar) {
        this.a = jVar;
    }

    @Override // com.google.android.play.core.splitcompat.n
    public final void a(o oVar, File file, boolean z) throws IOException {
        this.a.b.add(file);
        if (z) {
            return;
        }
        this.a.c.set(false);
    }
}
