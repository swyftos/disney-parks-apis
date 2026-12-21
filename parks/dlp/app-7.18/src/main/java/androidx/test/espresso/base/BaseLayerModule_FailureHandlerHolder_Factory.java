package androidx.test.espresso.base;

import androidx.test.espresso.FailureHandler;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class BaseLayerModule_FailureHandlerHolder_Factory implements Provider<BaseLayerModule.FailureHandlerHolder> {
    private final Provider defaultHandlerProvider;

    public BaseLayerModule_FailureHandlerHolder_Factory(Provider<FailureHandler> provider) {
        this.defaultHandlerProvider = provider;
    }

    public static BaseLayerModule_FailureHandlerHolder_Factory create(Provider<FailureHandler> provider) {
        return new BaseLayerModule_FailureHandlerHolder_Factory(provider);
    }

    public static BaseLayerModule.FailureHandlerHolder newInstance(FailureHandler failureHandler) {
        return new BaseLayerModule.FailureHandlerHolder(failureHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseLayerModule.FailureHandlerHolder m37get() {
        return newInstance((FailureHandler) this.defaultHandlerProvider.get());
    }
}
