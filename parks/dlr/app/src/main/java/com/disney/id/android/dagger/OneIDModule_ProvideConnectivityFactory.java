package com.disney.id.android.dagger;

import com.disney.id.android.Connectivity;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class OneIDModule_ProvideConnectivityFactory implements e<Connectivity> {
    private final OneIDModule module;

    public OneIDModule_ProvideConnectivityFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideConnectivityFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideConnectivityFactory(oneIDModule);
    }

    public static Connectivity provideConnectivity(OneIDModule oneIDModule) {
        return (Connectivity) i.e(oneIDModule.provideConnectivity());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Connectivity m35get() {
        return provideConnectivity(this.module);
    }
}
