package androidx.test.espresso.base;

import android.os.Looper;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class RootsOracle_Factory implements Provider<RootsOracle> {
    private final Provider mainLooperProvider;

    public RootsOracle_Factory(Provider<Looper> provider) {
        this.mainLooperProvider = provider;
    }

    public static RootsOracle_Factory create(Provider<Looper> provider) {
        return new RootsOracle_Factory(provider);
    }

    public static RootsOracle newInstance(Looper looper) {
        return new RootsOracle(looper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RootsOracle m58get() {
        return newInstance((Looper) this.mainLooperProvider.get());
    }
}
