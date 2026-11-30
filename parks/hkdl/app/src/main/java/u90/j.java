package u90;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class j implements o90.b<e> {

    private static final class a {
        private static final j a = new j();
    }

    public static j a() {
        return a.a;
    }

    public static e c() {
        return (e) o90.d.c(f.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c();
    }
}
