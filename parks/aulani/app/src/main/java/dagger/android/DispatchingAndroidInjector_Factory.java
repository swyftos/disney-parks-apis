package dagger.android;

import dagger.internal.Factory;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class DispatchingAndroidInjector_Factory<T> implements Factory<DispatchingAndroidInjector<T>> {
    private final Provider<Map<Class<? extends T>, Provider<AndroidInjector.Factory<? extends T>>>> injectorFactoriesWithClassKeysProvider;
    private final Provider<Map<String, Provider<AndroidInjector.Factory<? extends T>>>> injectorFactoriesWithStringKeysProvider;

    public DispatchingAndroidInjector_Factory(Provider<Map<Class<? extends T>, Provider<AndroidInjector.Factory<? extends T>>>> injectorFactoriesWithClassKeysProvider, Provider<Map<String, Provider<AndroidInjector.Factory<? extends T>>>> injectorFactoriesWithStringKeysProvider) {
        this.injectorFactoriesWithClassKeysProvider = injectorFactoriesWithClassKeysProvider;
        this.injectorFactoriesWithStringKeysProvider = injectorFactoriesWithStringKeysProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<T> m380get() {
        return provideInstance(this.injectorFactoriesWithClassKeysProvider, this.injectorFactoriesWithStringKeysProvider);
    }

    public static <T> DispatchingAndroidInjector<T> provideInstance(Provider<Map<Class<? extends T>, Provider<AndroidInjector.Factory<? extends T>>>> injectorFactoriesWithClassKeysProvider, Provider<Map<String, Provider<AndroidInjector.Factory<? extends T>>>> injectorFactoriesWithStringKeysProvider) {
        return new DispatchingAndroidInjector<>((Map) injectorFactoriesWithClassKeysProvider.get(), (Map) injectorFactoriesWithStringKeysProvider.get());
    }

    public static <T> DispatchingAndroidInjector_Factory<T> create(Provider<Map<Class<? extends T>, Provider<AndroidInjector.Factory<? extends T>>>> injectorFactoriesWithClassKeysProvider, Provider<Map<String, Provider<AndroidInjector.Factory<? extends T>>>> injectorFactoriesWithStringKeysProvider) {
        return new DispatchingAndroidInjector_Factory<>(injectorFactoriesWithClassKeysProvider, injectorFactoriesWithStringKeysProvider);
    }

    public static <T> DispatchingAndroidInjector<T> newDispatchingAndroidInjector(Map<Class<? extends T>, Provider<AndroidInjector.Factory<? extends T>>> injectorFactoriesWithClassKeys, Map<String, Provider<AndroidInjector.Factory<? extends T>>> injectorFactoriesWithStringKeys) {
        return new DispatchingAndroidInjector<>(injectorFactoriesWithClassKeys, injectorFactoriesWithStringKeys);
    }
}
