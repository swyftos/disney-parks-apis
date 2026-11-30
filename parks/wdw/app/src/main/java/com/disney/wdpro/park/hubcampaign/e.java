package com.disney.wdpro.park.hubcampaign;

/* JADX INFO: loaded from: classes22.dex */
public final class e implements jm0.e<d> {
    private final jm0.j<g> hubCampaignFacilityManagerProvider;
    private final jm0.j<HubCampaignUserPreferencesManager> hubUserPreferencesManagerProvider;

    private e(jm0.j<g> jVar, jm0.j<HubCampaignUserPreferencesManager> jVar2) {
        this.hubCampaignFacilityManagerProvider = jVar;
        this.hubUserPreferencesManagerProvider = jVar2;
    }

    public static e a(jm0.j<g> jVar, jm0.j<HubCampaignUserPreferencesManager> jVar2) {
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
