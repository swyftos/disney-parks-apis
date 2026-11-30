package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.logging.NetworkStumper;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideNetworkStumperFactory implements e<NetworkStumper> {
    private final DIModule module;

    private DIModule_ProvideNetworkStumperFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideNetworkStumperFactory create(DIModule dIModule) {
        return new DIModule_ProvideNetworkStumperFactory(dIModule);
    }

    public static NetworkStumper provideNetworkStumper(DIModule dIModule) {
        return (NetworkStumper) i.e(dIModule.provideNetworkStumper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NetworkStumper m186get() {
        return provideNetworkStumper(this.module);
    }
}
