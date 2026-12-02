package com.disney.ix.asset.domain.usecase;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
