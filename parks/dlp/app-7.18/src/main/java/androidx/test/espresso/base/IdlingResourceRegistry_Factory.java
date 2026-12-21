package androidx.test.espresso.base;

import android.os.Looper;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class IdlingResourceRegistry_Factory implements Provider<IdlingResourceRegistry> {
    private final Provider looperProvider;

    public IdlingResourceRegistry_Factory(Provider<Looper> provider) {
        this.looperProvider = provider;
    }

    public static IdlingResourceRegistry_Factory create(Provider<Looper> provider) {
        return new IdlingResourceRegistry_Factory(provider);
    }

    public static IdlingResourceRegistry newInstance(Looper looper) {
        return new IdlingResourceRegistry(looper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IdlingResourceRegistry m53get() {
        return newInstance((Looper) this.looperProvider.get());
    }
}
