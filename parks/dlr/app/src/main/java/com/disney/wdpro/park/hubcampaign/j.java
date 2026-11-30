package com.disney.wdpro.park.hubcampaign;

import android.content.Context;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class j implements tk0.e<HubCampaignUserPreferencesManager> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<c0> hubEnvironmentProvider;
    private final tk0.j<l0> ioDispatcherProvider;
    private final tk0.j<l0> mainDispatcherProvider;
    private final tk0.j<un.m> preferencesApiClientProvider;

    private j(tk0.j<Context> jVar, tk0.j<c0> jVar2, tk0.j<un.m> jVar3, tk0.j<l0> jVar4, tk0.j<l0> jVar5) {
        this.contextProvider = jVar;
        this.hubEnvironmentProvider = jVar2;
        this.preferencesApiClientProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
        this.mainDispatcherProvider = jVar5;
    }

    public static j a(tk0.j<Context> jVar, tk0.j<c0> jVar2, tk0.j<un.m> jVar3, tk0.j<l0> jVar4, tk0.j<l0> jVar5) {
        return new j(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static HubCampaignUserPreferencesManager c(Context context, c0 c0Var, un.m mVar, l0 l0Var, l0 l0Var2) {
        return new HubCampaignUserPreferencesManager(context, c0Var, mVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HubCampaignUserPreferencesManager get() {
        return c((Context) this.contextProvider.get(), (c0) this.hubEnvironmentProvider.get(), (un.m) this.preferencesApiClientProvider.get(), (l0) this.ioDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
