package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: classes10.dex */
public final class NonStandardFastPassDelegateAdapter_MembersInjector implements im0.b<NonStandardFastPassDelegateAdapter> {
    private final jm0.j<DestinationCode> destinationCodeProvider;

    private NonStandardFastPassDelegateAdapter_MembersInjector(jm0.j<DestinationCode> jVar) {
        this.destinationCodeProvider = jVar;
    }

    public static im0.b<NonStandardFastPassDelegateAdapter> create(jm0.j<DestinationCode> jVar) {
        return new NonStandardFastPassDelegateAdapter_MembersInjector(jVar);
    }

    public static void injectDestinationCode(NonStandardFastPassDelegateAdapter nonStandardFastPassDelegateAdapter, DestinationCode destinationCode) {
        nonStandardFastPassDelegateAdapter.destinationCode = destinationCode;
    }

    public void injectMembers(NonStandardFastPassDelegateAdapter nonStandardFastPassDelegateAdapter) {
        injectDestinationCode(nonStandardFastPassDelegateAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
