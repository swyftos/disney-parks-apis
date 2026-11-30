package com.disney.wdpro.recommender.ui.create_party;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class CreatePartyMainAdapter_MembersInjector implements b<CreatePartyMainAdapter> {
    private final j<DestinationCode> destinationCodeProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;

    private CreatePartyMainAdapter_MembersInjector(j<LinkedGuestUtils> jVar, j<DestinationCode> jVar2, j<RecommenderThemer> jVar3) {
        this.linkedGuestUtilsProvider = jVar;
        this.destinationCodeProvider = jVar2;
        this.recommenderThemerProvider = jVar3;
    }

    public static b<CreatePartyMainAdapter> create(j<LinkedGuestUtils> jVar, j<DestinationCode> jVar2, j<RecommenderThemer> jVar3) {
        return new CreatePartyMainAdapter_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectDestinationCode(CreatePartyMainAdapter createPartyMainAdapter, DestinationCode destinationCode) {
        createPartyMainAdapter.destinationCode = destinationCode;
    }

    public static void injectLinkedGuestUtils(CreatePartyMainAdapter createPartyMainAdapter, LinkedGuestUtils linkedGuestUtils) {
        createPartyMainAdapter.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectRecommenderThemer(CreatePartyMainAdapter createPartyMainAdapter, RecommenderThemer recommenderThemer) {
        createPartyMainAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(CreatePartyMainAdapter createPartyMainAdapter) {
        injectLinkedGuestUtils(createPartyMainAdapter, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectDestinationCode(createPartyMainAdapter, (DestinationCode) this.destinationCodeProvider.get());
        injectRecommenderThemer(createPartyMainAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
