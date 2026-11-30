package com.disney.wdpro.recommender.ui.common;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class DisclaimerFooterAdapter_MembersInjector implements sk0.b<DisclaimerFooterAdapter> {
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;

    private DisclaimerFooterAdapter_MembersInjector(tk0.j<RecommenderThemer> jVar) {
        this.recommenderThemerProvider = jVar;
    }

    public static sk0.b<DisclaimerFooterAdapter> create(tk0.j<RecommenderThemer> jVar) {
        return new DisclaimerFooterAdapter_MembersInjector(jVar);
    }

    public static void injectRecommenderThemer(DisclaimerFooterAdapter disclaimerFooterAdapter, RecommenderThemer recommenderThemer) {
        disclaimerFooterAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(DisclaimerFooterAdapter disclaimerFooterAdapter) {
        injectRecommenderThemer(disclaimerFooterAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
