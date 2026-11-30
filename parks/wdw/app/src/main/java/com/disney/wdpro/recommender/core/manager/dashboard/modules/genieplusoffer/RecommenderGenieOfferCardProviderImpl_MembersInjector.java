package com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer;

import android.content.SharedPreferences;
import im0.b;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderGenieOfferCardProviderImpl_MembersInjector implements b<RecommenderGenieOfferCardProviderImpl> {
    private final j<SharedPreferences> sharedPreferencesV2Provider;

    private RecommenderGenieOfferCardProviderImpl_MembersInjector(j<SharedPreferences> jVar) {
        this.sharedPreferencesV2Provider = jVar;
    }

    public static b<RecommenderGenieOfferCardProviderImpl> create(j<SharedPreferences> jVar) {
        return new RecommenderGenieOfferCardProviderImpl_MembersInjector(jVar);
    }

    public static void injectSharedPreferencesV2(RecommenderGenieOfferCardProviderImpl recommenderGenieOfferCardProviderImpl, SharedPreferences sharedPreferences) {
        recommenderGenieOfferCardProviderImpl.sharedPreferencesV2 = sharedPreferences;
    }

    public void injectMembers(RecommenderGenieOfferCardProviderImpl recommenderGenieOfferCardProviderImpl) {
        injectSharedPreferencesV2(recommenderGenieOfferCardProviderImpl, (SharedPreferences) this.sharedPreferencesV2Provider.get());
    }
}
