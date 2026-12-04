package dagger.android;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import p015f7.g;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class DispatchingAndroidInjector<T> implements a<T> {
    private final Map<String, p042o7.b<a.InterfaceC0080a<?>>> a;

    public static final class InvalidInjectorBindingException extends RuntimeException {
        InvalidInjectorBindingException(String str, ClassCastException classCastException) {
            super(str, classCastException);
        }
    }

    @p042o7.a
    DispatchingAndroidInjector(Map<Class<?>, p042o7.b<a.InterfaceC0080a<?>>> map, Map<String, p042o7.b<a.InterfaceC0080a<?>>> map2) {
        this.a = d(map, map2);
    }

    private String b(T t) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = t.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (this.a.containsKey(superclass.getCanonicalName())) {
                arrayList.add(superclass.getCanonicalName());
            }
        }
        return arrayList.isEmpty() ? String.format("No injector factory bound for Class<%s>", t.getClass().getCanonicalName()) : String.format("No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?", t.getClass().getCanonicalName(), arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <C, V> Map<String, p042o7.b<a.InterfaceC0080a<?>>> d(Map<Class<? extends C>, V> map, Map<String, V> map2) {
        if (map.isEmpty()) {
            return map2;
        }
        LinkedHashMap linkedHashMapB = p015f7.b.b(map.size() + map2.size());
        linkedHashMapB.putAll(map2);
        for (Map.Entry<Class<? extends C>, V> entry : map.entrySet()) {
            linkedHashMapB.put(entry.getKey().getName(), entry.getValue());
        }
        return Collections.unmodifiableMap(linkedHashMapB);
    }

    @Override // dagger.android.a
    public void a(T t) {
        if (!c(t)) {
            throw new IllegalArgumentException(b(t));
        }
    }

    public boolean c(T t) {
        p042o7.b<a.InterfaceC0080a<?>> bVar = this.a.get(t.getClass().getName());
        if (bVar == null) {
            return false;
        }
        a.InterfaceC0080a<?> interfaceC0080a = bVar.get();
        try {
            ((a) g.d(interfaceC0080a.a(t), "%s.create(I) should not return null.", interfaceC0080a.getClass())).a(t);
            return true;
        } catch (ClassCastException e) {
            throw new InvalidInjectorBindingException(String.format("%s does not implement AndroidInjector.Factory<%s>", interfaceC0080a.getClass().getCanonicalName(), t.getClass().getCanonicalName()), e);
        }
    }
}
