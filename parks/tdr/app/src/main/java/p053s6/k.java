package p053s6;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import p047q6.s;

/* JADX INFO: compiled from: ReflectionAccessFilterHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class k {

    /* JADX INFO: compiled from: ReflectionAccessFilterHelper.java */
    private static abstract class b {
        public static final b a;

        /* JADX INFO: compiled from: ReflectionAccessFilterHelper.java */
        class a extends b {
            final /* synthetic */ Method b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Method method) {
                super();
                this.b = method;
            }

            @Override // s6.k.b
            public boolean a(AccessibleObject accessibleObject, Object obj) {
                try {
                    return ((Boolean) this.b.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e) {
                    throw new RuntimeException("Failed invoking canAccess", e);
                }
            }
        }

        /* JADX INFO: renamed from: s6.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ReflectionAccessFilterHelper.java */
        class C0102b extends b {
            C0102b() {
                super();
            }

            @Override // s6.k.b
            public boolean a(AccessibleObject accessibleObject, Object obj) {
                return true;
            }
        }

        static {
            b aVar;
            if (d.d()) {
                try {
                    aVar = new a(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
                } catch (NoSuchMethodException unused) {
                    aVar = null;
                }
            } else {
                aVar = null;
            }
            if (aVar == null) {
                aVar = new C0102b();
            }
            a = aVar;
        }

        private b() {
        }

        public abstract boolean a(AccessibleObject accessibleObject, Object obj);
    }

    public static boolean a(AccessibleObject accessibleObject, Object obj) {
        return b.a.a(accessibleObject, obj);
    }

    public static s.a b(List<s> list, Class<?> cls) {
        Iterator<s> it = list.iterator();
        while (it.hasNext()) {
            s.a aVarA = it.next().a(cls);
            if (aVarA != s.a.INDECISIVE) {
                return aVarA;
            }
        }
        return s.a.ALLOW;
    }
}
