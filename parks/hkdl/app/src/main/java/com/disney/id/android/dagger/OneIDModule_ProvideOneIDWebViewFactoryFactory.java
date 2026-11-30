package com.disney.id.android.dagger;

import android.content.Context;
import com.disney.id.android.lightbox.OneIDWebViewFactory;
import dl0.e;
import dl0.i;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OneIDModule_ProvideOneIDWebViewFactoryFactory implements e<OneIDWebViewFactory> {
    private final Provider<Context> appContextProvider;
    private final OneIDModule module;

    public OneIDModule_ProvideOneIDWebViewFactoryFactory(OneIDModule oneIDModule, Provider<Context> provider) {
        this.module = oneIDModule;
        this.appContextProvider = provider;
    }

    public static OneIDModule_ProvideOneIDWebViewFactoryFactory create(OneIDModule oneIDModule, Provider<Context> provider) {
        return new OneIDModule_ProvideOneIDWebViewFactoryFactory(oneIDModule, provider);
    }

    public static OneIDWebViewFactory provideOneIDWebViewFactory(OneIDModule oneIDModule, Context context) {
        return (OneIDWebViewFactory) i.e(oneIDModule.provideOneIDWebViewFactory(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OneIDWebViewFactory m158get() {
        return provideOneIDWebViewFactory(this.module, (Context) this.appContextProvider.get());
    }
}
