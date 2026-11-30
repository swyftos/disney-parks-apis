package po;

import com.squareup.otto.Bus;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements dl0.e<Bus> {

    private static final class a {
        static final f INSTANCE = new f();
    }

    public static f a() {
        return a.INSTANCE;
    }

    public static Bus c() {
        return (Bus) dl0.i.e(c.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bus get() {
        return c();
    }
}
