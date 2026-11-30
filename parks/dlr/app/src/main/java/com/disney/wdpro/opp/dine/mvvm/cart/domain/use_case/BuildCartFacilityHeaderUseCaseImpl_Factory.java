package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class BuildCartFacilityHeaderUseCaseImpl_Factory implements e<BuildCartFacilityHeaderUseCaseImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderCartRepository> repositoryProvider;

    private BuildCartFacilityHeaderUseCaseImpl_Factory(j<MobileOrderCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.repositoryProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static BuildCartFacilityHeaderUseCaseImpl_Factory create(j<MobileOrderCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new BuildCartFacilityHeaderUseCaseImpl_Factory(jVar, jVar2);
    }

    public static BuildCartFacilityHeaderUseCaseImpl newInstance(MobileOrderCartRepository mobileOrderCartRepository, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new BuildCartFacilityHeaderUseCaseImpl(mobileOrderCartRepository, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuildCartFacilityHeaderUseCaseImpl m41get() {
        return newInstance((MobileOrderCartRepository) this.repositoryProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
