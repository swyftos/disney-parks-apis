package com.disney.wdpro.eservices_ui.olci.mvp.model;

import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.manager.CheckInManager;
import com.disney.wdpro.eservices_ui.olci.manager.OlciStaticContentManager;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ParsingUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ValidationUtils;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.ProfileEnvironment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewModel_Factory implements e<ReviewModel> {
    private final j<OlciAnalyticsUtils> analyticsUtilsProvider;
    private final j<GuestCheckInDetails.Builder> builderProvider;
    private final j<CheckInManager> checkInManagerProvider;
    private final j<CommonsManager> commonsManagerProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<ProfileEnvironment> environmentProvider;
    private final j<OlciNewRelicUtils> olciNewRelicUtilsProvider;
    private final j<OlciStaticContentManager> olciStaticContentManagerProvider;
    private final j<ParsingUtils> parsingUtilsProvider;
    private final j<CommonPreferencesUtils> preferenceUtilsProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<ResortConfigurationChecker> resortConfigurationCheckerProvider;
    private final j<ResortConfigurationHelper> resortConfigurationHelperProvider;
    private final j<ResortManager> resortManagerProvider;
    private final j<ValidationUtils> validationUtilsProvider;

    private ReviewModel_Factory(j<ValidationUtils> jVar, j<DateTimeUtils> jVar2, j<OlciAnalyticsUtils> jVar3, j<v> jVar4, j<ProfileUserInfoManager> jVar5, j<ProfileEnvironment> jVar6, j<CheckInManager> jVar7, j<GuestCheckInDetails.Builder> jVar8, j<ParsingUtils> jVar9, j<ProfileManager> jVar10, j<ResortManager> jVar11, j<ResortConfigurationHelper> jVar12, j<ResortConfigurationChecker> jVar13, j<CommonsManager> jVar14, j<OlciStaticContentManager> jVar15, j<OlciNewRelicUtils> jVar16, j<CommonPreferencesUtils> jVar17) {
        this.validationUtilsProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.analyticsUtilsProvider = jVar3;
        this.reachabilityMonitorProvider = jVar4;
        this.profileUserInfoManagerProvider = jVar5;
        this.environmentProvider = jVar6;
        this.checkInManagerProvider = jVar7;
        this.builderProvider = jVar8;
        this.parsingUtilsProvider = jVar9;
        this.profileManagerProvider = jVar10;
        this.resortManagerProvider = jVar11;
        this.resortConfigurationHelperProvider = jVar12;
        this.resortConfigurationCheckerProvider = jVar13;
        this.commonsManagerProvider = jVar14;
        this.olciStaticContentManagerProvider = jVar15;
        this.olciNewRelicUtilsProvider = jVar16;
        this.preferenceUtilsProvider = jVar17;
    }

    public static ReviewModel_Factory create(j<ValidationUtils> jVar, j<DateTimeUtils> jVar2, j<OlciAnalyticsUtils> jVar3, j<v> jVar4, j<ProfileUserInfoManager> jVar5, j<ProfileEnvironment> jVar6, j<CheckInManager> jVar7, j<GuestCheckInDetails.Builder> jVar8, j<ParsingUtils> jVar9, j<ProfileManager> jVar10, j<ResortManager> jVar11, j<ResortConfigurationHelper> jVar12, j<ResortConfigurationChecker> jVar13, j<CommonsManager> jVar14, j<OlciStaticContentManager> jVar15, j<OlciNewRelicUtils> jVar16, j<CommonPreferencesUtils> jVar17) {
        return new ReviewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static ReviewModel newInstance(ValidationUtils validationUtils, DateTimeUtils dateTimeUtils, OlciAnalyticsUtils olciAnalyticsUtils, v vVar, ProfileUserInfoManager profileUserInfoManager, ProfileEnvironment profileEnvironment, CheckInManager checkInManager, GuestCheckInDetails.Builder builder, ParsingUtils parsingUtils, ProfileManager profileManager, ResortManager resortManager, ResortConfigurationHelper resortConfigurationHelper, ResortConfigurationChecker resortConfigurationChecker, CommonsManager commonsManager, OlciStaticContentManager olciStaticContentManager, OlciNewRelicUtils olciNewRelicUtils, CommonPreferencesUtils commonPreferencesUtils) {
        return new ReviewModel(validationUtils, dateTimeUtils, olciAnalyticsUtils, vVar, profileUserInfoManager, profileEnvironment, checkInManager, builder, parsingUtils, profileManager, resortManager, resortConfigurationHelper, resortConfigurationChecker, commonsManager, olciStaticContentManager, olciNewRelicUtils, commonPreferencesUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewModel m256get() {
        return newInstance((ValidationUtils) this.validationUtilsProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (OlciAnalyticsUtils) this.analyticsUtilsProvider.get(), (v) this.reachabilityMonitorProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (ProfileEnvironment) this.environmentProvider.get(), (CheckInManager) this.checkInManagerProvider.get(), (GuestCheckInDetails.Builder) this.builderProvider.get(), (ParsingUtils) this.parsingUtilsProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (ResortManager) this.resortManagerProvider.get(), (ResortConfigurationHelper) this.resortConfigurationHelperProvider.get(), (ResortConfigurationChecker) this.resortConfigurationCheckerProvider.get(), (CommonsManager) this.commonsManagerProvider.get(), (OlciStaticContentManager) this.olciStaticContentManagerProvider.get(), (OlciNewRelicUtils) this.olciNewRelicUtilsProvider.get(), (CommonPreferencesUtils) this.preferenceUtilsProvider.get());
    }
}
