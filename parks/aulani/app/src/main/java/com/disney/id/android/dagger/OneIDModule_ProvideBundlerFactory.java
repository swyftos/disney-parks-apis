package com.disney.id.android.dagger;

import com.disney.id.android.bundler.Bundler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OneIDModule_ProvideBundlerFactory implements Factory<Bundler> {
    private final OneIDModule module;

    public OneIDModule_ProvideBundlerFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Bundler m313get() {
        return provideBundler(this.module);
    }

    public static OneIDModule_ProvideBundlerFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideBundlerFactory(oneIDModule);
    }

    public static Bundler provideBundler(OneIDModule oneIDModule) {
        return (Bundler) Preconditions.checkNotNullFromProvides(oneIDModule.provideBundler());
    }
}
