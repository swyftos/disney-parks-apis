package com.disney.wdpro.park.hubcampaign;

import android.content.Context;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class i implements dl0.e<HubCampaignUserPreferencesManager> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<b0> hubEnvironmentProvider;
    private final dl0.j<l0> ioDispatcherProvider;
    private final dl0.j<l0> mainDispatcherProvider;
    private final dl0.j<gs.m> preferencesApiClientProvider;

    private i(dl0.j<Context> jVar, dl0.j<b0> jVar2, dl0.j<gs.m> jVar3, dl0.j<l0> jVar4, dl0.j<l0> jVar5) {
        this.contextProvider = jVar;
        this.hubEnvironmentProvider = jVar2;
        this.preferencesApiClientProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
        this.mainDispatcherProvider = jVar5;
    }

    public static i a(dl0.j<Context> jVar, dl0.j<b0> jVar2, dl0.j<gs.m> jVar3, dl0.j<l0> jVar4, dl0.j<l0> jVar5) {
        return new i(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static HubCampaignUserPreferencesManager c(Context context, b0 b0Var, gs.m mVar, l0 l0Var, l0 l0Var2) {
        return new HubCampaignUserPreferencesManager(context, b0Var, mVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HubCampaignUserPreferencesManager get() {
        return c((Context) this.contextProvider.get(), (b0) this.hubEnvironmentProvider.get(), (gs.m) this.preferencesApiClientProvider.get(), (l0) this.ioDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
