package dagger.android;

import android.app.Application;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes31.dex */
public abstract class c extends Application implements h {

    @Inject
    volatile f<Object> androidInjector;

    private void C() {
        if (this.androidInjector == null) {
            synchronized (this) {
                try {
                    if (this.androidInjector == null) {
                        B().inject(this);
                        if (this.androidInjector == null) {
                            throw new IllegalStateException("The AndroidInjector returned from applicationInjector() did not inject the DaggerApplication");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    protected abstract b<? extends c> B();

    @Override // dagger.android.h
    public b<Object> androidInjector() {
        C();
        return this.androidInjector;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        C();
    }
}
