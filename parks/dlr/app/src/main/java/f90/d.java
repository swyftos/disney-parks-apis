package f90;

/* JADX INFO: loaded from: classes28.dex */
public final class d implements x80.b<f90.a> {

    private static final class a {
        private static final d a = new d();
    }

    public static d a() {
        return a.a;
    }

    public static f90.a c() {
        return (f90.a) x80.d.c(b.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f90.a get() {
        return c();
    }
}
