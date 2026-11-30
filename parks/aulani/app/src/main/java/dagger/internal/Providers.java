package dagger.internal;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class Providers {
    public static <T> Provider<T> asDaggerProvider(final javax.inject.Provider<T> provider) {
        Preconditions.checkNotNull(provider);
        if (provider instanceof Provider) {
            return (Provider) provider;
        }
        return new Provider<T>() { // from class: dagger.internal.Providers.1
            public T get() {
                return (T) provider.get();
            }
        };
    }

    private Providers() {
    }
}
