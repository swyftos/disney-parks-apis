package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class DirectToRoomAdapterPresenter_Factory implements e<DirectToRoomAdapterPresenter> {
    private final j<ResortAnalyticsUtils> analyticsUtilsProvider;
    private final j<v> monitorProvider;
    private final j<ResortConfigurationHelper> resortConfigurationHelperProvider;

    private DirectToRoomAdapterPresenter_Factory(j<v> jVar, j<ResortAnalyticsUtils> jVar2, j<ResortConfigurationHelper> jVar3) {
        this.monitorProvider = jVar;
        this.analyticsUtilsProvider = jVar2;
        this.resortConfigurationHelperProvider = jVar3;
    }

    public static DirectToRoomAdapterPresenter_Factory create(j<v> jVar, j<ResortAnalyticsUtils> jVar2, j<ResortConfigurationHelper> jVar3) {
        return new DirectToRoomAdapterPresenter_Factory(jVar, jVar2, jVar3);
    }

    public static DirectToRoomAdapterPresenter newInstance(v vVar, ResortAnalyticsUtils resortAnalyticsUtils, ResortConfigurationHelper resortConfigurationHelper) {
        return new DirectToRoomAdapterPresenter(vVar, resortAnalyticsUtils, resortConfigurationHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DirectToRoomAdapterPresenter m337get() {
        return newInstance((v) this.monitorProvider.get(), (ResortAnalyticsUtils) this.analyticsUtilsProvider.get(), (ResortConfigurationHelper) this.resortConfigurationHelperProvider.get());
    }
}
