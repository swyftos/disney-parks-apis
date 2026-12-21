package com.disney.ix.asset.domain.usecase;

import com.disney.ix.asset.domain.provider.PathProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ResolveActiveAssetPathUseCase_Factory implements Factory<ResolveActiveAssetPathUseCase> {
    private final Provider<PathProvider> pathProvider;

    private ResolveActiveAssetPathUseCase_Factory(Provider<PathProvider> provider) {
        this.pathProvider = provider;
    }

    @Override // javax.inject.Provider
    public ResolveActiveAssetPathUseCase get() {
        return newInstance(this.pathProvider.get());
    }

    public static ResolveActiveAssetPathUseCase_Factory create(Provider<PathProvider> provider) {
        return new ResolveActiveAssetPathUseCase_Factory(provider);
    }

    public static ResolveActiveAssetPathUseCase newInstance(PathProvider pathProvider) {
        return new ResolveActiveAssetPathUseCase(pathProvider);
    }
}
