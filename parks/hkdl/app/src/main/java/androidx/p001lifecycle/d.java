package androidx.p001lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Deprecated
final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static d f8404c = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, a> f8405a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Boolean> f8406b = new HashMap();

    @Deprecated
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<u.a, List<b>> f8407a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<b, u.a> f8408b;

        a(Map<b, u.a> map) {
            this.f8408b = map;
            for (Map.Entry<b, u.a> entry : map.entrySet()) {
                u.a value = entry.getValue();
                List<b> arrayList = this.f8407a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f8407a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        private static void b(List<b> list, e0 e0Var, u.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(e0Var, aVar, obj);
                }
            }
        }

        void a(e0 e0Var, u.a aVar, Object obj) {
            b(this.f8407a.get(aVar), e0Var, aVar, obj);
            b(this.f8407a.get(u.a.ON_ANY), e0Var, aVar, obj);
        }
    }

    @Deprecated
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f8409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f8410b;

        b(int i6, Method method) {
            this.f8409a = i6;
            this.f8410b = method;
            method.setAccessible(true);
        }

        void a(e0 e0Var, u.a aVar, Object obj) {
            try {
                int i6 = this.f8409a;
                if (i6 == 0) {
                    this.f8410b.invoke(obj, null);
                } else if (i6 == 1) {
                    this.f8410b.invoke(obj, e0Var);
                } else {
                    if (i6 != 2) {
                        return;
                    }
                    this.f8410b.invoke(obj, e0Var, aVar);
                }
            } catch (IllegalAccessException e7) {
                throw new RuntimeException(e7);
            } catch (InvocationTargetException e8) {
                throw new RuntimeException("Failed to call observer method", e8.getCause());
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
            return this.f8409a == bVar.f8409a && this.f8410b.getName().equals(bVar.f8410b.getName());
        }

        public int hashCode() {
            return (this.f8409a * 31) + this.f8410b.getName().hashCode();
        }
    }

    d() {
    }

    private a a(Class<?> cls, Method[] methodArr) {
        int i6;
        a aVarC;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarC = c(superclass)) != null) {
            map.putAll(aVarC.f8408b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, u.a> entry : c(cls2).f8408b.entrySet()) {
                e(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z6 = false;
        for (Method method : methodArr) {
            t0 t0Var = (t0) method.getAnnotation(t0.class);
            if (t0Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i6 = 0;
                } else {
                    if (!e0.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i6 = 1;
                }
                u.a aVarValue = t0Var.value();
                if (parameterTypes.length > 1) {
                    if (!u.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != u.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i6 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new b(i6, method), aVarValue, cls);
                z6 = true;
            }
        }
        a aVar = new a(map);
        this.f8405a.put(cls, aVar);
        this.f8406b.put(cls, Boolean.valueOf(z6));
        return aVar;
    }

    private Method[] b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e7) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e7);
        }
    }

    private void e(Map<b, u.a> map, b bVar, u.a aVar, Class<?> cls) {
        u.a aVar2 = map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f8410b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    a c(Class<?> cls) {
        a aVar = this.f8405a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class<?> cls) {
        Boolean bool = this.f8406b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((t0) method.getAnnotation(t0.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f8406b.put(cls, Boolean.FALSE);
        return false;
    }
}
