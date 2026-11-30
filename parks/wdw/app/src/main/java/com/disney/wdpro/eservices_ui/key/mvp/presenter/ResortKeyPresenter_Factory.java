package com.disney.wdpro.eservices_ui.key.mvp.presenter;

import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.key.mvp.model.ResortKeyModel;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortKeyPresenter_Factory implements jm0.e<ResortKeyPresenter> {
    private final j<ResortKeyModel> modelProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<ResortConfigurationHelper> resortConfigurationHelperProvider;
    private final j<t> timeTrackerProvider;

    private ResortKeyPresenter_Factory(j<ResortKeyModel> jVar, j<v> jVar2, j<ResortConfigurationHelper> jVar3, j<t> jVar4) {
        this.modelProvider = jVar;
        this.reachabilityMonitorProvider = jVar2;
        this.resortConfigurationHelperProvider = jVar3;
        this.timeTrackerProvider = jVar4;
    }

    public static ResortKeyPresenter_Factory create(j<ResortKeyModel> jVar, j<v> jVar2, j<ResortConfigurationHelper> jVar3, j<t> jVar4) {
        return new ResortKeyPresenter_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ResortKeyPresenter newInstance(ResortKeyModel resortKeyModel, v vVar, ResortConfigurationHelper resortConfigurationHelper, t tVar) {
        return new ResortKeyPresenter(resortKeyModel, vVar, resortConfigurationHelper, tVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortKeyPresenter m87get() {
        return newInstance((ResortKeyModel) this.modelProvider.get(), (v) this.reachabilityMonitorProvider.get(), (ResortConfigurationHelper) this.resortConfigurationHelperProvider.get(), (t) this.timeTrackerProvider.get());
    }
}
