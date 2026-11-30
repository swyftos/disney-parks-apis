package po;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n implements dl0.e<org.chromium.net.e> {
    private final dl0.j<Context> contextProvider;

    private n(dl0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static n a(dl0.j<Context> jVar) {
        return new n(jVar);
    }

    public static org.chromium.net.e c(Context context) {
        return (org.chromium.net.e) dl0.i.e(c.k(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.e get() {
        return c((Context) this.contextProvider.get());
    }
}
