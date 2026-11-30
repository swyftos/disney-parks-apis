package dagger.android;

import dagger.BindsInstance;

/* JADX INFO: loaded from: classes3.dex */
public interface AndroidInjector<T> {

    public interface Factory<T> {
        AndroidInjector<T> create(@BindsInstance T instance);
    }

    void inject(T instance);
}
