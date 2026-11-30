package dagger.android;

import dagger.internal.DaggerCollections;
import dagger.internal.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class DispatchingAndroidInjector<T> implements AndroidInjector<T> {
    private static final String NO_SUPERTYPES_BOUND_FORMAT = "No injector factory bound for Class<%s>";
    private static final String SUPERTYPES_BOUND_FORMAT = "No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?";
    private final Map<String, Provider<AndroidInjector.Factory<? extends T>>> injectorFactories;

    @Inject
    DispatchingAndroidInjector(Map<Class<? extends T>, Provider<AndroidInjector.Factory<? extends T>>> injectorFactoriesWithClassKeys, Map<String, Provider<AndroidInjector.Factory<? extends T>>> injectorFactoriesWithStringKeys) {
        this.injectorFactories = merge(injectorFactoriesWithClassKeys, injectorFactoriesWithStringKeys);
    }

    private static <C, V> Map<String, V> merge(Map<Class<? extends C>, V> classKeyedMap, Map<String, V> stringKeyedMap) {
        if (classKeyedMap.isEmpty()) {
            return stringKeyedMap;
        }
        LinkedHashMap linkedHashMapNewLinkedHashMapWithExpectedSize = DaggerCollections.newLinkedHashMapWithExpectedSize(classKeyedMap.size() + stringKeyedMap.size());
        linkedHashMapNewLinkedHashMapWithExpectedSize.putAll(stringKeyedMap);
        for (Map.Entry<Class<? extends C>, V> entry : classKeyedMap.entrySet()) {
            linkedHashMapNewLinkedHashMapWithExpectedSize.put(entry.getKey().getName(), entry.getValue());
        }
        return Collections.unmodifiableMap(linkedHashMapNewLinkedHashMapWithExpectedSize);
    }

    public boolean maybeInject(T instance) {
        Provider<AndroidInjector.Factory<? extends T>> provider = this.injectorFactories.get(instance.getClass().getName());
        if (provider == null) {
            return false;
        }
        AndroidInjector.Factory factory = (AndroidInjector.Factory) provider.get();
        try {
            ((AndroidInjector) Preconditions.checkNotNull(factory.create(instance), "%s.create(I) should not return null.", factory.getClass())).inject(instance);
            return true;
        } catch (ClassCastException e) {
            throw new InvalidInjectorBindingException(String.format("%s does not implement AndroidInjector.Factory<%s>", factory.getClass().getCanonicalName(), instance.getClass().getCanonicalName()), e);
        }
    }

    @Override // dagger.android.AndroidInjector
    public void inject(T instance) {
        if (!maybeInject(instance)) {
            throw new IllegalArgumentException(errorMessageSuggestions(instance));
        }
    }

    public static final class InvalidInjectorBindingException extends RuntimeException {
        InvalidInjectorBindingException(String message, ClassCastException cause) {
            super(message, cause);
        }
    }

    private String errorMessageSuggestions(T instance) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = instance.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (this.injectorFactories.containsKey(superclass.getCanonicalName())) {
                arrayList.add(superclass.getCanonicalName());
            }
        }
        if (arrayList.isEmpty()) {
            return String.format(NO_SUPERTYPES_BOUND_FORMAT, instance.getClass().getCanonicalName());
        }
        return String.format(SUPERTYPES_BOUND_FORMAT, instance.getClass().getCanonicalName(), arrayList);
    }
}
