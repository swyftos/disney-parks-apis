package com.disney.wdpro.recommender.core.fragments.peekviews;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: classes25.dex */
public final class PeekViewModalFragment_MembersInjector implements im0.b<PeekViewModalFragment> {
    private final jm0.j<RecommenderThemer> themerProvider;
    private final jm0.j<x> timeProvider;

    private PeekViewModalFragment_MembersInjector(jm0.j<RecommenderThemer> jVar, jm0.j<x> jVar2) {
        this.themerProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static im0.b<PeekViewModalFragment> create(jm0.j<RecommenderThemer> jVar, jm0.j<x> jVar2) {
        return new PeekViewModalFragment_MembersInjector(jVar, jVar2);
    }

    public static void injectThemer(PeekViewModalFragment peekViewModalFragment, RecommenderThemer recommenderThemer) {
        peekViewModalFragment.themer = recommenderThemer;
    }

    public static void injectTime(PeekViewModalFragment peekViewModalFragment, x xVar) {
        peekViewModalFragment.time = xVar;
    }

    public void injectMembers(PeekViewModalFragment peekViewModalFragment) {
        injectThemer(peekViewModalFragment, (RecommenderThemer) this.themerProvider.get());
        injectTime(peekViewModalFragment, (x) this.timeProvider.get());
    }
}
