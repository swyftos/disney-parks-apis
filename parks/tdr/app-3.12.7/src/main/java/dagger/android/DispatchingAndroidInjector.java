package dagger.android;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import p022b7.g;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class DispatchingAndroidInjector<T> implements a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, p139k7.b<a.InterfaceC0323a<?>>> f32963a;

    public static final class InvalidInjectorBindingException extends RuntimeException {
        InvalidInjectorBindingException(String str, ClassCastException classCastException) {
            super(str, classCastException);
        }
    }

    @p139k7.a
    DispatchingAndroidInjector(Map<Class<?>, p139k7.b<a.InterfaceC0323a<?>>> map, Map<String, p139k7.b<a.InterfaceC0323a<?>>> map2) {
        this.f32963a = d(map, map2);
    }

    private String b(T t10) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = t10.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (this.f32963a.containsKey(superclass.getCanonicalName())) {
                arrayList.add(superclass.getCanonicalName());
            }
        }
        return arrayList.isEmpty() ? String.format("No injector factory bound for Class<%s>", t10.getClass().getCanonicalName()) : String.format("No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?", t10.getClass().getCanonicalName(), arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <C, V> Map<String, p139k7.b<a.InterfaceC0323a<?>>> d(Map<Class<? extends C>, V> map, Map<String, V> map2) {
        if (map.isEmpty()) {
            return map2;
        }
        LinkedHashMap linkedHashMapB = p022b7.b.b(map.size() + map2.size());
        linkedHashMapB.putAll(map2);
        for (Map.Entry<Class<? extends C>, V> entry : map.entrySet()) {
            linkedHashMapB.put(entry.getKey().getName(), entry.getValue());
        }
        return Collections.unmodifiableMap(linkedHashMapB);
    }

    @Override // dagger.android.a
    public void a(T t10) {
        if (!c(t10)) {
            throw new IllegalArgumentException(b(t10));
        }
    }

    public boolean c(T t10) {
        p139k7.b<a.InterfaceC0323a<?>> bVar = this.f32963a.get(t10.getClass().getName());
        if (bVar == null) {
            return false;
        }
        a.InterfaceC0323a<?> interfaceC0323a = bVar.get();
        try {
            ((a) g.d(interfaceC0323a.a(t10), "%s.create(I) should not return null.", interfaceC0323a.getClass())).a(t10);
            return true;
        } catch (ClassCastException e10) {
            throw new InvalidInjectorBindingException(String.format("%s does not implement AndroidInjector.Factory<%s>", interfaceC0323a.getClass().getCanonicalName(), t10.getClass().getCanonicalName()), e10);
        }
    }
}
