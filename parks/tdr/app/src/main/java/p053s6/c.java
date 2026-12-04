package p053s6;

import com.google.gson.JsonIOException;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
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

/* JADX INFO: compiled from: ConstructorConstructor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c {
    private final Map<Type, p047q6.g<?>> a;
    private final boolean b;
    private final List<p047q6.s> c;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class a<T> implements p053s6.h<T> {
        a() {
        }

        @Override // p053s6.h
        public T a() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class b<T> implements p053s6.h<T> {
        b() {
        }

        @Override // p053s6.h
        public T a() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: s6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class C0101c<T> implements p053s6.h<T> {
        C0101c() {
        }

        @Override // p053s6.h
        public T a() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class d<T> implements p053s6.h<T> {
        d() {
        }

        @Override // p053s6.h
        public T a() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class e<T> implements p053s6.h<T> {
        e() {
        }

        @Override // p053s6.h
        public T a() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class f<T> implements p053s6.h<T> {
        f() {
        }

        @Override // p053s6.h
        public T a() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class g<T> implements p053s6.h<T> {
        g() {
        }

        @Override // p053s6.h
        public T a() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class h<T> implements p053s6.h<T> {
        h() {
        }

        @Override // p053s6.h
        public T a() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class i<T> implements p053s6.h<T> {
        i() {
        }

        @Override // p053s6.h
        public T a() {
            return (T) new p053s6.g();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class j<T> implements p053s6.h<T> {
        private final p053s6.m a = p053s6.m.d();
        final /* synthetic */ Class b;

        j(Class cls) {
            this.b = cls;
        }

        @Override // p053s6.h
        public T a() {
            try {
                return (T) this.a.e(this.b);
            } catch (Exception e) {
                throw new RuntimeException("Unable to create instance of " + this.b + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class k<T> implements p053s6.h<T> {
        final /* synthetic */ p047q6.g a;
        final /* synthetic */ Type b;

        k(p047q6.g gVar, Type type) {
            this.a = gVar;
            this.b = type;
        }

        @Override // p053s6.h
        public T a() {
            return (T) this.a.a(this.b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class l<T> implements p053s6.h<T> {
        final /* synthetic */ String a;

        l(String str) {
            this.a = str;
        }

        @Override // p053s6.h
        public T a() {
            throw new JsonIOException(this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class m<T> implements p053s6.h<T> {
        final /* synthetic */ p047q6.g a;
        final /* synthetic */ Type b;

        m(p047q6.g gVar, Type type) {
            this.a = gVar;
            this.b = type;
        }

        @Override // p053s6.h
        public T a() {
            return (T) this.a.a(this.b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class n<T> implements p053s6.h<T> {
        final /* synthetic */ String a;

        n(String str) {
            this.a = str;
        }

        @Override // p053s6.h
        public T a() {
            throw new JsonIOException(this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class o<T> implements p053s6.h<T> {
        final /* synthetic */ String a;

        o(String str) {
            this.a = str;
        }

        @Override // p053s6.h
        public T a() {
            throw new JsonIOException(this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class p<T> implements p053s6.h<T> {
        final /* synthetic */ Type a;

        p(Type type) {
            this.a = type;
        }

        @Override // p053s6.h
        public T a() {
            Type type = this.a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumSet type: " + this.a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class q<T> implements p053s6.h<T> {
        final /* synthetic */ Type a;

        q(Type type) {
            this.a = type;
        }

        @Override // p053s6.h
        public T a() {
            Type type = this.a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumMap type: " + this.a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) new EnumMap((Class) type2);
            }
            throw new JsonIOException("Invalid EnumMap type: " + this.a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class r<T> implements p053s6.h<T> {
        final /* synthetic */ String a;

        r(String str) {
            this.a = str;
        }

        @Override // p053s6.h
        public T a() {
            throw new JsonIOException(this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class s<T> implements p053s6.h<T> {
        final /* synthetic */ String a;

        s(String str) {
            this.a = str;
        }

        @Override // p053s6.h
        public T a() {
            throw new JsonIOException(this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class t<T> implements p053s6.h<T> {
        final /* synthetic */ Constructor a;

        t(Constructor constructor) {
            this.a = constructor;
        }

        @Override // p053s6.h
        public T a() {
            try {
                return (T) this.a.newInstance(new Object[0]);
            } catch (IllegalAccessException e) {
                throw p060u6.a.b(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Failed to invoke " + this.a + " with no args", e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("Failed to invoke " + this.a + " with no args", e3.getTargetException());
            }
        }
    }

    public c(Map<Type, p047q6.g<?>> map, boolean z, List<p047q6.s> list) {
        this.a = map;
        this.b = z;
        this.c = list;
    }

    private static <T> p053s6.h<T> b(Class<? super T> cls, q6.s.a aVar) {
        String strD;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            q6.s.a aVar2 = q6.s.a.ALLOW;
            if (aVar == aVar2 || (p053s6.k.a(declaredConstructor, null) && (aVar != q6.s.a.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (aVar != aVar2 || (strD = p060u6.a.d(declaredConstructor)) == null) ? new t(declaredConstructor) : new s(strD);
            }
            return new r("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private static <T> p053s6.h<T> c(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new a();
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new b();
            }
            return Queue.class.isAssignableFrom(cls) ? new C0101c() : new d();
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            return new e();
        }
        if (ConcurrentMap.class.isAssignableFrom(cls)) {
            return new f();
        }
        if (SortedMap.class.isAssignableFrom(cls)) {
            return new g();
        }
        return (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(TypeToken.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) ? new i() : new h();
    }

    private static <T> p053s6.h<T> d(Type type, Class<? super T> cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new p(type);
        }
        if (cls == EnumMap.class) {
            return new q(type);
        }
        return null;
    }

    private <T> p053s6.h<T> e(Class<? super T> cls) {
        if (this.b) {
            return new j(cls);
        }
        return new l("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public <T> p053s6.h<T> a(TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        p047q6.g<?> gVar = this.a.get(type);
        if (gVar != null) {
            return new k(gVar, type);
        }
        p047q6.g<?> gVar2 = this.a.get(rawType);
        if (gVar2 != null) {
            return new m(gVar2, type);
        }
        p053s6.h<T> hVarD = d(type, rawType);
        if (hVarD != null) {
            return hVarD;
        }
        q6.s.a aVarB = p053s6.k.b(this.c, rawType);
        p053s6.h<T> hVarB = b(rawType, aVarB);
        if (hVarB != null) {
            return hVarB;
        }
        p053s6.h<T> hVarC = c(type, rawType);
        if (hVarC != null) {
            return hVarC;
        }
        String strC = p053s6.m.c(rawType);
        if (strC != null) {
            return new n(strC);
        }
        if (aVarB == q6.s.a.ALLOW) {
            return e(rawType);
        }
        return new o("Unable to create instance of " + rawType + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    public String toString() {
        return this.a.toString();
    }
}
