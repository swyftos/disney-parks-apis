package com.disney.id.android.dagger;

import com.disney.id.android.SCALPBundle;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class OneIDModule_ProvideSCALPBundleFactory implements e<SCALPBundle> {
    private final OneIDModule module;

    public OneIDModule_ProvideSCALPBundleFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideSCALPBundleFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideSCALPBundleFactory(oneIDModule);
    }

    public static SCALPBundle provideSCALPBundle(OneIDModule oneIDModule) {
        return (SCALPBundle) i.e(oneIDModule.provideSCALPBundle());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SCALPBundle m53get() {
        return provideSCALPBundle(this.module);
    }
}
