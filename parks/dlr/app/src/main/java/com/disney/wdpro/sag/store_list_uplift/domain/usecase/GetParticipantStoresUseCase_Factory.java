package com.disney.wdpro.sag.store_list_uplift.domain.usecase;

import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class GetParticipantStoresUseCase_Factory implements e<GetParticipantStoresUseCase> {
    private final j<ScanAndGoCopyProvider> copyProvider;

    private GetParticipantStoresUseCase_Factory(j<ScanAndGoCopyProvider> jVar) {
        this.copyProvider = jVar;
    }

    public static GetParticipantStoresUseCase_Factory create(j<ScanAndGoCopyProvider> jVar) {
        return new GetParticipantStoresUseCase_Factory(jVar);
    }

    public static GetParticipantStoresUseCase newInstance(ScanAndGoCopyProvider scanAndGoCopyProvider) {
        return new GetParticipantStoresUseCase(scanAndGoCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetParticipantStoresUseCase m308get() {
        return newInstance((ScanAndGoCopyProvider) this.copyProvider.get());
    }
}
