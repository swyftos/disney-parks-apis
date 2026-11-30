package com.disney.wdpro.eservices_ui.commons.checkout;

import com.disney.wdpro.eservices_ui.commons.data.repository.CheckoutRepository;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.CheckoutAnalyticsUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CheckoutViewModel_Factory implements tk0.e<CheckoutViewModel> {
    private final j<AccessManager> accessManagerProvider;
    private final j<CheckoutAnalyticsUtils> checkoutAnalyticsUtilsProvider;
    private final j<CheckoutRepository> checkoutRepositoryProvider;
    private final j<CommonNewRelicUtils> commonsNewRelicUtilsProvider;

    private CheckoutViewModel_Factory(j<CheckoutRepository> jVar, j<AccessManager> jVar2, j<CheckoutAnalyticsUtils> jVar3, j<CommonNewRelicUtils> jVar4) {
        this.checkoutRepositoryProvider = jVar;
        this.accessManagerProvider = jVar2;
        this.checkoutAnalyticsUtilsProvider = jVar3;
        this.commonsNewRelicUtilsProvider = jVar4;
    }

    public static CheckoutViewModel_Factory create(j<CheckoutRepository> jVar, j<AccessManager> jVar2, j<CheckoutAnalyticsUtils> jVar3, j<CommonNewRelicUtils> jVar4) {
        return new CheckoutViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static CheckoutViewModel newInstance(CheckoutRepository checkoutRepository, AccessManager accessManager, CheckoutAnalyticsUtils checkoutAnalyticsUtils, CommonNewRelicUtils commonNewRelicUtils) {
        return new CheckoutViewModel(checkoutRepository, accessManager, checkoutAnalyticsUtils, commonNewRelicUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutViewModel m16get() {
        return newInstance((CheckoutRepository) this.checkoutRepositoryProvider.get(), (AccessManager) this.accessManagerProvider.get(), (CheckoutAnalyticsUtils) this.checkoutAnalyticsUtilsProvider.get(), (CommonNewRelicUtils) this.commonsNewRelicUtilsProvider.get());
    }
}
