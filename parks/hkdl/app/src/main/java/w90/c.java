package w90;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class c implements o90.b<w90.a> {

    private static final class a {
        private static final c a = new c();
    }

    public static c a() {
        return a.a;
    }

    public static w90.a b() {
        return (w90.a) o90.d.c(b.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public w90.a get() {
        return b();
    }
}
