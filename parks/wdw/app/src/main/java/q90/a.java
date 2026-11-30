package q90;

/* JADX INFO: loaded from: classes30.dex */
public final class a {
    public static String a(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
