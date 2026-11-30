package cl0;

import android.app.Application;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class c extends Application implements h {

    @Inject
    volatile f<Object> androidInjector;

    private void u() {
        if (this.androidInjector == null) {
            synchronized (this) {
                try {
                    if (this.androidInjector == null) {
                        t().inject(this);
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

    @Override // cl0.h
    public b<Object> androidInjector() {
        u();
        return this.androidInjector;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        u();
    }

    protected abstract b<? extends c> t();
}
