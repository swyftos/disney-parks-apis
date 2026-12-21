package com.disney.ix.asset.domain.usecase;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
