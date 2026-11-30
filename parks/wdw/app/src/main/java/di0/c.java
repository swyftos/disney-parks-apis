package di0;

import com.newrelic.com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private final Map<Type, com.newrelic.com.google.gson.g<?>> a;
    private final gi0.b b = gi0.b.a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements di0.i<T> {
        a() {
        }

        @Override // di0.i
        public T construct() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> implements di0.i<T> {
        b() {
        }

        @Override // di0.i
        public T construct() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: di0.c$c, reason: collision with other inner class name */
    class C0016c<T> implements di0.i<T> {
        C0016c() {
        }

        @Override // di0.i
        public T construct() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class d<T> implements di0.i<T> {
        d() {
        }

        @Override // di0.i
        public T construct() {
            return (T) new di0.h();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class e<T> implements di0.i<T> {
        private final di0.m a = di0.m.b();
        final /* synthetic */ Class b;
        final /* synthetic */ Type c;

        e(Class cls, Type type) {
            this.b = cls;
            this.c = type;
        }

        @Override // di0.i
        public T construct() {
            try {
                return (T) this.a.c(this.b);
            } catch (Exception e) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class f<T> implements di0.i<T> {
        final /* synthetic */ com.newrelic.com.google.gson.g a;
        final /* synthetic */ Type b;

        f(com.newrelic.com.google.gson.g gVar, Type type) {
            this.a = gVar;
            this.b = type;
        }

        @Override // di0.i
        public T construct() {
            return (T) this.a.createInstance(this.b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class g<T> implements di0.i<T> {
        final /* synthetic */ com.newrelic.com.google.gson.g a;
        final /* synthetic */ Type b;

        g(com.newrelic.com.google.gson.g gVar, Type type) {
            this.a = gVar;
            this.b = type;
        }

        @Override // di0.i
        public T construct() {
            return (T) this.a.createInstance(this.b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class h<T> implements di0.i<T> {
        final /* synthetic */ Constructor a;

        h(Constructor constructor) {
            this.a = constructor;
        }

        @Override // di0.i
        public T construct() {
            try {
                return (T) this.a.newInstance(null);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Failed to invoke " + this.a + " with no args", e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("Failed to invoke " + this.a + " with no args", e3.getTargetException());
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class i<T> implements di0.i<T> {
        i() {
        }

        @Override // di0.i
        public T construct() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class j<T> implements di0.i<T> {
        final /* synthetic */ Type a;

        j(Type type) {
            this.a = type;
        }

        @Override // di0.i
        public T construct() {
            Type type = this.a;
            if (!(type instanceof ParameterizedType)) {
                throw new com.newrelic.com.google.gson.l("Invalid EnumSet type: " + this.a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            throw new com.newrelic.com.google.gson.l("Invalid EnumSet type: " + this.a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class k<T> implements di0.i<T> {
        k() {
        }

        @Override // di0.i
        public T construct() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class l<T> implements di0.i<T> {
        l() {
        }

        @Override // di0.i
        public T construct() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class m<T> implements di0.i<T> {
        m() {
        }

        @Override // di0.i
        public T construct() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class n<T> implements di0.i<T> {
        n() {
        }

        @Override // di0.i
        public T construct() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    public c(Map<Type, com.newrelic.com.google.gson.g<?>> map) {
        this.a = map;
    }

    private <T> di0.i<T> b(Class<? super T> cls) {
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(null);
            if (!declaredConstructor.isAccessible()) {
                this.b.b(declaredConstructor);
            }
            return new h(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private <T> di0.i<T> c(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new i();
            }
            if (EnumSet.class.isAssignableFrom(cls)) {
                return new j(type);
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new k();
            }
            return Queue.class.isAssignableFrom(cls) ? new l() : new m();
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            return new n();
        }
        if (ConcurrentMap.class.isAssignableFrom(cls)) {
            return new a();
        }
        if (SortedMap.class.isAssignableFrom(cls)) {
            return new b();
        }
        return (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(TypeToken.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) ? new d() : new C0016c();
    }

    private <T> di0.i<T> d(Type type, Class<? super T> cls) {
        return new e(cls, type);
    }

    public <T> di0.i<T> a(TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        com.newrelic.com.google.gson.g<?> gVar = this.a.get(type);
        if (gVar != null) {
            return new f(gVar, type);
        }
        com.newrelic.com.google.gson.g<?> gVar2 = this.a.get(rawType);
        if (gVar2 != null) {
            return new g(gVar2, type);
        }
        di0.i<T> iVarB = b(rawType);
        if (iVarB != null) {
            return iVarB;
        }
        di0.i<T> iVarC = c(type, rawType);
        return iVarC != null ? iVarC : d(type, rawType);
    }

    public String toString() {
        return this.a.toString();
    }
}
