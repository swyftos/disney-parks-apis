package com.disney.id.android.dagger;

import com.disney.id.android.SCALPBundle;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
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
    public SCALPBundle m160get() {
        return provideSCALPBundle(this.module);
    }
}
