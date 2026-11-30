package dagger.android;

import android.app.Service;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class DaggerService extends Service {
    @Override // android.app.Service
    public void onCreate() {
        AndroidInjection.inject(this);
        super.onCreate();
    }
}
