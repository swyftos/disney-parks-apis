package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import android.content.SharedPreferences;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.DPLBipaConsentEligibilityManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.ARDataCacheManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class UserInteractorImpl_Factory implements e<UserInteractorImpl> {
    private final j<ARDataCacheManager> arDataCacheManagerProvider;
    private final j<DPLBipaConsentEligibilityManager> bipaConsentManagerProvider;
    private final j<CoroutineContext> coroutineContextProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private UserInteractorImpl_Factory(j<CoroutineContext> jVar, j<DPLBipaConsentEligibilityManager> jVar2, j<ProfileManager> jVar3, j<SharedPreferences> jVar4, j<ARDataCacheManager> jVar5) {
        this.coroutineContextProvider = jVar;
        this.bipaConsentManagerProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.sharedPreferencesProvider = jVar4;
        this.arDataCacheManagerProvider = jVar5;
    }

    public static UserInteractorImpl_Factory create(j<CoroutineContext> jVar, j<DPLBipaConsentEligibilityManager> jVar2, j<ProfileManager> jVar3, j<SharedPreferences> jVar4, j<ARDataCacheManager> jVar5) {
        return new UserInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static UserInteractorImpl newInstance(CoroutineContext coroutineContext, DPLBipaConsentEligibilityManager dPLBipaConsentEligibilityManager, ProfileManager profileManager, SharedPreferences sharedPreferences, ARDataCacheManager aRDataCacheManager) {
        return new UserInteractorImpl(coroutineContext, dPLBipaConsentEligibilityManager, profileManager, sharedPreferences, aRDataCacheManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserInteractorImpl m14get() {
        return newInstance((CoroutineContext) this.coroutineContextProvider.get(), (DPLBipaConsentEligibilityManager) this.bipaConsentManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (ARDataCacheManager) this.arDataCacheManagerProvider.get());
    }
}
