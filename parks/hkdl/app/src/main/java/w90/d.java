package w90;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class d implements o90.b<w90.a> {

    private static final class a {
        private static final d a = new d();
    }

    public static d a() {
        return a.a;
    }

    public static w90.a c() {
        return (w90.a) o90.d.c(b.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w90.a get() {
        return c();
    }
}
