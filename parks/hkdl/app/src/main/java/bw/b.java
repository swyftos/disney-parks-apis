package bw;

import android.content.Context;
import com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements e<a> {
    private final j<bp.a> appVersionUtilsProvider;
    private final j<Context> contextProvider;
    private final j<HubCampaignUserPreferencesManager> hubCampaignUserPreferencesManagerProvider;

    private b(j<Context> jVar, j<HubCampaignUserPreferencesManager> jVar2, j<bp.a> jVar3) {
        this.contextProvider = jVar;
        this.hubCampaignUserPreferencesManagerProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static b a(j<Context> jVar, j<HubCampaignUserPreferencesManager> jVar2, j<bp.a> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(Context context, HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, bp.a aVar) {
        return new a(context, hubCampaignUserPreferencesManager, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (HubCampaignUserPreferencesManager) this.hubCampaignUserPreferencesManagerProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
