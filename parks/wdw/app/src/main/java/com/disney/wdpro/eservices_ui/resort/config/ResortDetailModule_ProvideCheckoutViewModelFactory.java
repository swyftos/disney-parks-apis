package com.disney.wdpro.eservices_ui.resort.config;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.commons.data.repository.CheckoutRepository;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.CheckoutAnalyticsUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideCheckoutViewModelFactory implements e<r1> {
    private final j<AccessManager> accessManagerProvider;
    private final j<CheckoutAnalyticsUtils> checkoutAnalyticsUtilsProvider;
    private final j<CheckoutRepository> checkoutRepositoryProvider;
    private final j<CommonNewRelicUtils> commonsNewRelicUtilsProvider;
    private final ResortDetailModule module;

    private ResortDetailModule_ProvideCheckoutViewModelFactory(ResortDetailModule resortDetailModule, j<CheckoutRepository> jVar, j<AccessManager> jVar2, j<CheckoutAnalyticsUtils> jVar3, j<CommonNewRelicUtils> jVar4) {
        this.module = resortDetailModule;
        this.checkoutRepositoryProvider = jVar;
        this.accessManagerProvider = jVar2;
        this.checkoutAnalyticsUtilsProvider = jVar3;
        this.commonsNewRelicUtilsProvider = jVar4;
    }

    public static ResortDetailModule_ProvideCheckoutViewModelFactory create(ResortDetailModule resortDetailModule, j<CheckoutRepository> jVar, j<AccessManager> jVar2, j<CheckoutAnalyticsUtils> jVar3, j<CommonNewRelicUtils> jVar4) {
        return new ResortDetailModule_ProvideCheckoutViewModelFactory(resortDetailModule, jVar, jVar2, jVar3, jVar4);
    }

    public static r1 provideCheckoutViewModel(ResortDetailModule resortDetailModule, CheckoutRepository checkoutRepository, AccessManager accessManager, CheckoutAnalyticsUtils checkoutAnalyticsUtils, CommonNewRelicUtils commonNewRelicUtils) {
        return (r1) i.e(resortDetailModule.provideCheckoutViewModel(checkoutRepository, accessManager, checkoutAnalyticsUtils, commonNewRelicUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m283get() {
        return provideCheckoutViewModel(this.module, (CheckoutRepository) this.checkoutRepositoryProvider.get(), (AccessManager) this.accessManagerProvider.get(), (CheckoutAnalyticsUtils) this.checkoutAnalyticsUtilsProvider.get(), (CommonNewRelicUtils) this.commonsNewRelicUtilsProvider.get());
    }
}
