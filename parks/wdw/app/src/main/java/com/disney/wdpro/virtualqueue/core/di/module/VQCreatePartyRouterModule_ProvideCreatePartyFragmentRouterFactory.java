package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.router.CreatePartyFragmentRouter;
import com.disney.wdpro.virtualqueue.core.router.CreatePartyFragmentRouterImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class VQCreatePartyRouterModule_ProvideCreatePartyFragmentRouterFactory implements e<CreatePartyFragmentRouter> {
    private final j<CreatePartyFragmentRouterImpl> implProvider;
    private final VQCreatePartyRouterModule module;

    private VQCreatePartyRouterModule_ProvideCreatePartyFragmentRouterFactory(VQCreatePartyRouterModule vQCreatePartyRouterModule, j<CreatePartyFragmentRouterImpl> jVar) {
        this.module = vQCreatePartyRouterModule;
        this.implProvider = jVar;
    }

    public static VQCreatePartyRouterModule_ProvideCreatePartyFragmentRouterFactory create(VQCreatePartyRouterModule vQCreatePartyRouterModule, j<CreatePartyFragmentRouterImpl> jVar) {
        return new VQCreatePartyRouterModule_ProvideCreatePartyFragmentRouterFactory(vQCreatePartyRouterModule, jVar);
    }

    public static CreatePartyFragmentRouter provideCreatePartyFragmentRouter(VQCreatePartyRouterModule vQCreatePartyRouterModule, CreatePartyFragmentRouterImpl createPartyFragmentRouterImpl) {
        return (CreatePartyFragmentRouter) i.e(vQCreatePartyRouterModule.provideCreatePartyFragmentRouter(createPartyFragmentRouterImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreatePartyFragmentRouter m58get() {
        return provideCreatePartyFragmentRouter(this.module, (CreatePartyFragmentRouterImpl) this.implProvider.get());
    }
}
