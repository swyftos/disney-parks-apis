package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.data.CountdownRepository;
import com.disney.wdpro.eservices_ui.resort.domain.GetCountdownModel;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvidesCountdownModelFactory implements e<GetCountdownModel> {
    private final j<CountdownRepository> countdownRepositoryProvider;
    private final ResortDetailModule module;

    private ResortDetailModule_ProvidesCountdownModelFactory(ResortDetailModule resortDetailModule, j<CountdownRepository> jVar) {
        this.module = resortDetailModule;
        this.countdownRepositoryProvider = jVar;
    }

    public static ResortDetailModule_ProvidesCountdownModelFactory create(ResortDetailModule resortDetailModule, j<CountdownRepository> jVar) {
        return new ResortDetailModule_ProvidesCountdownModelFactory(resortDetailModule, jVar);
    }

    public static GetCountdownModel providesCountdownModel(ResortDetailModule resortDetailModule, CountdownRepository countdownRepository) {
        return (GetCountdownModel) i.e(resortDetailModule.providesCountdownModel(countdownRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetCountdownModel m319get() {
        return providesCountdownModel(this.module, (CountdownRepository) this.countdownRepositoryProvider.get());
    }
}
