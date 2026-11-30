package com.disney.wdpro.android.mdx.photopass;

import com.disney.wdpro.android.mdx.application.di.c5;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class e implements jm0.e<PhotoPassSecretConfig> {
    private final j<c5> mdxSecretConfigProvider;
    private final b module;

    private e(b bVar, j<c5> jVar) {
        this.module = bVar;
        this.mdxSecretConfigProvider = jVar;
    }

    public static e a(b bVar, j<c5> jVar) {
        return new e(bVar, jVar);
    }

    public static PhotoPassSecretConfig c(b bVar, c5 c5Var) {
        return (PhotoPassSecretConfig) i.e(bVar.d(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoPassSecretConfig get() {
        return c(this.module, (c5) this.mdxSecretConfigProvider.get());
    }
}
