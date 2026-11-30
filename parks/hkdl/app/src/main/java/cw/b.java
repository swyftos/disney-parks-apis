package cw;

import com.disney.hkdlcore.couchbase.HKDLConfigInfoRepository;
import com.disney.hkdlcore.data.repository.PoiLocationConfigRepository;
import com.disney.hkdlcore.domain.DataResourceUseCase;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager;
import com.disney.wdpro.park.hubcampaign.f;
import dl0.e;
import dl0.j;
import il.a0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements e<a> {
    private final j<HKDLConfigInfoRepository> configInfoRepositoryProvider;
    private final j<DataResourceUseCase> dataResourceUseCaseProvider;
    private final j<f> hubCampaignFacilityManagerProvider;
    private final j<HubCampaignUserPreferencesManager> hubUserPreferencesManagerProvider;
    private final j<PoiLocationConfigRepository> poiLocationConfigRepositoryProvider;
    private final j<a0> translationUseCaseProvider;
    private final j<UiConfigUseCase> uiConfigUseCaseProvider;

    private b(j<f> jVar, j<HubCampaignUserPreferencesManager> jVar2, j<DataResourceUseCase> jVar3, j<a0> jVar4, j<UiConfigUseCase> jVar5, j<HKDLConfigInfoRepository> jVar6, j<PoiLocationConfigRepository> jVar7) {
        this.hubCampaignFacilityManagerProvider = jVar;
        this.hubUserPreferencesManagerProvider = jVar2;
        this.dataResourceUseCaseProvider = jVar3;
        this.translationUseCaseProvider = jVar4;
        this.uiConfigUseCaseProvider = jVar5;
        this.configInfoRepositoryProvider = jVar6;
        this.poiLocationConfigRepositoryProvider = jVar7;
    }

    public static b a(j<f> jVar, j<HubCampaignUserPreferencesManager> jVar2, j<DataResourceUseCase> jVar3, j<a0> jVar4, j<UiConfigUseCase> jVar5, j<HKDLConfigInfoRepository> jVar6, j<PoiLocationConfigRepository> jVar7) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static a c(f fVar, HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, DataResourceUseCase dataResourceUseCase, a0 a0Var, UiConfigUseCase uiConfigUseCase, HKDLConfigInfoRepository hKDLConfigInfoRepository, PoiLocationConfigRepository poiLocationConfigRepository) {
        return new a(fVar, hubCampaignUserPreferencesManager, dataResourceUseCase, a0Var, uiConfigUseCase, hKDLConfigInfoRepository, poiLocationConfigRepository);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((f) this.hubCampaignFacilityManagerProvider.get(), (HubCampaignUserPreferencesManager) this.hubUserPreferencesManagerProvider.get(), (DataResourceUseCase) this.dataResourceUseCaseProvider.get(), (a0) this.translationUseCaseProvider.get(), (UiConfigUseCase) this.uiConfigUseCaseProvider.get(), (HKDLConfigInfoRepository) this.configInfoRepositoryProvider.get(), (PoiLocationConfigRepository) this.poiLocationConfigRepositoryProvider.get());
    }
}
