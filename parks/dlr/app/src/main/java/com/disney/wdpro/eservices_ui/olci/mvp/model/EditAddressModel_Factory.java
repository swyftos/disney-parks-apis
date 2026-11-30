package com.disney.wdpro.eservices_ui.olci.mvp.model;

import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class EditAddressModel_Factory implements e<EditAddressModel> {
    private final j<OlciAnalyticsUtils> olciAnalyticsUtilsProvider;
    private final j<OlciNewRelicUtils> olciNewRelicUtilsProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<v> reachabilityMonitorProvider;

    private EditAddressModel_Factory(j<ProfileUserInfoManager> jVar, j<v> jVar2, j<OlciAnalyticsUtils> jVar3, j<OlciNewRelicUtils> jVar4) {
        this.profileUserInfoManagerProvider = jVar;
        this.reachabilityMonitorProvider = jVar2;
        this.olciAnalyticsUtilsProvider = jVar3;
        this.olciNewRelicUtilsProvider = jVar4;
    }

    public static EditAddressModel_Factory create(j<ProfileUserInfoManager> jVar, j<v> jVar2, j<OlciAnalyticsUtils> jVar3, j<OlciNewRelicUtils> jVar4) {
        return new EditAddressModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static EditAddressModel newInstance(ProfileUserInfoManager profileUserInfoManager, v vVar, OlciAnalyticsUtils olciAnalyticsUtils, OlciNewRelicUtils olciNewRelicUtils) {
        return new EditAddressModel(profileUserInfoManager, vVar, olciAnalyticsUtils, olciNewRelicUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EditAddressModel m249get() {
        return newInstance((ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (v) this.reachabilityMonitorProvider.get(), (OlciAnalyticsUtils) this.olciAnalyticsUtilsProvider.get(), (OlciNewRelicUtils) this.olciNewRelicUtilsProvider.get());
    }
}
