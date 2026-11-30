package com.disney.wdpro.ma.orion.domain.repositories.guest.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGetGuestsWithGeniePlusStatus_Factory implements e<OrionGetGuestsWithGeniePlusStatus> {
    private final j<o> crashHelperProvider;
    private final j<OrionGuestsRepository> guestsRepositoryProvider;

    private OrionGetGuestsWithGeniePlusStatus_Factory(j<OrionGuestsRepository> jVar, j<o> jVar2) {
        this.guestsRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static OrionGetGuestsWithGeniePlusStatus_Factory create(j<OrionGuestsRepository> jVar, j<o> jVar2) {
        return new OrionGetGuestsWithGeniePlusStatus_Factory(jVar, jVar2);
    }

    public static OrionGetGuestsWithGeniePlusStatus newInstance(OrionGuestsRepository orionGuestsRepository, o oVar) {
        return new OrionGetGuestsWithGeniePlusStatus(orionGuestsRepository, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGetGuestsWithGeniePlusStatus m52get() {
        return newInstance((OrionGuestsRepository) this.guestsRepositoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}
