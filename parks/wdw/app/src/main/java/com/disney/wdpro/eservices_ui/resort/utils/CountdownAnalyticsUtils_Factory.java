package com.disney.wdpro.eservices_ui.resort.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class CountdownAnalyticsUtils_Factory implements e<CountdownAnalyticsUtils> {
    private final j<o> crashHelperProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private CountdownAnalyticsUtils_Factory(j<ProfileUserInfoManager> jVar, j<o> jVar2) {
        this.profileUserInfoManagerProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static CountdownAnalyticsUtils_Factory create(j<ProfileUserInfoManager> jVar, j<o> jVar2) {
        return new CountdownAnalyticsUtils_Factory(jVar, jVar2);
    }

    public static CountdownAnalyticsUtils newInstance(ProfileUserInfoManager profileUserInfoManager, o oVar) {
        return new CountdownAnalyticsUtils(profileUserInfoManager, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CountdownAnalyticsUtils m398get() {
        return newInstance((ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (o) this.crashHelperProvider.get());
    }
}
