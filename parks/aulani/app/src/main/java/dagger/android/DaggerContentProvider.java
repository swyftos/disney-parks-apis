package dagger.android;

import android.content.ContentProvider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class DaggerContentProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public boolean onCreate() {
        AndroidInjection.inject(this);
        return true;
    }
}
