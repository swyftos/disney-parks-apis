package p190o6;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Type, p165m6.g<?>> f49462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f49463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<p165m6.s> f49464c;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class a<T> implements p190o6.h<T> {
        a() {
        }

        @Override // p190o6.h
        public T a() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class b<T> implements p190o6.h<T> {
        b() {
        }

        @Override // p190o6.h
        public T a() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: o6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class C0458c<T> implements p190o6.h<T> {
        C0458c() {
        }

        @Override // p190o6.h
        public T a() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class d<T> implements p190o6.h<T> {
        d() {
        }

        @Override // p190o6.h
        public T a() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class e<T> implements p190o6.h<T> {
        e() {
        }

        @Override // p190o6.h
        public T a() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class f<T> implements p190o6.h<T> {
        f() {
        }

        @Override // p190o6.h
        public T a() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class g<T> implements p190o6.h<T> {
        g() {
        }

        @Override // p190o6.h
        public T a() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class h<T> implements p190o6.h<T> {
        h() {
        }

        @Override // p190o6.h
        public T a() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class i<T> implements p190o6.h<T> {
        i() {
        }

        @Override // p190o6.h
        public T a() {
            return (T) new p190o6.g();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class j<T> implements p190o6.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p190o6.m f49465a = p190o6.m.d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f49466b;

        j(Class cls) {
            this.f49466b = cls;
        }

        @Override // p190o6.h
        public T a() {
            try {
                return (T) this.f49465a.e(this.f49466b);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to create instance of " + this.f49466b + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e10);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class k<T> implements p190o6.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p165m6.g f49468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f49469b;

        k(p165m6.g gVar, Type type) {
            this.f49468a = gVar;
            this.f49469b = type;
        }

        @Override // p190o6.h
        public T a() {
            return (T) this.f49468a.a(this.f49469b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class l<T> implements p190o6.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f49471a;

        l(String str) {
            this.f49471a = str;
        }

        @Override // p190o6.h
        public T a() {
            throw new JsonIOException(this.f49471a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class m<T> implements p190o6.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p165m6.g f49473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f49474b;

        m(p165m6.g gVar, Type type) {
            this.f49473a = gVar;
            this.f49474b = type;
        }

        @Override // p190o6.h
        public T a() {
            return (T) this.f49473a.a(this.f49474b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class n<T> implements p190o6.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f49476a;

        n(String str) {
            this.f49476a = str;
        }

        @Override // p190o6.h
        public T a() {
            throw new JsonIOException(this.f49476a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class o<T> implements p190o6.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f49478a;

        o(String str) {
            this.f49478a = str;
        }

        @Override // p190o6.h
        public T a() {
            throw new JsonIOException(this.f49478a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class p<T> implements p190o6.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f49480a;

        p(Type type) {
            this.f49480a = type;
        }

        @Override // p190o6.h
        public T a() {
            Type type = this.f49480a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumSet type: " + this.f49480a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.f49480a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class q<T> implements p190o6.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f49481a;

        q(Type type) {
            this.f49481a = type;
        }

        @Override // p190o6.h
        public T a() {
            Type type = this.f49481a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumMap type: " + this.f49481a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) new EnumMap((Class) type2);
            }
            throw new JsonIOException("Invalid EnumMap type: " + this.f49481a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class r<T> implements p190o6.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f49482a;

        r(String str) {
            this.f49482a = str;
        }

        @Override // p190o6.h
        public T a() {
            throw new JsonIOException(this.f49482a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class s<T> implements p190o6.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f49483a;

        s(String str) {
            this.f49483a = str;
        }

        @Override // p190o6.h
        public T a() {
            throw new JsonIOException(this.f49483a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class t<T> implements p190o6.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Constructor f49484a;

        t(Constructor constructor) {
            this.f49484a = constructor;
        }

        @Override // p190o6.h
        public T a() {
            try {
                return (T) this.f49484a.newInstance(new Object[0]);
            } catch (IllegalAccessException e10) {
                throw p216q6.a.b(e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Failed to invoke " + this.f49484a + " with no args", e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException("Failed to invoke " + this.f49484a + " with no args", e12.getTargetException());
            }
        }
    }

    public c(Map<Type, p165m6.g<?>> map, boolean z10, List<p165m6.s> list) {
        this.f49462a = map;
        this.f49463b = z10;
        this.f49464c = list;
    }

    private static <T> p190o6.h<T> b(Class<? super T> cls, m6.s.a aVar) {
        String strD;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            m6.s.a aVar2 = m6.s.a.ALLOW;
            if (aVar == aVar2 || (p190o6.k.a(declaredConstructor, null) && (aVar != m6.s.a.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (aVar != aVar2 || (strD = p216q6.a.d(declaredConstructor)) == null) ? new t(declaredConstructor) : new s(strD);
            }
            return new r("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private static <T> p190o6.h<T> c(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new a();
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new b();
            }
            return Queue.class.isAssignableFrom(cls) ? new C0458c() : new d();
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

    private static <T> p190o6.h<T> d(Type type, Class<? super T> cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new p(type);
        }
        if (cls == EnumMap.class) {
            return new q(type);
        }
        return null;
    }

    private <T> p190o6.h<T> e(Class<? super T> cls) {
        if (this.f49463b) {
            return new j(cls);
        }
        return new l("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public <T> p190o6.h<T> a(TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        p165m6.g<?> gVar = this.f49462a.get(type);
        if (gVar != null) {
            return new k(gVar, type);
        }
        p165m6.g<?> gVar2 = this.f49462a.get(rawType);
        if (gVar2 != null) {
            return new m(gVar2, type);
        }
        p190o6.h<T> hVarD = d(type, rawType);
        if (hVarD != null) {
            return hVarD;
        }
        m6.s.a aVarB = p190o6.k.b(this.f49464c, rawType);
        p190o6.h<T> hVarB = b(rawType, aVarB);
        if (hVarB != null) {
            return hVarB;
        }
        p190o6.h<T> hVarC = c(type, rawType);
        if (hVarC != null) {
            return hVarC;
        }
        String strC = p190o6.m.c(rawType);
        if (strC != null) {
            return new n(strC);
        }
        if (aVarB == m6.s.a.ALLOW) {
            return e(rawType);
        }
        return new o("Unable to create instance of " + rawType + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    public String toString() {
        return this.f49462a.toString();
    }
}
