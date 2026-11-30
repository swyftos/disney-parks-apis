package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.resort.data.usecase.impl.MagicBandInfoUseCase;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingRepository;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeNewRelicUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager;

/* JADX INFO: loaded from: classes3.dex */
public final class SelfEncodeViewModel_Factory implements jm0.e<SelfEncodeViewModel> {
    private final jm0.j<AccessManager> accessManagerProvider;
    private final jm0.j<MagicBandInfoUseCase> magicBandInfoUseCaseProvider;
    private final jm0.j<w70.a> nfcEncoderProvider;
    private final jm0.j<CommonPreferencesUtils> preferencesUtilsProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.v> reachabilityMonitorProvider;
    private final jm0.j<ResortUIManager> resortUIManagerProvider;
    private final jm0.j<SelfEncodeAnalyticsUtils> selfEncodeAnalyticsUtilsProvider;
    private final jm0.j<SelfEncodeNewRelicUtils> selfEncodeNewRelicUtilsProvider;
    private final jm0.j<SelfEncodingRepository> selfEncodingRepositoryProvider;

    private SelfEncodeViewModel_Factory(jm0.j<w70.a> jVar, jm0.j<SelfEncodingRepository> jVar2, jm0.j<MagicBandInfoUseCase> jVar3, jm0.j<com.disney.wdpro.commons.monitor.v> jVar4, jm0.j<ResortUIManager> jVar5, jm0.j<SelfEncodeAnalyticsUtils> jVar6, jm0.j<CommonPreferencesUtils> jVar7, jm0.j<AccessManager> jVar8, jm0.j<SelfEncodeNewRelicUtils> jVar9) {
        this.nfcEncoderProvider = jVar;
        this.selfEncodingRepositoryProvider = jVar2;
        this.magicBandInfoUseCaseProvider = jVar3;
        this.reachabilityMonitorProvider = jVar4;
        this.resortUIManagerProvider = jVar5;
        this.selfEncodeAnalyticsUtilsProvider = jVar6;
        this.preferencesUtilsProvider = jVar7;
        this.accessManagerProvider = jVar8;
        this.selfEncodeNewRelicUtilsProvider = jVar9;
    }

    public static SelfEncodeViewModel_Factory create(jm0.j<w70.a> jVar, jm0.j<SelfEncodingRepository> jVar2, jm0.j<MagicBandInfoUseCase> jVar3, jm0.j<com.disney.wdpro.commons.monitor.v> jVar4, jm0.j<ResortUIManager> jVar5, jm0.j<SelfEncodeAnalyticsUtils> jVar6, jm0.j<CommonPreferencesUtils> jVar7, jm0.j<AccessManager> jVar8, jm0.j<SelfEncodeNewRelicUtils> jVar9) {
        return new SelfEncodeViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static SelfEncodeViewModel newInstance(w70.a aVar, SelfEncodingRepository selfEncodingRepository, MagicBandInfoUseCase magicBandInfoUseCase, com.disney.wdpro.commons.monitor.v vVar, ResortUIManager resortUIManager, SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils, CommonPreferencesUtils commonPreferencesUtils, AccessManager accessManager, SelfEncodeNewRelicUtils selfEncodeNewRelicUtils) {
        return new SelfEncodeViewModel(aVar, selfEncodingRepository, magicBandInfoUseCase, vVar, resortUIManager, selfEncodeAnalyticsUtils, commonPreferencesUtils, accessManager, selfEncodeNewRelicUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelfEncodeViewModel m362get() {
        return newInstance((w70.a) this.nfcEncoderProvider.get(), (SelfEncodingRepository) this.selfEncodingRepositoryProvider.get(), (MagicBandInfoUseCase) this.magicBandInfoUseCaseProvider.get(), (com.disney.wdpro.commons.monitor.v) this.reachabilityMonitorProvider.get(), (ResortUIManager) this.resortUIManagerProvider.get(), (SelfEncodeAnalyticsUtils) this.selfEncodeAnalyticsUtilsProvider.get(), (CommonPreferencesUtils) this.preferencesUtilsProvider.get(), (AccessManager) this.accessManagerProvider.get(), (SelfEncodeNewRelicUtils) this.selfEncodeNewRelicUtilsProvider.get());
    }
}
