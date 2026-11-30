package com.disney.wdpro.park.hubcampaign;

import android.content.Context;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes22.dex */
public final class j implements jm0.e<HubCampaignUserPreferencesManager> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<c0> hubEnvironmentProvider;
    private final jm0.j<l0> ioDispatcherProvider;
    private final jm0.j<l0> mainDispatcherProvider;
    private final jm0.j<ko.m> preferencesApiClientProvider;

    private j(jm0.j<Context> jVar, jm0.j<c0> jVar2, jm0.j<ko.m> jVar3, jm0.j<l0> jVar4, jm0.j<l0> jVar5) {
        this.contextProvider = jVar;
        this.hubEnvironmentProvider = jVar2;
        this.preferencesApiClientProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
        this.mainDispatcherProvider = jVar5;
    }

    public static j a(jm0.j<Context> jVar, jm0.j<c0> jVar2, jm0.j<ko.m> jVar3, jm0.j<l0> jVar4, jm0.j<l0> jVar5) {
        return new j(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static HubCampaignUserPreferencesManager c(Context context, c0 c0Var, ko.m mVar, l0 l0Var, l0 l0Var2) {
        return new HubCampaignUserPreferencesManager(context, c0Var, mVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HubCampaignUserPreferencesManager get() {
        return c((Context) this.contextProvider.get(), (c0) this.hubEnvironmentProvider.get(), (ko.m) this.preferencesApiClientProvider.get(), (l0) this.ioDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
