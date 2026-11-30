package d90;

/* JADX INFO: loaded from: classes28.dex */
public final class j implements x80.b<e> {

    private static final class a {
        private static final j a = new j();
    }

    public static j a() {
        return a.a;
    }

    public static e c() {
        return (e) x80.d.c(f.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c();
    }
}
