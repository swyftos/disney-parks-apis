package wb0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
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

    @Override // wb0.a
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
