package com.disney.wdpro.recommender.ui.peek_views.select_park;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.domain.park_hopping_hours.usecase.RecommenderParkHoppingHoursUseCase;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PeekViewSelectParkMainAdapter_MembersInjector implements b<PeekViewSelectParkMainAdapter> {
    private final j<RecommenderParkHoppingHoursUseCase> parkHoppingHoursUseCaseProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<x> timeProvider;

    private PeekViewSelectParkMainAdapter_MembersInjector(j<RecommenderThemer> jVar, j<x> jVar2, j<RecommenderParkHoppingHoursUseCase> jVar3) {
        this.recommenderThemerProvider = jVar;
        this.timeProvider = jVar2;
        this.parkHoppingHoursUseCaseProvider = jVar3;
    }

    public static b<PeekViewSelectParkMainAdapter> create(j<RecommenderThemer> jVar, j<x> jVar2, j<RecommenderParkHoppingHoursUseCase> jVar3) {
        return new PeekViewSelectParkMainAdapter_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectParkHoppingHoursUseCase(PeekViewSelectParkMainAdapter peekViewSelectParkMainAdapter, RecommenderParkHoppingHoursUseCase recommenderParkHoppingHoursUseCase) {
        peekViewSelectParkMainAdapter.parkHoppingHoursUseCase = recommenderParkHoppingHoursUseCase;
    }

    public static void injectRecommenderThemer(PeekViewSelectParkMainAdapter peekViewSelectParkMainAdapter, RecommenderThemer recommenderThemer) {
        peekViewSelectParkMainAdapter.recommenderThemer = recommenderThemer;
    }

    public static void injectTime(PeekViewSelectParkMainAdapter peekViewSelectParkMainAdapter, x xVar) {
        peekViewSelectParkMainAdapter.time = xVar;
    }

    public void injectMembers(PeekViewSelectParkMainAdapter peekViewSelectParkMainAdapter) {
        injectRecommenderThemer(peekViewSelectParkMainAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectTime(peekViewSelectParkMainAdapter, (x) this.timeProvider.get());
        injectParkHoppingHoursUseCase(peekViewSelectParkMainAdapter, (RecommenderParkHoppingHoursUseCase) this.parkHoppingHoursUseCaseProvider.get());
    }
}
