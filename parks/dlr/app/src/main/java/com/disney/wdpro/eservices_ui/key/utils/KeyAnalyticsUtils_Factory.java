package com.disney.wdpro.eservices_ui.key.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class KeyAnalyticsUtils_Factory implements e<KeyAnalyticsUtils> {
    private final j<AffiliationsCache> affiliationsCacheProvider;
    private final j<k> analyticsHelperProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private KeyAnalyticsUtils_Factory(j<k> jVar, j<ProfileUserInfoManager> jVar2, j<AffiliationsCache> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.profileUserInfoManagerProvider = jVar2;
        this.affiliationsCacheProvider = jVar3;
    }

    public static KeyAnalyticsUtils_Factory create(j<k> jVar, j<ProfileUserInfoManager> jVar2, j<AffiliationsCache> jVar3) {
        return new KeyAnalyticsUtils_Factory(jVar, jVar2, jVar3);
    }

    public static KeyAnalyticsUtils newInstance(k kVar, ProfileUserInfoManager profileUserInfoManager, AffiliationsCache affiliationsCache) {
        return new KeyAnalyticsUtils(kVar, profileUserInfoManager, affiliationsCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KeyAnalyticsUtils m91get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (AffiliationsCache) this.affiliationsCacheProvider.get());
    }
}
