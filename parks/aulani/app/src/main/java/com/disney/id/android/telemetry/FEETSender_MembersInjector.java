package com.disney.id.android.telemetry;

import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.network.FEETService;
import com.google.gson.Gson;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class FEETSender_MembersInjector implements MembersInjector<FEETSender> {
    private final Provider<FEETService> feetServiceProvider;
    private final Provider<Gson> gsonProvider;
    private final Provider<Stumper> stumperProvider;

    private FEETSender_MembersInjector(Provider<FEETService> feetServiceProvider, Provider<Gson> gsonProvider, Provider<Stumper> stumperProvider) {
        this.feetServiceProvider = feetServiceProvider;
        this.gsonProvider = gsonProvider;
        this.stumperProvider = stumperProvider;
    }

    public static MembersInjector<FEETSender> create(Provider<FEETService> feetServiceProvider, Provider<Gson> gsonProvider, Provider<Stumper> stumperProvider) {
        return new FEETSender_MembersInjector(feetServiceProvider, gsonProvider, stumperProvider);
    }

    public void injectMembers(FEETSender instance) {
        injectFeetService(instance, (FEETService) this.feetServiceProvider.get());
        injectGson(instance, (Gson) this.gsonProvider.get());
        injectStumper(instance, (Stumper) this.stumperProvider.get());
    }

    public static void injectFeetService(FEETSender instance, FEETService feetService) {
        instance.feetService = feetService;
    }

    public static void injectGson(FEETSender instance, Gson gson) {
        instance.gson = gson;
    }

    public static void injectStumper(FEETSender instance, Stumper stumper) {
        instance.stumper = stumper;
    }
}
