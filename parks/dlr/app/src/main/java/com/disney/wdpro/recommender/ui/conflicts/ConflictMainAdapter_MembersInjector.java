package com.disney.wdpro.recommender.ui.conflicts;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ConflictMainAdapter_MembersInjector implements sk0.b<ConflictMainAdapter> {
    private final j<RecommenderThemer> themerProvider;

    private ConflictMainAdapter_MembersInjector(j<RecommenderThemer> jVar) {
        this.themerProvider = jVar;
    }

    public static sk0.b<ConflictMainAdapter> create(j<RecommenderThemer> jVar) {
        return new ConflictMainAdapter_MembersInjector(jVar);
    }

    public static void injectThemer(ConflictMainAdapter conflictMainAdapter, RecommenderThemer recommenderThemer) {
        conflictMainAdapter.themer = recommenderThemer;
    }

    public void injectMembers(ConflictMainAdapter conflictMainAdapter) {
        injectThemer(conflictMainAdapter, (RecommenderThemer) this.themerProvider.get());
    }
}
