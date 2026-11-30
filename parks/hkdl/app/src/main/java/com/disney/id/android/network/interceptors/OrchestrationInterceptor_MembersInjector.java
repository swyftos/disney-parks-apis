package com.disney.id.android.network.interceptors;

import com.disney.id.android.core.logging.Stumper;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OrchestrationInterceptor_MembersInjector implements bl0.b<OrchestrationInterceptor> {
    private final j<Stumper> stumperProvider;

    private OrchestrationInterceptor_MembersInjector(j<Stumper> jVar) {
        this.stumperProvider = jVar;
    }

    public static bl0.b<OrchestrationInterceptor> create(j<Stumper> jVar) {
        return new OrchestrationInterceptor_MembersInjector(jVar);
    }

    public static void injectStumper(OrchestrationInterceptor orchestrationInterceptor, Stumper stumper) {
        orchestrationInterceptor.stumper = stumper;
    }

    public void injectMembers(OrchestrationInterceptor orchestrationInterceptor) {
        injectStumper(orchestrationInterceptor, (Stumper) this.stumperProvider.get());
    }
}
