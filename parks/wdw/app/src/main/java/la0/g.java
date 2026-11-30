package la0;

/* JADX INFO: loaded from: classes30.dex */
public final class g implements fa0.b<String> {

    private static final class a {
        private static final g a = new g();
    }

    public static g a() {
        return a.a;
    }

    public static String b() {
        return (String) fa0.d.c(f.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}
