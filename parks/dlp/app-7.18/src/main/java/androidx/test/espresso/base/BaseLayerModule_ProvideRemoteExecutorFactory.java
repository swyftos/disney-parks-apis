package androidx.test.espresso.base;

import androidx.test.espresso.core.internal.deps.dagger.internal.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.util.concurrent.ListeningExecutorService;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class BaseLayerModule_ProvideRemoteExecutorFactory implements Provider<ListeningExecutorService> {
    private final BaseLayerModule module;

    public BaseLayerModule_ProvideRemoteExecutorFactory(BaseLayerModule baseLayerModule) {
        this.module = baseLayerModule;
    }

    public static BaseLayerModule_ProvideRemoteExecutorFactory create(BaseLayerModule baseLayerModule) {
        return new BaseLayerModule_ProvideRemoteExecutorFactory(baseLayerModule);
    }

    public static ListeningExecutorService provideRemoteExecutor(BaseLayerModule baseLayerModule) {
        return (ListeningExecutorService) Preconditions.checkNotNullFromProvides(baseLayerModule.provideRemoteExecutor());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ListeningExecutorService m49get() {
        return provideRemoteExecutor(this.module);
    }
}
