package com.disney.wdpro.eservices_ui.resort.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAnalyticsUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortAnalyticsUtils_Factory implements e<ResortAnalyticsUtils> {
    private final j<AccessManager> accessManagerProvider;
    private final j<AffiliationsCache> affiliationsCacheProvider;
    private final j<k> analyticsHelperProvider;
    private final j<CommonAnalyticsUtils> commonAnalyticsUtilsProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private ResortAnalyticsUtils_Factory(j<k> jVar, j<DateTimeUtils> jVar2, j<AccessManager> jVar3, j<CommonAnalyticsUtils> jVar4, j<AffiliationsCache> jVar5, j<ProfileUserInfoManager> jVar6) {
        this.analyticsHelperProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.accessManagerProvider = jVar3;
        this.commonAnalyticsUtilsProvider = jVar4;
        this.affiliationsCacheProvider = jVar5;
        this.profileUserInfoManagerProvider = jVar6;
    }

    public static ResortAnalyticsUtils_Factory create(j<k> jVar, j<DateTimeUtils> jVar2, j<AccessManager> jVar3, j<CommonAnalyticsUtils> jVar4, j<AffiliationsCache> jVar5, j<ProfileUserInfoManager> jVar6) {
        return new ResortAnalyticsUtils_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static ResortAnalyticsUtils newInstance(k kVar, DateTimeUtils dateTimeUtils, AccessManager accessManager, CommonAnalyticsUtils commonAnalyticsUtils, AffiliationsCache affiliationsCache, ProfileUserInfoManager profileUserInfoManager) {
        return new ResortAnalyticsUtils(kVar, dateTimeUtils, accessManager, commonAnalyticsUtils, affiliationsCache, profileUserInfoManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortAnalyticsUtils m401get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (AccessManager) this.accessManagerProvider.get(), (CommonAnalyticsUtils) this.commonAnalyticsUtilsProvider.get(), (AffiliationsCache) this.affiliationsCacheProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get());
    }
}
