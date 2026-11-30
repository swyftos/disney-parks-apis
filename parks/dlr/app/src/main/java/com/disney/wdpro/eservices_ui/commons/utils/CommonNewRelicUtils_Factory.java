package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CommonNewRelicUtils_Factory implements e<CommonNewRelicUtils> {
    private final j<o> crashHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<CommonPreferencesUtils> preferencesUtilsProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<ResortConfigurationChecker> resortConfigurationCheckerProvider;
    private final j<ResortConfigurationHelper> resortConfigurationHelperProvider;
    private final j<x> timeProvider;

    private CommonNewRelicUtils_Factory(j<o> jVar, j<ProfileUserInfoManager> jVar2, j<CommonPreferencesUtils> jVar3, j<x> jVar4, j<ResortConfigurationHelper> jVar5, j<ResortConfigurationChecker> jVar6, j<DateTimeUtils> jVar7) {
        this.crashHelperProvider = jVar;
        this.profileUserInfoManagerProvider = jVar2;
        this.preferencesUtilsProvider = jVar3;
        this.timeProvider = jVar4;
        this.resortConfigurationHelperProvider = jVar5;
        this.resortConfigurationCheckerProvider = jVar6;
        this.dateTimeUtilsProvider = jVar7;
    }

    public static CommonNewRelicUtils_Factory create(j<o> jVar, j<ProfileUserInfoManager> jVar2, j<CommonPreferencesUtils> jVar3, j<x> jVar4, j<ResortConfigurationHelper> jVar5, j<ResortConfigurationChecker> jVar6, j<DateTimeUtils> jVar7) {
        return new CommonNewRelicUtils_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static CommonNewRelicUtils newInstance(o oVar, ProfileUserInfoManager profileUserInfoManager, CommonPreferencesUtils commonPreferencesUtils, x xVar, ResortConfigurationHelper resortConfigurationHelper, ResortConfigurationChecker resortConfigurationChecker, DateTimeUtils dateTimeUtils) {
        return new CommonNewRelicUtils(oVar, profileUserInfoManager, commonPreferencesUtils, xVar, resortConfigurationHelper, resortConfigurationChecker, dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommonNewRelicUtils m44get() {
        return newInstance((o) this.crashHelperProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (CommonPreferencesUtils) this.preferencesUtilsProvider.get(), (x) this.timeProvider.get(), (ResortConfigurationHelper) this.resortConfigurationHelperProvider.get(), (ResortConfigurationChecker) this.resortConfigurationCheckerProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
