package la0;

/* JADX INFO: loaded from: classes30.dex */
public final class i implements fa0.b<Integer> {

    private static final class a {
        private static final i a = new i();
    }

    public static i a() {
        return a.a;
    }

    public static int c() {
        return f.c();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(c());
    }
}
