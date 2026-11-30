package com.disney.wdpro.sag.common.domain.usecase;

import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class DeleteSavedCartUseCase_Factory implements e<DeleteSavedCartUseCase> {
    private final j<ShoppingBagRepository> shoppingBagRepositoryProvider;

    private DeleteSavedCartUseCase_Factory(j<ShoppingBagRepository> jVar) {
        this.shoppingBagRepositoryProvider = jVar;
    }

    public static DeleteSavedCartUseCase_Factory create(j<ShoppingBagRepository> jVar) {
        return new DeleteSavedCartUseCase_Factory(jVar);
    }

    public static DeleteSavedCartUseCase newInstance(ShoppingBagRepository shoppingBagRepository) {
        return new DeleteSavedCartUseCase(shoppingBagRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeleteSavedCartUseCase m152get() {
        return newInstance((ShoppingBagRepository) this.shoppingBagRepositoryProvider.get());
    }
}
