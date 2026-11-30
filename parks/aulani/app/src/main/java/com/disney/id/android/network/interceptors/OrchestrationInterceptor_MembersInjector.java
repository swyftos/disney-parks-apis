package com.disney.id.android.network.interceptors;

import com.disney.id.android.core.logging.Stumper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OrchestrationInterceptor_MembersInjector implements MembersInjector<OrchestrationInterceptor> {
    private final Provider<Stumper> stumperProvider;

    private OrchestrationInterceptor_MembersInjector(Provider<Stumper> stumperProvider) {
        this.stumperProvider = stumperProvider;
    }

    public static MembersInjector<OrchestrationInterceptor> create(Provider<Stumper> stumperProvider) {
        return new OrchestrationInterceptor_MembersInjector(stumperProvider);
    }

    public void injectMembers(OrchestrationInterceptor instance) {
        injectStumper(instance, (Stumper) this.stumperProvider.get());
    }

    public static void injectStumper(OrchestrationInterceptor instance, Stumper stumper) {
        instance.stumper = stumper;
    }
}
