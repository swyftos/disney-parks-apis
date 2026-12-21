package Qb;

/* JADX INFO: compiled from: Assertions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class a {
    public static <T> T a(String str, T t10, boolean z10) {
        if (z10) {
            return t10;
        }
        throw new IllegalArgumentException("state should be: " + str);
    }

    public static void b(String str, boolean z10) {
        if (z10) {
            return;
        }
        throw new IllegalArgumentException("state should be: " + str);
    }

    public static <T> T c(String str, T t10) {
        if (t10 != null) {
            return t10;
        }
        throw new IllegalArgumentException(str + " can not be null");
    }
}
