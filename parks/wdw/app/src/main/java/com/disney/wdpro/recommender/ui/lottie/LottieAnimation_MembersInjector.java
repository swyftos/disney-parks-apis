package com.disney.wdpro.recommender.ui.lottie;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class LottieAnimation_MembersInjector implements im0.b<LottieAnimation> {
    private final j<RecommenderThemer> recommenderThemerProvider;

    private LottieAnimation_MembersInjector(j<RecommenderThemer> jVar) {
        this.recommenderThemerProvider = jVar;
    }

    public static im0.b<LottieAnimation> create(j<RecommenderThemer> jVar) {
        return new LottieAnimation_MembersInjector(jVar);
    }

    public static void injectRecommenderThemer(LottieAnimation lottieAnimation, RecommenderThemer recommenderThemer) {
        lottieAnimation.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(LottieAnimation lottieAnimation) {
        injectRecommenderThemer(lottieAnimation, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
