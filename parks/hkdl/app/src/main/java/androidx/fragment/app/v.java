package androidx.fragment.app;

import androidx.collection.l1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l1<ClassLoader, l1<String, Class<?>>> f8333a = new l1<>();

    static boolean b(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static Class<?> c(ClassLoader classLoader, String str) throws ClassNotFoundException {
        l1<ClassLoader, l1<String, Class<?>>> l1Var = f8333a;
        l1<String, Class<?>> l1Var2 = l1Var.get(classLoader);
        if (l1Var2 == null) {
            l1Var2 = new l1<>();
            l1Var.put(classLoader, l1Var2);
        }
        Class<?> cls = l1Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        l1Var2.put(str, cls2);
        return cls2;
    }

    public static Class<? extends Fragment> d(ClassLoader classLoader, String str) {
        try {
            return c(classLoader, str);
        } catch (ClassCastException e7) {
            throw new Fragment.l("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e7);
        } catch (ClassNotFoundException e8) {
            throw new Fragment.l("Unable to instantiate fragment " + str + ": make sure class name exists", e8);
        }
    }

    public Fragment a(ClassLoader classLoader, String str) {
        throw null;
    }
}
