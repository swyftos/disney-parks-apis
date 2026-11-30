package n10;

import android.content.Context;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class f implements dl0.e<e> {
    private final j<Context> contextProvider;

    private f(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static f a(j<Context> jVar) {
        return new f(jVar);
    }

    public static e c(Context context) {
        return new e(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((Context) this.contextProvider.get());
    }
}
