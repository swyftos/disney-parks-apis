package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class FDSDelegateAdapter_MembersInjector implements sk0.b<FDSDelegateAdapter> {
    private final tk0.j<DestinationCode> destinationCodeProvider;

    private FDSDelegateAdapter_MembersInjector(tk0.j<DestinationCode> jVar) {
        this.destinationCodeProvider = jVar;
    }

    public static sk0.b<FDSDelegateAdapter> create(tk0.j<DestinationCode> jVar) {
        return new FDSDelegateAdapter_MembersInjector(jVar);
    }

    public static void injectDestinationCode(FDSDelegateAdapter fDSDelegateAdapter, DestinationCode destinationCode) {
        fDSDelegateAdapter.destinationCode = destinationCode;
    }

    public void injectMembers(FDSDelegateAdapter fDSDelegateAdapter) {
        injectDestinationCode(fDSDelegateAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
