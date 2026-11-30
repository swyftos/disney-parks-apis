package com.disney.wdpro.recommender.ui.create_party;

import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class SelectLinkedGuestAdapter_MembersInjector implements b<SelectLinkedGuestAdapter> {
    private final j<DestinationCode> destinationCodeProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;

    private SelectLinkedGuestAdapter_MembersInjector(j<LinkedGuestUtils> jVar, j<DestinationCode> jVar2) {
        this.linkedGuestUtilsProvider = jVar;
        this.destinationCodeProvider = jVar2;
    }

    public static b<SelectLinkedGuestAdapter> create(j<LinkedGuestUtils> jVar, j<DestinationCode> jVar2) {
        return new SelectLinkedGuestAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectDestinationCode(SelectLinkedGuestAdapter selectLinkedGuestAdapter, DestinationCode destinationCode) {
        selectLinkedGuestAdapter.destinationCode = destinationCode;
    }

    public static void injectLinkedGuestUtils(SelectLinkedGuestAdapter selectLinkedGuestAdapter, LinkedGuestUtils linkedGuestUtils) {
        selectLinkedGuestAdapter.linkedGuestUtils = linkedGuestUtils;
    }

    public void injectMembers(SelectLinkedGuestAdapter selectLinkedGuestAdapter) {
        injectLinkedGuestUtils(selectLinkedGuestAdapter, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectDestinationCode(selectLinkedGuestAdapter, (DestinationCode) this.destinationCodeProvider.get());
    }
}
