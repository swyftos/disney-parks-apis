package androidx.test.espresso.base;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class DefaultFailureHandler_Factory implements Provider<DefaultFailureHandler> {
    private final Provider appContextProvider;

    public DefaultFailureHandler_Factory(Provider<Context> provider) {
        this.appContextProvider = provider;
    }

    public static DefaultFailureHandler_Factory create(Provider<Context> provider) {
        return new DefaultFailureHandler_Factory(provider);
    }

    public static DefaultFailureHandler newInstance(Context context) {
        return new DefaultFailureHandler(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultFailureHandler m52get() {
        return newInstance((Context) this.appContextProvider.get());
    }
}
