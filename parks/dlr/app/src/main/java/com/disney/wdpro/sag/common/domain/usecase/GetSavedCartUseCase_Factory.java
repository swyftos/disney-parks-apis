package com.disney.wdpro.sag.common.domain.usecase;

import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class GetSavedCartUseCase_Factory implements e<GetSavedCartUseCase> {
    private final j<ScanAndGoCopyProvider> copyProvider;
    private final j<ShoppingBagRepository> shoppingBagRepositoryProvider;

    private GetSavedCartUseCase_Factory(j<ShoppingBagRepository> jVar, j<ScanAndGoCopyProvider> jVar2) {
        this.shoppingBagRepositoryProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static GetSavedCartUseCase_Factory create(j<ShoppingBagRepository> jVar, j<ScanAndGoCopyProvider> jVar2) {
        return new GetSavedCartUseCase_Factory(jVar, jVar2);
    }

    public static GetSavedCartUseCase newInstance(ShoppingBagRepository shoppingBagRepository, ScanAndGoCopyProvider scanAndGoCopyProvider) {
        return new GetSavedCartUseCase(shoppingBagRepository, scanAndGoCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetSavedCartUseCase m154get() {
        return newInstance((ShoppingBagRepository) this.shoppingBagRepositoryProvider.get(), (ScanAndGoCopyProvider) this.copyProvider.get());
    }
}
