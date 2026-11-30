package com.disney.id.android.dagger;

import com.disney.id.android.SCALPBundle;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OneIDModule_ProvideSCALPBundleFactory implements Factory<SCALPBundle> {
    private final OneIDModule module;

    public OneIDModule_ProvideSCALPBundleFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SCALPBundle m335get() {
        return provideSCALPBundle(this.module);
    }

    public static OneIDModule_ProvideSCALPBundleFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideSCALPBundleFactory(oneIDModule);
    }

    public static SCALPBundle provideSCALPBundle(OneIDModule oneIDModule) {
        return (SCALPBundle) Preconditions.checkNotNullFromProvides(oneIDModule.provideSCALPBundle());
    }
}
