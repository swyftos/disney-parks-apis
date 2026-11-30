package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.magicble.settings.LocationRegionsSecretConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class f7 implements jm0.e<LocationRegionsSecretConfig> {
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final b7 module;

    private f7(b7 b7Var, jm0.j<c5> jVar) {
        this.module = b7Var;
        this.mdxSecretConfigProvider = jVar;
    }

    public static f7 a(b7 b7Var, jm0.j<c5> jVar) {
        return new f7(b7Var, jVar);
    }

    public static LocationRegionsSecretConfig c(b7 b7Var, c5 c5Var) {
        return (LocationRegionsSecretConfig) jm0.i.e(b7Var.d(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationRegionsSecretConfig get() {
        return c(this.module, (c5) this.mdxSecretConfigProvider.get());
    }
}
