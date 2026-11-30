package na0;

/* JADX INFO: loaded from: classes30.dex */
public final class c implements fa0.b<na0.a> {

    private static final class a {
        private static final c a = new c();
    }

    public static c a() {
        return a.a;
    }

    public static na0.a b() {
        return (na0.a) fa0.d.c(b.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public na0.a get() {
        return b();
    }
}
