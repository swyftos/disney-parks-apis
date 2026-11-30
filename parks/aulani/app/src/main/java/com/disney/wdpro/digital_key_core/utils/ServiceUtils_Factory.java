package com.disney.wdpro.digital_key_core.utils;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class ServiceUtils_Factory implements Factory<ServiceUtils> {
    private final Provider<Context> contextProvider;

    public ServiceUtils_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ServiceUtils m496get() {
        return provideInstance(this.contextProvider);
    }

    public static ServiceUtils provideInstance(Provider<Context> provider) {
        return new ServiceUtils((Context) provider.get());
    }

    public static ServiceUtils_Factory create(Provider<Context> provider) {
        return new ServiceUtils_Factory(provider);
    }

    public static ServiceUtils newServiceUtils(Context context) {
        return new ServiceUtils(context);
    }
}
