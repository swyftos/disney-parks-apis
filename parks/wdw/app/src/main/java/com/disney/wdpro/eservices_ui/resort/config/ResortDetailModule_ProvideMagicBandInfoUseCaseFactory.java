package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.resort.data.usecase.impl.MagicBandInfoUseCase;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.MagicBandApiClient;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideMagicBandInfoUseCaseFactory implements e<MagicBandInfoUseCase> {
    private final j<Executor> executorProvider;
    private final j<MagicBandApiClient> magicBandApiClientProvider;
    private final ResortDetailModule module;

    private ResortDetailModule_ProvideMagicBandInfoUseCaseFactory(ResortDetailModule resortDetailModule, j<Executor> jVar, j<MagicBandApiClient> jVar2) {
        this.module = resortDetailModule;
        this.executorProvider = jVar;
        this.magicBandApiClientProvider = jVar2;
    }

    public static ResortDetailModule_ProvideMagicBandInfoUseCaseFactory create(ResortDetailModule resortDetailModule, j<Executor> jVar, j<MagicBandApiClient> jVar2) {
        return new ResortDetailModule_ProvideMagicBandInfoUseCaseFactory(resortDetailModule, jVar, jVar2);
    }

    public static MagicBandInfoUseCase provideMagicBandInfoUseCase(ResortDetailModule resortDetailModule, Executor executor, MagicBandApiClient magicBandApiClient) {
        return (MagicBandInfoUseCase) i.e(resortDetailModule.provideMagicBandInfoUseCase(executor, magicBandApiClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicBandInfoUseCase m294get() {
        return provideMagicBandInfoUseCase(this.module, (Executor) this.executorProvider.get(), (MagicBandApiClient) this.magicBandApiClientProvider.get());
    }
}
