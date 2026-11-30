package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class LineEntitlementDelegateAdapter_MembersInjector implements sk0.b<LineEntitlementDelegateAdapter> {
    private final tk0.j<DestinationCode> destinationCodeProvider;

    private LineEntitlementDelegateAdapter_MembersInjector(tk0.j<DestinationCode> jVar) {
        this.destinationCodeProvider = jVar;
    }

    public static sk0.b<LineEntitlementDelegateAdapter> create(tk0.j<DestinationCode> jVar) {
        return new LineEntitlementDelegateAdapter_MembersInjector(jVar);
    }

    public static void injectDestinationCode(LineEntitlementDelegateAdapter lineEntitlementDelegateAdapter, DestinationCode destinationCode) {
        lineEntitlementDelegateAdapter.destinationCode = destinationCode;
    }

    public void injectMembers(LineEntitlementDelegateAdapter lineEntitlementDelegateAdapter) {
        injectDestinationCode(lineEntitlementDelegateAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
