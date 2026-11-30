package k40;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class a {
    public static <T> T a(T t, String str, Object... objArr) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.format(str, objArr));
    }
}
