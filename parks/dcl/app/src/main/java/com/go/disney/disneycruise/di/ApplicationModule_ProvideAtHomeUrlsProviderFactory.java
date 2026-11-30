package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.util.AtHomeUrlsProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class ApplicationModule_ProvideAtHomeUrlsProviderFactory implements Factory<AtHomeUrlsProvider> {
    public static AtHomeUrlsProvider provideAtHomeUrlsProvider(ApplicationModule applicationModule) {
        return (AtHomeUrlsProvider) Preconditions.checkNotNullFromProvides(applicationModule.provideAtHomeUrlsProvider());
    }
}
