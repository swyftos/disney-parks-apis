package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class RemoveProductFromCartUseCaseImpl_Factory implements e<RemoveProductFromCartUseCaseImpl> {
    private final j<MobileOrderCartRepository> repositoryProvider;

    private RemoveProductFromCartUseCaseImpl_Factory(j<MobileOrderCartRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static RemoveProductFromCartUseCaseImpl_Factory create(j<MobileOrderCartRepository> jVar) {
        return new RemoveProductFromCartUseCaseImpl_Factory(jVar);
    }

    public static RemoveProductFromCartUseCaseImpl newInstance(MobileOrderCartRepository mobileOrderCartRepository) {
        return new RemoveProductFromCartUseCaseImpl(mobileOrderCartRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoveProductFromCartUseCaseImpl m48get() {
        return newInstance((MobileOrderCartRepository) this.repositoryProvider.get());
    }
}
