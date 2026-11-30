package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class FastPassDelegateAdapter_MembersInjector implements sk0.b<FastPassDelegateAdapter> {
    private final tk0.j<DestinationCode> destinationCodeProvider;

    private FastPassDelegateAdapter_MembersInjector(tk0.j<DestinationCode> jVar) {
        this.destinationCodeProvider = jVar;
    }

    public static sk0.b<FastPassDelegateAdapter> create(tk0.j<DestinationCode> jVar) {
        return new FastPassDelegateAdapter_MembersInjector(jVar);
    }

    public static void injectDestinationCode(FastPassDelegateAdapter fastPassDelegateAdapter, DestinationCode destinationCode) {
        fastPassDelegateAdapter.destinationCode = destinationCode;
    }

    public void injectMembers(FastPassDelegateAdapter fastPassDelegateAdapter) {
        injectDestinationCode(fastPassDelegateAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
