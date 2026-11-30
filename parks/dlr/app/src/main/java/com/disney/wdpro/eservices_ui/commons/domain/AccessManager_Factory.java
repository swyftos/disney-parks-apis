package com.disney.wdpro.eservices_ui.commons.domain;

import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class AccessManager_Factory implements tk0.e<AccessManager> {
    private final j<CommonNewRelicUtils> commonNewRelicUtilsProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<CommonPreferencesUtils> preferencesUtilsProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<ResortConfigurationChecker> resortConfigurationCheckerProvider;
    private final j<ResortConfigurationHelper> resortConfigurationHelperProvider;

    private AccessManager_Factory(j<ProfileUserInfoManager> jVar, j<DateTimeUtils> jVar2, j<CommonPreferencesUtils> jVar3, j<l> jVar4, j<CommonNewRelicUtils> jVar5, j<ResortConfigurationHelper> jVar6, j<ResortConfigurationChecker> jVar7) {
        this.profileUserInfoManagerProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.preferencesUtilsProvider = jVar3;
        this.facilityRepositoryProvider = jVar4;
        this.commonNewRelicUtilsProvider = jVar5;
        this.resortConfigurationHelperProvider = jVar6;
        this.resortConfigurationCheckerProvider = jVar7;
    }

    public static AccessManager_Factory create(j<ProfileUserInfoManager> jVar, j<DateTimeUtils> jVar2, j<CommonPreferencesUtils> jVar3, j<l> jVar4, j<CommonNewRelicUtils> jVar5, j<ResortConfigurationHelper> jVar6, j<ResortConfigurationChecker> jVar7) {
        return new AccessManager_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static AccessManager newInstance(ProfileUserInfoManager profileUserInfoManager, DateTimeUtils dateTimeUtils, CommonPreferencesUtils commonPreferencesUtils, sk0.a<l> aVar, CommonNewRelicUtils commonNewRelicUtils, ResortConfigurationHelper resortConfigurationHelper, ResortConfigurationChecker resortConfigurationChecker) {
        return new AccessManager(profileUserInfoManager, dateTimeUtils, commonPreferencesUtils, aVar, commonNewRelicUtils, resortConfigurationHelper, resortConfigurationChecker);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AccessManager m31get() {
        return newInstance((ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (CommonPreferencesUtils) this.preferencesUtilsProvider.get(), tk0.d.c(this.facilityRepositoryProvider), (CommonNewRelicUtils) this.commonNewRelicUtilsProvider.get(), (ResortConfigurationHelper) this.resortConfigurationHelperProvider.get(), (ResortConfigurationChecker) this.resortConfigurationCheckerProvider.get());
    }
}
