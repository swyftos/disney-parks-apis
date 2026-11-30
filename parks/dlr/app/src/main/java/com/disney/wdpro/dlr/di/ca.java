package com.disney.wdpro.dlr.di;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ca implements tk0.e<AccessManager> {
    private final tk0.j<CommonNewRelicUtils> commonNewRelicUtilsProvider;
    private final tk0.j<DateTimeUtils> dateTimeUtilsProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final t9 module;
    private final tk0.j<CommonPreferencesUtils> preferencesUtilsProvider;
    private final tk0.j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final tk0.j<ResortConfigurationChecker> resortConfigurationCheckerProvider;
    private final tk0.j<ResortConfigurationHelper> resortConfigurationHelperProvider;

    private ca(t9 t9Var, tk0.j<ProfileUserInfoManager> jVar, tk0.j<DateTimeUtils> jVar2, tk0.j<CommonPreferencesUtils> jVar3, tk0.j<yn.l> jVar4, tk0.j<CommonNewRelicUtils> jVar5, tk0.j<ResortConfigurationHelper> jVar6, tk0.j<ResortConfigurationChecker> jVar7) {
        this.module = t9Var;
        this.profileUserInfoManagerProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.preferencesUtilsProvider = jVar3;
        this.facilityRepositoryProvider = jVar4;
        this.commonNewRelicUtilsProvider = jVar5;
        this.resortConfigurationHelperProvider = jVar6;
        this.resortConfigurationCheckerProvider = jVar7;
    }

    public static ca a(t9 t9Var, tk0.j<ProfileUserInfoManager> jVar, tk0.j<DateTimeUtils> jVar2, tk0.j<CommonPreferencesUtils> jVar3, tk0.j<yn.l> jVar4, tk0.j<CommonNewRelicUtils> jVar5, tk0.j<ResortConfigurationHelper> jVar6, tk0.j<ResortConfigurationChecker> jVar7) {
        return new ca(t9Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static AccessManager c(t9 t9Var, ProfileUserInfoManager profileUserInfoManager, DateTimeUtils dateTimeUtils, CommonPreferencesUtils commonPreferencesUtils, sk0.a<yn.l> aVar, CommonNewRelicUtils commonNewRelicUtils, ResortConfigurationHelper resortConfigurationHelper, ResortConfigurationChecker resortConfigurationChecker) {
        return (AccessManager) tk0.i.e(t9Var.i(profileUserInfoManager, dateTimeUtils, commonPreferencesUtils, aVar, commonNewRelicUtils, resortConfigurationHelper, resortConfigurationChecker));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AccessManager get() {
        return c(this.module, (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (CommonPreferencesUtils) this.preferencesUtilsProvider.get(), tk0.d.c(this.facilityRepositoryProvider), (CommonNewRelicUtils) this.commonNewRelicUtilsProvider.get(), (ResortConfigurationHelper) this.resortConfigurationHelperProvider.get(), (ResortConfigurationChecker) this.resortConfigurationCheckerProvider.get());
    }
}
