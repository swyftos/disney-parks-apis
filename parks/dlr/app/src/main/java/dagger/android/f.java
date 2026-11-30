package dagger.android;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f<T> implements b<T> {
    private final Map<String, Provider<b.a<?>>> a;

    public static final class a extends RuntimeException {
        a(String str, ClassCastException classCastException) {
            super(str, classCastException);
        }
    }

    @Inject
    f(Map<Class<?>, Provider<b.a<?>>> map, Map<String, Provider<b.a<?>>> map2) {
        this.a = d(map, map2);
    }

    private String a(T t) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = t.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (this.a.containsKey(superclass.getCanonicalName())) {
                arrayList.add(superclass.getCanonicalName());
            }
        }
        return arrayList.isEmpty() ? String.format("No injector factory bound for Class<%s>", t.getClass().getCanonicalName()) : String.format("No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?", t.getClass().getCanonicalName(), arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <C, V> Map<String, Provider<b.a<?>>> d(Map<Class<? extends C>, V> map, Map<String, V> map2) {
        if (map.isEmpty()) {
            return map2;
        }
        LinkedHashMap linkedHashMapC = tk0.b.c(map.size() + map2.size());
        linkedHashMapC.putAll(map2);
        for (Map.Entry<Class<? extends C>, V> entry : map.entrySet()) {
            linkedHashMapC.put(entry.getKey().getName(), entry.getValue());
        }
        return Collections.unmodifiableMap(linkedHashMapC);
    }

    public boolean c(T t) {
        Provider<b.a<?>> provider = this.a.get(t.getClass().getName());
        if (provider == null) {
            return false;
        }
        b.a<?> aVar = provider.get();
        try {
            ((b) i.d(aVar.create(t), "%s.create(I) should not return null.", aVar.getClass())).inject(t);
            return true;
        } catch (ClassCastException e) {
            throw new a(String.format("%s does not implement AndroidInjector.Factory<%s>", aVar.getClass().getCanonicalName(), t.getClass().getCanonicalName()), e);
        }
    }

    @Override // dagger.android.b
    public void inject(T t) {
        if (!c(t)) {
            throw new IllegalArgumentException(a(t));
        }
    }
}
