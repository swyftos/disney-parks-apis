package com.disney.ix.asset.domain.usecase;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class AssetExistsUseCase_Factory implements Factory<AssetExistsUseCase> {
    @Override // javax.inject.Provider
    public AssetExistsUseCase get() {
        return newInstance();
    }

    public static AssetExistsUseCase_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AssetExistsUseCase newInstance() {
        return new AssetExistsUseCase();
    }

    private static final class InstanceHolder {
        static final AssetExistsUseCase_Factory INSTANCE = new AssetExistsUseCase_Factory();

        private InstanceHolder() {
        }
    }
}
