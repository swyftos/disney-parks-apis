package com.disney.wdpro.eservices_ui.resort.self_encode.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class SelfEncodeAnalyticsUtils_Factory implements e<SelfEncodeAnalyticsUtils> {
    private final j<k> analyticsHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private SelfEncodeAnalyticsUtils_Factory(j<ProfileUserInfoManager> jVar, j<o> jVar2, j<k> jVar3, j<DateTimeUtils> jVar4) {
        this.profileUserInfoManagerProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.dateTimeUtilsProvider = jVar4;
    }

    public static SelfEncodeAnalyticsUtils_Factory create(j<ProfileUserInfoManager> jVar, j<o> jVar2, j<k> jVar3, j<DateTimeUtils> jVar4) {
        return new SelfEncodeAnalyticsUtils_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static SelfEncodeAnalyticsUtils newInstance(ProfileUserInfoManager profileUserInfoManager, o oVar, k kVar, DateTimeUtils dateTimeUtils) {
        return new SelfEncodeAnalyticsUtils(profileUserInfoManager, oVar, kVar, dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelfEncodeAnalyticsUtils m363get() {
        return newInstance((ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (o) this.crashHelperProvider.get(), (k) this.analyticsHelperProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
