package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class NonStandardFastPassDelegateAdapter_MembersInjector implements sk0.b<NonStandardFastPassDelegateAdapter> {
    private final tk0.j<DestinationCode> destinationCodeProvider;

    private NonStandardFastPassDelegateAdapter_MembersInjector(tk0.j<DestinationCode> jVar) {
        this.destinationCodeProvider = jVar;
    }

    public static sk0.b<NonStandardFastPassDelegateAdapter> create(tk0.j<DestinationCode> jVar) {
        return new NonStandardFastPassDelegateAdapter_MembersInjector(jVar);
    }

    public static void injectDestinationCode(NonStandardFastPassDelegateAdapter nonStandardFastPassDelegateAdapter, DestinationCode destinationCode) {
        nonStandardFastPassDelegateAdapter.destinationCode = destinationCode;
    }

    public void injectMembers(NonStandardFastPassDelegateAdapter nonStandardFastPassDelegateAdapter) {
        injectDestinationCode(nonStandardFastPassDelegateAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
