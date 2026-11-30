package com.disney.wdpro.recommender.ui.common;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: classes26.dex */
public final class AdjustableTimeSlider_MembersInjector implements im0.b<AdjustableTimeSlider> {
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;
    private final jm0.j<x> timeProvider;

    private AdjustableTimeSlider_MembersInjector(jm0.j<x> jVar, jm0.j<RecommenderThemer> jVar2) {
        this.timeProvider = jVar;
        this.recommenderThemerProvider = jVar2;
    }

    public static im0.b<AdjustableTimeSlider> create(jm0.j<x> jVar, jm0.j<RecommenderThemer> jVar2) {
        return new AdjustableTimeSlider_MembersInjector(jVar, jVar2);
    }

    public static void injectRecommenderThemer(AdjustableTimeSlider adjustableTimeSlider, RecommenderThemer recommenderThemer) {
        adjustableTimeSlider.recommenderThemer = recommenderThemer;
    }

    public static void injectTime(AdjustableTimeSlider adjustableTimeSlider, x xVar) {
        adjustableTimeSlider.time = xVar;
    }

    public void injectMembers(AdjustableTimeSlider adjustableTimeSlider) {
        injectTime(adjustableTimeSlider, (x) this.timeProvider.get());
        injectRecommenderThemer(adjustableTimeSlider, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
