package rx.exceptions;

import Wb.a;
import fc.d;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class OnErrorThrowable extends RuntimeException {

    public static class OnNextValue extends RuntimeException {
        private final Object a;

        private static final class a {
            static final Set<Class<?>> a = a();

            private static Set<Class<?>> a() {
                HashSet hashSet = new HashSet();
                hashSet.add(Boolean.class);
                hashSet.add(Character.class);
                hashSet.add(Byte.class);
                hashSet.add(Short.class);
                hashSet.add(Integer.class);
                hashSet.add(Long.class);
                hashSet.add(Float.class);
                hashSet.add(Double.class);
                return hashSet;
            }
        }

        public OnNextValue(Object obj) {
            super("OnError while emitting onNext value: " + b(obj));
            this.a = obj;
        }

        static String b(Object obj) {
            if (obj == null) {
                return "null";
            }
            if (a.a.contains(obj.getClass())) {
                return obj.toString();
            }
            if (obj instanceof String) {
                return (String) obj;
            }
            if (obj instanceof Enum) {
                return ((Enum) obj).name();
            }
            String strB = d.b().a().b(obj);
            if (strB != null) {
                return strB;
            }
            return obj.getClass().getName() + ".class";
        }

        public Object a() {
            return this.a;
        }
    }

    public static Throwable a(Throwable th, Object obj) {
        if (th == null) {
            th = new NullPointerException();
        }
        Throwable thB = a.b(th);
        if (thB != null && (thB instanceof OnNextValue) && ((OnNextValue) thB).a() == obj) {
            return th;
        }
        a.a(th, new OnNextValue(obj));
        return th;
    }
}
