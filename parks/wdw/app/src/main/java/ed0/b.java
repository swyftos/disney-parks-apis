package ed0;

/* JADX INFO: loaded from: classes35.dex */
public class b implements a {
    private static b a;

    private b() {
    }

    public static b a() {
        if (a == null) {
            a = new b();
        }
        return a;
    }

    @Override // ed0.a
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
