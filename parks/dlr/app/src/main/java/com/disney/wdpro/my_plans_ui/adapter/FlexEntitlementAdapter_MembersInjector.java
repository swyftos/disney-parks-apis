package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class FlexEntitlementAdapter_MembersInjector implements sk0.b<FlexEntitlementAdapter> {
    private final tk0.j<DestinationCode> destinationCodeProvider;

    private FlexEntitlementAdapter_MembersInjector(tk0.j<DestinationCode> jVar) {
        this.destinationCodeProvider = jVar;
    }

    public static sk0.b<FlexEntitlementAdapter> create(tk0.j<DestinationCode> jVar) {
        return new FlexEntitlementAdapter_MembersInjector(jVar);
    }

    public static void injectDestinationCode(FlexEntitlementAdapter flexEntitlementAdapter, DestinationCode destinationCode) {
        flexEntitlementAdapter.destinationCode = destinationCode;
    }

    public void injectMembers(FlexEntitlementAdapter flexEntitlementAdapter) {
        injectDestinationCode(flexEntitlementAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
