package com.disney.wdpro.eservices_ui.key.manager;

import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyApiClient;
import com.disney.wdpro.eservices_ui.key.utils.DeviceUtils;
import com.disney.wdpro.eservices_ui.key.utils.ErrorCodesUtils;
import com.disney.wdpro.eservices_ui.key.utils.KeyAnalyticsUtils;
import com.disney.wdpro.facilityui.manager.k;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortKeyManagerImpl_Factory implements e<ResortKeyManagerImpl> {
    private final j<ResortKeyApiClient> apiClientProvider;
    private final j<CommonNewRelicUtils> commonNewRelicUtilsProvider;
    private final j<DeviceUtils> deviceUtilsProvider;
    private final j<ErrorCodesUtils> errorCodesUtilsProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<k> facilityTypeContainerProvider;
    private final j<KeyAnalyticsUtils> keyAnalyticsUtilsProvider;
    private final j<ReservationRetriever> reservationRetrieverProvider;
    private final j<ResortConfiguration> resortConfigurationProvider;

    private ResortKeyManagerImpl_Factory(j<ResortKeyApiClient> jVar, j<ReservationRetriever> jVar2, j<l> jVar3, j<k> jVar4, j<ResortConfiguration> jVar5, j<KeyAnalyticsUtils> jVar6, j<CommonNewRelicUtils> jVar7, j<DeviceUtils> jVar8, j<ErrorCodesUtils> jVar9) {
        this.apiClientProvider = jVar;
        this.reservationRetrieverProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.facilityTypeContainerProvider = jVar4;
        this.resortConfigurationProvider = jVar5;
        this.keyAnalyticsUtilsProvider = jVar6;
        this.commonNewRelicUtilsProvider = jVar7;
        this.deviceUtilsProvider = jVar8;
        this.errorCodesUtilsProvider = jVar9;
    }

    public static ResortKeyManagerImpl_Factory create(j<ResortKeyApiClient> jVar, j<ReservationRetriever> jVar2, j<l> jVar3, j<k> jVar4, j<ResortConfiguration> jVar5, j<KeyAnalyticsUtils> jVar6, j<CommonNewRelicUtils> jVar7, j<DeviceUtils> jVar8, j<ErrorCodesUtils> jVar9) {
        return new ResortKeyManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static ResortKeyManagerImpl newInstance(ResortKeyApiClient resortKeyApiClient, ReservationRetriever reservationRetriever, l lVar, k kVar, ResortConfiguration resortConfiguration, KeyAnalyticsUtils keyAnalyticsUtils, CommonNewRelicUtils commonNewRelicUtils, DeviceUtils deviceUtils, ErrorCodesUtils errorCodesUtils) {
        return new ResortKeyManagerImpl(resortKeyApiClient, reservationRetriever, lVar, kVar, resortConfiguration, keyAnalyticsUtils, commonNewRelicUtils, deviceUtils, errorCodesUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortKeyManagerImpl m76get() {
        return newInstance((ResortKeyApiClient) this.apiClientProvider.get(), (ReservationRetriever) this.reservationRetrieverProvider.get(), (l) this.facilityRepositoryProvider.get(), (k) this.facilityTypeContainerProvider.get(), (ResortConfiguration) this.resortConfigurationProvider.get(), (KeyAnalyticsUtils) this.keyAnalyticsUtilsProvider.get(), (CommonNewRelicUtils) this.commonNewRelicUtilsProvider.get(), (DeviceUtils) this.deviceUtilsProvider.get(), (ErrorCodesUtils) this.errorCodesUtilsProvider.get());
    }
}
