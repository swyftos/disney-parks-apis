package po;

import android.os.Handler;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d implements dl0.e<Handler> {

    private static final class a {
        static final d INSTANCE = new d();
    }

    public static d a() {
        return a.INSTANCE;
    }

    public static Handler c() {
        return (Handler) dl0.i.e(c.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Handler get() {
        return c();
    }
}
