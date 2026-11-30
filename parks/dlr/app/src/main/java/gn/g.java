package gn;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
interface g {
    public static final int CRASH_HELPER_BIT = 1;
    public static final int MAX_HELPERS = 1;

    boolean a();

    String b(int i);

    boolean c();

    int d(String str);

    int e(String str, Object... objArr);

    int f(String str, Object... objArr);

    void g(int i);

    int h(Throwable th, String str, Object... objArr);

    default int i(int i, Throwable th, String str, Object... objArr) {
        return 0;
    }

    int j(String str, Object... objArr);

    default boolean k(String str, String str2, Map<String, Object> map) {
        return false;
    }
}
