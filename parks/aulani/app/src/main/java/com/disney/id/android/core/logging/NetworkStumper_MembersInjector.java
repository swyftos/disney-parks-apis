package com.disney.id.android.core.logging;

import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class NetworkStumper_MembersInjector implements MembersInjector<NetworkStumper> {
    private final Provider<Stumper> stumperProvider;

    private NetworkStumper_MembersInjector(Provider<Stumper> stumperProvider) {
        this.stumperProvider = stumperProvider;
    }

    public static MembersInjector<NetworkStumper> create(Provider<Stumper> stumperProvider) {
        return new NetworkStumper_MembersInjector(stumperProvider);
    }

    public void injectMembers(NetworkStumper instance) {
        injectStumper(instance, (Stumper) this.stumperProvider.get());
    }

    public static void injectStumper(NetworkStumper instance, Stumper stumper) {
        instance.stumper = stumper;
    }
}
