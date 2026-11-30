package po;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements dl0.e<ta0.b> {
    private final dl0.j<Context> contextProvider;

    private e(dl0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static e a(dl0.j<Context> jVar) {
        return new e(jVar);
    }

    public static ta0.b c(Context context) {
        return (ta0.b) dl0.i.e(c.b(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ta0.b get() {
        return c((Context) this.contextProvider.get());
    }
}
