package com.disney.wdpro.recommender.ui.conflicts;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class ConflictGuestAdapter_MembersInjector implements im0.b<ConflictGuestAdapter> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final j<RecommenderThemer> themerProvider;

    private ConflictGuestAdapter_MembersInjector(j<LinkedGuestUtils> jVar, j<RecommenderThemer> jVar2) {
        this.linkedGuestUtilsProvider = jVar;
        this.themerProvider = jVar2;
    }

    public static im0.b<ConflictGuestAdapter> create(j<LinkedGuestUtils> jVar, j<RecommenderThemer> jVar2) {
        return new ConflictGuestAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectLinkedGuestUtils(ConflictGuestAdapter conflictGuestAdapter, LinkedGuestUtils linkedGuestUtils) {
        conflictGuestAdapter.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectThemer(ConflictGuestAdapter conflictGuestAdapter, RecommenderThemer recommenderThemer) {
        conflictGuestAdapter.themer = recommenderThemer;
    }

    public void injectMembers(ConflictGuestAdapter conflictGuestAdapter) {
        injectLinkedGuestUtils(conflictGuestAdapter, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectThemer(conflictGuestAdapter, (RecommenderThemer) this.themerProvider.get());
    }
}
