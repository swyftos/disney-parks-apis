package com.disney.cruise.disneycruise.manager;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
