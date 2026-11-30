package t4;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class d {
    public static boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static int b(Object... objArr) {
        return Objects.hash(objArr);
    }

    public static <T> T c(T t6) {
        t6.getClass();
        return t6;
    }

    public static <T> T d(T t6, String str) {
        if (t6 != null) {
            return t6;
        }
        throw new NullPointerException(str);
    }

    public static String e(Object obj, String str) {
        return obj != null ? obj.toString() : str;
    }
}
