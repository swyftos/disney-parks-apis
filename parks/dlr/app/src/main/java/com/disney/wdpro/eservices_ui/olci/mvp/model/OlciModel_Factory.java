package com.disney.wdpro.eservices_ui.olci.mvp.model;

import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class OlciModel_Factory implements e<OlciModel> {
    private final j<OlciAnalyticsUtils> olciAnalyticsUtilsProvider;
    private final j<OlciNewRelicUtils> olciNewRelicUtilsProvider;
    private final j<CommonPreferencesUtils> preferencesUtilsProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<ResortManager> resortManagerProvider;

    private OlciModel_Factory(j<ProfileUserInfoManager> jVar, j<ResortManager> jVar2, j<v> jVar3, j<OlciAnalyticsUtils> jVar4, j<OlciNewRelicUtils> jVar5, j<CommonPreferencesUtils> jVar6) {
        this.profileUserInfoManagerProvider = jVar;
        this.resortManagerProvider = jVar2;
        this.reachabilityMonitorProvider = jVar3;
        this.olciAnalyticsUtilsProvider = jVar4;
        this.olciNewRelicUtilsProvider = jVar5;
        this.preferencesUtilsProvider = jVar6;
    }

    public static OlciModel_Factory create(j<ProfileUserInfoManager> jVar, j<ResortManager> jVar2, j<v> jVar3, j<OlciAnalyticsUtils> jVar4, j<OlciNewRelicUtils> jVar5, j<CommonPreferencesUtils> jVar6) {
        return new OlciModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OlciModel newInstance(ProfileUserInfoManager profileUserInfoManager, ResortManager resortManager, v vVar, OlciAnalyticsUtils olciAnalyticsUtils, OlciNewRelicUtils olciNewRelicUtils, CommonPreferencesUtils commonPreferencesUtils) {
        return new OlciModel(profileUserInfoManager, resortManager, vVar, olciAnalyticsUtils, olciNewRelicUtils, commonPreferencesUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciModel m253get() {
        return newInstance((ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (ResortManager) this.resortManagerProvider.get(), (v) this.reachabilityMonitorProvider.get(), (OlciAnalyticsUtils) this.olciAnalyticsUtilsProvider.get(), (OlciNewRelicUtils) this.olciNewRelicUtilsProvider.get(), (CommonPreferencesUtils) this.preferencesUtilsProvider.get());
    }
}
