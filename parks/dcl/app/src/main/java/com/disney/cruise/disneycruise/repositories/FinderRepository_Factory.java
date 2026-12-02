package com.disney.cruise.disneycruise.repositories;

import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
