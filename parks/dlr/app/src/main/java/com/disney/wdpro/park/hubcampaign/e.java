package com.disney.wdpro.park.hubcampaign;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class e implements tk0.e<d> {
    private final tk0.j<g> hubCampaignFacilityManagerProvider;
    private final tk0.j<HubCampaignUserPreferencesManager> hubUserPreferencesManagerProvider;

    private e(tk0.j<g> jVar, tk0.j<HubCampaignUserPreferencesManager> jVar2) {
        this.hubCampaignFacilityManagerProvider = jVar;
        this.hubUserPreferencesManagerProvider = jVar2;
    }

    public static e a(tk0.j<g> jVar, tk0.j<HubCampaignUserPreferencesManager> jVar2) {
        return new e(jVar, jVar2);
    }

    public static d c(g gVar, HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager) {
        return new d(gVar, hubCampaignUserPreferencesManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((g) this.hubCampaignFacilityManagerProvider.get(), (HubCampaignUserPreferencesManager) this.hubUserPreferencesManagerProvider.get());
    }
}
