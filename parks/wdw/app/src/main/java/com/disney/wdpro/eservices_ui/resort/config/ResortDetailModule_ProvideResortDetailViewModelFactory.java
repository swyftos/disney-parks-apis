package com.disney.wdpro.eservices_ui.resort.config;

import androidx.lifecycle.r1;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.dine_plans.utils.DiningPlanNewRelicUtils;
import com.disney.wdpro.eservices_ui.folio.utils.FolioNewRelicUtils;
import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.disney.wdpro.eservices_ui.resort.domain.GetCountdownModel;
import com.disney.wdpro.eservices_ui.resort.domain.GetResortAvailableTabs;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingRepository;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.utils.CountdownAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideResortDetailViewModelFactory implements e<r1> {
    private final j<AccessManager> accessManagerProvider;
    private final j<ResortAnalyticsUtils> analyticsUtilsProvider;
    private final j<CommonNewRelicUtils> commonNewRelicUtilsProvider;
    private final j<CommonsManager> commonsManagerProvider;
    private final j<CountdownAnalyticsUtils> countdownAnalyticsUtilsProvider;
    private final j<GetCountdownModel> countdownModelProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<DiningPlanNewRelicUtils> diningPlanNewRelicUtilsProvider;
    private final j<FolioNewRelicUtils> folioNewRelicUtilsProvider;
    private final j<GetResortAvailableTabs> getResortAvailableTabsProvider;
    private final ResortDetailModule module;
    private final j<PreferencesUtils> preferencesUtilsProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<ResortKeyManager> resortKeyManagerProvider;
    private final j<ResortManager> resortManagerProvider;
    private final j<ResortUIManager> resortUIManagerProvider;
    private final j<SelfEncodeAnalyticsUtils> selfEncodeAnalyticsUtilsProvider;
    private final j<SelfEncodingRepository> selfEncodingRepositoryProvider;

    private ResortDetailModule_ProvideResortDetailViewModelFactory(ResortDetailModule resortDetailModule, j<ResortUIManager> jVar, j<ResortManager> jVar2, j<ResortAnalyticsUtils> jVar3, j<v> jVar4, j<ResortKeyManager> jVar5, j<PreferencesUtils> jVar6, j<GetCountdownModel> jVar7, j<CommonNewRelicUtils> jVar8, j<FolioNewRelicUtils> jVar9, j<CountdownAnalyticsUtils> jVar10, j<SelfEncodeAnalyticsUtils> jVar11, j<DiningPlanNewRelicUtils> jVar12, j<CommonsManager> jVar13, j<SelfEncodingRepository> jVar14, j<DateTimeUtils> jVar15, j<AccessManager> jVar16, j<GetResortAvailableTabs> jVar17) {
        this.module = resortDetailModule;
        this.resortUIManagerProvider = jVar;
        this.resortManagerProvider = jVar2;
        this.analyticsUtilsProvider = jVar3;
        this.reachabilityMonitorProvider = jVar4;
        this.resortKeyManagerProvider = jVar5;
        this.preferencesUtilsProvider = jVar6;
        this.countdownModelProvider = jVar7;
        this.commonNewRelicUtilsProvider = jVar8;
        this.folioNewRelicUtilsProvider = jVar9;
        this.countdownAnalyticsUtilsProvider = jVar10;
        this.selfEncodeAnalyticsUtilsProvider = jVar11;
        this.diningPlanNewRelicUtilsProvider = jVar12;
        this.commonsManagerProvider = jVar13;
        this.selfEncodingRepositoryProvider = jVar14;
        this.dateTimeUtilsProvider = jVar15;
        this.accessManagerProvider = jVar16;
        this.getResortAvailableTabsProvider = jVar17;
    }

    public static ResortDetailModule_ProvideResortDetailViewModelFactory create(ResortDetailModule resortDetailModule, j<ResortUIManager> jVar, j<ResortManager> jVar2, j<ResortAnalyticsUtils> jVar3, j<v> jVar4, j<ResortKeyManager> jVar5, j<PreferencesUtils> jVar6, j<GetCountdownModel> jVar7, j<CommonNewRelicUtils> jVar8, j<FolioNewRelicUtils> jVar9, j<CountdownAnalyticsUtils> jVar10, j<SelfEncodeAnalyticsUtils> jVar11, j<DiningPlanNewRelicUtils> jVar12, j<CommonsManager> jVar13, j<SelfEncodingRepository> jVar14, j<DateTimeUtils> jVar15, j<AccessManager> jVar16, j<GetResortAvailableTabs> jVar17) {
        return new ResortDetailModule_ProvideResortDetailViewModelFactory(resortDetailModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static r1 provideResortDetailViewModel(ResortDetailModule resortDetailModule, ResortUIManager resortUIManager, ResortManager resortManager, ResortAnalyticsUtils resortAnalyticsUtils, v vVar, ResortKeyManager resortKeyManager, PreferencesUtils preferencesUtils, GetCountdownModel getCountdownModel, CommonNewRelicUtils commonNewRelicUtils, FolioNewRelicUtils folioNewRelicUtils, CountdownAnalyticsUtils countdownAnalyticsUtils, SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils, DiningPlanNewRelicUtils diningPlanNewRelicUtils, CommonsManager commonsManager, SelfEncodingRepository selfEncodingRepository, DateTimeUtils dateTimeUtils, AccessManager accessManager, GetResortAvailableTabs getResortAvailableTabs) {
        return (r1) i.e(resortDetailModule.provideResortDetailViewModel(resortUIManager, resortManager, resortAnalyticsUtils, vVar, resortKeyManager, preferencesUtils, getCountdownModel, commonNewRelicUtils, folioNewRelicUtils, countdownAnalyticsUtils, selfEncodeAnalyticsUtils, diningPlanNewRelicUtils, commonsManager, selfEncodingRepository, dateTimeUtils, accessManager, getResortAvailableTabs));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m303get() {
        return provideResortDetailViewModel(this.module, (ResortUIManager) this.resortUIManagerProvider.get(), (ResortManager) this.resortManagerProvider.get(), (ResortAnalyticsUtils) this.analyticsUtilsProvider.get(), (v) this.reachabilityMonitorProvider.get(), (ResortKeyManager) this.resortKeyManagerProvider.get(), (PreferencesUtils) this.preferencesUtilsProvider.get(), (GetCountdownModel) this.countdownModelProvider.get(), (CommonNewRelicUtils) this.commonNewRelicUtilsProvider.get(), (FolioNewRelicUtils) this.folioNewRelicUtilsProvider.get(), (CountdownAnalyticsUtils) this.countdownAnalyticsUtilsProvider.get(), (SelfEncodeAnalyticsUtils) this.selfEncodeAnalyticsUtilsProvider.get(), (DiningPlanNewRelicUtils) this.diningPlanNewRelicUtilsProvider.get(), (CommonsManager) this.commonsManagerProvider.get(), (SelfEncodingRepository) this.selfEncodingRepositoryProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (AccessManager) this.accessManagerProvider.get(), (GetResortAvailableTabs) this.getResortAvailableTabsProvider.get());
    }
}
