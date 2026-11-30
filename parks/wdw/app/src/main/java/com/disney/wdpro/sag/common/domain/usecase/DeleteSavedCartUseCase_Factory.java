package com.disney.wdpro.sag.common.domain.usecase;

import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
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
    public DeleteSavedCartUseCase m53get() {
        return newInstance((ShoppingBagRepository) this.shoppingBagRepositoryProvider.get());
    }
}
