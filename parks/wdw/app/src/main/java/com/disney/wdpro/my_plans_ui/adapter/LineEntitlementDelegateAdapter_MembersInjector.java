package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: classes10.dex */
public final class LineEntitlementDelegateAdapter_MembersInjector implements im0.b<LineEntitlementDelegateAdapter> {
    private final jm0.j<DestinationCode> destinationCodeProvider;

    private LineEntitlementDelegateAdapter_MembersInjector(jm0.j<DestinationCode> jVar) {
        this.destinationCodeProvider = jVar;
    }

    public static im0.b<LineEntitlementDelegateAdapter> create(jm0.j<DestinationCode> jVar) {
        return new LineEntitlementDelegateAdapter_MembersInjector(jVar);
    }

    public static void injectDestinationCode(LineEntitlementDelegateAdapter lineEntitlementDelegateAdapter, DestinationCode destinationCode) {
        lineEntitlementDelegateAdapter.destinationCode = destinationCode;
    }

    public void injectMembers(LineEntitlementDelegateAdapter lineEntitlementDelegateAdapter) {
        injectDestinationCode(lineEntitlementDelegateAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
