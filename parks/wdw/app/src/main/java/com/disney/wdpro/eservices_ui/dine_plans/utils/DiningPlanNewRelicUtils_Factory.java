package com.disney.wdpro.eservices_ui.dine_plans.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class DiningPlanNewRelicUtils_Factory implements e<DiningPlanNewRelicUtils> {
    private final j<AccessManager> accessManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private DiningPlanNewRelicUtils_Factory(j<o> jVar, j<ProfileUserInfoManager> jVar2, j<AccessManager> jVar3, j<DateTimeUtils> jVar4) {
        this.crashHelperProvider = jVar;
        this.profileUserInfoManagerProvider = jVar2;
        this.accessManagerProvider = jVar3;
        this.dateTimeUtilsProvider = jVar4;
    }

    public static DiningPlanNewRelicUtils_Factory create(j<o> jVar, j<ProfileUserInfoManager> jVar2, j<AccessManager> jVar3, j<DateTimeUtils> jVar4) {
        return new DiningPlanNewRelicUtils_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DiningPlanNewRelicUtils newInstance(o oVar, ProfileUserInfoManager profileUserInfoManager, AccessManager accessManager, DateTimeUtils dateTimeUtils) {
        return new DiningPlanNewRelicUtils(oVar, profileUserInfoManager, accessManager, dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningPlanNewRelicUtils m26get() {
        return newInstance((o) this.crashHelperProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (AccessManager) this.accessManagerProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
