package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: classes10.dex */
public final class FlexEntitlementAdapter_MembersInjector implements im0.b<FlexEntitlementAdapter> {
    private final jm0.j<DestinationCode> destinationCodeProvider;

    private FlexEntitlementAdapter_MembersInjector(jm0.j<DestinationCode> jVar) {
        this.destinationCodeProvider = jVar;
    }

    public static im0.b<FlexEntitlementAdapter> create(jm0.j<DestinationCode> jVar) {
        return new FlexEntitlementAdapter_MembersInjector(jVar);
    }

    public static void injectDestinationCode(FlexEntitlementAdapter flexEntitlementAdapter, DestinationCode destinationCode) {
        flexEntitlementAdapter.destinationCode = destinationCode;
    }

    public void injectMembers(FlexEntitlementAdapter flexEntitlementAdapter) {
        injectDestinationCode(flexEntitlementAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
