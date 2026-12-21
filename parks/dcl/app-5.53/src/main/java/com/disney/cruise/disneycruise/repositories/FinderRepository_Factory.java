package com.disney.cruise.disneycruise.repositories;

import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class FinderRepository_Factory implements Factory<FinderRepository> {
    private final Provider<CoroutineDispatcher> ioDispatcherProvider;

    private FinderRepository_Factory(Provider<CoroutineDispatcher> ioDispatcherProvider) {
        this.ioDispatcherProvider = ioDispatcherProvider;
    }

    @Override // javax.inject.Provider
    public FinderRepository get() {
        return newInstance(this.ioDispatcherProvider.get());
    }

    public static FinderRepository_Factory create(Provider<CoroutineDispatcher> ioDispatcherProvider) {
        return new FinderRepository_Factory(ioDispatcherProvider);
    }

    public static FinderRepository newInstance(CoroutineDispatcher ioDispatcher) {
        return new FinderRepository(ioDispatcher);
    }
}
