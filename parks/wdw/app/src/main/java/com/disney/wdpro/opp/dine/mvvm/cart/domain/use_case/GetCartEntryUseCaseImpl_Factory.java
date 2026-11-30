package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class GetCartEntryUseCaseImpl_Factory implements e<GetCartEntryUseCaseImpl> {
    private final j<MobileOrderCartRepository> repositoryProvider;

    private GetCartEntryUseCaseImpl_Factory(j<MobileOrderCartRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static GetCartEntryUseCaseImpl_Factory create(j<MobileOrderCartRepository> jVar) {
        return new GetCartEntryUseCaseImpl_Factory(jVar);
    }

    public static GetCartEntryUseCaseImpl newInstance(MobileOrderCartRepository mobileOrderCartRepository) {
        return new GetCartEntryUseCaseImpl(mobileOrderCartRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetCartEntryUseCaseImpl m44get() {
        return newInstance((MobileOrderCartRepository) this.repositoryProvider.get());
    }
}
