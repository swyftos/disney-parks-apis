package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.WasabiPickupQrEncoder;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.AdaptiveBackoffExecutor;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class VendedOrderDetailsViewModel_Factory implements tk0.e<VendedOrderDetailsViewModel> {
    private final tk0.j<AdaptiveBackoffExecutor> adaptiveBackoffExecutorProvider;
    private final tk0.j<MobileOrderCopyProvider> copyProvider;
    private final tk0.j<yp.b> dispatcherProvider;
    private final tk0.j<FetchFoodPodPickupQrUseCase> fetchFoodPodPickupQrUseCaseProvider;
    private final tk0.j<WasabiPickupQrEncoder> qrEncoderProvider;
    private final tk0.j<WasabiFoodPodAnalyticsUseCase> wasabiFoodPodAnalyticsUseCaseProvider;
    private final tk0.j<WasabiFoodPodRecordEventUseCase> wasabiFoodPodRecordEventUseCaseProvider;

    private VendedOrderDetailsViewModel_Factory(tk0.j<yp.b> jVar, tk0.j<WasabiPickupQrEncoder> jVar2, tk0.j<FetchFoodPodPickupQrUseCase> jVar3, tk0.j<WasabiFoodPodRecordEventUseCase> jVar4, tk0.j<MobileOrderCopyProvider> jVar5, tk0.j<AdaptiveBackoffExecutor> jVar6, tk0.j<WasabiFoodPodAnalyticsUseCase> jVar7) {
        this.dispatcherProvider = jVar;
        this.qrEncoderProvider = jVar2;
        this.fetchFoodPodPickupQrUseCaseProvider = jVar3;
        this.wasabiFoodPodRecordEventUseCaseProvider = jVar4;
        this.copyProvider = jVar5;
        this.adaptiveBackoffExecutorProvider = jVar6;
        this.wasabiFoodPodAnalyticsUseCaseProvider = jVar7;
    }

    public static VendedOrderDetailsViewModel_Factory create(tk0.j<yp.b> jVar, tk0.j<WasabiPickupQrEncoder> jVar2, tk0.j<FetchFoodPodPickupQrUseCase> jVar3, tk0.j<WasabiFoodPodRecordEventUseCase> jVar4, tk0.j<MobileOrderCopyProvider> jVar5, tk0.j<AdaptiveBackoffExecutor> jVar6, tk0.j<WasabiFoodPodAnalyticsUseCase> jVar7) {
        return new VendedOrderDetailsViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static VendedOrderDetailsViewModel newInstance(yp.b bVar, WasabiPickupQrEncoder wasabiPickupQrEncoder, FetchFoodPodPickupQrUseCase fetchFoodPodPickupQrUseCase, WasabiFoodPodRecordEventUseCase wasabiFoodPodRecordEventUseCase, MobileOrderCopyProvider mobileOrderCopyProvider, AdaptiveBackoffExecutor adaptiveBackoffExecutor, WasabiFoodPodAnalyticsUseCase wasabiFoodPodAnalyticsUseCase) {
        return new VendedOrderDetailsViewModel(bVar, wasabiPickupQrEncoder, fetchFoodPodPickupQrUseCase, wasabiFoodPodRecordEventUseCase, mobileOrderCopyProvider, adaptiveBackoffExecutor, wasabiFoodPodAnalyticsUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VendedOrderDetailsViewModel m351get() {
        return newInstance((yp.b) this.dispatcherProvider.get(), (WasabiPickupQrEncoder) this.qrEncoderProvider.get(), (FetchFoodPodPickupQrUseCase) this.fetchFoodPodPickupQrUseCaseProvider.get(), (WasabiFoodPodRecordEventUseCase) this.wasabiFoodPodRecordEventUseCaseProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (AdaptiveBackoffExecutor) this.adaptiveBackoffExecutorProvider.get(), (WasabiFoodPodAnalyticsUseCase) this.wasabiFoodPodAnalyticsUseCaseProvider.get());
    }
}
