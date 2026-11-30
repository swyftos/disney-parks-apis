package na0;

/* JADX INFO: loaded from: classes30.dex */
public final class d implements fa0.b<na0.a> {

    private static final class a {
        private static final d a = new d();
    }

    public static d a() {
        return a.a;
    }

    public static na0.a c() {
        return (na0.a) fa0.d.c(b.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public na0.a get() {
        return c();
    }
}
