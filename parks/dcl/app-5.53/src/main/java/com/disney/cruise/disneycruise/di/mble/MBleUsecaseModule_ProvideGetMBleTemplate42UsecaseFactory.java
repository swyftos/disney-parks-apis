package com.disney.cruise.disneycruise.di.mble;

import com.disney.cruise.disneycruise.repositories.mble.usecase.GetMBleTemplate42Usecase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MBleUsecaseModule_ProvideGetMBleTemplate42UsecaseFactory implements Factory<GetMBleTemplate42Usecase> {
    private final MBleUsecaseModule module;

    private MBleUsecaseModule_ProvideGetMBleTemplate42UsecaseFactory(MBleUsecaseModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public GetMBleTemplate42Usecase get() {
        return provideGetMBleTemplate42Usecase(this.module);
    }

    public static MBleUsecaseModule_ProvideGetMBleTemplate42UsecaseFactory create(MBleUsecaseModule module) {
        return new MBleUsecaseModule_ProvideGetMBleTemplate42UsecaseFactory(module);
    }

    public static GetMBleTemplate42Usecase provideGetMBleTemplate42Usecase(MBleUsecaseModule instance) {
        return (GetMBleTemplate42Usecase) Preconditions.checkNotNullFromProvides(instance.provideGetMBleTemplate42Usecase());
    }
}
