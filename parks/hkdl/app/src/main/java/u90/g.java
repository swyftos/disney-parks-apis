package u90;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class g implements o90.b<String> {

    private static final class a {
        private static final g a = new g();
    }

    public static g a() {
        return a.a;
    }

    public static String b() {
        return (String) o90.d.c(f.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}
