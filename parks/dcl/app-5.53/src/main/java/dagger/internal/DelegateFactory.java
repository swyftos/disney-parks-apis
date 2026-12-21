package dagger.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DelegateFactory<T> implements Factory<T> {
    private Provider<T> delegate;

    @Override // javax.inject.Provider
    public T get() {
        Provider<T> provider = this.delegate;
        if (provider == null) {
            throw new IllegalStateException();
        }
        return provider.get();
    }

    public static <T> void setDelegate(Provider<T> delegateFactory, Provider<T> delegate) {
        setDelegateInternal((DelegateFactory) delegateFactory, delegate);
    }

    private static <T> void setDelegateInternal(DelegateFactory<T> delegateFactory, Provider<T> delegate) {
        Preconditions.checkNotNull(delegate);
        if (((DelegateFactory) delegateFactory).delegate != null) {
            throw new IllegalStateException();
        }
        ((DelegateFactory) delegateFactory).delegate = delegate;
    }
}
