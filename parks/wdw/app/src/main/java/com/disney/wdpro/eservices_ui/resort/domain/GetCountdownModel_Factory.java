package com.disney.wdpro.eservices_ui.resort.domain;

import com.disney.wdpro.eservices_ui.resort.data.CountdownRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class GetCountdownModel_Factory implements e<GetCountdownModel> {
    private final j<CountdownRepository> countdownRepositoryProvider;

    private GetCountdownModel_Factory(j<CountdownRepository> jVar) {
        this.countdownRepositoryProvider = jVar;
    }

    public static GetCountdownModel_Factory create(j<CountdownRepository> jVar) {
        return new GetCountdownModel_Factory(jVar);
    }

    public static GetCountdownModel newInstance(CountdownRepository countdownRepository) {
        return new GetCountdownModel(countdownRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetCountdownModel m329get() {
        return newInstance((CountdownRepository) this.countdownRepositoryProvider.get());
    }
}
