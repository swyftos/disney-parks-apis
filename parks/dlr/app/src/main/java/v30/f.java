package v30;

import android.content.Context;
import com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class f implements tk0.e<e> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<Context> contextProvider;
    private final j<HubCampaignUserPreferencesManager> hubCampaignUserPreferencesManagerProvider;

    private f(j<Context> jVar, j<HubCampaignUserPreferencesManager> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.contextProvider = jVar;
        this.hubCampaignUserPreferencesManagerProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static f a(j<Context> jVar, j<HubCampaignUserPreferencesManager> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        return new f(jVar, jVar2, jVar3);
    }

    public static e c(Context context, HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, com.disney.wdpro.commons.utils.a aVar) {
        return new e(context, hubCampaignUserPreferencesManager, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((Context) this.contextProvider.get(), (HubCampaignUserPreferencesManager) this.hubCampaignUserPreferencesManagerProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
