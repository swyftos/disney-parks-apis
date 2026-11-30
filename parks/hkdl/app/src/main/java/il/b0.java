package il;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class b0 implements dl0.e<a0> {
    private final dl0.j<Context> a;

    private b0(dl0.j<Context> jVar) {
        this.a = jVar;
    }

    public static b0 a(dl0.j<Context> jVar) {
        return new b0(jVar);
    }

    public static a0 c(Context context) {
        return new a0(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 get() {
        return c((Context) this.a.get());
    }
}
