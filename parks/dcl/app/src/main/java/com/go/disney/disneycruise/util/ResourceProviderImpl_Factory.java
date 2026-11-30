package com.go.disney.disneycruise.util;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ResourceProviderImpl_Factory implements Factory<ResourceProviderImpl> {
    private final Provider<Context> contextProvider;

    private ResourceProviderImpl_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public ResourceProviderImpl get() {
        return newInstance(this.contextProvider.get());
    }

    public static ResourceProviderImpl_Factory create(Provider<Context> provider) {
        return new ResourceProviderImpl_Factory(provider);
    }

    public static ResourceProviderImpl newInstance(Context context) {
        return new ResourceProviderImpl(context);
    }
}
