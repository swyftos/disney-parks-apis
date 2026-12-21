package p190o6;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: UnsafeAllocator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class m {

    /* JADX INFO: compiled from: UnsafeAllocator.java */
    class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f49517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f49518b;

        a(Method method, Object obj) {
            this.f49517a = method;
            this.f49518b = obj;
        }

        @Override // p190o6.m
        public <T> T e(Class<T> cls) throws Exception {
            m.b(cls);
            return (T) this.f49517a.invoke(this.f49518b, cls);
        }
    }

    /* JADX INFO: compiled from: UnsafeAllocator.java */
    class b extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f49519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f49520b;

        b(Method method, int i10) {
            this.f49519a = method;
            this.f49520b = i10;
        }

        @Override // p190o6.m
        public <T> T e(Class<T> cls) throws Exception {
            m.b(cls);
            return (T) this.f49519a.invoke(null, cls, Integer.valueOf(this.f49520b));
        }
    }

    /* JADX INFO: compiled from: UnsafeAllocator.java */
    class c extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f49521a;

        c(Method method) {
            this.f49521a = method;
        }

        @Override // p190o6.m
        public <T> T e(Class<T> cls) throws Exception {
            m.b(cls);
            return (T) this.f49521a.invoke(null, cls, Object.class);
        }
    }

    /* JADX INFO: compiled from: UnsafeAllocator.java */
    class d extends m {
        d() {
        }

        @Override // p190o6.m
        public <T> T e(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Class<?> cls) {
        String strC = c(cls);
        if (strC == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + strC);
    }

    static String c(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName();
    }

    public static m d() {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    return new d();
                }
            } catch (Exception unused2) {
                Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod.setAccessible(true);
                return new c(declaredMethod);
            }
        } catch (Exception unused3) {
            Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
            declaredMethod2.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
            Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
            declaredMethod3.setAccessible(true);
            return new b(declaredMethod3, iIntValue);
        }
    }

    public abstract <T> T e(Class<T> cls) throws Exception;
}
