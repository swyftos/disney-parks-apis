package dagger.android;

import dagger.BindsInstance;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface AndroidInjector<T> {

    public interface Factory<T> {
        AndroidInjector<T> create(T instance);
    }

    void inject(T instance);

    public static abstract class Builder<T> implements Factory<T> {
        public abstract AndroidInjector<T> build();

        @BindsInstance
        public abstract void seedInstance(T instance);

        @Override // dagger.android.AndroidInjector.Factory
        public final AndroidInjector<T> create(T instance) {
            seedInstance(instance);
            return build();
        }
    }
}
