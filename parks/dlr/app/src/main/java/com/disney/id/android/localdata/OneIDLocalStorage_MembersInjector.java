package com.disney.id.android.localdata;

import com.disney.id.android.logging.Logger;
import javax.inject.Provider;
import sk0.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class OneIDLocalStorage_MembersInjector implements b<OneIDLocalStorage> {
    private final Provider<Logger> loggerProvider;

    public OneIDLocalStorage_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static b<OneIDLocalStorage> create(Provider<Logger> provider) {
        return new OneIDLocalStorage_MembersInjector(provider);
    }

    public static void injectLogger(OneIDLocalStorage oneIDLocalStorage, Logger logger) {
        oneIDLocalStorage.logger = logger;
    }

    public void injectMembers(OneIDLocalStorage oneIDLocalStorage) {
        injectLogger(oneIDLocalStorage, (Logger) this.loggerProvider.get());
    }
}
