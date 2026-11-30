package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.logging.NetworkStumper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideNetworkStumperFactory implements Factory<NetworkStumper> {
    private final DIModule module;

    private DIModule_ProvideNetworkStumperFactory(DIModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NetworkStumper m358get() {
        return provideNetworkStumper(this.module);
    }

    public static DIModule_ProvideNetworkStumperFactory create(DIModule module) {
        return new DIModule_ProvideNetworkStumperFactory(module);
    }

    public static NetworkStumper provideNetworkStumper(DIModule instance) {
        return (NetworkStumper) Preconditions.checkNotNullFromProvides(instance.provideNetworkStumper());
    }
}
