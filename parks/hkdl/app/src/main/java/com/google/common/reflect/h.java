package com.google.common.reflect;

import com.google.common.base.l;
import com.google.common.base.p;
import com.google.common.base.r;
import com.google.common.collect.b2;
import com.google.common.collect.j0;
import com.google.common.collect.l0;
import com.google.common.collect.r0;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessControlException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class h {
    private static final com.google.common.base.i a = com.google.common.base.i.i(", ").l("null");

    class a extends com.google.common.reflect.g {
        final /* synthetic */ AtomicReference b;

        a(AtomicReference atomicReference) {
            this.b = atomicReference;
        }

        @Override // com.google.common.reflect.g
        void b(Class<?> cls) {
            this.b.set(cls.getComponentType());
        }

        @Override // com.google.common.reflect.g
        void c(GenericArrayType genericArrayType) {
            this.b.set(genericArrayType.getGenericComponentType());
        }

        @Override // com.google.common.reflect.g
        void e(TypeVariable<?> typeVariable) {
            this.b.set(h.p(typeVariable.getBounds()));
        }

        @Override // com.google.common.reflect.g
        void f(WildcardType wildcardType) {
            this.b.set(h.p(wildcardType.getUpperBounds()));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    private static abstract class b {
        public static final b OWNED_BY_ENCLOSING_CLASS = new a("OWNED_BY_ENCLOSING_CLASS", 0);
        public static final b LOCAL_CLASS_HAS_NO_OWNER = new c("LOCAL_CLASS_HAS_NO_OWNER", 1);
        private static final /* synthetic */ b[] $VALUES = $values();
        static final b JVM_BEHAVIOR = detectJvmBehavior();

        final enum a extends b {
            a(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.h.b
            Class<?> getOwnerType(Class<?> cls) {
                return cls.getEnclosingClass();
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.h$b$b, reason: collision with other inner class name */
        class C0021b<T> {
            C0021b() {
            }
        }

        final enum c extends b {
            c(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.h.b
            Class<?> getOwnerType(Class<?> cls) {
                if (cls.isLocalClass()) {
                    return null;
                }
                return cls.getEnclosingClass();
            }
        }

        class d extends C0021b<String> {
            d() {
            }
        }

        private static /* synthetic */ b[] $values() {
            return new b[]{OWNED_BY_ENCLOSING_CLASS, LOCAL_CLASS_HAS_NO_OWNER};
        }

        private b(String str, int i) {
            super(str, i);
        }

        private static b detectJvmBehavior() {
            new d();
            ParameterizedType parameterizedType = (ParameterizedType) d.class.getGenericSuperclass();
            Objects.requireNonNull(parameterizedType);
            ParameterizedType parameterizedType2 = parameterizedType;
            for (b bVar : values()) {
                if (bVar.getOwnerType(C0021b.class) == parameterizedType2.getOwnerType()) {
                    return bVar;
                }
            }
            throw new AssertionError();
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        abstract Class<?> getOwnerType(Class<?> cls);

        /* synthetic */ b(String str, int i, a aVar) {
            this(str, i);
        }
    }

    private static final class c implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type a;

        c(Type type) {
            this.a = d.CURRENT.usedInGenericType(type);
        }

        public boolean equals(Object obj) {
            if (obj instanceof GenericArrayType) {
                return l.a(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
            }
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return h.s(this.a) + "[]";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    static abstract class d {
        private static final /* synthetic */ d[] $VALUES;
        static final d CURRENT;
        public static final d JAVA6;
        public static final d JAVA7;
        public static final d JAVA8;
        public static final d JAVA9;

        final enum a extends d {
            a(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.h.d
            Type usedInGenericType(Type type) {
                p.s(type);
                if (!(type instanceof Class)) {
                    return type;
                }
                Class cls = (Class) type;
                return cls.isArray() ? new c(cls.getComponentType()) : type;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.h.d
            public GenericArrayType newArrayType(Type type) {
                return new c(type);
            }
        }

        final enum b extends d {
            b(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.h.d
            Type newArrayType(Type type) {
                return type instanceof Class ? h.h((Class) type) : new c(type);
            }

            @Override // com.google.common.reflect.h.d
            Type usedInGenericType(Type type) {
                return (Type) p.s(type);
            }
        }

        final enum c extends d {
            c(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.h.d
            Type newArrayType(Type type) {
                return d.JAVA7.newArrayType(type);
            }

            @Override // com.google.common.reflect.h.d
            String typeName(Type type) {
                try {
                    return (String) Type.class.getMethod("getTypeName", null).invoke(type, null);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    throw new RuntimeException(e);
                } catch (NoSuchMethodException unused) {
                    throw new AssertionError("Type.getTypeName should be available in Java 8");
                }
            }

            @Override // com.google.common.reflect.h.d
            Type usedInGenericType(Type type) {
                return d.JAVA7.usedInGenericType(type);
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.h$d$d, reason: collision with other inner class name */
        final enum C0022d extends d {
            C0022d(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.h.d
            boolean jdkTypeDuplicatesOwnerName() {
                return false;
            }

            @Override // com.google.common.reflect.h.d
            Type newArrayType(Type type) {
                return d.JAVA8.newArrayType(type);
            }

            @Override // com.google.common.reflect.h.d
            String typeName(Type type) {
                return d.JAVA8.typeName(type);
            }

            @Override // com.google.common.reflect.h.d
            Type usedInGenericType(Type type) {
                return d.JAVA8.usedInGenericType(type);
            }
        }

        class e extends com.google.common.reflect.c<Map.Entry<String, int[][]>> {
            e() {
            }
        }

        class f extends com.google.common.reflect.c<int[]> {
            f() {
            }
        }

        private static /* synthetic */ d[] $values() {
            return new d[]{JAVA6, JAVA7, JAVA8, JAVA9};
        }

        static {
            a aVar = new a("JAVA6", 0);
            JAVA6 = aVar;
            b bVar = new b("JAVA7", 1);
            JAVA7 = bVar;
            c cVar = new c("JAVA8", 2);
            JAVA8 = cVar;
            C0022d c0022d = new C0022d("JAVA9", 3);
            JAVA9 = c0022d;
            $VALUES = $values();
            if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
                if (new e().capture().toString().contains("java.util.Map.java.util.Map")) {
                    CURRENT = cVar;
                    return;
                } else {
                    CURRENT = c0022d;
                    return;
                }
            }
            if (new f().capture() instanceof Class) {
                CURRENT = bVar;
            } else {
                CURRENT = aVar;
            }
        }

        private d(String str, int i) {
            super(str, i);
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        boolean jdkTypeDuplicatesOwnerName() {
            return true;
        }

        abstract Type newArrayType(Type type);

        String typeName(Type type) {
            return h.s(type);
        }

        final j0<Type> usedInGenericType(Type[] typeArr) {
            j0.a aVarM = j0.m();
            for (Type type : typeArr) {
                aVarM.a(usedInGenericType(type));
            }
            return aVarM.m();
        }

        abstract Type usedInGenericType(Type type);

        /* synthetic */ d(String str, int i, a aVar) {
            this(str, i);
        }
    }

    static final class e<X> {
        static final boolean a = !e.class.getTypeParameters()[0].equals(h.k(e.class, "X", new Type[0]));

        e() {
        }
    }

    private static final class f implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type a;
        private final j0<Type> b;
        private final Class<?> c;

        f(Type type, Class<?> cls, Type[] typeArr) {
            p.s(cls);
            p.d(typeArr.length == cls.getTypeParameters().length);
            h.f(typeArr, "type parameter");
            this.a = type;
            this.c = cls;
            this.b = d.CURRENT.usedInGenericType(typeArr);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            return getRawType().equals(parameterizedType.getRawType()) && l.a(getOwnerType(), parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return h.r(this.b);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.c;
        }

        public int hashCode() {
            Type type = this.a;
            return this.c.hashCode() ^ ((type == null ? 0 : type.hashCode()) ^ this.b.hashCode());
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.a != null) {
                d dVar = d.CURRENT;
                if (dVar.jdkTypeDuplicatesOwnerName()) {
                    sb.append(dVar.typeName(this.a));
                    sb.append('.');
                }
            }
            sb.append(this.c.getName());
            sb.append('<');
            com.google.common.base.i iVar = h.a;
            j0<Type> j0Var = this.b;
            final d dVar2 = d.CURRENT;
            Objects.requireNonNull(dVar2);
            sb.append(iVar.e(r0.r(j0Var, new com.google.common.base.h() { // from class: com.google.common.reflect.i
                @Override // com.google.common.base.h
                public final Object apply(Object obj) {
                    return dVar2.typeName((Type) obj);
                }
            })));
            sb.append('>');
            return sb.toString();
        }
    }

    private static final class g<D extends GenericDeclaration> {
        private final D a;
        private final String b;
        private final j0<Type> c;

        g(D d, String str, Type[] typeArr) {
            h.f(typeArr, "bound for type variable");
            this.a = (D) p.s(d);
            this.b = (String) p.s(str);
            this.c = j0.t(typeArr);
        }

        public D a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (!e.a) {
                if (obj instanceof TypeVariable) {
                    TypeVariable typeVariable = (TypeVariable) obj;
                    if (this.b.equals(typeVariable.getName()) && this.a.equals(typeVariable.getGenericDeclaration())) {
                        return true;
                    }
                }
                return false;
            }
            if (obj != null && Proxy.isProxyClass(obj.getClass()) && (Proxy.getInvocationHandler(obj) instanceof C0023h)) {
                g gVar = ((C0023h) Proxy.getInvocationHandler(obj)).a;
                if (this.b.equals(gVar.b()) && this.a.equals(gVar.a()) && this.c.equals(gVar.c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.b.hashCode() ^ this.a.hashCode();
        }

        public String toString() {
            return this.b;
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.h$h, reason: collision with other inner class name */
    private static final class C0023h implements InvocationHandler {
        private static final l0<String, Method> b;
        private final g<?> a;

        static {
            l0.a aVarB = l0.b();
            for (Method method : g.class.getMethods()) {
                if (method.getDeclaringClass().equals(g.class)) {
                    try {
                        method.setAccessible(true);
                    } catch (AccessControlException unused) {
                    }
                    aVarB.g(method.getName(), method);
                }
            }
            b = aVarB.c();
        }

        C0023h(g<?> gVar) {
            this.a = gVar;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Method method2 = b.get(name);
            if (method2 == null) {
                throw new UnsupportedOperationException(name);
            }
            try {
                return method2.invoke(this.a, objArr);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    static final class i implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;
        private final j0<Type> a;
        private final j0<Type> b;

        i(Type[] typeArr, Type[] typeArr2) {
            h.f(typeArr, "lower bound for wildcard");
            h.f(typeArr2, "upper bound for wildcard");
            d dVar = d.CURRENT;
            this.a = dVar.usedInGenericType(typeArr);
            this.b = dVar.usedInGenericType(typeArr2);
        }

        public boolean equals(Object obj) {
            if (obj instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) obj;
                if (this.a.equals(Arrays.asList(wildcardType.getLowerBounds())) && this.b.equals(Arrays.asList(wildcardType.getUpperBounds()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            return h.r(this.a);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return h.r(this.b);
        }

        public int hashCode() {
            return this.b.hashCode() ^ this.a.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("?");
            b2<Type> it = this.a.iterator();
            while (it.hasNext()) {
                Type next = it.next();
                sb.append(" super ");
                sb.append(d.CURRENT.typeName(next));
            }
            for (Type type : h.g(this.b)) {
                sb.append(" extends ");
                sb.append(d.CURRENT.typeName(type));
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(Type[] typeArr, String str) {
        for (Type type : typeArr) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                p.n(!cls.isPrimitive(), "Primitive type '%s' used as %s", cls, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Iterable<Type> g(Iterable<Type> iterable) {
        return r0.e(iterable, r.g(r.e(Object.class)));
    }

    static Class<?> h(Class<?> cls) {
        return Array.newInstance(cls, 0).getClass();
    }

    static Type i(Type type) {
        p.s(type);
        AtomicReference atomicReference = new AtomicReference();
        new a(atomicReference).a(type);
        return (Type) atomicReference.get();
    }

    static Type j(Type type) {
        if (!(type instanceof WildcardType)) {
            return d.CURRENT.newArrayType(type);
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        p.e(lowerBounds.length <= 1, "Wildcard cannot have more than one lower bounds.");
        if (lowerBounds.length == 1) {
            return q(j(lowerBounds[0]));
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        p.e(upperBounds.length == 1, "Wildcard should have only one upper bound.");
        return o(j(upperBounds[0]));
    }

    static <D extends GenericDeclaration> TypeVariable<D> k(D d2, String str, Type... typeArr) {
        if (typeArr.length == 0) {
            typeArr = new Type[]{Object.class};
        }
        return n(d2, str, typeArr);
    }

    static ParameterizedType l(Class<?> cls, Type... typeArr) {
        return new f(b.JVM_BEHAVIOR.getOwnerType(cls), cls, typeArr);
    }

    static ParameterizedType m(Type type, Class<?> cls, Type... typeArr) {
        if (type == null) {
            return l(cls, typeArr);
        }
        p.s(typeArr);
        p.l(cls.getEnclosingClass() != null, "Owner type for unenclosed %s", cls);
        return new f(type, cls, typeArr);
    }

    private static <D extends GenericDeclaration> TypeVariable<D> n(D d2, String str, Type[] typeArr) {
        return (TypeVariable) com.google.common.reflect.b.a(TypeVariable.class, new C0023h(new g(d2, str, typeArr)));
    }

    static WildcardType o(Type type) {
        return new i(new Type[0], new Type[]{type});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Type p(Type[] typeArr) {
        for (Type type : typeArr) {
            Type typeI = i(type);
            if (typeI != null) {
                if (typeI instanceof Class) {
                    Class cls = (Class) typeI;
                    if (cls.isPrimitive()) {
                        return cls;
                    }
                }
                return o(typeI);
            }
        }
        return null;
    }

    static WildcardType q(Type type) {
        return new i(new Type[]{type}, new Type[]{Object.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Type[] r(Collection<Type> collection) {
        return (Type[]) collection.toArray(new Type[0]);
    }

    static String s(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
