package androidx.p013lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassesInfoCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Deprecated
final class C2330c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static C2330c f19100c = new C2330c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, a> f19101a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Boolean> f19102b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.c$a */
    /* JADX INFO: compiled from: ClassesInfoCache.java */
    @Deprecated
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<AbstractC2335h.a, List<b>> f19103a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<b, AbstractC2335h.a> f19104b;

        a(Map<b, AbstractC2335h.a> map) {
            this.f19104b = map;
            for (Map.Entry<b, AbstractC2335h.a> entry : map.entrySet()) {
                AbstractC2335h.a value = entry.getValue();
                List<b> arrayList = this.f19103a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f19103a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        private static void b(List<b> list, InterfaceC2340m interfaceC2340m, AbstractC2335h.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(interfaceC2340m, aVar, obj);
                }
            }
        }

        void a(InterfaceC2340m interfaceC2340m, AbstractC2335h.a aVar, Object obj) {
            b(this.f19103a.get(aVar), interfaceC2340m, aVar, obj);
            b(this.f19103a.get(AbstractC2335h.a.ON_ANY), interfaceC2340m, aVar, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.c$b */
    /* JADX INFO: compiled from: ClassesInfoCache.java */
    @Deprecated
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f19105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f19106b;

        b(int i10, Method method) {
            this.f19105a = i10;
            this.f19106b = method;
            method.setAccessible(true);
        }

        void a(InterfaceC2340m interfaceC2340m, AbstractC2335h.a aVar, Object obj) {
            try {
                int i10 = this.f19105a;
                if (i10 == 0) {
                    this.f19106b.invoke(obj, new Object[0]);
                } else if (i10 == 1) {
                    this.f19106b.invoke(obj, interfaceC2340m);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    this.f19106b.invoke(obj, interfaceC2340m, aVar);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to call observer method", e11.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f19105a == bVar.f19105a && this.f19106b.getName().equals(bVar.f19106b.getName());
        }

        public int hashCode() {
            return (this.f19105a * 31) + this.f19106b.getName().hashCode();
        }
    }

    C2330c() {
    }

    private a a(Class<?> cls, Method[] methodArr) {
        int i10;
        a aVarC;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarC = c(superclass)) != null) {
            map.putAll(aVarC.f19104b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, AbstractC2335h.a> entry : c(cls2).f19104b.entrySet()) {
                e(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            v vVar = (v) method.getAnnotation(v.class);
            if (vVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!InterfaceC2340m.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                AbstractC2335h.a aVarValue = vVar.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC2335h.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != AbstractC2335h.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new b(i10, method), aVarValue, cls);
                z10 = true;
            }
        }
        a aVar = new a(map);
        this.f19101a.put(cls, aVar);
        this.f19102b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    private Method[] b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    private void e(Map<b, AbstractC2335h.a> map, b bVar, AbstractC2335h.a aVar, Class<?> cls) {
        AbstractC2335h.a aVar2 = map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f19106b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    a c(Class<?> cls) {
        a aVar = this.f19101a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class<?> cls) {
        Boolean bool = this.f19102b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((v) method.getAnnotation(v.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f19102b.put(cls, Boolean.FALSE);
        return false;
    }
}
