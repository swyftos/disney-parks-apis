package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartOrderTotalUseCase_Factory implements e<MobileOrderCartOrderTotalUseCase> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderBaseCartRepository> repositoryProvider;

    private MobileOrderCartOrderTotalUseCase_Factory(j<MobileOrderBaseCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.repositoryProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static MobileOrderCartOrderTotalUseCase_Factory create(j<MobileOrderBaseCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new MobileOrderCartOrderTotalUseCase_Factory(jVar, jVar2);
    }

    public static MobileOrderCartOrderTotalUseCase newInstance(MobileOrderBaseCartRepository mobileOrderBaseCartRepository, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new MobileOrderCartOrderTotalUseCase(mobileOrderBaseCartRepository, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCartOrderTotalUseCase m47get() {
        return newInstance((MobileOrderBaseCartRepository) this.repositoryProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
