package com.disney.wdpro.eservices_ui.olci.mvp.model;

import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.olci.manager.CheckInManager;
import com.disney.wdpro.eservices_ui.olci.manager.OlciStaticContentManager;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ParsingUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ValidationUtils;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RequiredModel_Factory implements e<RequiredModel> {
    private final j<OlciAnalyticsUtils> analyticsUtilsProvider;
    private final j<CheckInManager> checkInManagerProvider;
    private final j<CommonsManager> commonsManagerProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<l> locationMonitorProvider;
    private final j<OlciNewRelicUtils> olciNewRelicUtilsProvider;
    private final j<OlciStaticContentManager> olciStaticContentManagerProvider;
    private final j<ParsingUtils> parsingUtilsProvider;
    private final j<CommonPreferencesUtils> preferencesUtilsProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<ResortConfigurationChecker> resortConfigurationCheckerProvider;
    private final j<ResortConfigurationHelper> resortConfigurationHelperProvider;
    private final j<ResortManager> resortManagerProvider;
    private final j<ValidationUtils> validationUtilsProvider;

    private RequiredModel_Factory(j<ValidationUtils> jVar, j<DateTimeUtils> jVar2, j<OlciAnalyticsUtils> jVar3, j<v> jVar4, j<ResortManager> jVar5, j<CheckInManager> jVar6, j<ProfileManager> jVar7, j<ProfileUserInfoManager> jVar8, j<l> jVar9, j<ParsingUtils> jVar10, j<ResortConfigurationHelper> jVar11, j<ResortConfigurationChecker> jVar12, j<CommonsManager> jVar13, j<OlciStaticContentManager> jVar14, j<OlciNewRelicUtils> jVar15, j<CommonPreferencesUtils> jVar16) {
        this.validationUtilsProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.analyticsUtilsProvider = jVar3;
        this.reachabilityMonitorProvider = jVar4;
        this.resortManagerProvider = jVar5;
        this.checkInManagerProvider = jVar6;
        this.profileManagerProvider = jVar7;
        this.profileUserInfoManagerProvider = jVar8;
        this.locationMonitorProvider = jVar9;
        this.parsingUtilsProvider = jVar10;
        this.resortConfigurationHelperProvider = jVar11;
        this.resortConfigurationCheckerProvider = jVar12;
        this.commonsManagerProvider = jVar13;
        this.olciStaticContentManagerProvider = jVar14;
        this.olciNewRelicUtilsProvider = jVar15;
        this.preferencesUtilsProvider = jVar16;
    }

    public static RequiredModel_Factory create(j<ValidationUtils> jVar, j<DateTimeUtils> jVar2, j<OlciAnalyticsUtils> jVar3, j<v> jVar4, j<ResortManager> jVar5, j<CheckInManager> jVar6, j<ProfileManager> jVar7, j<ProfileUserInfoManager> jVar8, j<l> jVar9, j<ParsingUtils> jVar10, j<ResortConfigurationHelper> jVar11, j<ResortConfigurationChecker> jVar12, j<CommonsManager> jVar13, j<OlciStaticContentManager> jVar14, j<OlciNewRelicUtils> jVar15, j<CommonPreferencesUtils> jVar16) {
        return new RequiredModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static RequiredModel newInstance(ValidationUtils validationUtils, DateTimeUtils dateTimeUtils, OlciAnalyticsUtils olciAnalyticsUtils, v vVar, ResortManager resortManager, CheckInManager checkInManager, ProfileManager profileManager, ProfileUserInfoManager profileUserInfoManager, l lVar, ParsingUtils parsingUtils, ResortConfigurationHelper resortConfigurationHelper, ResortConfigurationChecker resortConfigurationChecker, CommonsManager commonsManager, OlciStaticContentManager olciStaticContentManager, OlciNewRelicUtils olciNewRelicUtils, CommonPreferencesUtils commonPreferencesUtils) {
        return new RequiredModel(validationUtils, dateTimeUtils, olciAnalyticsUtils, vVar, resortManager, checkInManager, profileManager, profileUserInfoManager, lVar, parsingUtils, resortConfigurationHelper, resortConfigurationChecker, commonsManager, olciStaticContentManager, olciNewRelicUtils, commonPreferencesUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredModel m255get() {
        return newInstance((ValidationUtils) this.validationUtilsProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (OlciAnalyticsUtils) this.analyticsUtilsProvider.get(), (v) this.reachabilityMonitorProvider.get(), (ResortManager) this.resortManagerProvider.get(), (CheckInManager) this.checkInManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (l) this.locationMonitorProvider.get(), (ParsingUtils) this.parsingUtilsProvider.get(), (ResortConfigurationHelper) this.resortConfigurationHelperProvider.get(), (ResortConfigurationChecker) this.resortConfigurationCheckerProvider.get(), (CommonsManager) this.commonsManagerProvider.get(), (OlciStaticContentManager) this.olciStaticContentManagerProvider.get(), (OlciNewRelicUtils) this.olciNewRelicUtilsProvider.get(), (CommonPreferencesUtils) this.preferencesUtilsProvider.get());
    }
}
