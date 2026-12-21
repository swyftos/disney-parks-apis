package apptentive.com.android.core;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: ExecutorFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\u0002H\u0016R\u001b\u0010\u0004\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lapptentive/com/android/core/AndroidExecutorFactoryProvider;", "Lapptentive/com/android/core/Provider;", "Lapptentive/com/android/core/ExecutorFactory;", "()V", "factory", "getFactory", "()Lapptentive/com/android/core/ExecutorFactory;", "factory$delegate", "Lkotlin/Lazy;", "get", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AndroidExecutorFactoryProvider implements Provider<ExecutorFactory> {

    /* JADX INFO: renamed from: factory$delegate, reason: from kotlin metadata */
    private final Lazy factory = LazyKt.lazy(new Function0<AndroidExecutorFactory>() { // from class: apptentive.com.android.core.AndroidExecutorFactoryProvider$factory$2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final AndroidExecutorFactory m3057invoke() {
            return new AndroidExecutorFactory();
        }
    });

    private final ExecutorFactory getFactory() {
        return (ExecutorFactory) this.factory.getValue();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // apptentive.com.android.core.Provider
    public ExecutorFactory get() {
        return getFactory();
    }
}
