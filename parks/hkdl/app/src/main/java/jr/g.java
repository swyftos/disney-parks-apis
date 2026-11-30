package jr;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
interface g {
    String a(int i);

    int b(String str);

    int c(String str, Object... objArr);

    int d(String str, Object... objArr);

    void e(int i);

    default int f(int i, Throwable th, String str, Object... objArr) {
        return 0;
    }

    int g(String str, Object... objArr);

    default boolean h(String str, String str2, Map<String, Object> map) {
        return false;
    }
}
