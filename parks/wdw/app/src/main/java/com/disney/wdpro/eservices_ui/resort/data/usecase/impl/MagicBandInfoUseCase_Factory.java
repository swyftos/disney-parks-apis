package com.disney.wdpro.eservices_ui.resort.data.usecase.impl;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.MagicBandApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class MagicBandInfoUseCase_Factory implements e<MagicBandInfoUseCase> {
    private final j<Executor> executorProvider;
    private final j<MagicBandApiClient> magicBandPlusApiClientProvider;

    private MagicBandInfoUseCase_Factory(j<Executor> jVar, j<MagicBandApiClient> jVar2) {
        this.executorProvider = jVar;
        this.magicBandPlusApiClientProvider = jVar2;
    }

    public static MagicBandInfoUseCase_Factory create(j<Executor> jVar, j<MagicBandApiClient> jVar2) {
        return new MagicBandInfoUseCase_Factory(jVar, jVar2);
    }

    public static MagicBandInfoUseCase newInstance(Executor executor, MagicBandApiClient magicBandApiClient) {
        return new MagicBandInfoUseCase(executor, magicBandApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicBandInfoUseCase m325get() {
        return newInstance((Executor) this.executorProvider.get(), (MagicBandApiClient) this.magicBandPlusApiClientProvider.get());
    }
}
