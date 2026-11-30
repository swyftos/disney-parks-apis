package la0;

/* JADX INFO: loaded from: classes30.dex */
public final class j implements fa0.b<e> {

    private static final class a {
        private static final j a = new j();
    }

    public static j a() {
        return a.a;
    }

    public static e c() {
        return (e) fa0.d.c(f.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c();
    }
}
