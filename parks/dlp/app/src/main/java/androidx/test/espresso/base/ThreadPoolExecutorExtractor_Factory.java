package androidx.test.espresso.base;

import android.os.Looper;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class ThreadPoolExecutorExtractor_Factory implements Provider<ThreadPoolExecutorExtractor> {
    private final Provider looperProvider;

    public ThreadPoolExecutorExtractor_Factory(Provider<Looper> provider) {
        this.looperProvider = provider;
    }

    public static ThreadPoolExecutorExtractor_Factory create(Provider<Looper> provider) {
        return new ThreadPoolExecutorExtractor_Factory(provider);
    }

    public static ThreadPoolExecutorExtractor newInstance(Looper looper) {
        return new ThreadPoolExecutorExtractor(looper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ThreadPoolExecutorExtractor m59get() {
        return newInstance((Looper) this.looperProvider.get());
    }
}
