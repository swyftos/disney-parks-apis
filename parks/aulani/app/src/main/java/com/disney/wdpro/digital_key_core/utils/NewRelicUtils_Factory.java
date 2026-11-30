package com.disney.wdpro.digital_key_core.utils;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class NewRelicUtils_Factory implements Factory<NewRelicUtils> {
    private final Provider<Context> contextProvider;

    public NewRelicUtils_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NewRelicUtils m494get() {
        return provideInstance(this.contextProvider);
    }

    public static NewRelicUtils provideInstance(Provider<Context> provider) {
        return new NewRelicUtils((Context) provider.get());
    }

    public static NewRelicUtils_Factory create(Provider<Context> provider) {
        return new NewRelicUtils_Factory(provider);
    }

    public static NewRelicUtils newNewRelicUtils(Context context) {
        return new NewRelicUtils(context);
    }
}
