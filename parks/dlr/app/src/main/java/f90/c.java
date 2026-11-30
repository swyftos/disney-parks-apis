package f90;

/* JADX INFO: loaded from: classes28.dex */
public final class c implements x80.b<f90.a> {

    private static final class a {
        private static final c a = new c();
    }

    public static c a() {
        return a.a;
    }

    public static f90.a b() {
        return (f90.a) x80.d.c(b.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f90.a get() {
        return b();
    }
}
