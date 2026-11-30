package com.disney.wdpro.eservices_ui.olci.mvp.model;

import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ServiceYourWayModel_Factory implements e<ServiceYourWayModel> {
    private final j<OlciAnalyticsUtils> analyticsUtilsProvider;
    private final j<CommonsManager> commonsManagerProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<ResortConfigurationChecker> resortConfigurationCheckerProvider;
    private final j<ResortConfigurationHelper> resortConfigurationHelperProvider;

    private ServiceYourWayModel_Factory(j<OlciAnalyticsUtils> jVar, j<DateTimeUtils> jVar2, j<ResortConfigurationHelper> jVar3, j<ResortConfigurationChecker> jVar4, j<CommonsManager> jVar5) {
        this.analyticsUtilsProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.resortConfigurationHelperProvider = jVar3;
        this.resortConfigurationCheckerProvider = jVar4;
        this.commonsManagerProvider = jVar5;
    }

    public static ServiceYourWayModel_Factory create(j<OlciAnalyticsUtils> jVar, j<DateTimeUtils> jVar2, j<ResortConfigurationHelper> jVar3, j<ResortConfigurationChecker> jVar4, j<CommonsManager> jVar5) {
        return new ServiceYourWayModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ServiceYourWayModel newInstance(OlciAnalyticsUtils olciAnalyticsUtils, DateTimeUtils dateTimeUtils, ResortConfigurationHelper resortConfigurationHelper, ResortConfigurationChecker resortConfigurationChecker, CommonsManager commonsManager) {
        return new ServiceYourWayModel(olciAnalyticsUtils, dateTimeUtils, resortConfigurationHelper, resortConfigurationChecker, commonsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ServiceYourWayModel m257get() {
        return newInstance((OlciAnalyticsUtils) this.analyticsUtilsProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (ResortConfigurationHelper) this.resortConfigurationHelperProvider.get(), (ResortConfigurationChecker) this.resortConfigurationCheckerProvider.get(), (CommonsManager) this.commonsManagerProvider.get());
    }
}
