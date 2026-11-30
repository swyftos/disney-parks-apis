package com.disney.wdpro.recommender.domain.guest;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderProfileGuestAffiliationRepository_Factory implements e<RecommenderProfileGuestAffiliationRepository> {
    private final j<CoroutineContext> ioContextProvider;
    private final j<ProfileManager> profileManagerProvider;

    private RecommenderProfileGuestAffiliationRepository_Factory(j<ProfileManager> jVar, j<CoroutineContext> jVar2) {
        this.profileManagerProvider = jVar;
        this.ioContextProvider = jVar2;
    }

    public static RecommenderProfileGuestAffiliationRepository_Factory create(j<ProfileManager> jVar, j<CoroutineContext> jVar2) {
        return new RecommenderProfileGuestAffiliationRepository_Factory(jVar, jVar2);
    }

    public static RecommenderProfileGuestAffiliationRepository newInstance(ProfileManager profileManager, CoroutineContext coroutineContext) {
        return new RecommenderProfileGuestAffiliationRepository(profileManager, coroutineContext);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderProfileGuestAffiliationRepository m283get() {
        return newInstance((ProfileManager) this.profileManagerProvider.get(), (CoroutineContext) this.ioContextProvider.get());
    }
}
