package m90;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class k implements o90.b<Executor> {

    private static final class a {
        private static final k a = new k();
    }

    public static k a() {
        return a.a;
    }

    public static Executor b() {
        return (Executor) o90.d.c(j.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return b();
    }
}
