package fb0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class j0 {
    public static Object a(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
