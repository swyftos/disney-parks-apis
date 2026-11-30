package com.disney.id.android.dagger;

import com.disney.id.android.bundler.Bundler;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class OneIDModule_ProvideBundlerFactory implements e<Bundler> {
    private final OneIDModule module;

    public OneIDModule_ProvideBundlerFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideBundlerFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideBundlerFactory(oneIDModule);
    }

    public static Bundler provideBundler(OneIDModule oneIDModule) {
        return (Bundler) i.e(oneIDModule.provideBundler());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Bundler m31get() {
        return provideBundler(this.module);
    }
}
