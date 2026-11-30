package com.disney.wdpro.recommender.core;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderBaseFragment_MembersInjector implements b<RecommenderBaseFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<AnalyticsUtils> analyticsUtilsProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private RecommenderBaseFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<RecommenderThemer> jVar9, j<DestinationCode> jVar10, j<AnalyticsUtils> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.recommenderThemerProvider = jVar9;
        this.destinationCodeProvider = jVar10;
        this.analyticsUtilsProvider = jVar11;
    }

    public static b<RecommenderBaseFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<RecommenderThemer> jVar9, j<DestinationCode> jVar10, j<AnalyticsUtils> jVar11) {
        return new RecommenderBaseFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAnalyticsUtils(RecommenderBaseFragment recommenderBaseFragment, AnalyticsUtils analyticsUtils) {
        recommenderBaseFragment.analyticsUtils = analyticsUtils;
    }

    public static void injectDestinationCode(RecommenderBaseFragment recommenderBaseFragment, DestinationCode destinationCode) {
        recommenderBaseFragment.destinationCode = destinationCode;
    }

    public static void injectRecommenderThemer(RecommenderBaseFragment recommenderBaseFragment, RecommenderThemer recommenderThemer) {
        recommenderBaseFragment.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(RecommenderBaseFragment recommenderBaseFragment) {
        g.d(recommenderBaseFragment, (StickyEventBus) this.busProvider.get());
        g.a(recommenderBaseFragment, (k) this.analyticsHelperProvider.get());
        g.c(recommenderBaseFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(recommenderBaseFragment, (o) this.crashHelperProvider.get());
        g.f(recommenderBaseFragment, (c.b) this.navigationListenerProvider.get());
        g.g(recommenderBaseFragment, (Optional) this.screenReporterProvider.get());
        g.h(recommenderBaseFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(recommenderBaseFragment, (f) this.androidInjectorProvider.get());
        injectRecommenderThemer(recommenderBaseFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectDestinationCode(recommenderBaseFragment, (DestinationCode) this.destinationCodeProvider.get());
        injectAnalyticsUtils(recommenderBaseFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
    }
}
