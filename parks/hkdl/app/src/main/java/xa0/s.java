package xa0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class s {
    public static Object a(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
