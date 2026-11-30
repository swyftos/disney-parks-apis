package com.disney.id.android.core.logging;

import bl0.b;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class NetworkStumper_MembersInjector implements b<NetworkStumper> {
    private final j<Stumper> stumperProvider;

    private NetworkStumper_MembersInjector(j<Stumper> jVar) {
        this.stumperProvider = jVar;
    }

    public static b<NetworkStumper> create(j<Stumper> jVar) {
        return new NetworkStumper_MembersInjector(jVar);
    }

    public static void injectStumper(NetworkStumper networkStumper, Stumper stumper) {
        networkStumper.stumper = stumper;
    }

    public void injectMembers(NetworkStumper networkStumper) {
        injectStumper(networkStumper, (Stumper) this.stumperProvider.get());
    }
}
