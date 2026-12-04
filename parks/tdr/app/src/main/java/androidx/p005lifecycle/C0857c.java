package androidx.p005lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassesInfoCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Deprecated
final class C0857c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static C0857c f9748c = new C0857c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, a> f9749a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Boolean> f9750b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.c$a */
    /* JADX INFO: compiled from: ClassesInfoCache.java */
    @Deprecated
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<AbstractC0862h.a, List<b>> f9751a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<b, AbstractC0862h.a> f9752b;

        a(Map<b, AbstractC0862h.a> map) {
            this.f9752b = map;
            for (Map.Entry<b, AbstractC0862h.a> entry : map.entrySet()) {
                AbstractC0862h.a value = entry.getValue();
                List<b> arrayList = this.f9751a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f9751a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        private static void b(List<b> list, InterfaceC0867m interfaceC0867m, AbstractC0862h.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(interfaceC0867m, aVar, obj);
                }
            }
        }

        void a(InterfaceC0867m interfaceC0867m, AbstractC0862h.a aVar, Object obj) {
            b(this.f9751a.get(aVar), interfaceC0867m, aVar, obj);
            b(this.f9751a.get(AbstractC0862h.a.ON_ANY), interfaceC0867m, aVar, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.c$b */
    /* JADX INFO: compiled from: ClassesInfoCache.java */
    @Deprecated
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f9753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f9754b;

        b(int i5, Method method) {
            this.f9753a = i5;
            this.f9754b = method;
            method.setAccessible(true);
        }

        void a(InterfaceC0867m interfaceC0867m, AbstractC0862h.a aVar, Object obj) {
            try {
                int i5 = this.f9753a;
                if (i5 == 0) {
                    this.f9754b.invoke(obj, new Object[0]);
                } else if (i5 == 1) {
                    this.f9754b.invoke(obj, interfaceC0867m);
                } else {
                    if (i5 != 2) {
                        return;
                    }
                    this.f9754b.invoke(obj, interfaceC0867m, aVar);
                }
            } catch (IllegalAccessException e5) {
                throw new RuntimeException(e5);
            } catch (InvocationTargetException e6) {
                throw new RuntimeException("Failed to call observer method", e6.getCause());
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
            return this.f9753a == bVar.f9753a && this.f9754b.getName().equals(bVar.f9754b.getName());
        }

        public int hashCode() {
            return (this.f9753a * 31) + this.f9754b.getName().hashCode();
        }
    }

    C0857c() {
    }

    private a a(Class<?> cls, Method[] methodArr) {
        int i5;
        a aVarC;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarC = c(superclass)) != null) {
            map.putAll(aVarC.f9752b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, AbstractC0862h.a> entry : c(cls2).f9752b.entrySet()) {
                e(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z4 = false;
        for (Method method : methodArr) {
            v vVar = (v) method.getAnnotation(v.class);
            if (vVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i5 = 0;
                } else {
                    if (!InterfaceC0867m.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i5 = 1;
                }
                AbstractC0862h.a aVarValue = vVar.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC0862h.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != AbstractC0862h.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i5 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new b(i5, method), aVarValue, cls);
                z4 = true;
            }
        }
        a aVar = new a(map);
        this.f9749a.put(cls, aVar);
        this.f9750b.put(cls, Boolean.valueOf(z4));
        return aVar;
    }

    private Method[] b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e5) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e5);
        }
    }

    private void e(Map<b, AbstractC0862h.a> map, b bVar, AbstractC0862h.a aVar, Class<?> cls) {
        AbstractC0862h.a aVar2 = map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f9754b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    a c(Class<?> cls) {
        a aVar = this.f9749a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class<?> cls) {
        Boolean bool = this.f9750b.get(cls);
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
        this.f9750b.put(cls, Boolean.FALSE);
        return false;
    }
}
