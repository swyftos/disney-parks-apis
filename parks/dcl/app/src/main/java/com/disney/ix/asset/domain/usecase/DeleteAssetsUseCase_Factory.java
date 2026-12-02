package com.disney.ix.asset.domain.usecase;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DeleteAssetsUseCase_Factory implements Factory<DeleteAssetsUseCase> {
    @Override // javax.inject.Provider
    public DeleteAssetsUseCase get() {
        return newInstance();
    }

    public static DeleteAssetsUseCase_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DeleteAssetsUseCase newInstance() {
        return new DeleteAssetsUseCase();
    }

    private static final class InstanceHolder {
        static final DeleteAssetsUseCase_Factory INSTANCE = new DeleteAssetsUseCase_Factory();

        private InstanceHolder() {
        }
    }
}
