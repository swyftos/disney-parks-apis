package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class BuildProductListUseCaseImpl_Factory implements e<BuildProductListUseCaseImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderCartRepository> repositoryProvider;

    private BuildProductListUseCaseImpl_Factory(j<MobileOrderCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.repositoryProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static BuildProductListUseCaseImpl_Factory create(j<MobileOrderCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new BuildProductListUseCaseImpl_Factory(jVar, jVar2);
    }

    public static BuildProductListUseCaseImpl newInstance(MobileOrderCartRepository mobileOrderCartRepository, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new BuildProductListUseCaseImpl(mobileOrderCartRepository, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuildProductListUseCaseImpl m42get() {
        return newInstance((MobileOrderCartRepository) this.repositoryProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
