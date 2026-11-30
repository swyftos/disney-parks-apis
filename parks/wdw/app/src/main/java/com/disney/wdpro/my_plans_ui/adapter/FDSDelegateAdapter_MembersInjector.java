package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: classes10.dex */
public final class FDSDelegateAdapter_MembersInjector implements im0.b<FDSDelegateAdapter> {
    private final jm0.j<DestinationCode> destinationCodeProvider;

    private FDSDelegateAdapter_MembersInjector(jm0.j<DestinationCode> jVar) {
        this.destinationCodeProvider = jVar;
    }

    public static im0.b<FDSDelegateAdapter> create(jm0.j<DestinationCode> jVar) {
        return new FDSDelegateAdapter_MembersInjector(jVar);
    }

    public static void injectDestinationCode(FDSDelegateAdapter fDSDelegateAdapter, DestinationCode destinationCode) {
        fDSDelegateAdapter.destinationCode = destinationCode;
    }

    public void injectMembers(FDSDelegateAdapter fDSDelegateAdapter) {
        injectDestinationCode(fDSDelegateAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
