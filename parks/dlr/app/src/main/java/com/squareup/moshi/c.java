package com.squareup.moshi;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
abstract class c<T> {

    class a extends c<T> {
        final /* synthetic */ Constructor a;
        final /* synthetic */ Class b;

        a(Constructor constructor, Class cls) {
            this.a = constructor;
            this.b = cls;
        }

        @Override // com.squareup.moshi.c
        public T b() throws IllegalAccessException, InstantiationException, InvocationTargetException {
            return (T) this.a.newInstance(null);
        }

        public String toString() {
            return this.b.getName();
        }
    }

    class b extends c<T> {
        final /* synthetic */ Method a;
        final /* synthetic */ Object b;
        final /* synthetic */ Class c;

        b(Method method, Object obj, Class cls) {
            this.a = method;
            this.b = obj;
            this.c = cls;
        }

        @Override // com.squareup.moshi.c
        public T b() throws IllegalAccessException, InvocationTargetException {
            return (T) this.a.invoke(this.b, this.c);
        }

        public String toString() {
            return this.c.getName();
        }
    }

    /* JADX INFO: renamed from: com.squareup.moshi.c$c, reason: collision with other inner class name */
    class C0004c extends c<T> {
        final /* synthetic */ Method a;
        final /* synthetic */ Class b;
        final /* synthetic */ int c;

        C0004c(Method method, Class cls, int i) {
            this.a = method;
            this.b = cls;
            this.c = i;
        }

        @Override // com.squareup.moshi.c
        public T b() throws IllegalAccessException, InvocationTargetException {
            return (T) this.a.invoke(null, this.b, Integer.valueOf(this.c));
        }

        public String toString() {
            return this.b.getName();
        }
    }

    class d extends c<T> {
        final /* synthetic */ Method a;
        final /* synthetic */ Class b;

        d(Method method, Class cls) {
            this.a = method;
            this.b = cls;
        }

        @Override // com.squareup.moshi.c
        public T b() throws IllegalAccessException, InvocationTargetException {
            return (T) this.a.invoke(null, this.b, Object.class);
        }

        public String toString() {
            return this.b.getName();
        }
    }

    c() {
    }

    public static <T> c<T> a(Class<?> cls) {
        try {
            try {
                try {
                    try {
                        Constructor<?> declaredConstructor = cls.getDeclaredConstructor(null);
                        declaredConstructor.setAccessible(true);
                        return new a(declaredConstructor, cls);
                    } catch (Exception unused) {
                        throw new IllegalArgumentException("cannot construct instances of " + cls.getName());
                    }
                } catch (NoSuchMethodException unused2) {
                    Class<?> cls2 = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls2.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new b(cls2.getMethod("allocateInstance", Class.class), declaredField.get(null), cls);
                }
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused3) {
                Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                declaredMethod.setAccessible(true);
                int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                declaredMethod2.setAccessible(true);
                return new C0004c(declaredMethod2, cls, iIntValue);
            } catch (IllegalAccessException unused4) {
                throw new AssertionError();
            }
        } catch (IllegalAccessException unused5) {
            throw new AssertionError();
        } catch (NoSuchMethodException unused6) {
            Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
            declaredMethod3.setAccessible(true);
            return new d(declaredMethod3, cls);
        } catch (InvocationTargetException e) {
            throw mk0.c.t(e);
        }
    }

    abstract T b() throws IllegalAccessException, InstantiationException, InvocationTargetException;
}
