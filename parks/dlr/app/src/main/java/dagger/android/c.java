package dagger.android;

import android.app.Application;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class c extends Application implements h {

    @Inject
    volatile f<Object> androidInjector;

    private void w() {
        if (this.androidInjector == null) {
            synchronized (this) {
                try {
                    if (this.androidInjector == null) {
                        v().inject(this);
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

    @Override // dagger.android.h
    public b<Object> androidInjector() {
        w();
        return this.androidInjector;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        w();
    }

    protected abstract b<? extends c> v();
}
