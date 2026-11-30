package yn;

import java.util.Map;

/* JADX INFO: loaded from: classes36.dex */
interface g {
    public static final int CRASH_HELPER_BIT = 1;
    public static final int MAX_HELPERS = 1;

    String a(int i);

    boolean b();

    int c(String str);

    int d(String str, Object... objArr);

    int e(String str, Object... objArr);

    void f(int i);

    int g(Throwable th, String str, Object... objArr);

    default int h(int i, Throwable th, String str, Object... objArr) {
        return 0;
    }

    int i(String str, Object... objArr);

    boolean isDebugEnabled();

    default boolean j(String str, String str2, Map<String, Object> map) {
        return false;
    }
}
