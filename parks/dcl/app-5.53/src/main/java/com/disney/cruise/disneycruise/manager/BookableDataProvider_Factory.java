package com.disney.cruise.disneycruise.manager;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class BookableDataProvider_Factory implements Factory<BookableDataProvider> {
    @Override // javax.inject.Provider
    public BookableDataProvider get() {
        return newInstance();
    }

    public static BookableDataProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BookableDataProvider newInstance() {
        return new BookableDataProvider();
    }

    private static final class InstanceHolder {
        static final BookableDataProvider_Factory INSTANCE = new BookableDataProvider_Factory();

        private InstanceHolder() {
        }
    }
}
