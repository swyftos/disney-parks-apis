package com.disney.wdpro.eservices_ui.key.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class KeyNewRelicUtils_Factory implements e<KeyNewRelicUtils> {
    private final j<AffiliationsCache> affiliationsCacheProvider;
    private final j<o> crashHelperProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<x> timeProvider;

    private KeyNewRelicUtils_Factory(j<o> jVar, j<AffiliationsCache> jVar2, j<ProfileUserInfoManager> jVar3, j<x> jVar4) {
        this.crashHelperProvider = jVar;
        this.affiliationsCacheProvider = jVar2;
        this.profileUserInfoManagerProvider = jVar3;
        this.timeProvider = jVar4;
    }

    public static KeyNewRelicUtils_Factory create(j<o> jVar, j<AffiliationsCache> jVar2, j<ProfileUserInfoManager> jVar3, j<x> jVar4) {
        return new KeyNewRelicUtils_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static KeyNewRelicUtils newInstance(o oVar, AffiliationsCache affiliationsCache, ProfileUserInfoManager profileUserInfoManager, x xVar) {
        return new KeyNewRelicUtils(oVar, affiliationsCache, profileUserInfoManager, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KeyNewRelicUtils m92get() {
        return newInstance((o) this.crashHelperProvider.get(), (AffiliationsCache) this.affiliationsCacheProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (x) this.timeProvider.get());
    }
}
