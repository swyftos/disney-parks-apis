package com.disney.wdpro.recommender.core;

import android.content.SharedPreferences;
import androidx.lifecycle.u1;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderStackActivity_MembersInjector implements b<RecommenderStackActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<FacilityManager> facilityManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;
    private final j<x> timeProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private RecommenderStackActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<SharedPreferences> jVar13, j<RecommenderThemer> jVar14, j<u1.c> jVar15, j<FacilityManager> jVar16) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.sharedPreferencesProvider = jVar13;
        this.recommenderThemerProvider = jVar14;
        this.viewModelFactoryProvider = jVar15;
        this.facilityManagerProvider = jVar16;
    }

    public static b<RecommenderStackActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<SharedPreferences> jVar13, j<RecommenderThemer> jVar14, j<u1.c> jVar15, j<FacilityManager> jVar16) {
        return new RecommenderStackActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectFacilityManager(RecommenderStackActivity recommenderStackActivity, FacilityManager facilityManager) {
        recommenderStackActivity.facilityManager = facilityManager;
    }

    public static void injectRecommenderThemer(RecommenderStackActivity recommenderStackActivity, RecommenderThemer recommenderThemer) {
        recommenderStackActivity.recommenderThemer = recommenderThemer;
    }

    public static void injectSharedPreferences(RecommenderStackActivity recommenderStackActivity, SharedPreferences sharedPreferences) {
        recommenderStackActivity.sharedPreferences = sharedPreferences;
    }

    public static void injectViewModelFactory(RecommenderStackActivity recommenderStackActivity, u1.c cVar) {
        recommenderStackActivity.viewModelFactory = cVar;
    }

    public void injectMembers(RecommenderStackActivity recommenderStackActivity) {
        e.e(recommenderStackActivity, (StickyEventBus) this.busProvider.get());
        e.d(recommenderStackActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(recommenderStackActivity, (c.b) this.navigationListenerProvider.get());
        e.b(recommenderStackActivity, (k) this.analyticsHelperProvider.get());
        e.f(recommenderStackActivity, (o) this.crashHelperProvider.get());
        e.a(recommenderStackActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(recommenderStackActivity, (f) this.androidInjectorProvider.get());
        e.h(recommenderStackActivity, (Optional) this.screenReporterProvider.get());
        e.i(recommenderStackActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(recommenderStackActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(recommenderStackActivity, (x) this.timeProvider.get());
        g.a(recommenderStackActivity, (i0) this.navigationBarStrategyProvider.get());
        injectSharedPreferences(recommenderStackActivity, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectRecommenderThemer(recommenderStackActivity, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectViewModelFactory(recommenderStackActivity, (u1.c) this.viewModelFactoryProvider.get());
        injectFacilityManager(recommenderStackActivity, (FacilityManager) this.facilityManagerProvider.get());
    }
}
