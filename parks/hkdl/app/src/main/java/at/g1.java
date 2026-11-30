package at;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g1 implements dl0.e<f1> {

    private static final class a {
        static final g1 INSTANCE = new g1();
    }

    public static g1 a() {
        return a.INSTANCE;
    }

    public static f1 c() {
        return new f1();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f1 get() {
        return c();
    }
}
