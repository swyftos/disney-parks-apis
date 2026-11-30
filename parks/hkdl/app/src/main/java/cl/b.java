package cl;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class b implements dl0.e<a> {
    private final dl0.j<Context> a;

    private b(dl0.j<Context> jVar) {
        this.a = jVar;
    }

    public static b a(dl0.j<Context> jVar) {
        return new b(jVar);
    }

    public static a c(Context context) {
        return new a(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.a.get());
    }
}
