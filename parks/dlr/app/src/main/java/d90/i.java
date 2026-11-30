package d90;

/* JADX INFO: loaded from: classes28.dex */
public final class i implements x80.b<Integer> {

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
