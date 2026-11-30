package com.disney.wdpro.recommender.ui.peek_views;

import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PeekViewPartyAdapter_MembersInjector implements b<PeekViewPartyAdapter> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;

    private PeekViewPartyAdapter_MembersInjector(j<LinkedGuestUtils> jVar) {
        this.linkedGuestUtilsProvider = jVar;
    }

    public static b<PeekViewPartyAdapter> create(j<LinkedGuestUtils> jVar) {
        return new PeekViewPartyAdapter_MembersInjector(jVar);
    }

    public static void injectLinkedGuestUtils(PeekViewPartyAdapter peekViewPartyAdapter, LinkedGuestUtils linkedGuestUtils) {
        peekViewPartyAdapter.linkedGuestUtils = linkedGuestUtils;
    }

    public void injectMembers(PeekViewPartyAdapter peekViewPartyAdapter) {
        injectLinkedGuestUtils(peekViewPartyAdapter, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
