package com.disney.wdpro.eservices_ui.resort.config;

import androidx.lifecycle.r1;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.resort.data.usecase.impl.MagicBandInfoUseCase;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingRepository;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeNewRelicUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideSelfEncodeViewModelFactory implements e<r1> {
    private final j<AccessManager> accessManagerProvider;
    private final j<MagicBandInfoUseCase> magicBandInfoUseCaseProvider;
    private final ResortDetailModule module;
    private final j<w70.a> nfcEncoderProvider;
    private final j<CommonPreferencesUtils> preferencesUtilsProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<ResortUIManager> resortUIManagerProvider;
    private final j<SelfEncodeAnalyticsUtils> selfEncodeAnalyticsUtilsProvider;
    private final j<SelfEncodeNewRelicUtils> selfEncodeNewRelicUtilsProvider;
    private final j<SelfEncodingRepository> selfEncodingRepositoryProvider;

    private ResortDetailModule_ProvideSelfEncodeViewModelFactory(ResortDetailModule resortDetailModule, j<w70.a> jVar, j<SelfEncodingRepository> jVar2, j<MagicBandInfoUseCase> jVar3, j<v> jVar4, j<ResortUIManager> jVar5, j<SelfEncodeAnalyticsUtils> jVar6, j<CommonPreferencesUtils> jVar7, j<AccessManager> jVar8, j<SelfEncodeNewRelicUtils> jVar9) {
        this.module = resortDetailModule;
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

    public static ResortDetailModule_ProvideSelfEncodeViewModelFactory create(ResortDetailModule resortDetailModule, j<w70.a> jVar, j<SelfEncodingRepository> jVar2, j<MagicBandInfoUseCase> jVar3, j<v> jVar4, j<ResortUIManager> jVar5, j<SelfEncodeAnalyticsUtils> jVar6, j<CommonPreferencesUtils> jVar7, j<AccessManager> jVar8, j<SelfEncodeNewRelicUtils> jVar9) {
        return new ResortDetailModule_ProvideSelfEncodeViewModelFactory(resortDetailModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static r1 provideSelfEncodeViewModel(ResortDetailModule resortDetailModule, w70.a aVar, SelfEncodingRepository selfEncodingRepository, MagicBandInfoUseCase magicBandInfoUseCase, v vVar, ResortUIManager resortUIManager, SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils, CommonPreferencesUtils commonPreferencesUtils, AccessManager accessManager, SelfEncodeNewRelicUtils selfEncodeNewRelicUtils) {
        return (r1) i.e(resortDetailModule.provideSelfEncodeViewModel(aVar, selfEncodingRepository, magicBandInfoUseCase, vVar, resortUIManager, selfEncodeAnalyticsUtils, commonPreferencesUtils, accessManager, selfEncodeNewRelicUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m312get() {
        return provideSelfEncodeViewModel(this.module, (w70.a) this.nfcEncoderProvider.get(), (SelfEncodingRepository) this.selfEncodingRepositoryProvider.get(), (MagicBandInfoUseCase) this.magicBandInfoUseCaseProvider.get(), (v) this.reachabilityMonitorProvider.get(), (ResortUIManager) this.resortUIManagerProvider.get(), (SelfEncodeAnalyticsUtils) this.selfEncodeAnalyticsUtilsProvider.get(), (CommonPreferencesUtils) this.preferencesUtilsProvider.get(), (AccessManager) this.accessManagerProvider.get(), (SelfEncodeNewRelicUtils) this.selfEncodeNewRelicUtilsProvider.get());
    }
}
